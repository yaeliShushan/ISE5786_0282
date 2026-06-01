package geometries.impl;

import java.util.List;
import geometries.api.Geometry;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

/**
 * Represents a flat 2D plane in a 3D Cartesian coordinate system.
 * Defined by a reference point and an orthogonal normal vector.
 * This class is immutable.
 * * @author Yael Maayani
 */
public class Plane extends Geometry {

   /** A point on the plane used as a reference */
   protected final Point _point;
   /** The normalized vector perpendicular to the plane */
   protected final Vector _normal;

   /**
    * Constructs a plane from three points lying on it.
    * The normal is calculated using the cross product of two edges formed by these points.
    * * @param p1 first point
    * @param p2 second point
    * @param p3 third point
    * @throws IllegalArgumentException if the points are co-linear or identical
    */
   public Plane(Point p1, Point p2, Point p3) {
      _point = p1;
      
      // The vector subtraction or cross product will automatically throw IllegalArgumentException
      // if points are identical or collinear (since it creates a zero vector).
      Vector v1 = p2.subtract(p1);
      Vector v2 = p3.subtract(p1);
      
      _normal = v1.crossProduct(v2).normalize();
   }

   /**
    * Constructs a plane from a reference point and a normal vector.
    * The normal vector is normalized automatically.
    * * @param point reference point on the plane
    * @param normal vector perpendicular to the plane
    */
   public Plane(Point point, Vector normal) {
      _point = point;
      _normal = normal.normalize();
   }

   /**
    * Gets the reference point of the plane (Q0).
    * * @return reference point
    */
   public Point getQ0() {
      return _point;
   }

   @Override
   public Vector getNormal(Point point) {
      return _normal;
   }

   @Override
   public List<Point> findIntersections(Ray ray) {
       Point p0 = ray.origin();       // תוקן מ-getP0() ל-origin() שלכם
       Vector v = ray.direction();    // תוקן מ-getDir() ל-direction() שלכם
       
       // המכנה של הנוסחה: n * v
       double nv = _normal.dotProduct(v);
       
       // אם המכנה קרוב מאוד ל-0, הקרן מקבילה למישור (או מוכלת בו) - אין נקודת חיתוך יחידה
       if (primitives.Util.isZero(nv)) {
           return null;
       }
       
       // אם ראש הקרן הוא בדיוק נקודת הייחוס של המישור, המונה יהיה וקטור האפס ויזרוק חריגה ב-subtract.
       if (p0.equals(_point)) {
           return null;
       }
       
       // המונה של הנוסחה: n * (Q0 - P0)
       Vector q0MinusP0 = _point.subtract(p0);
       double nQMinusP0 = _normal.dotProduct(q0MinusP0);
       
       // חישוב המקדם t
       double t = nQMinusP0 / nv;
       
       // נקודת החיתוך רלוונטית רק אם היא נמצאת בהמשך הקרן (t > 0) ולא בראשיתה (t קרוב ל-0)
       if (t > 0 && !primitives.Util.isZero(t)) {
           Point intersectionPoint = p0.add(v.scale(t));
           return List.of(intersectionPoint);
       }
       
       return null;
   }
}