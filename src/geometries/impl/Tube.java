package geometries.impl;

import primitives.Ray;
import primitives.Vector;
import primitives.Point;
import primitives.Util;

/**
 * Represents an infinite tube (cylinder without ends) in a 3D Cartesian coordinate system.
 * Defined by a central ray axis and a radius.
 * This class is immutable.
 * @author Yael Maayani
 */
public class Tube extends RadialGeometry {

   /** The central ray axis of the tube */
   protected final Ray _axis;

   /**
    * Constructs a tube from its radius and axis ray.
    * @param radius the radius value
    * @param axis the central axis ray
    */
   public Tube(double radius, Ray axis) {
      super(radius);
      _axis = axis;
   }

   @Override
   public Vector getNormal(Point point) {
      Point p0 = _axis.origin();       // תוקן לשם המתודה שלכם!
      Vector v = _axis.direction();    // תוקן לשם המתודה שלכם!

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
}