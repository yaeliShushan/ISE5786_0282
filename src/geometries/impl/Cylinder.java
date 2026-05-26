package geometries.impl;

import primitives.Ray;
import primitives.Vector;
import primitives.Point;

/**
 * Represents a finite cylinder with a specific height in a 3D Cartesian coordinate system.
 * Inherits its axis ray and radius from Tube.
 * This class is immutable.
 * @author Yael Maayani
 */
public class Cylinder extends Tube {

   /** The finite length/height of the cylinder */
   protected final double _height;

   /**
    * Constructs a finite cylinder from a radius, axis ray, and height.
    * @param radius the radius value
    * @param axis the axis ray
    * @param height the length/height of the cylinder
    */
   public Cylinder(double radius, Ray axis, double height) {
      super(radius, axis);
      _height = height;
   }

   @Override
   public Vector getNormal(Point point) {
      return null; // Temporary stub for Stage 1
   }
}