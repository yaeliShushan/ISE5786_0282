package geometries.impl;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;
import primitives.*;

/**
 * Unit tests for {@link geometries.impl.Tube} class.
 * @author yaeliShushan
 */
class TubeTests {

   /** Delta value for accuracy in floating-point comparisons */
   private static final double DELTA = 1e-6;

   /** Error message for when findIntersections returns wrong points list size */
   private final String ERROR_SIZE = "Wrong number of intersection points";

   /** Error message for when findIntersections returns incorrect point values */
   private final String ERROR_POINT = "Incorrect intersection point";

   /** Error message for when findIntersections should return null */
   private final String ERROR_NULL = "Must return null when there are no intersections";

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

   /**
    * Test method for {@link geometries.impl.Tube#findIntersections(primitives.Ray)}.
    */
   @Test
   void testFindIntersections() {
      // צינור לאורך ציר Z ברדיוס 1
      Ray axisRay = new Ray(new Point(0, 0, 0), new Vector(0, 0, 1));
      Tube tube = new Tube(1.0, axisRay);

      // ========================================================
      // ============ Equivalence Partitions Tests ==============
      // ========================================================

      // TC01: Ray starts outside and crosses the tube (2 points)
      Ray rayEP01 = new Ray(new Point(2, 0, 0), new Vector(-1, 0, 0));
      List<Point> resultEP01 = tube.findIntersections(rayEP01);
      assertNotNull(resultEP01, ERROR_SIZE);
      assertEquals(2, resultEP01.size(), ERROR_SIZE);
      assertTrue(resultEP01.contains(new Point(1, 0, 0)) && resultEP01.contains(new Point(-1, 0, 0)), ERROR_POINT);

      // TC02: Ray starts outside and moves away from the tube (0 points)
      Ray rayEP02 = new Ray(new Point(2, 0, 0), new Vector(1, 0, 0));
      assertNull(tube.findIntersections(rayEP02), ERROR_NULL);


      // ========================================================
      // =============== Boundary Values Tests ==================
      // ========================================================

      // TC11: Ray is parallel to the tube's axis, outside the tube (0 points)
      Ray rayBV11 = new Ray(new Point(2, 0, 0), new Vector(0, 0, 1));
      assertNull(tube.findIntersections(rayBV11), ERROR_NULL);

      // TC12: Ray is parallel to the tube's axis, inside the tube (0 points)
      Ray rayBV12 = new Ray(new Point(0.5, 0, 0), new Vector(0, 0, 1));
      assertNull(tube.findIntersections(rayBV12), ERROR_NULL);

      // TC13: Ray is tangent to the tube (0 points)
      Ray rayBV13 = new Ray(new Point(1, 0, 0), new Vector(0, 1, 0));
      assertNull(tube.findIntersections(rayBV13), ERROR_NULL);
   }
}