package primitives;

/**
 * Represents a vector in a 3D Cartesian coordinate system.
 * A vector is defined by its direction and magnitude relative to the origin.
 * Inherits its coordinates from the Point class.
 * This class is immutable.
  * @author Yael Maayani
 */
public final class Vector extends Point {

   /** Constant unit vector along the X axis */
   public static final Vector AXIS_X = new Vector(1, 0, 0);
   /** Constant unit vector along the Y axis */
   public static final Vector AXIS_Y = new Vector(0, 1, 0);
   /** Constant unit vector along the Z axis */
   public static final Vector AXIS_Z = new Vector(0, 0, 1);

   /**
    * Helper method to validate that a Double3 triad does not represent a zero vector
    * @param xyz the triad to check
    * @return the same triad if valid
    * @throws IllegalArgumentException if the triad is numerically (0,0,0)
    */
   private static Double3 checkZero(Double3 xyz) {
      if (xyz.equals(Double3.ZERO)) {
         throw new IllegalArgumentException("Vector(0,0,0) is not allowed.");
      }
      return xyz;
   }

   /**
    * Constructs a vector from three separate coordinate values.
    * @param x coordinate value on the X-axis
    * @param y coordinate value on the Y-axis
    * @param z coordinate value on the Z-axis
    * @throws IllegalArgumentException if the coordinates define a zero vector
    */
   public Vector(double x, double y, double z) {
      super(checkZero(new Double3(x, y, z)));
   }

   /**
    * Constructs a vector from a Double3 container.
    * @param xyz triad containing coordinate values
    * @throws IllegalArgumentException if the triad defines a zero vector
    */
   public Vector(Double3 xyz) {
      super(checkZero(xyz));
   }

   @Override
   public boolean equals(Object obj) {
      if (this == obj) return true;
      if (obj == null || getClass() != obj.getClass()) return false;
      return super.equals(obj);
   }

   @Override
   public String toString() {
      return "->" + super.toString();
   }

   /**
    * Adds another vector to this vector, producing a new combined vector.
    * @param other the vector to add
    * @return a new Vector containing the vector sum
    */
   public Vector add(Vector other) {
      Double3 result = _xyz.add(other._xyz);
      return new Vector(result._d1(), result._d2(), result._d3());
   }

   /**
    * Multiplies this vector by a scalar value.
    * @param scalar the scaling factor
    * @return a new Vector scaled by the factor
    */
   public Vector scale(double scalar) {
      Double3 result = _xyz.scale(scalar);
      return new Vector(result._d1(), result._d2(), result._d3());
   }

   /**
    * Computes the dot (scalar) product between this vector and another vector.
    * @param other the other vector
    * @return the result of the dot product
    */
   public double dotProduct(Vector other) {
      return _xyz._d1() * other._xyz._d1() 
           + _xyz._d2() * other._xyz._d2() 
           + _xyz._d3() * other._xyz._d3();
   }

   /**
    * Computes the cross (vector) product between this vector and another vector.
    * @param other the other vector
    * @return a new Vector orthogonal to both operands
    */
   public Vector crossProduct(Vector other) {
      double ax = _xyz._d1(), ay = _xyz._d2(), az = _xyz._d3();
      double bx = other._xyz._d1(), by = other._xyz._d2(), bz = other._xyz._d3();
      return new Vector(ay * bz - az * by, az * bx - ax * bz, ax * by - ay * bx);
   }

   /**
    * Calculates the square of the length of this vector.
    * @return the squared length
    */
   public double lengthSquared() {
      double x = _xyz._d1();
      double y = _xyz._d2();
      double z = _xyz._d3();
      return x * x + y * y + z * z;
   }

   /**
    * Calculates the length of this vector.
    * @return the length
    */
   public double length() {
      return Math.sqrt(lengthSquared());
   }

   /**
    * Normalizes this vector, producing a new unit vector pointing in the same direction.
    * @return a new normalized Vector of length 1
    */
   public Vector normalize() {
      Double3 result = _xyz.divide(length());
      return new Vector(result._d1(), result._d2(), result._d3());
   }
}