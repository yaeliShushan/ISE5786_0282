package geometries.impl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import primitives.*;

/**
 * Unit tests for {@link geometries.impl.Sphere} class.
 * @author yaeliShushan
 */
class SphereTests {

   /** Delta value for accuracy in floating-point comparisons */
   private static final double DELTA = 1e-6;

   /**
    * Test method for {@link geometries.impl.Sphere#getNormal(primitives.Point)}.
    */
   @Test
   void testGetNormal() {
      // Create a sphere centered at (0,0,0) with radius 1
      Sphere sphere = new Sphere(new Point(0, 0, 0), 1.0);

      // ==========================================
      // ============ Equivalence Partitions Tests ============
      // ==========================================

      // TC01: Test getNormal on a simple point on the sphere surface
      Point p = new Point(0, 0, 1);
      Vector normal = sphere.getNormal(p);

      // 1. Check length is 1
      assertEquals(1.0, normal.length(), DELTA, "Sphere normal length is not 1");

      // 2. Check correct direction (should be vector (0,0,1))
      assertEquals(new Vector(0, 0, 1), normal, "Sphere getNormal() wrong result direction");
   }
}