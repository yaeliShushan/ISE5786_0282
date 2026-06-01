package geometries.impl;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;
import primitives.*;

/**
 * Unit tests for {@link geometries.impl.Triangle} class.
 * @author yaeliShushan
 */
class TriangleTests {

   /** Delta value for accuracy in floating-point comparisons */
   private static final double DELTA = 1e-6;

   /** Error message for when findIntersections returns wrong points list size */
   private final String ERROR_SIZE = "Wrong number of intersection points";

   /** Error message for when findIntersections returns incorrect point values */
   private final String ERROR_POINT = "Incorrect intersection point";

   /** Error message for when findIntersections should return null */
   private final String ERROR_NULL = "Must return null when there are no intersections";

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

   /**
    * Test method for {@link geometries.impl.Triangle#findIntersections(primitives.Ray)}.
    */
   @Test
   void testFindIntersections() {
      // נעזר באותו משולש פשוט שמונח על מישור XY בגובה Z=0
      Triangle triangle = new Triangle(
            new Point(0, 0, 0), 
            new Point(1, 0, 0), 
            new Point(0, 1, 0)
      );

      // ========================================================
      // ============ Equivalence Partitions Tests ==============
      // ========================================================

      // TC01: Intersection point is inside the triangle (1 point)
      Ray rayEP01 = new Ray(new Point(0.25, 0.25, -1), new Vector(0, 0, 1));
      List<Point> resultEP01 = triangle.findIntersections(rayEP01);
      assertNotNull(resultEP01, ERROR_SIZE);
      assertEquals(1, resultEP01.size(), ERROR_SIZE);
      assertEquals(new Point(0.25, 0.25, 0), resultEP01.get(0), ERROR_POINT);

      // TC02: Intersection point is outside the triangle, against an edge (0 points)
      Ray rayEP02 = new Ray(new Point(1, 1, -1), new Vector(0, 0, 1));
      assertNull(triangle.findIntersections(rayEP02), ERROR_NULL);

      // TC03: Intersection point is outside the triangle, against a vertex (0 points)
      Ray rayEP03 = new Ray(new Point(-0.5, -0.5, -1), new Vector(0, 0, 1));
      assertNull(triangle.findIntersections(rayEP03), ERROR_NULL);


      // ========================================================
      // =============== Boundary Values Tests ==================
      // ========================================================

      // TC11: Intersection point is exactly on an edge of the triangle (0 points)
      Ray rayBV11 = new Ray(new Point(0.5, 0, -1), new Vector(0, 0, 1));
      assertNull(triangle.findIntersections(rayBV11), ERROR_NULL);

      // TC12: Intersection point is exactly on a vertex of the triangle (0 points)
      Ray rayBV12 = new Ray(new Point(0, 0, -1), new Vector(0, 0, 1));
      assertNull(triangle.findIntersections(rayBV12), ERROR_NULL);

      // TC13: Intersection point is on the continuation of an edge (0 points)
      Ray rayBV13 = new Ray(new Point(2, 0, -1), new Vector(0, 0, 1));
      assertNull(triangle.findIntersections(rayBV13), ERROR_NULL);
   }
}