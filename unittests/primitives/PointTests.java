package primitives;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for {@link primitives.Point} class.
 * * @author yaeliShushan
 */
class PointTests {

   /** Delta value for accuracy in floating-point comparisons */
   private static final double DELTA = 1e-6;

   /**
    * Test method for {@link primitives.Point#subtract(primitives.Point)}.
    */
   @Test
   void testSubtract() {
      Point p1 = new Point(1, 2, 3);

      // ==========================================
      // ============ Equivalence Partitions Tests ============
      // ==========================================

      // TC01: Test regular subtraction of two different points
      Point p2 = new Point(2, 4, 6);
      Vector result = p2.subtract(p1);
      assertEquals(new Vector(1, 2, 3), result, "subtract() wrong result for different points");

      // ==========================================
      // =============== Boundary Values Tests ================
      // ==========================================

      // TC11: Test subtraction of a point from itself (should throw IllegalArgumentException for zero vector)
      assertThrows(IllegalArgumentException.class, () -> p1.subtract(p1),
            "subtract() point from itself should throw IllegalArgumentException for zero vector");
   }

   /**
    * Test method for {@link prismitives.Point#add(primitives.Vector)}.
    */
   @Test
   void testAdd() {
      Point p1 = new Point(1, 2, 3);
      Vector v1 = new Vector(2, 3, 4);

      // ==========================================
      // ============ Equivalence Partitions Tests ============
      // ==========================================

      // TC01: Test regular addition of a point and a vector
      Point result = p1.add(v1);
      assertEquals(new Point(3, 5, 7), result, "add() wrong result for regular addition");
   }

   /**
    * Test method for {@link primitives.Point#distanceSquared(primitives.Point)}.
    */
   @Test
   void testDistanceSquared() {
      Point p1 = new Point(1, 2, 3);

      // ==========================================
      // ============ Equivalence Partitions Tests ============
      // ==========================================

      // TC01: Test regular squared distance between two different points
      Point p2 = new Point(3, 4, 7);
      assertEquals(24.0, p1.distanceSquared(p2), DELTA, "distanceSquared() wrong result");

      // ==========================================
      // =============== Boundary Values Tests ================
      // ==========================================

      // TC11: Test squared distance between a point and itself (should be 0)
      assertEquals(0.0, p1.distanceSquared(p1), DELTA, "distanceSquared() to itself should be 0");
   }

   /**
    * Test method for {@link primitives.Point#distance(primitives.Point)}.
    */
   @Test
   void testDistance() {
      Point p1 = new Point(1, 2, 3);

      // ==========================================
      // ============ Equivalence Partitions Tests ============
      // ==========================================

      // TC01: Test regular distance between two different points
      Point p2 = new Point(1, 2, 7);
      assertEquals(4.0, p1.distance(p2), DELTA, "distance() wrong result");

      // ==========================================
      // =============== Boundary Values Tests ================
      // ==========================================

      // TC11: Test distance between a point and itself (should be 0)
      assertEquals(0.0, p1.distance(p1), DELTA, "distance() to itself should be 0");
   }
}