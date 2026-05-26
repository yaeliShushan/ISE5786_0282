package geometries.impl;

import primitives.Point;

/**
 * Represents a triangle in a 3D Cartesian coordinate system.
 * Inherits its behavior and vertices structure from the Polygon class.
 * This class is immutable.
 * @author Yael Maayani
 */
public class Triangle extends Polygon {

   /**
    * Constructs a triangle from three specific vertices.
    * Invokes the parent Polygon constructor.
    * @param p1 first vertex point
    * @param p2 second vertex point
    * @param p3 third vertex point
    */
   public Triangle(Point p1, Point p2, Point p3) {
      super(p1, p2, p3);
   }
}