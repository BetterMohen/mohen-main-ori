package com.mohen.edu.main.util;

import android.text.TextUtils;
import android.util.Log;
import com.itextpdf.text.pdf.BidiOrder;
import com.mohen.practice.cfg.Config;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import org.apache.commons.text.similarity.JaccardSimilarity;

/* JADX INFO: loaded from: classes2.dex */
public class StringUtil {
    public static final int _HIGH_GRADE_ALL = 13;
    public static final int _HIGH_GRADE_ONE = 10;
    public static final int _HIGH_GRADE_THREE = 12;
    public static final int _HIGH_GRADE_TWO = 11;
    public static final int _JUNIOR_GRADE_ONE = 7;
    public static final int _JUNIOR_GRADE_THREE = 9;
    public static final int _JUNIOR_GRADE_TWO = 8;
    public static final int _PRIMARY_GRADE_FIVE = 5;
    public static final int _PRIMARY_GRADE_FOUR = 4;
    public static final int _PRIMARY_GRADE_ONE = 1;
    public static final int _PRIMARY_GRADE_SIX = 6;
    public static final int _PRIMARY_GRADE_THREE = 3;
    public static final int _PRIMARY_GRADE_TWO = 2;

    public static String getGradeText(int i) {
        switch (i) {
            case 1:
                return "一年级";
            case 2:
                return "二年级";
            case 3:
                return "三年级";
            case 4:
                return "四年级";
            case 5:
                return "五年级";
            case 6:
            default:
                return "六年级";
            case 7:
                return "初一";
            case 8:
                return "初二";
            case 9:
                return "初三";
            case 10:
                return "高一";
            case 11:
                return "高二";
            case 12:
                return "高三";
            case 13:
                return "高中";
        }
    }

    public static boolean isNull(String str) {
        return str == null || str.length() <= 0;
    }

    public static boolean isNumber(String str) {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '+' || cCharAt == '-') {
                if (i != 0) {
                    return false;
                }
            } else if (cCharAt < '0' || cCharAt > '9') {
                return false;
            }
        }
        return true;
    }

    public static String getRandomString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(String.valueOf((int) (Math.random() * 10.0d))).append("_");
        stringBuffer.append(new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss").format(new Date(System.currentTimeMillis())));
        return stringBuffer.toString();
    }

    public static boolean checkEmail(String str) {
        return (str.indexOf("@") == -1 || str.indexOf(LatexConstant.DECIMAL_POINT) == -1) ? false : true;
    }

    public static boolean isEmail(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("^[_a-z0-9-]+(\\.[_a-z0-9-]+)*@[a-z0-9-]+(\\.[a-z0-9-]+)*$").matcher(str).matches();
    }

    public static String md5(String str) {
        if (str == null) {
            return str;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            String string = new BigInteger(1, messageDigest.digest()).toString(16);
            return string.length() % 2 != 0 ? LatexConstant.Num_0 + string : string;
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return str;
        }
    }

    public static String encodeUrl(HashMap<String, String> map) {
        if (map == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (z) {
                z = false;
            } else if (!TextUtils.isEmpty(entry.getKey())) {
                sb.append("&");
            }
            String key = entry.getKey();
            String value = entry.getValue();
            if (value == null) {
                value = "";
            }
            sb.append(URLEncoder.encode(key)).append(LatexConstant.EQUAL).append(URLEncoder.encode(value));
        }
        return sb.toString();
    }

    public static HashMap<String, String> decodeUrl(String str) {
        HashMap<String, String> map = new HashMap<>();
        if (str != null) {
            for (String str2 : str.split("&")) {
                String[] strArrSplit = str2.split(LatexConstant.EQUAL);
                if (strArrSplit.length > 1) {
                    map.put(strArrSplit[0], URLDecoder.decode(strArrSplit[1]));
                }
            }
        }
        return map;
    }

    public static HashMap<String, String> parseUrl(String str) {
        try {
            URL url = new URL(str.replace("/#", "?"));
            HashMap<String, String> mapDecodeUrl = decodeUrl(url.getQuery());
            HashMap<String, String> mapDecodeUrl2 = decodeUrl(url.getRef());
            if (mapDecodeUrl2 != null) {
                mapDecodeUrl.putAll(mapDecodeUrl2);
            }
            return mapDecodeUrl;
        } catch (MalformedURLException unused) {
            return new HashMap<>();
        }
    }

    public static boolean isContainChinese(String str) {
        if (str != null && str.trim().length() > 0) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt >= 19968 && cCharAt <= 40891) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String replaceEach(String str, String[] strArr, String[] strArr2) {
        return replaceEach(str, strArr, strArr2, false, 0);
    }

    private static String replaceEach(String str, String[] strArr, String[] strArr2, boolean z, int i) {
        int length;
        if (str == null || str.length() == 0 || strArr == null || strArr.length == 0 || strArr2 == null || strArr2.length == 0) {
            return str;
        }
        if (i < 0) {
            throw new IllegalStateException("TimeToLive of " + i + " is less than 0: " + str);
        }
        int length2 = strArr.length;
        int length3 = strArr2.length;
        if (length2 != length3) {
            throw new IllegalArgumentException("Search and Replace array lengths don't match: " + length2 + " vs " + length3);
        }
        boolean[] zArr = new boolean[length2];
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < length2; i4++) {
            if (!zArr[i4] && strArr[i4] != null && strArr[i4].length() != 0 && strArr2[i4] != null) {
                int iIndexOf = str.indexOf(strArr[i4]);
                if (iIndexOf == -1) {
                    zArr[i4] = true;
                } else if (i2 == -1 || iIndexOf < i2) {
                    i3 = i4;
                    i2 = iIndexOf;
                }
            }
        }
        if (i2 == -1) {
            return str;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < strArr.length; i6++) {
            if (strArr[i6] != null && strArr2[i6] != null && (length = strArr2[i6].length() - strArr[i6].length()) > 0) {
                i5 += length * 3;
            }
        }
        StringBuilder sb = new StringBuilder(str.length() + Math.min(i5, str.length() / 5));
        int length4 = 0;
        while (i2 != -1) {
            while (length4 < i2) {
                sb.append(str.charAt(length4));
                length4++;
            }
            sb.append(strArr2[i3]);
            length4 = strArr[i3].length() + i2;
            i2 = -1;
            i3 = -1;
            for (int i7 = 0; i7 < length2; i7++) {
                if (!zArr[i7] && strArr[i7] != null && strArr[i7].length() != 0 && strArr2[i7] != null) {
                    int iIndexOf2 = str.indexOf(strArr[i7], length4);
                    if (iIndexOf2 == -1) {
                        zArr[i7] = true;
                    } else if (i2 == -1 || iIndexOf2 < i2) {
                        i3 = i7;
                        i2 = iIndexOf2;
                    }
                }
            }
        }
        int length5 = str.length();
        while (length4 < length5) {
            sb.append(str.charAt(length4));
            length4++;
        }
        String string = sb.toString();
        return !z ? string : replaceEach(string, strArr, strArr2, z, i - 1);
    }

    public static String getBlankString(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (i != length - 1) {
                sb.append(str.substring(i, i + 1) + "  ");
            } else {
                sb.append(str.substring(i, i + 1));
            }
        }
        return sb.toString();
    }

    public static String str2HexStr(String str) {
        char[] charArray = "0123456789ABCDEF".toCharArray();
        StringBuilder sb = new StringBuilder("");
        byte[] bytes = str.getBytes();
        for (int i = 0; i < bytes.length; i++) {
            sb.append(charArray[(bytes[i] & 240) >> 4]);
            sb.append(charArray[bytes[i] & BidiOrder.B]);
        }
        return sb.toString().trim();
    }

    public static boolean isContainsToday(String str, String str2) {
        try {
            Date date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(str2.split("T")[0] + " " + str2.split("T")[1].substring(0, 8));
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            int i = calendar.get(7);
            String str3 = null;
            if (i == 1) {
                str3 = "周日";
            } else if (i == 2) {
                str3 = "周一";
            } else if (i == 3) {
                str3 = "周二";
            } else if (i == 4) {
                str3 = "周三";
            } else if (i == 5) {
                str3 = "周四";
            } else if (i == 6) {
                str3 = "周五";
            } else if (i == 7) {
                str3 = "周六";
            }
            return str.contains(str3);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    public static boolean isToday(String str, String str2) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            return simpleDateFormat.parse(str2.split("T")[0]).equals(simpleDateFormat.parse(str));
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    public static double compareStringSimilar(String str, String str2) {
        return new JaccardSimilarity().apply((CharSequence) str, (CharSequence) str2).doubleValue();
    }

    public static boolean isChinese(char c) {
        return Character.UnicodeBlock.of(c) == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS || Character.UnicodeBlock.of(c) == Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS || Character.UnicodeBlock.of(c) == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A || Character.UnicodeBlock.of(c) == Character.UnicodeBlock.GENERAL_PUNCTUATION || Character.UnicodeBlock.of(c) == Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION || Character.UnicodeBlock.of(c) == Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS;
    }

    public static boolean isContainIp(String str) {
        String strSubstring = str.substring(str.indexOf("http://") + 7, str.indexOf(Config.getCdnPracticeFileUrl._app_value_from_zhihui));
        Log.d("johnson", "ip is " + strSubstring);
        boolean zMatches = strSubstring.matches("^(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$");
        Log.d("johnson", "isValidIP is " + zMatches);
        return zMatches;
    }

    public static boolean isIpAddr(String str) {
        boolean zMatches = str.matches("^(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$");
        Log.d("johnson", "isValidIP is " + zMatches);
        return zMatches;
    }
}
