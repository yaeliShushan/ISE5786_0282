package geometries.impl;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;
import primitives.*;

/**
 * Unit tests for {@link geometries.impl.Plane} class.
 * * @author yaeliShushan
 */
class PlaneTests {

   /** Delta value for accuracy in floating-point comparisons */
   private static final double DELTA = 1e-6;

   /** Error message for when findIntersections returns wrong points list size */
   private final String ERROR_SIZE = "Wrong number of intersection points";

   /** Error message for when findIntersections returns incorrect point values */
   private final String ERROR_POINT = "Incorrect intersection point";

   /** Error message for when findIntersections should return null */
   private final String ERROR_NULL = "Must return null when there are no intersections";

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

   /**
    * Test method for {@link geometries.impl.Plane#findIntersections(primitives.Ray)}.
    */
   @Test
   void testFindIntersections() {
      // נגדיר מישור פשוט שמונח על גובה Z=1 עם נורמל (0,0,1) כלפי מעלה
      Plane plane = new Plane(
          new Point(0, 0, 1), 
          new Vector(0, 0, 1)
      );

      // ========================================================
      // ============ Equivalence Partitions Tests ==============
      // ========================================================

      // TC01: Ray intersects the plane (1 point)
      Ray rayEP01 = new Ray(new Point(0, 0, 0), new Vector(1, 1, 1));
      List<Point> resultEP01 = plane.findIntersections(rayEP01);
      assertNotNull(resultEP01, ERROR_SIZE);
      assertEquals(1, resultEP01.size(), ERROR_SIZE);
      assertEquals(new Point(1, 1, 1), resultEP01.get(0), ERROR_POINT);

      // TC02: Ray does not intersect the plane - opposite direction / outside range (0 points)
      Ray rayEP02 = new Ray(new Point(0, 0, 2), new Vector(1, 1, 1));
      assertNull(plane.findIntersections(rayEP02), ERROR_NULL);


      // ========================================================
      // =============== Boundary Values Tests ==================
      // ========================================================

      // ---- קבוצה 1: הקרן מקבילה למישור ----
      
      // TC11: Ray is parallel to the plane, outside the plane (0 points)
      Ray rayBV11 = new Ray(new Point(0, 0, 2), new Vector(1, 1, 0));
      assertNull(plane.findIntersections(rayBV11), ERROR_NULL);

      // TC12: Ray is parallel to the plane, inside/included in the plane (0 points)
      Ray rayBV12 = new Ray(new Point(0, 0, 1), new Vector(1, 1, 0));
      assertNull(plane.findIntersections(rayBV12), ERROR_NULL);


      // ---- קבוצה 2: הקרן מאונכת למישור ----
      
      // TC21: Ray is orthogonal, starts before the plane (1 point)
      Ray rayBV21 = new Ray(new Point(1, 1, 0), new Vector(0, 0, 1));
      List<Point> resultBV21 = plane.findIntersections(rayBV21);
      assertNotNull(resultBV21, ERROR_SIZE);
      assertEquals(1, resultBV21.size(), ERROR_SIZE);
      assertEquals(new Point(1, 1, 1), resultBV21.get(0), ERROR_POINT);

      // TC22: Ray is orthogonal, starts after the plane (0 points)
      Ray rayBV22 = new Ray(new Point(1, 1, 2), new Vector(0, 0, 1));
      assertNull(plane.findIntersections(rayBV22), ERROR_NULL);

      // TC23: Ray is orthogonal, starts exactly on the plane (0 points)
      Ray rayBV23 = new Ray(new Point(1, 1, 1), new Vector(0, 0, 1));
      assertNull(plane.findIntersections(rayBV23), ERROR_NULL);


      // ---- קבוצה 3: הקרן מתחילה על המישור אך אינה מקבילה ואינה מאונכת ----
      
      // TC31: Ray starts exactly on the plane but is not parallel/orthogonal (0 points)
      Ray rayBV31 = new Ray(new Point(2, 2, 1), new Vector(1, 1, 1));
      assertNull(plane.findIntersections(rayBV31), ERROR_NULL);

      // TC32: Ray starts at the plane's reference point (defined in constructor) (0 points)
      Ray rayBV32 = new Ray(plane.getQ0(), new Vector(1, 2, 3));
      assertNull(plane.findIntersections(rayBV32), ERROR_NULL);
   }
}