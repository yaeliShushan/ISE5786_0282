package geometries.api;

import primitives.Point;
import primitives.Vector;

/**
 * Abstract interface/base class for all geometric objects in the system.
 * Defines common operations for geometric entities, such as retrieving normals.
 * @author Yaeli Maayani
 */
public abstract class Geometry implements Intersectable {

   /**
    * Calculates the unit vector normal to the surface of the geometry at a given point.
    * @param point a point on the surface of the geometry
    * @return the normal vector at the specified point
    */
   public abstract Vector getNormal(Point point);
}