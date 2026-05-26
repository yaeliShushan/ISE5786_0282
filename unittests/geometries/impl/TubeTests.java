package geometries.impl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import primitives.*;

/**
 * Unit tests for {@link geometries.impl.Tube} class.
 * @author yaeliShushan
 */
class TubeTests {

   /** Delta value for accuracy in floating-point comparisons */
   private static final double DELTA = 1e-6;

   /**
    * Test method for {@link geometries.impl.Tube#getNormal(primitives.Point)}.
    */
   @Test
   void testGetNormal() {
      // Create a tube along the Z axis (from 0,0,0 with direction 0,0,1) and radius 1.0
      Ray axisRay = new Ray(new Point(0, 0, 0), new Vector(0, 0, 1));
   // Create a tube with radius 1.0 along the Z axis (from 0,0,0 with direction 0,0,1)
      Tube tube = new Tube(1.0, axisRay);
      // ==========================================
      // ============ Equivalence Partitions Tests ============
      // ==========================================

      // TC01: Point is on the side of the tube (t > 0)
      Point p1 = new Point(1, 0, 2);
      Vector n1 = tube.getNormal(p1);
      assertEquals(1.0, n1.length(), DELTA, "Tube normal length is not 1");
      assertEquals(new Vector(1, 0, 0), n1, "Tube getNormal() wrong result direction (t > 0)");

      // TC02: Point is "behind" the ray's head (t < 0)
      Point p2 = new Point(1, 0, -2);
      Vector n2 = tube.getNormal(p2);
      assertEquals(1.0, n2.length(), DELTA, "Tube normal length is not 1");
      assertEquals(new Vector(1, 0, 0), n2, "Tube getNormal() wrong result direction (t < 0)");

      // ==========================================
      // =============== Boundary Values Tests ================
      // ==========================================

      // TC11: Point is exactly orthogonal to the ray's head (t = 0)
      Point p3 = new Point(1, 0, 0);
      Vector n3 = tube.getNormal(p3);
      assertEquals(1.0, n3.length(), DELTA, "Tube normal length is not 1");
      assertEquals(new Vector(1, 0, 0), n3, "Tube getNormal() failed at boundary value (t = 0)");
   }
}