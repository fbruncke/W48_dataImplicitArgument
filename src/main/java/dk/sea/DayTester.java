package dk.sea;

public class DayTester
{
   public static void main(String[] args)
   {
      Day today = new Day(2010, 2, 15); // February 15, 2010
      //Day later = today.addDays(30);
      Day todayLater = new Day(2010, 2, 15); //new object, so we have today and today+30
      todayLater.addDays(30);

      System.out.println(today.getYear());
      System.out.println("Expected: 2010");
      System.out.println(today.getMonth());
      System.out.println("Expected: 3");
      System.out.println(today.getDate());
      System.out.println("Expected: 17");
      System.out.println(todayLater.daysFrom(today)  + ", This does not make sense, now we only have one date, so I created a new date object");
      System.out.println("Expected: 30");

      /*
      System.out.println(later.getYear());
      System.out.println("Expected: 2010");
      System.out.println(later.getMonth());
      System.out.println("Expected: 3");
      System.out.println(later.getDate());
      System.out.println("Expected: 17");
      System.out.println(later.daysFrom(today)); 
      System.out.println("Expected: 30");

       */
   }
}

