package geometries.impl;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;
import primitives.*;

/**
 * Unit tests for {@link geometries.impl.Sphere} class.
 * @author yaeliShushan
 */
class SphereTests {

   /** Delta value for accuracy in floating-point comparisons */
   private static final double DELTA = 1e-6;

   /** Error message for when findIntersections returns wrong points list size */
   private final String ERROR_SIZE = "Wrong number of intersection points";

   /** Error message for when findIntersections returns incorrect point values */
   private final String ERROR_POINT = "Incorrect intersection point";

   /** Error message for when findIntersections should return null */
   private final String ERROR_NULL = "Must return null when there are no intersections";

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

   /**
    * Test method for {@link geometries.impl.Sphere#findIntersections(primitives.Ray)}.
    */
   @Test
   void testFindIntersections() {
      Sphere sphere = new Sphere(new Point(1, 0, 0), 1d);

      // ========================================================
      // ============ Equivalence Partitions Tests ==============
      // ========================================================

      // TC01: Ray starts outside the sphere and moves away from it (0 points)
      assertNull(sphere.findIntersections(new Ray(new Point(-1, 0, 0), new Vector(-1, 0, 0))), ERROR_NULL);

      // TC02: Ray starts before and crosses the sphere (2 points)
      Point p1 = new Point(0.0651530771650466, 0.355051025721682, 0);
      Point p2 = new Point(1.53484692283495, 0.844948974278318, 0);
      List<Point> resultEP02 = sphere.findIntersections(new Ray(new Point(-1, 0, 0), new Vector(3, 1, 0)));
      assertNotNull(resultEP02, ERROR_SIZE);
      assertEquals(2, resultEP02.size(), ERROR_SIZE);
   // התיקון החדש - בודק ששתי הנקודות קיימות ברשימה ללא תלות בסדר שלהן:
      assertTrue(resultEP02.contains(p1) && resultEP02.contains(p2), ERROR_POINT);
      // TC03: Ray starts inside the sphere (1 point)
      List<Point> resultEP03 = sphere.findIntersections(new Ray(new Point(0.5, 0, 0), new Vector(1, 0, 0)));
      assertNotNull(resultEP03, ERROR_SIZE);
      assertEquals(1, resultEP03.size(), ERROR_SIZE);
      assertEquals(new Point(2, 0, 0), resultEP03.get(0), ERROR_POINT);

      // TC04: Ray starts outside and moves in opposite direction to the sphere (0 points)
      assertNull(sphere.findIntersections(new Ray(new Point(3, 0, 0), new Vector(1, 0, 0))), ERROR_NULL);


      // ========================================================
      // =============== Boundary Values Tests ==================
      // ========================================================

      // ---- קבוצה 1: קו הישר של הקרן חותך את הספירה (אך לא עובר דרך המרכז) ----
      
      // TC11: Ray starts at sphere surface and goes inside (1 point)
      List<Point> resultBV11 = sphere.findIntersections(new Ray(new Point(0, 0, 0), new Vector(1, 1, 0)));
      assertNotNull(resultBV11, ERROR_SIZE);
      assertEquals(1, resultBV11.size(), ERROR_SIZE);
      assertEquals(new Point(1, 1, 0), resultBV11.get(0), ERROR_POINT);

      // TC12: Ray starts at sphere surface and goes outside (0 points)
      assertNull(sphere.findIntersections(new Ray(new Point(0, 0, 0), new Vector(-1, -1, 0))), ERROR_NULL);


      // ---- קבוצה 2: קו הישר של הקרן עובר דרך מרכז הספירה ----
      
      // TC21: Ray starts before the sphere and goes through center (2 points)
      List<Point> resultBV21 = sphere.findIntersections(new Ray(new Point(-1, 0, 0), new Vector(1, 0, 0)));
      assertNotNull(resultBV21, ERROR_SIZE);
      assertEquals(2, resultBV21.size(), ERROR_SIZE);
      assertEquals(new Point(0, 0, 0), resultBV21.get(0), ERROR_POINT);
      assertEquals(new Point(2, 0, 0), resultBV21.get(1), ERROR_POINT);

      // TC22: Ray starts at sphere surface and goes inside through center (1 point)
      List<Point> resultBV22 = sphere.findIntersections(new Ray(new Point(0, 0, 0), new Vector(1, 0, 0)));
      assertNotNull(resultBV22, ERROR_SIZE);
      assertEquals(1, resultBV22.size(), ERROR_SIZE);
      assertEquals(new Point(2, 0, 0), resultBV22.get(0), ERROR_POINT);

      // TC23: Ray starts inside the sphere on a line passing through center (1 point)
      List<Point> resultBV23 = sphere.findIntersections(new Ray(new Point(0.5, 0, 0), new Vector(1, 0, 0)));
      assertNotNull(resultBV23, ERROR_SIZE);
      assertEquals(1, resultBV23.size(), ERROR_SIZE);
      assertEquals(new Point(2, 0, 0), resultBV23.get(0), ERROR_POINT);

      // TC24: Ray starts exactly at the center of the sphere (1 point)
      List<Point> resultBV24 = sphere.findIntersections(new Ray(new Point(1, 0, 0), new Vector(0, 1, 0)));
      assertNotNull(resultBV24, ERROR_SIZE);
      assertEquals(1, resultBV24.size(), ERROR_SIZE);
      assertEquals(new Point(1, 1, 0), resultBV24.get(0), ERROR_POINT);

      // TC25: Ray starts at sphere surface and goes outside, center is in opposite direction (0 points)
      assertNull(sphere.findIntersections(new Ray(new Point(0, 0, 0), new Vector(-1, 0, 0))), ERROR_NULL);

      // TC26: Ray starts after sphere on a line passing through center (0 points)
      assertNull(sphere.findIntersections(new Ray(new Point(3, 0, 0), new Vector(1, 0, 0))), ERROR_NULL);


      // ---- קבוצה 3: הקרן משיקה לספירה ----
      
      // TC31: Ray starts before the tangent point (0 points)
      assertNull(sphere.findIntersections(new Ray(new Point(0, 1, 0), new Vector(1, 0, 0))), ERROR_NULL);

      // TC32: Ray starts exactly at the tangent point (0 points)
      assertNull(sphere.findIntersections(new Ray(new Point(1, 1, 0), new Vector(1, 0, 0))), ERROR_NULL);

      // TC33: Ray starts after the tangent point (0 points)
      assertNull(sphere.findIntersections(new Ray(new Point(2, 1, 0), new Vector(1, 0, 0))), ERROR_NULL);


      // ---- קבוצה 4: מקרי קצה מיוחדים ----
      
      // TC41: Ray's line does not cross and is not tangent (0 points)
      assertNull(sphere.findIntersections(new Ray(new Point(-1, 2, 0), new Vector(1, 0, 0))), ERROR_NULL);
   }
}