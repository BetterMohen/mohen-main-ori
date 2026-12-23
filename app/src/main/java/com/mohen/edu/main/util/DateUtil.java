package com.mohen.edu.main.util;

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

    public static String getDateYear(String str) {
        return str.split(LatexConstant.MINUS)[0];
    }

    public static String getDateMonth(String str) {
        return str.split(LatexConstant.MINUS)[1];
    }

    public static String getDateDay(String str) {
        return str.split(LatexConstant.MINUS)[2];
    }

    public static int transferDateOfYear(String str) {
        try {
            Date date = new SimpleDateFormat("yyyy-MM-dd").parse(str);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            return (calendar.get(1) * 1000) + calendar.get(6);
        } catch (ParseException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static int transferDateOfYear(Calendar calendar) {
        return (calendar.get(1) * 1000) + calendar.get(6);
    }

    public static String transferDateString(int i) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, i / 1000);
        calendar.set(6, i % 1000);
        return new SimpleDateFormat("yyyy-MM-dd").format(calendar.getTime());
    }

    public static boolean isDateOverdue(String str, String str2) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date date = simpleDateFormat.parse(str);
            Date date2 = simpleDateFormat.parse(str2);
            return date.getTime() <= date2.getTime() && date.getTime() < date2.getTime();
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    public static String getSystemCurrentTime(long j) {
        return new SimpleDateFormat("mm分ss秒", Locale.getDefault()).format(Long.valueOf(j));
    }

    public static String getSystemTime(long j) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Long.valueOf(j));
    }

    public static long getAnyTime() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(2024, 1, 20, 13, 25, 39);
        return calendar.getTime().getTime();
    }

    public static long stringToLong(String str) {
        Date dateStringToDate;
        String[] strArrSplit = str.substring(0, 19).split("T");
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

    public static Date stringToDate(String str, String str2) throws ParseException {
        return new SimpleDateFormat(str2).parse(str);
    }

    public static long dateToLong(Date date) {
        return date.getTime();
    }

    public static String getSystemTime() {
        return new SimpleDateFormat("HH:mm:ss").format(new Date(System.currentTimeMillis()));
    }

    public static boolean isTimeBelongToSector(String str, String str2, String str3) {
        try {
            String strSubstring = str.split("T")[1].substring(0, 8);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss");
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("HH:mm");
            Date date = simpleDateFormat.parse(strSubstring);
            return date.getTime() <= simpleDateFormat2.parse(str3).getTime() && date.getTime() >= simpleDateFormat2.parse(str2).getTime();
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    public static String tranferDateFormat(String str) {
        StringBuilder sb = new StringBuilder();
        String[] strArrSplit = str.contains("T") ? str.split("T") : null;
        if (strArrSplit != null) {
            sb.append(strArrSplit[0]);
            sb.append(" ");
            if (strArrSplit[1].length() > 9) {
                sb.append(strArrSplit[1].subSequence(0, 8));
            }
        } else {
            sb.append("");
        }
        return sb.toString();
    }
}
