package geometries.impl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import primitives.*;

/**
 * Unit tests for {@link geometries.impl.Cylinder} class.
 * @author yaeliShushan
 */
class CylinderTests {

   /** Delta value for accuracy in floating-point comparisons */
   private static final double DELTA = 1e-6;

   /**
    * Test method for {@link geometries.impl.Cylinder#getNormal(primitives.Point)}.
    */
   @Test
   void testGetNormal() {
      // Create a cylinder along the Z axis, from (0,0,0) to (0,0,3), radius 1.0, height 3.0
      Ray axisRay = new Ray(new Point(0, 0, 0), new Vector(0, 0, 1));
      Cylinder cylinder = new Cylinder(1.0, axisRay, 3.0);

      // ==========================================
      // ============ Equivalence Partitions Tests ============
      // ==========================================

      // TC01: Point is on the lateral/side surface of the cylinder
      Point pSide = new Point(1, 0, 1.5);
      assertEquals(new Vector(1, 0, 0), cylinder.getNormal(pSide), "Cylinder normal wrong for lateral surface");

      // TC02: Point is on the bottom base (z = 0)
      Point pBottom = new Point(0.5, 0, 0);
      assertEquals(new Vector(0, 0, -1), cylinder.getNormal(pBottom), "Cylinder normal wrong for bottom base");

      // TC03: Point is on the top base (z = 3)
      Point pTop = new Point(0.5, 0, 3);
      assertEquals(new Vector(0, 0, 1), cylinder.getNormal(pTop), "Cylinder normal wrong for top base");

      // ==========================================
      // =============== Boundary Values Tests ================
      // ==========================================

      // TC11: Point is exactly at the center of the bottom base (Z-axis origin)
      assertEquals(new Vector(0, 0, -1), cylinder.getNormal(new Point(0, 0, 0)), 
            "Cylinder normal wrong at bottom base center");

      // TC12: Point is exactly at the center of the top base
      assertEquals(new Vector(0, 0, 1), cylinder.getNormal(new Point(0, 0, 3)), 
            "Cylinder normal wrong at top base center");

      // TC13: Point is on the boundary edge of the bottom base (intersection of base and lateral surface)
      assertEquals(new Vector(0, 0, -1), cylinder.getNormal(new Point(1, 0, 0)), 
            "Cylinder normal wrong at bottom base edge");

      // TC14: Point is on the boundary edge of the top base
      assertEquals(new Vector(0, 0, 1), cylinder.getNormal(new Point(1, 0, 3)), 
            "Cylinder normal wrong at top base edge");
   }
}