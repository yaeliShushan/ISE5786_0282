package geometries.impl;

import primitives.Point;
import primitives.Vector;

/**
 * Represents a perfect sphere in a 3D Cartesian coordinate system.
 * Defined by a center point and a radius.
 * This class is immutable.
  * @author Yael Maayani
 */
public class Sphere extends RadialGeometry {

   /** The center point of the sphere */
   protected final Point _center;

   /**
    * Constructs a sphere given its center point and radius.
    * @param center the center point
    * @param radius the radius value
    */
   public Sphere(Point center, double radius) {
      super(radius);
      _center = center;
   }

//   @Override
//   public Vector getNormal(Point point) {
//      return null; // Temporary stub for Stage 1
//   }
   @Override
   public Vector getNormal(Point point) {
       // וקטור מהמרכז של הכדור אל הנקודה שעל פני המעטפת
       Vector normal = point.subtract(_center); 
       
       // החזרת הווקטור כשהוא מנורמל (באורך 1)
       return normal.normalize(); 
   }
}