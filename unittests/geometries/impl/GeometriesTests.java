package geometries.impl;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;
import primitives.*;

/**
 * Unit tests for geometries.impl.Geometries class (Composite pattern).
 * * @author yaeliShushan
 */
class GeometriesTests {

   /** Error message for wrong points count or null issues */
   private final String ERROR_SIZE = "Wrong number of intersection points";
   
   /** Error message for null validation when no intersections expected */
   private final String ERROR_NULL = "Must return null when there are no intersections";

   /**
    * Test method for {@link geometries.impl.Geometries#findIntersections(primitives.Ray)}.
    */
   @Test
   void testFindIntersections() {
      // נבנה אוסף המכיל שלושה גופים גיאומטריים פשוטים לטובת הבדיקה
      Plane plane = new Plane(new Point(0, 0, 1), new Vector(0, 0, 1)); // מישור בגובה Z=1
      Sphere sphere = new Sphere(new Point(0, 0, 5), 1.0);              // כדור במרכז Z=5 ברדיוס 1
      Triangle triangle = new Triangle(                                 // משולש קטן בגובה Z=-2
            new Point(-1, -1, -2), 
            new Point(2, -1, -2), 
            new Point(0, 2, -2)
      );

      Geometries geometries = new Geometries(plane, sphere, triangle);

      // ========================================================
      // ============ Equivalence Partitions Tests ==============
      // ========================================================

      // TC01: חלק מהגופים נחתכים (נחתוך את המישור והכדור, אך נפספס את המשולש)
      // הקרן ממוקמת ב-(0,0,0) ונעה כלפי מעלה לאורך ציר Z. היא תפגוש את המישור ב-(0,0,1) 
      // ותחצה את הכדור בשתי נקודות (0,0,4) ו-(0,0,6). סך הכל 3 נקודות חיתוך.
      Ray rayEP01 = new Ray(new Point(0, 0, 0), new Vector(0, 0, 1));
      List<Point> resultEP01 = geometries.findIntersections(rayEP01);
      assertNotNull(resultEP01, ERROR_SIZE);
      assertEquals(3, resultEP01.size(), ERROR_SIZE);


      // ========================================================
      // =============== Boundary Values Tests ==================
      // ========================================================

      // TC11: אף גוף לא נחתך (נשגר קרן בכיוון הפוך/הצידה)
      // הקרן ממוקמת ב-(0,0,0.5) וטסה לאורך ציר X החוצה. היא לא פוגשת אף אחד מהגופים.
      // הדרישה: המתודה חייבת להחזיר null (ולא רשימה ריקה).
      Ray rayBV11 = new Ray(new Point(0, 0, 0.5), new Vector(1, 0, 0));
      assertNull(geometries.findIntersections(rayBV11), ERROR_NULL);

      // TC12: גוף אחד בלבד נחתך
      // נשגר קרן מלמטה (0,0,-4) כלפי מטה (0,0,-1). היא תתרחק מהאוסף ותפגוש רק את המשולש בדרך
      Ray rayBV12 = new Ray(new Point(0, 0, -1), new Vector(0, 0, -1));
      List<Point> resultBV12 = geometries.findIntersections(rayBV12);
      assertNotNull(resultBV12, ERROR_SIZE);
      assertEquals(1, resultBV12.size(), ERROR_SIZE);

      // TC13: כל הגופים נחתכים
      // הקרן מתחילה נמוך מאוד ב-(0,0,-4) וטסה ישר למעלה לאורך ציר Z.
      // היא תעבור קודם דרך המשולש (1), אחר כך במישור (1) ולבסוף תחצה את הכדור (2). סך הכל 4 נקודות.
      Ray rayBV13 = new Ray(new Point(0, 0, -4), new Vector(0, 0, 1));
      List<Point> resultBV13 = geometries.findIntersections(rayBV13);
      assertNotNull(resultBV13, ERROR_SIZE);
      assertEquals(4, resultBV13.size(), ERROR_SIZE);
      
      // TC14: מקרה קצה מיוחד - האוסף ריק מגופים
      // בודק שהמערכת מטפלת בצורה בטוחה באוסף ריק ומחזירה null
      Geometries emptyGeometries = new Geometries();
      assertNull(emptyGeometries.findIntersections(rayBV13), ERROR_NULL);
   }
}