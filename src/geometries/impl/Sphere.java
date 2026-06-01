package geometries.impl;

import java.util.List;
import geometries.api.Geometry;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;
import primitives.Util;

/**
 * Represents a perfect sphere in a 3D Cartesian coordinate system.
 * Defined by a center point and a radius.
 * This class is immutable.
 * * @author Yael Maayani
 */
public class Sphere extends RadialGeometry {

   /** The center point of the sphere */
   protected final Point _center;

   /**
    * Constructs a sphere given its center point and radius.
    * * @param center the center point
    * @param radius the radius value
    */
   public Sphere(Point center, double radius) {
      super(radius);
      _center = center;
   }

   @Override
   public Vector getNormal(Point point) {
       // וקטור מהמרכז של הכדור אל הנקודה שעל פני המעטפת
       Vector normal = point.subtract(_center); 
       
       // החזרת הווקטור כשהוא מנורמל (באורך 1)
       return normal.normalize(); 
   }

   @Override
   public List<Point> findIntersections(Ray ray) {
      Point p0 = ray.origin();
      Vector v = ray.direction();
      
      // אם ראש הקרן נמצא בדיוק במרכז הכדור (ערך גבול)
      if (p0.equals(_center)) {
         // הקרן יוצאת מהמרכז החוצה, יש נקודת חיתוך אחת במרחק הרדיוס
         return List.of(ray.getPoint(_radius));
      }
      
      Vector u = _center.subtract(p0);
      double tm = v.dotProduct(u);
      double dSquared = u.lengthSquared() - tm * tm;
      double rSquared = _radius * _radius;
      
      // אם המרחק הניצב בריבוע גדול או שווה לרדיוס בריבוע - אין חיתוך, או שיש השקה (שהיא 0 נקודות לפי ההנחיות)
      if (dSquared >= rSquared || Util.isZero(rSquared - dSquared)) {
         return null;
      }
      
      double th = Math.sqrt(rSquared - dSquared);
      
      double t1 = tm - th;
      double t2 = tm + th;
      
      boolean t1Valid = t1 > 0 && !Util.isZero(t1);
      boolean t2Valid = t2 > 0 && !Util.isZero(t2);
      
      // מקרה שבו שתי הנקודות נמצאות על המשך הקרן (2 נקודות חיתוך)
      if (t1Valid && t2Valid) {
         // הבטחת סדר קשיח (מהקרובה לרחוקה מראש הקרן לפי ערכי ה-t הגיאומטריים)
         if (t1 > t2) {
            double temp = t1;
            t1 = t2;
            t2 = temp;
         }
         return List.of(ray.getPoint(t1), ray.getPoint(t2));
      }
      
      // מקרה שבו רק t1 חיובי (נקודת חיתוך אחת)
      if (t1Valid) {
         return List.of(ray.getPoint(t1));
      }
      
      // מקרה שבו רק t2 חיובי (נקודת חיתוך אחת - למשל כשהקרן מתחילה בתוך הכדור)
      if (t2Valid) {
         return List.of(ray.getPoint(t2));
      }
      
      return null;
   }
}