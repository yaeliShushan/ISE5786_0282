package primitives;

/**
 * Represents a point in a 3D Cartesian coordinate system.
 * The point is defined by three coordinates using a Double3 container.
 * This class is immutable.
  * @author Yael Maayani
 */
public class Point {

   /** Constant representing the center of the coordinate system (0,0,0) */
   public static final Point ZERO = new Point(Double3.ZERO);

   /** Triad container storing the x, y, z coordinate values */
   protected final Double3 _xyz;

   /**
    * Constructs a point from three separate coordinate values.
    * @param x coordinate value on the X-axis
    * @param y coordinate value on the Y-axis
    * @param z coordinate value on the Z-axis
    */
   public Point(double x, double y, double z) {
      _xyz = new Double3(x, y, z);
   }

   /**
    * Constructs a point from a Double3 container.
    * @param xyz triad containing coordinate values
    */
   public Point(Double3 xyz) {
      _xyz = xyz;
   }

   @Override
   public boolean equals(Object obj) {
      if (this == obj) return true;
      if (obj == null || getClass() != obj.getClass()) return false;
      return _xyz.equals(((Point) obj)._xyz);
   }

   @Override
   public int hashCode() {
      return _xyz.hashCode();
   }

   @Override
   public String toString() {
      return _xyz.toString();
   }

   /**
    * Subtracts a point from this point, creating a vector from the other point to this point.
    * @param other the point to subtract
    * @return a new Vector from the other point to this point
    * @throws IllegalArgumentException if the two points are identical, resulting in a zero vector
    */
   public Vector subtract(Point other) {
      Double3 result = _xyz.subtract(other._xyz);
      return new Vector(result._d1(), result._d2(), result._d3());
   }

   /**
    * Adds a vector to this point, creating a new point shifted by the vector.
    * @param vector the vector to add
    * @return a new Point representing the shifted location
    */
   public Point add(Vector vector) {
      return new Point(_xyz.add(vector._xyz));
   }

   /**
    * Calculates the square of the distance between this point and another point.
    * @param other the other point
    * @return the squared distance between the points
    */
   public double distanceSquared(Point other) {
      double dx = _xyz._d1() - other._xyz._d1();
      double dy = _xyz._d2() - other._xyz._d2();
      double dz = _xyz._d3() - other._xyz._d3();
      return dx * dx + dy * dy + dz * dz;
   }

   /**
    * Calculates the distance between this point and another point.
    * @param other the other point
    * @return the distance between the points
    */
   public double distance(Point other) {
      return Math.sqrt(distanceSquared(other));
   }
}