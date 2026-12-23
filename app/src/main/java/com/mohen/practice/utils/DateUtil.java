package com.mohen.practice.utils;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class DateUtil {
    public static Date getCurrentData() {
        return Calendar.getInstance().getTime();
    }

    public static String getCurrentDate() {
        return new SimpleDateFormat("yyyy-MM-dd").format(new Date(System.currentTimeMillis()));
    }

    public static String getDayOfWeekString(Date date) {
        switch (date.getDay()) {
            case 1:
                return "星期一";
            case 2:
                return "星期二";
            case 3:
                return "星期三";
            case 4:
                return "星期四";
            case 5:
                return "星期五";
            case 6:
                return "星期六";
            default:
                return "星期日";
        }
    }

    public static String getDayOfWeekString() {
        return getDayOfWeekString(getCurrentData());
    }

    public static String getCurrentDetailTime() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(System.currentTimeMillis()));
    }

    public static String getCurrentOnlyTime() {
        return new SimpleDateFormat("HH:mm:ss").format(new Date(System.currentTimeMillis()));
    }

    public static String getDateYear(String date) {
        return date.split(LatexConstant.MINUS)[0];
    }

    public static String getDateMonth(String date) {
        return date.split(LatexConstant.MINUS)[1];
    }

    public static String getDateDay(String date) {
        return date.split(LatexConstant.MINUS)[2];
    }

    public static int transferDateOfYear(String date) {
        try {
            Date date2 = new SimpleDateFormat("yyyy-MM-dd").parse(date);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date2);
            return (calendar.get(1) * 1000) + calendar.get(6);
        } catch (ParseException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static int transferDateOfYear(Calendar calendar) {
        return (calendar.get(1) * 1000) + calendar.get(6);
    }

    public static String transferDateString(int result) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, result / 1000);
        calendar.set(6, result % 1000);
        return new SimpleDateFormat("yyyy-MM-dd").format(calendar.getTime());
    }

    public static boolean isDateOverdue(String standDate, String compareDate) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date date = simpleDateFormat.parse(standDate);
            Date date2 = simpleDateFormat.parse(compareDate);
            return date.getTime() <= date2.getTime() && date.getTime() < date2.getTime();
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    public static String getSystemCurrentTime(long time) {
        return new SimpleDateFormat("mm分ss秒", Locale.getDefault()).format(Long.valueOf(time));
    }

    public static long stringToLong(String strTime) {
        Date dateStringToDate;
        String[] strArrSplit = strTime.substring(0, 19).split("T");
        try {
            dateStringToDate = stringToDate(strArrSplit[0] + " " + strArrSplit[1], "yyyy-MM-dd HH:mm:ss");
        } catch (ParseException e) {
            e.printStackTrace();
            dateStringToDate = null;
        }
        if (dateStringToDate == null) {
            return 0L;
        }
        return dateToLong(dateStringToDate);
    }

    public static Date serverTimeToDate(String serverTime) {
        String[] strArrSplit = serverTime.substring(0, 19).split("T");
        try {
            return stringToDate(strArrSplit[0] + " " + strArrSplit[1], "yyyy-MM-dd HH:mm:ss");
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getServerTimeHourMinite(String strTime) {
        return strTime.substring(0, 19).split("T")[1];
    }

    public static String getServerDate(String detail) {
        return detail.substring(0, 19).split("T")[0];
    }

    public static String getServerTime(String detail) {
        return detail.substring(0, 19).split("T")[1];
    }

    public static String getSupportDate(String supportTime) {
        return supportTime.split(" ")[0];
    }

    public static String getSupportTime(String supportTime) {
        return supportTime.split(" ")[1];
    }

    public static Date stringToDate(String strTime, String formatType) throws ParseException {
        return new SimpleDateFormat(formatType).parse(strTime);
    }

    public static long dateToLong(Date date) {
        return date.getTime();
    }
}
