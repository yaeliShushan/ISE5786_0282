package geometries.impl;

import geometries.api.Geometry;

/**
 * Abstract base class for all geometric bodies that feature a radius.
 * Inherits from Geometry.
  * @author Yael Maayani
 */
public abstract class RadialGeometry extends Geometry {

   /** The radius of the geometric body */
   protected final double _radius;
   /** The squared radius of the geometric body */
   protected final double _radiusSquared;

   /**
    * Constructs a radial geometry with a specified radius.
    * Calculates and stores the squared radius as well.
    * @param radius the radius of the geometry
    */
   public RadialGeometry(double radius) {
      _radius = radius;
      _radiusSquared = radius * radius;
   }
}