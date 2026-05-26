package geometries.impl;

import geometries.api.Geometry;
import primitives.Point;
import primitives.Vector;

/**
 * Represents a flat 2D plane in a 3D Cartesian coordinate system.
 * Defined by a reference point and an orthogonal normal vector.
 * This class is immutable.
 * @author Yael Maayani
 */
public class Plane extends Geometry {

   /** A point on the plane used as a reference */
   protected final Point _point;
   /** The normalized vector perpendicular to the plane */
   protected final Vector _normal;

   /**
    * Constructs a plane from three points lying on it.
    * The normal is calculated using the cross product of two edges formed by these points.
    * @param p1 first point
    * @param p2 second point
    * @param p3 third point
    * @throws IllegalArgumentException if the points are co-linear or identical
    */
   public Plane(Point p1, Point p2, Point p3) {
      _point = p1;
      
      // The vector subtraction or cross product will automatically throw IllegalArgumentException
      // if points are identical or collinear (since it creates a zero vector).
      Vector v1 = p2.subtract(p1);
      Vector v2 = p3.subtract(p1);
      
      _normal = v1.crossProduct(v2).normalize();
   }

   /**
    * Constructs a plane from a reference point and a normal vector.
    * The normal vector is normalized automatically.
    * @param point reference point on the plane
    * @param normal vector perpendicular to the plane
    */
   public Plane(Point point, Vector normal) {
      _point = point;
      _normal = normal.normalize();
   }

   /**
    * Gets the reference point of the plane (Q0).
    * @return reference point
    */
   public Point getQ0() {
      return _point; // תוקן מ-_q0 ל-_point כדי להתאים למשתנה שלכם!
   }

   @Override
   public Vector getNormal(Point point) {
      return _normal;
   }
}