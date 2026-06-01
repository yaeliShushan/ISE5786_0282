package geometries.impl;

import java.util.LinkedList;
import java.util.List;
import geometries.api.Intersectable;
import primitives.Point;
import primitives.Ray;

/**
 * Composite class to hold a collection of intersectable geometries.
 * Implements the Composite Design Pattern.
 * * @author Your Name
 */
public class Geometries implements Intersectable {
    
    /** List of intersectable geometries */
    private final List<Intersectable> _geometries = new LinkedList<>();

    /**
     * Default constructor creating an empty collection.
     */
    public Geometries() {
        // Default constructor
    }

    /**
     * Constructor receiving a list of geometries to add to the collection.
     * * @param geometries variable number of geometries to add
     */
    public Geometries(Intersectable... geometries) {
        add(geometries);
    }

    /**
     * Adds a variable number of geometries to the collection.
     * * @param geometries variable number of geometries to add
     */
    public void add(Intersectable... geometries) {
        if (geometries != null) {
            for (Intersectable item : geometries) {
                if (item != null) {
                    _geometries.add(item);
                }
            }
        }
    }

    @Override
    public List<Point> findIntersections(Ray ray) {
        List<Point> result = null;
        
        for (Intersectable geometry : _geometries) {
            List<Point> points = geometry.findIntersections(ray);
            if (points != null) {
                if (result == null) {
                    result = new LinkedList<>();
                }
                result.addAll(points);
            }
        }
        
        return result;
    }
}