package primitives;

/**
 * Represents a ray (half-line) in a 3D Cartesian coordinate system.
 * The ray is defined by its origin point and a normalized direction vector.
 * This class is immutable.
 * @author Yael Maayani
 */
public final class Ray {

   /** The starting point of the ray */
   private final Point _origin;
   /** The normalized direction vector of the ray */
   private final Vector _direction;

   /**
    * Constructs a ray from an origin point and a direction vector.
    * The direction vector is normalized automatically.
    * @param origin the starting point
    * @param direction the direction vector
    */
   public Ray(Point origin, Vector direction) {
      _origin = origin;
      _direction = direction.normalize();
   }

   @Override
   public boolean equals(Object obj) {
      if (this == obj) return true;
      if (obj == null || getClass() != obj.getClass()) return false;
      Ray other = (Ray) obj;
      return _origin.equals(other._origin) && _direction.equals(other._direction);
   }

   @Override
   public int hashCode() {
      return java.util.Objects.hash(_origin, _direction);
   }

   @Override
   public String toString() {
      return "Ray: " + _origin + " -> " + _direction;
   }

   /**
    * Gets the origin point of the ray.
    * @return the origin point
    */
   public Point origin() {
      return _origin;
   }

   /**
    * Gets the normalized direction vector of the ray.
    * @return the normalized direction vector
    */
   public Vector direction() {
      return _direction;
   }
   /**
    * Calculates a point on the ray at a given distance t from the origin.
    * Point P = P0 + t * V
    * * @param t parametric distance from the origin (must be non-zero)
    * @return the calculated Point on the ray
    */
   public Point getPoint(double t) {
      if (Util.isZero(t)) {
         return _origin;
      }
      return _origin.add(_direction.scale(t));
   }
}