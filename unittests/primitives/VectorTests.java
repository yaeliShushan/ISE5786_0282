package primitives;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for {@link primitives.Vector} class.
 * @author yaeliShushan
 */
class VectorTests {

   /** Delta value for accuracy in floating-point comparisons */
   private static final double DELTA = 1e-6;

   /**
    * Test method for {@link primitives.Vector#add(primitives.Vector)}.
    */
   @Test
   void testAdd() {
      Vector v1 = new Vector(1, 2, 3);

      // ==========================================
      // ============ Equivalence Partitions Tests ============
      // ==========================================

      // TC01: Test regular vector addition
      Vector v2 = new Vector(-2, -4, -6);
      assertEquals(new Vector(-1, -2, -3), v1.add(v2), "add() wrong result for regular addition");

      // ==========================================
      // =============== Boundary Values Tests ================
      // ==========================================

      // TC11: Test addition that results in a zero vector (should throw IllegalArgumentException)
      Vector vOpposite = new Vector(-1, -2, -3);
      assertThrows(IllegalArgumentException.class, () -> v1.add(vOpposite),
            "add() resulting in zero vector should throw IllegalArgumentException");
   }

   /**
    * Test method for {@link primitives.Point#subtract(primitives.Point)}.
    * Note: Checking the inherited subtract method as requested in requirements.
    */
   @Test
   void testSubtract() {
      Vector v1 = new Vector(1, 2, 3);

      // ==========================================
      // ============ Equivalence Partitions Tests ============
      // ==========================================

      // TC01: Test regular vector subtraction
      Vector v2 = new Vector(2, 5, 8);
      assertEquals(new Vector(1, 3, 5), v2.subtract(v1), "subtract() wrong result for regular vectors");

      // ==========================================
      // =============== Boundary Values Tests ================
      // ==========================================

      // TC11: Test subtraction of a vector from itself (should throw IllegalArgumentException for zero vector)
      assertThrows(IllegalArgumentException.class, () -> v1.subtract(v1),
            "subtract() vector from itself should throw IllegalArgumentException");
   }

   /**
    * Test method for {@link primitives.Vector#scale(double)}.
    */
   @Test
   void testScale() {
      Vector v1 = new Vector(1, 2, 3);

      // ==========================================
      // ============ Equivalence Partitions Tests ============
      // ==========================================

      // TC01: Test regular scaling by a positive scalar
      assertEquals(new Vector(2, 4, 6), v1.scale(2), "scale() wrong result for positive scalar");

      // TC02: Test regular scaling by a negative scalar
      assertEquals(new Vector(-2, -4, -6), v1.scale(-2), "scale() wrong result for negative scalar");

      // ==========================================
      // =============== Boundary Values Tests ================
      // ==========================================

      // TC11: Test scaling by zero (should throw IllegalArgumentException)
      assertThrows(IllegalArgumentException.class, () -> v1.scale(0),
            "scale() by zero should throw IllegalArgumentException");
   }

   /**
    * Test method for {@link primitives.Vector#dotProduct(primitives.Vector)}.
    */
   @Test
   void testDotProduct() {
      Vector v1 = new Vector(1, 2, 3);

      // ==========================================
      // ============ Equivalence Partitions Tests ============
      // ==========================================

      // TC01: Test regular dot product with an acute/obtuse angle vector
      Vector v2 = new Vector(-2, 3, 5);
      assertEquals(19.0, v1.dotProduct(v2), DELTA, "dotProduct() wrong result");

      // ==========================================
      // =============== Boundary Values Tests ================
      // ==========================================

      // TC11: Test dot product of orthogonal (orthogonal) vectors (should be 0)
      Vector vOrthogonal = new Vector(0, 3, -2); // 1*0 + 2*3 + 3*(-2) = 0
      assertEquals(0.0, v1.dotProduct(vOrthogonal), DELTA, "dotProduct() for orthogonal vectors should be 0");
   }

   /**
    * Test method for {@link primitives.Vector#crossProduct(primitives.Vector)}.
    */
   @Test
   void testCrossProduct() {
      Vector v1 = new Vector(1, 2, 3);
      Vector v2 = new Vector(0, 3, -2);

      // ==========================================
      // ============ Equivalence Partitions Tests ============
      // ==========================================

      // TC01: Test regular cross product result length and direction
      Vector vr = v1.crossProduct(v2);
      // Check length of cross product vector: ||v1 x v2|| = ||v1|| * ||v2|| * sin(90deg)
      assertEquals(v1.length() * v2.length(), vr.length(), DELTA, "crossProduct() wrong result length");
      // Check that the result is orthogonal to both vectors
      assertEquals(0.0, vr.dotProduct(v1), DELTA, "crossProduct() result is not orthogonal to v1");
      assertEquals(0.0, vr.dotProduct(v2), DELTA, "crossProduct() result is not orthogonal to v2");

      // ==========================================
      // =============== Boundary Values Tests ================
      // ==========================================

      // TC11: Test cross product of parallel vectors (should throw IllegalArgumentException due to zero vector)
      Vector vParallel = new Vector(2, 4, 6);
      assertThrows(IllegalArgumentException.class, () -> v1.crossProduct(vParallel),
            "crossProduct() for parallel vectors should throw IllegalArgumentException");
   }

   /**
    * Test method for {@link primitives.Vector#lengthSquared()}.
    */
   @Test
   void testLengthSquared() {
      Vector v1 = new Vector(1, 2, 3);
      // TC01: Test regular length squared calculation
      assertEquals(14.0, v1.lengthSquared(), DELTA, "lengthSquared() wrong result");
   }

   /**
    * Test method for {@link primitives.Vector#length()}.
    */
   @Test
   void testLength() {
      Vector v1 = new Vector(0, 3, 4);
      // TC01: Test regular length calculation (3-4-5 triangle)
      assertEquals(5.0, v1.length(), DELTA, "length() wrong result");
   }

   /**
    * Test method for {@link primitives.Vector#normalize()}.
    */
   @Test
   void testNormalize() {
      Vector v1 = new Vector(1, 2, 3);
      Vector u = v1.normalize();

      // ==========================================
      // ============ Equivalence Partitions Tests ============
      // ==========================================

      // TC01: Test that the normalized vector length is exactly 1
      assertEquals(1.0, u.length(), DELTA, "normalize() result length is not 1");

      // TC02: Test that the normalized vector is parallel to the original vector
      assertThrows(IllegalArgumentException.class, () -> v1.crossProduct(u),
            "normalize() result is not parallel to the original vector");
   }
}