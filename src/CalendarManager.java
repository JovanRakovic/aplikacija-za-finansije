import java.util.Calendar;
import java.util.Date;

public class CalendarManager {
	private static Calendar c;
	
	public static void Setup() {
		c = Calendar.getInstance();
	}
	
	public static void SetYearAndMonthAndDay(int year, int month, int day) {
		c.set(year, month, day);
	}
	
	public static void SetYearAndMonth(int year, int month) {
		c.set(year, month, 1);
	}
	
	public static void SetDayOfMonth(int day) {
		c.set(c.get(Calendar.YEAR), c.get(Calendar.MONTH), day);
	}
	
	public static void MonthOffset(int amount) {
		c.add(Calendar.MONTH, amount);
	}
	
	public static int GetMonthLength() {
		return c.getActualMaximum(Calendar.DAY_OF_MONTH);
	}
	
	public static int GetFirstDayOfMonth() {
		int temp = GetDay();
		SetDayOfMonth(1);
		int dayOfWeek = c.get(Calendar.DAY_OF_WEEK);
		SetDayOfMonth(temp);
		return dayOfWeek;
	}
	
	public static int GetYear() {
		return c.get(Calendar.YEAR);
	}
	
	public static int GetMonth() {
		return c.get(Calendar.MONTH);
	}
	
	public static int GetDay() {
		return c.get(Calendar.DAY_OF_MONTH);
	}
	
	public static int GetDayOfCurrentWeek() {
		return c.get(Calendar.DAY_OF_WEEK);
	}
	
	public static int GetDayOfWeekFromDate(int year, int month, int day) {
		Date current = c.getTime();
		c.set(year, month, day);
		int temp = c.get(Calendar.DAY_OF_WEEK);
		c.setTime(current);
		
		return temp;
	}
}
