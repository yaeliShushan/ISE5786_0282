package geometries.impl;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import primitives.*;

/**
 * Unit tests for {@link geometries.impl.Cylinder} class.
 * @author yaeliShushan
 */
class CylinderTests {

   /** Delta value for accuracy in floating-point comparisons */
   private static final double DELTA = 1e-6;
   
   /** Error message for when findIntersections returns wrong points list size */
   private final String ERROR_SIZE = "Wrong number of intersection points";

   /** Error message for when findIntersections should return null */
   private final String ERROR_NULL = "Must return null when there are no intersections";

   /** Error message for when findIntersections returns incorrect point values */
   private final String ERROR_POINT = "Incorrect intersection point";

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

   /**
    * Test method for {@link geometries.impl.Cylinder#findIntersections(primitives.Ray)}.
    */
   @Test
   void testFindIntersections() {
      // גליל לאורך ציר Z, מרכז בסיס תחתון (0,0,0), רדיוס 1, גובה 3
      Ray axisRay = new Ray(new Point(0, 0, 0), new Vector(0, 0, 1));
      Cylinder cylinder = new Cylinder(1.0, axisRay, 3.0);

      // ========================================================
      // ============ Equivalence Partitions Tests ==============
      // ========================================================

      // TC01: Ray intersects the lateral surface of the cylinder (2 points)
      Ray rayEP01 = new Ray(new Point(2, 0, 1), new Vector(-1, 0, 0));
      List<Point> resultEP01 = cylinder.findIntersections(rayEP01);
      assertNotNull(resultEP01, ERROR_SIZE);
      assertEquals(2, resultEP01.size(), ERROR_SIZE);
      assertTrue(resultEP01.contains(new Point(1, 0, 1)) && resultEP01.contains(new Point(-1, 0, 1)), ERROR_POINT);

      // TC02: Ray intersects the bottom base and goes through to the top base (2 points)
      // הקרן עוברת לאורך כל הציר המרכזי ופוגשת את שני הבסיסים ב-(0,0,0) וב-(0,0,3)
      Ray rayEP02 = new Ray(new Point(0, 0, -1), new Vector(0, 0, 1));
      List<Point> resultEP02 = cylinder.findIntersections(rayEP02);
      assertNotNull(resultEP02, ERROR_SIZE);
      assertEquals(2, resultEP02.size(), ERROR_SIZE);
      assertTrue(resultEP02.contains(new Point(0, 0, 0)) && resultEP02.contains(new Point(0, 0, 3)), ERROR_POINT);

      // TC03: Ray starts above, intersects the top base and goes through to the bottom base (2 points)
      // אותה קרן רק בכיוון ההפוך מלמעלה למטה
      Ray rayEP03 = new Ray(new Point(0, 0, 4), new Vector(0, 0, -1));
      List<Point> resultEP03 = cylinder.findIntersections(rayEP03);
      assertNotNull(resultEP03, ERROR_SIZE);
      assertEquals(2, resultEP03.size(), ERROR_SIZE);
      assertTrue(resultEP03.contains(new Point(0, 0, 0)) && resultEP03.contains(new Point(0, 0, 3)), ERROR_POINT);

      // ========================================================
      // =============== Boundary Values Tests ==================
      // ========================================================

      // TC11: Ray is parallel to axis, outside the cylinder (0 points)
      assertNull(cylinder.findIntersections(new Ray(new Point(2, 0, 0), new Vector(0, 0, 1))), ERROR_NULL);

      // TC12: Ray is tangent to the lateral surface (0 points)
      assertNull(cylinder.findIntersections(new Ray(new Point(1, 0, 0), new Vector(0, 1, 0))), ERROR_NULL);
   }
}