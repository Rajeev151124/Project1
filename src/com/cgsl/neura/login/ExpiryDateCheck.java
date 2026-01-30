package com.cgsl.neura.login;

import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;

public class ExpiryDateCheck {
	static org.apache.log4j.Logger log = Logger.getLogger(ExpiryDateCheck.class);
    /**
     * Returns the difference of days between specified date and current date.
     * @param date - Date object.
     * @return differnce of days between 2 dates.
     */
    public static long dateDifference(Date date) {
        long diffDays = 0L;
        Format formatter;
        try {
            Calendar calendar1 = Calendar.getInstance();
            long serverTime 				=	System.currentTimeMillis(); // Get current server time.
			Date resultDate		 			=	new Date(serverTime);
			calendar1.setTime(resultDate);
            Date currentDate = calendar1.getTime();
            Calendar calendar2 = Calendar.getInstance();
            formatter = new SimpleDateFormat("yyyy");
            int year = Integer.parseInt(formatter.format(currentDate));
            formatter = new SimpleDateFormat("MM");
            int month = Integer.parseInt(formatter.format(currentDate));
            formatter = new SimpleDateFormat("dd");
            int day = Integer.parseInt(formatter.format(currentDate));
            if (date != null) {
            	formatter = new SimpleDateFormat("yyyy");
	            int year1 = Integer.parseInt(formatter.format(date));
	            formatter = new SimpleDateFormat("MM");
	            int month1 = Integer.parseInt(formatter.format(date));
	            formatter = new SimpleDateFormat("dd");
	            int day1 = Integer.parseInt(formatter.format(date));
                calendar1.set(year, month, day);
                calendar2.set(year1, month1, day1);
                long milliseconds1 = calendar1.getTimeInMillis();
                long milliseconds2 = calendar2.getTimeInMillis();
                long diff = milliseconds1 - milliseconds2;
                diffDays = diff / (24 * 60 * 60 * 1000);
               
            }
            return diffDays;
        }
        catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public static long dateDifferenceWithOrderDate(Date date,Date orderDate) {
        long diffDays = 0L;
        Format formatter;
        try {
            Calendar calendar1 = Calendar.getInstance();
			calendar1.setTime(orderDate);
            Date currentDate = calendar1.getTime();
            Calendar calendar2 = Calendar.getInstance();
            formatter = new SimpleDateFormat("yyyy");
            int year = Integer.parseInt(formatter.format(currentDate));
            formatter = new SimpleDateFormat("MM");
            int month = Integer.parseInt(formatter.format(currentDate));
            formatter = new SimpleDateFormat("dd");
            int day = Integer.parseInt(formatter.format(currentDate));
            if (date != null) {
            	formatter = new SimpleDateFormat("yyyy");
	            int year1 = Integer.parseInt(formatter.format(date));
	            formatter = new SimpleDateFormat("MM");
	            int month1 = Integer.parseInt(formatter.format(date));
	            formatter = new SimpleDateFormat("dd");
	            int day1 = Integer.parseInt(formatter.format(date));
                calendar1.set(year, month, day);
                calendar2.set(year1, month1, day1);
                long milliseconds1 = calendar1.getTimeInMillis();
                long milliseconds2 = calendar2.getTimeInMillis();
                long diff = milliseconds1 - milliseconds2;
                diffDays = diff / (1000 * 60 * 60 * 24);
                if(diffDays==6) {
                	diffDays = diff / (1000 * 60 * 60 * 24)+1;
                }else {
                	diffDays = diff / (1000 * 60 * 60 * 24);
                }
            }
            return diffDays;
        }
        catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    //new method for difference days
    public static long DifferenceWithOrderDate(Date date,Date orderDate) {
        long difference = 0L;
        long daysBetween = 0L;
        try {
        	difference = orderDate.getTime()-date.getTime();
        	 daysBetween = (difference / (1000*60*60*24));
        }
        catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
		return daysBetween;
    }
    
    public static long dateDifferenceWithOrderDateforDoctorFee(Date date,Date orderDate) {
        long diffDays = 0L;
        try {
            if (date != null && orderDate!=null) {
                long seconds1 = date.getTime();
                long seconds2 = orderDate.getTime();
                long diff = seconds2 - seconds1;
                diffDays = diff / (24 * 60 * 60 * 1000);
                
            }
            return diffDays;
        }
        catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }// added by Anil Kumar
    public static long dateDifferenceWithOrderDate2(Date date,Date orderDate) {
        long diffDays = 0L;
      //  Format formatter;
        SimpleDateFormat myFormat=new SimpleDateFormat("dd/MM/yyyy"); 
        log.info("****dateDifferenceWithOrderDate1**date**********"+date+"*****orderDate***"+orderDate);
        try {
           String d1=myFormat.format(date); 
           Date dt1=myFormat.parse(d1);
           String d2=myFormat.format(orderDate); 
           Date dt2=myFormat.parse(d2);
           
           long differnce=dt2.getTime()-dt1.getTime();
            diffDays=(differnce/(1000*60*60*24));
            return diffDays;
        }
        catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}