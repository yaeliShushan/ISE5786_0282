package geometries.impl;

import primitives.Ray;
import primitives.Vector;
import primitives.Point;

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
      return null; // Temporary stub for Stage 1
   }
}