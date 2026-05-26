package geometries.impl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import primitives.*;

/**
 * Unit tests for {@link geometries.impl.Triangle} class.
 * @author yaeliShushan
 */
class TriangleTests {

   /** Delta value for accuracy in floating-point comparisons */
   private static final double DELTA = 1e-6;

   /**
    * Test method for {@link geometries.impl.Polygon#getNormal(primitives.Point)}.
    */
   @Test
   void testGetNormal() {
      // Create a triangle in the XY-plane (z = 0)
      Triangle triangle = new Triangle(new Point(0, 0, 0), new Point(1, 0, 0), new Point(0, 1, 0));
      
      // ==========================================
      // ============ Equivalence Partitions Tests ============
      // ==========================================

      // TC01: Test getNormal for a point inside the triangle
      Point p = new Point(0.25, 0.25, 0);
      Vector normal = triangle.getNormal(p);

      // 1. Check length is 1
      assertEquals(1.0, normal.length(), DELTA, "Triangle normal length is not 1");

      // 2. Check direction (should be orthogonal to XY plane, meaning along the Z-axis)
      assertEquals(0.0, normal.dotProduct(new Vector(1, 0, 0)), DELTA, "Triangle normal is not orthogonal to X axis");
      assertEquals(0.0, normal.dotProduct(new Vector(0, 1, 0)), DELTA, "Triangle normal is not orthogonal to Y axis");
   }
}