package geometries.impl;

import java.util.List;
import primitives.Ray;
import primitives.Vector;
import primitives.Point;
import primitives.Util;

/**
 * Represents an infinite tube (cylinder without ends) in a 3D Cartesian coordinate system.
 * Defined by a central ray axis and a radius.
 * This class is immutable.
 * * @author Yael Maayani
 */
public class Tube extends RadialGeometry {

   /** The central ray axis of the tube */
   protected final Ray _axis;

   /**
    * Constructs a tube from its radius and axis ray.
    * * @param radius the radius value
    * @param axis the central axis ray
    */
   public Tube(double radius, Ray axis) {
      super(radius);
      _axis = axis;
   }

   @Override
   public Vector getNormal(Point point) {
      Point p0 = _axis.origin();       
      Vector v = _axis.direction();    

      // Vector from ray head to the given point: u = P - P0
      Vector u = point.subtract(p0);

      // t is the projection length of u onto the axis vector v: t = u * v
      double t = v.dotProduct(u);

      // Boundary Value: if t is 0, the projection point is exactly the ray head p0
      if (Util.isZero(t)) {
         return u.normalize();
      }

      // Projection point on the axis: O = P0 + t * v
      Point o = p0.add(v.scale(t));

      // The normal vector is from the axis to the surface point: P - O
      Vector normal = point.subtract(o);

      return normal.normalize();
   }

   @Override
   public List<Point> findIntersections(Ray ray) {
      Point p0 = ray.origin();
      Vector v = ray.direction();
      
      Point pa = _axis.origin();
      Vector va = _axis.direction();

      // חישוב המקדמים למשוואה הריבועית at^2 + bt + c = 0
      // v_minus_va_dot_v_va = v - (v * va) * va
      Vector vMinusVaProj = v;
      double vDotVa = v.dotProduct(va);
      if (!Util.isZero(vDotVa)) {
         Vector vaProj = va.scale(vDotVa);
         if (v.equals(vaProj)) {
            return null; // הקרן מקבילה לציר הצינור
         }
         vMinusVaProj = v.subtract(vaProj);
      }

      double a = vMinusVaProj.lengthSquared();

      // וקטור דלתא בין ראש קרן החיתוך לראש ציר הצינור: deltaP = p0 - pa
      Vector deltaP = null;
      if (!p0.equals(pa)) {
         deltaP = p0.subtract(pa);
      }

      Vector deltaPMinusProj = deltaP;
      if (deltaP != null) {
         double deltaPDotVa = deltaP.dotProduct(va);
         if (!Util.isZero(deltaPDotVa)) {
            Vector deltaPVaProj = va.scale(deltaPDotVa);
            if (deltaP.equals(deltaPVaProj)) {
               deltaPMinusProj = null;
            } else {
               deltaPMinusProj = deltaP.subtract(deltaPVaProj);
            }
         }
      }

      double b = 0;
      if (deltaPMinusProj != null) {
         b = 2 * vMinusVaProj.dotProduct(deltaPMinusProj);
      }

      double c = -_radius * _radius;
      if (deltaPMinusProj != null) {
         c += deltaPMinusProj.lengthSquared();
      }

      // פתרון הדיסקרימיננטה: b^2 - 4ac
      double discriminant = b * b - 4 * a * c;

      // אם הדיסקרימיננטה שלילית או קרובה מאוד ל-0 - אין חיתוך (או שיש השקה שהיא 0 נקודות)
      if (discriminant < 0 || Util.isZero(discriminant)) {
         return null;
      }

      double sqrtDiscriminant = Math.sqrt(discriminant);
      double t1 = (-b - sqrtDiscriminant) / (2 * a);
      double t2 = (-b + sqrtDiscriminant) / (2 * a);

      boolean t1Valid = t1 > 0 && !Util.isZero(t1);
      boolean t2Valid = t2 > 0 && !Util.isZero(t2);

      if (t1Valid && t2Valid) {
         return List.of(p0.add(v.scale(t1)), p0.add(v.scale(t2)));
      }

      if (t1Valid) {
         return List.of(p0.add(v.scale(t1)));
      }

      if (t2Valid) {
         return List.of(p0.add(v.scale(t2)));
      }

      return null;
   }
}