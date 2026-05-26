package primitives;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for {@link primitives.Ray} class.
 * @author yaeliShushan
 */
class RayTests {

   /**
    * Test method for {@link primitives.Ray#Ray(primitives.Point, primitives.Vector)}.
    */
   @Test
   void testConstructor() {
      // ==========================================
      // ============ Equivalence Partitions Tests ============
      // ==========================================

      // TC01: Test regular correct ray construction
      Point p = new Point(1, 2, 3);
      Vector v = new Vector(0, 0, 2); // וקטור לא מנורמל בכוונה
      Ray ray = new Ray(p, v);

      assertEquals(p, ray.origin(), "Ray origin() wrong result");
      // הבנאי שלכם אמור לנרמל אוטומטית את וקטור הכיוון
      assertEquals(new Vector(0, 0, 1), ray.direction(), "Ray direction() was not normalized automatically");
   }
}