package comcastCRMOrgTest;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class JavaBasics {

	public static void main(String[] args) {
		
		Date dateObj=new Date(0);
		
		SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd");
		String actDate=sim.format(dateObj);
		System.out.println(actDate);
		
		Calendar cal=sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH,30);
		String dateRequires=sim.format(cal.getTime());
		System.out.println(dateRequires);
		

	}

}
