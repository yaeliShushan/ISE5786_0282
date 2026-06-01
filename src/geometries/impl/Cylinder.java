package geometries.impl;

import primitives.Ray;
import primitives.Vector;
import java.util.List;
import primitives.Point;
import primitives.Util;

/**
 * Represents a finite cylinder in a 3D Cartesian coordinate system.
 * Defined by a central ray axis, a radius, and a height.
 * This class is immutable.
 * @author Yael Maayani
 */
public class Cylinder extends Tube {

   /** The height of the cylinder */
   private final double _height;
   
   /** Supporting plane for the bottom base - cached to avoid object creation in runtime */
   private final Plane _bottomPlane;
   
   /** Supporting plane for the top base - cached to avoid object creation in runtime */
   private final Plane _topPlane;

   /**
    * Constructs a cylinder from its radius, axis ray, and height.
    * @param radius the radius value
    * @param axis the central axis ray
    * @param height the height of the cylinder
    */
   public Cylinder(double radius, Ray axis, double height) {
      super(radius, axis);
      _height = height;
      
      // יצירת המישורים פעם אחת בבנאי ומניעת יצירת אובייקטים זמניים בריצה (דרישת DRY/Performance)
      _bottomPlane = new Plane(axis.origin(), axis.direction().scale(-1));
      _topPlane = new Plane(axis.origin().add(axis.direction().scale(height)), axis.direction());
   }

   /**
    * Gets the height of the cylinder.
    * @return the height value
    */
   public double getHeight() {
      return _height;
   }

   @Override
   public Vector getNormal(Point point) {
      Point p0 = _axis.origin();
      Vector v = _axis.direction();

      if (point.equals(p0)) {
         return v.scale(-1);
      }

      Vector u = point.subtract(p0);
      double t = v.dotProduct(u);

      if (Util.isZero(t)) {
         return v.scale(-1);
      }

      if (Util.isZero(t - _height)) {
         return v;
      }

      return super.getNormal(point);
   }

   @Override
   public List<Point> findIntersections(Ray ray) {
      // 1. חיתוך עם המעטפת (Tube)
      List<Point> result = super.findIntersections(ray);
      
      if (result != null) {
         Point pa = _axis.origin();
         Vector va = _axis.direction();
         
         var filtered = result.stream()
            .filter(p -> {
               double t = (p.subtract(pa)).dotProduct(va);
               return t > 0 && t < _height; // נקודות חיבור/קצוות לא נכללות (דרישת חיתוכים)
            })
            .toList();
         
         result = filtered.isEmpty() ? null : new java.util.LinkedList<>(filtered);
      }

      // 2. חיתוך עם הבסיסים (דיסקים) באמצעות המישורים המוכנים מראש
      List<Point> bottomIntersections = intersectDisk(ray, _bottomPlane, _axis.origin(), _radius);
      List<Point> topIntersections = intersectDisk(ray, _topPlane, _axis.origin().add(_axis.direction().scale(_height)), _radius);
      
      if (bottomIntersections != null) {
         if (result == null) result = new java.util.LinkedList<>();
         result.addAll(bottomIntersections);
      }
      if (topIntersections != null) {
         if (result == null) result = new java.util.LinkedList<>();
         result.addAll(topIntersections);
      }
      
      return result == null || result.isEmpty() ? null : result;
   }

   /**
    * פונקציית עזר המשתמשת במישור קיים ללא הקצאת אובייקט חדש
    */
   private List<Point> intersectDisk(Ray ray, Plane basePlane, Point center, double radius) {
	      List<Point> intersections = basePlane.findIntersections(ray);
	      if (intersections == null) return null;
	      
	      Point p = intersections.get(0);
	      // החלפת Util.DLT בערך דיוק קטן ומפורש (1e-6)
	      if (p.distanceSquared(center) <= radius * radius + 1e-6) {
	         return intersections;
	      }
	      return null;
	   }
}