package geometries.impl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import primitives.*;

/**
 * Unit tests for {@link geometries.impl.Plane} class.
 * @author yaeliShushan
 */
class PlaneTests {

   /** Delta value for accuracy in floating-point comparisons */
   private static final double DELTA = 1e-6;

   /**
    * Test method for {@link geometries.impl.Plane#Plane(primitives.Point, primitives.Point, primitives.Point)}.
    */
   @Test
   void testConstructor() {
      // ==========================================
      // ============ Equivalence Partitions Tests ============
      // ==========================================

      // TC01: Test regular correct plane construction from 3 vertices
      assertDoesNotThrow(() -> new Plane(new Point(0, 0, 1), new Point(1, 0, 0), new Point(0, 1, 0)),
            "Failed constructing a valid Plane from 3 points");

      // ==========================================
      // =============== Boundary Values Tests ================
      // ==========================================

      // TC11: Test construction with two identical points (should throw IllegalArgumentException)
      assertThrows(IllegalArgumentException.class, 
            () -> new Plane(new Point(1, 2, 3), new Point(1, 2, 3), new Point(0, 1, 0)),
            "Constructor should throw IllegalArgumentException for identical points");

      // TC12: Test construction with three collinear points (on the same line - should throw IllegalArgumentException)
      assertThrows(IllegalArgumentException.class, 
            () -> new Plane(new Point(1, 1, 1), new Point(2, 2, 2), new Point(3, 3, 3)),
            "Constructor should throw IllegalArgumentException for collinear points");
   }

   /**
    * Test method for {@link geometries.impl.Plane#getNormal(primitives.Point)}.
    */
   @Test
   void testGetNormal() {
      Plane plane = new Plane(new Point(0, 0, 1), new Point(1, 0, 0), new Point(0, 1, 0));
      Vector normal = plane.getNormal(new Point(0, 0, 1));

      // ==========================================
      // ============ Equivalence Partitions Tests ============
      // ==========================================

      // TC01: Test normal vector length is exactly 1
      assertEquals(1.0, normal.length(), DELTA, "Plane normal length is not 1");

      // TC02: Test that the normal is orthogonal to the plane surface (dot product with vector on plane is 0)
      Vector vOnPlane = new Point(1, 0, 0).subtract(new Point(0, 0, 1));
      assertEquals(0.0, normal.dotProduct(vOnPlane), DELTA, "Plane normal is not orthogonal to the plane surface");

      // ==========================================
      // =============== Boundary Values Tests ================
      // ==========================================

      // TC11: Test getNormal at the base reference point of the plane (BV)
      assertDoesNotThrow(() -> plane.getNormal(plane.getQ0()), 
            "getNormal() failed at the reference point Q0");
   }
}