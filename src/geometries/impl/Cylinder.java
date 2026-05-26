package geometries.impl;

import primitives.Ray;
import primitives.Vector;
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

   /**
    * Constructs a cylinder from its radius, axis ray, and height.
    * @param radius the radius value
    * @param axis the central axis ray
    * @param height the height of the cylinder
    */
   public Cylinder(double radius, Ray axis, double height) {
      super(radius, axis);
      _height = height;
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

      // If the point is exactly the origin point of the base, the normal is -v
      if (point.equals(p0)) {
         return v.scale(-1);
      }

      // Vector from base center to the given point
      Vector u = point.subtract(p0);

      // t is the projection length on the axis
      double t = v.dotProduct(u);

      // Check if the point is on the bottom base (t is 0)
      if (Util.isZero(t)) {
         return v.scale(-1);
      }

      // Check if the point is on the top base (t is equal to height)
      if (Util.isZero(t - _height)) {
         return v;
      }

      // Otherwise, the point is on the lateral/side surface (delegate to Tube's logic)
      return super.getNormal(point);
   }
}