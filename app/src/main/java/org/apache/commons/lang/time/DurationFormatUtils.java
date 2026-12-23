package org.apache.commons.lang.time;

import com.itextpdf.text.html.HtmlTags;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.text.StrBuilder;

/* JADX INFO: loaded from: classes2.dex */
public class DurationFormatUtils {
    public static final String ISO_EXTENDED_FORMAT_PATTERN = "'P'yyyy'Y'M'M'd'DT'H'H'm'M's.S'S'";

    /* JADX INFO: renamed from: y */
    static final Object f775y = "y";

    /* JADX INFO: renamed from: M */
    static final Object f770M = "M";

    /* JADX INFO: renamed from: d */
    static final Object f772d = "d";

    /* JADX INFO: renamed from: H */
    static final Object f769H = "H";

    /* JADX INFO: renamed from: m */
    static final Object f773m = "m";

    /* JADX INFO: renamed from: s */
    static final Object f774s = HtmlTags.f230S;

    /* JADX INFO: renamed from: S */
    static final Object f771S = "S";

    public static String formatDurationHMS(long j) {
        return formatDuration(j, "H:mm:ss.SSS");
    }

    public static String formatDurationISO(long j) {
        return formatDuration(j, ISO_EXTENDED_FORMAT_PATTERN, false);
    }

    public static String formatDuration(long j, String str) {
        return formatDuration(j, str, true);
    }

    public static String formatDuration(long j, String str, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        Token[] tokenArrLexx = lexx(str);
        if (Token.containsTokenWithValue(tokenArrLexx, f772d)) {
            int i5 = (int) (j / 86400000);
            j -= ((long) i5) * 86400000;
            i = i5;
        } else {
            i = 0;
        }
        if (Token.containsTokenWithValue(tokenArrLexx, f769H)) {
            int i6 = (int) (j / 3600000);
            j -= ((long) i6) * 3600000;
            i2 = i6;
        } else {
            i2 = 0;
        }
        if (Token.containsTokenWithValue(tokenArrLexx, f773m)) {
            int i7 = (int) (j / 60000);
            j -= ((long) i7) * 60000;
            i3 = i7;
        } else {
            i3 = 0;
        }
        if (Token.containsTokenWithValue(tokenArrLexx, f774s)) {
            int i8 = (int) (j / 1000);
            j -= ((long) i8) * 1000;
            i4 = i8;
        } else {
            i4 = 0;
        }
        return format(tokenArrLexx, 0, 0, i, i2, i3, i4, Token.containsTokenWithValue(tokenArrLexx, f771S) ? (int) j : 0, z);
    }

    public static String formatDurationWords(long j, boolean z, boolean z2) {
        String duration = formatDuration(j, "d' days 'H' hours 'm' minutes 's' seconds'");
        if (z) {
            duration = new StringBuffer().append(" ").append(duration).toString();
            String strReplaceOnce = StringUtils.replaceOnce(duration, " 0 days", "");
            if (strReplaceOnce.length() != duration.length()) {
                String strReplaceOnce2 = StringUtils.replaceOnce(strReplaceOnce, " 0 hours", "");
                if (strReplaceOnce2.length() != strReplaceOnce.length()) {
                    duration = StringUtils.replaceOnce(strReplaceOnce2, " 0 minutes", "");
                    if (duration.length() != duration.length()) {
                        duration = StringUtils.replaceOnce(duration, " 0 seconds", "");
                    }
                } else {
                    duration = strReplaceOnce;
                }
            }
            if (duration.length() != 0) {
                duration = duration.substring(1);
            }
        }
        if (z2) {
            String strReplaceOnce3 = StringUtils.replaceOnce(duration, " 0 seconds", "");
            if (strReplaceOnce3.length() != duration.length()) {
                duration = StringUtils.replaceOnce(strReplaceOnce3, " 0 minutes", "");
                if (duration.length() != strReplaceOnce3.length()) {
                    String strReplaceOnce4 = StringUtils.replaceOnce(duration, " 0 hours", "");
                    if (strReplaceOnce4.length() != duration.length()) {
                        duration = StringUtils.replaceOnce(strReplaceOnce4, " 0 days", "");
                    }
                } else {
                    duration = strReplaceOnce3;
                }
            }
        }
        return StringUtils.replaceOnce(StringUtils.replaceOnce(StringUtils.replaceOnce(StringUtils.replaceOnce(new StringBuffer().append(" ").append(duration).toString(), " 1 seconds", " 1 second"), " 1 minutes", " 1 minute"), " 1 hours", " 1 hour"), " 1 days", " 1 day").trim();
    }

    public static String formatPeriodISO(long j, long j2) {
        return formatPeriod(j, j2, ISO_EXTENDED_FORMAT_PATTERN, false, TimeZone.getDefault());
    }

    public static String formatPeriod(long j, long j2, String str) {
        return formatPeriod(j, j2, str, true, TimeZone.getDefault());
    }

    public static String formatPeriod(long j, long j2, String str, boolean z, TimeZone timeZone) {
        int i;
        int i2;
        int i3;
        Token[] tokenArrLexx = lexx(str);
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTime(new Date(j));
        Calendar calendar2 = Calendar.getInstance(timeZone);
        calendar2.setTime(new Date(j2));
        int i4 = calendar2.get(14) - calendar.get(14);
        int i5 = calendar2.get(13) - calendar.get(13);
        int i6 = calendar2.get(12) - calendar.get(12);
        int i7 = calendar2.get(11) - calendar.get(11);
        int actualMaximum = calendar2.get(5) - calendar.get(5);
        int i8 = calendar2.get(2) - calendar.get(2);
        int i9 = calendar2.get(1) - calendar.get(1);
        while (i4 < 0) {
            i4 += 1000;
            i5--;
        }
        while (i5 < 0) {
            i5 += 60;
            i6--;
        }
        while (i6 < 0) {
            i6 += 60;
            i7--;
        }
        while (i7 < 0) {
            i7 += 24;
            actualMaximum--;
        }
        int i10 = 0;
        if (Token.containsTokenWithValue(tokenArrLexx, f770M)) {
            while (actualMaximum < 0) {
                actualMaximum += calendar.getActualMaximum(5);
                i8--;
                calendar.add(2, 1);
            }
            while (i8 < 0) {
                i8 += 12;
                i9--;
            }
            if (!Token.containsTokenWithValue(tokenArrLexx, f775y) && i9 != 0) {
                while (i9 != 0) {
                    i8 += i9 * 12;
                    i9 = 0;
                }
            }
            i = i8;
        } else {
            if (!Token.containsTokenWithValue(tokenArrLexx, f775y)) {
                int i11 = calendar2.get(1);
                if (i8 < 0) {
                    i11--;
                }
                while (calendar.get(1) != i11) {
                    int actualMaximum2 = actualMaximum + (calendar.getActualMaximum(6) - calendar.get(6));
                    if ((calendar instanceof GregorianCalendar) && calendar.get(2) == 1 && calendar.get(5) == 29) {
                        actualMaximum2++;
                    }
                    calendar.add(1, 1);
                    actualMaximum = actualMaximum2 + calendar.get(6);
                }
                i9 = 0;
            }
            while (calendar.get(2) != calendar2.get(2)) {
                actualMaximum += calendar.getActualMaximum(5);
                calendar.add(2, 1);
            }
            i = 0;
            while (actualMaximum < 0) {
                actualMaximum += calendar.getActualMaximum(5);
                i--;
                calendar.add(2, 1);
            }
        }
        int i12 = i9;
        if (Token.containsTokenWithValue(tokenArrLexx, f772d)) {
            i2 = actualMaximum;
        } else {
            i7 += actualMaximum * 24;
            i2 = 0;
        }
        if (!Token.containsTokenWithValue(tokenArrLexx, f769H)) {
            i6 += i7 * 60;
            i7 = 0;
        }
        if (!Token.containsTokenWithValue(tokenArrLexx, f773m)) {
            i5 += i6 * 60;
            i6 = 0;
        }
        if (Token.containsTokenWithValue(tokenArrLexx, f774s)) {
            i3 = i4;
            i10 = i5;
        } else {
            i3 = i4 + (i5 * 1000);
        }
        return format(tokenArrLexx, i12, i, i2, i7, i6, i10, i3, z);
    }

    static String format(Token[] tokenArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z) {
        StrBuilder strBuilder = new StrBuilder();
        int i8 = i7;
        boolean z2 = false;
        for (Token token : tokenArr) {
            Object value = token.getValue();
            int count = token.getCount();
            if (value instanceof StringBuffer) {
                strBuilder.append(value.toString());
            } else {
                if (value == f775y) {
                    String string = Integer.toString(i);
                    if (z) {
                        string = StringUtils.leftPad(string, count, '0');
                    }
                    strBuilder.append(string);
                } else if (value == f770M) {
                    String string2 = Integer.toString(i2);
                    if (z) {
                        string2 = StringUtils.leftPad(string2, count, '0');
                    }
                    strBuilder.append(string2);
                } else if (value == f772d) {
                    String string3 = Integer.toString(i3);
                    if (z) {
                        string3 = StringUtils.leftPad(string3, count, '0');
                    }
                    strBuilder.append(string3);
                } else if (value == f769H) {
                    String string4 = Integer.toString(i4);
                    if (z) {
                        string4 = StringUtils.leftPad(string4, count, '0');
                    }
                    strBuilder.append(string4);
                } else if (value == f773m) {
                    String string5 = Integer.toString(i5);
                    if (z) {
                        string5 = StringUtils.leftPad(string5, count, '0');
                    }
                    strBuilder.append(string5);
                } else if (value == f774s) {
                    String string6 = Integer.toString(i6);
                    if (z) {
                        string6 = StringUtils.leftPad(string6, count, '0');
                    }
                    strBuilder.append(string6);
                    z2 = true;
                } else if (value == f771S) {
                    if (z2) {
                        i8 += 1000;
                        String string7 = Integer.toString(i8);
                        if (z) {
                            string7 = StringUtils.leftPad(string7, count, '0');
                        }
                        strBuilder.append(string7.substring(1));
                    } else {
                        String string8 = Integer.toString(i8);
                        if (z) {
                            string8 = StringUtils.leftPad(string8, count, '0');
                        }
                        strBuilder.append(string8);
                    }
                }
                z2 = false;
            }
        }
        return strBuilder.toString();
    }

    static Token[] lexx(String str) {
        Object obj;
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList(charArray.length);
        boolean z = false;
        StringBuffer stringBuffer = null;
        Token token = null;
        for (char c : charArray) {
            if (!z || c == '\'') {
                if (c != '\'') {
                    if (c == 'H') {
                        obj = f769H;
                    } else if (c == 'M') {
                        obj = f770M;
                    } else if (c == 'S') {
                        obj = f771S;
                    } else if (c == 'd') {
                        obj = f772d;
                    } else if (c == 'm') {
                        obj = f773m;
                    } else if (c == 's') {
                        obj = f774s;
                    } else if (c == 'y') {
                        obj = f775y;
                    } else {
                        if (stringBuffer == null) {
                            stringBuffer = new StringBuffer();
                            arrayList.add(new Token(stringBuffer));
                        }
                        stringBuffer.append(c);
                        obj = null;
                    }
                } else if (z) {
                    z = false;
                    stringBuffer = null;
                    obj = null;
                } else {
                    stringBuffer = new StringBuffer();
                    arrayList.add(new Token(stringBuffer));
                    z = true;
                    obj = null;
                }
                if (obj != null) {
                    if (token != null && token.getValue() == obj) {
                        token.increment();
                    } else {
                        Token token2 = new Token(obj);
                        arrayList.add(token2);
                        token = token2;
                    }
                    stringBuffer = null;
                }
            } else {
                stringBuffer.append(c);
            }
        }
        return (Token[]) arrayList.toArray(new Token[arrayList.size()]);
    }

    static class Token {
        private int count;
        private Object value;

        static boolean containsTokenWithValue(Token[] tokenArr, Object obj) {
            for (Token token : tokenArr) {
                if (token.getValue() == obj) {
                    return true;
                }
            }
            return false;
        }

        Token(Object obj) {
            this.value = obj;
            this.count = 1;
        }

        Token(Object obj, int i) {
            this.value = obj;
            this.count = i;
        }

        void increment() {
            this.count++;
        }

        int getCount() {
            return this.count;
        }

        Object getValue() {
            return this.value;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Token)) {
                return false;
            }
            Token token = (Token) obj;
            if (this.value.getClass() != token.value.getClass() || this.count != token.count) {
                return false;
            }
            Object obj2 = this.value;
            if (obj2 instanceof StringBuffer) {
                return obj2.toString().equals(token.value.toString());
            }
            if (obj2 instanceof Number) {
                return obj2.equals(token.value);
            }
            return obj2 == token.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return StringUtils.repeat(this.value.toString(), this.count);
        }
    }
}
