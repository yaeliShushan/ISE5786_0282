package geometries.api;

import java.util.List;
import primitives.Point;
import primitives.Ray;

/**
 * Interface representing any object that can be intersected by a ray.
 * * @author Your Name
 */
public interface Intersectable {
    
    /**
     * Finds all intersection points between a given ray and the geometry.
     *
     * @param ray the ray to intersect with the geometry
     * @return a list of intersection points, or null if there are no intersections
     */
    List<Point> findIntersections(Ray ray);
}