package kotlin.time;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Duration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m95d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\bB¢\u0006\u0004\b\u0002\u0010\u0003J@\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u000bH\u0086\u0088\u0004ø\u0001\u0000JA\u0010\u0010\u001a\u00020\t*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u000bH\u0082\u0088\u0004\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012"}, m96d2 = {"Lkotlin/time/FractionalParser;", "", "<init>", "()V", "parse", "", "value", "", "startIndex", "", "callback", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "endIndex", "", "parseDigits", "maxDigits", "kotlin-stdlib"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
public final class FractionalParser {
    public static final FractionalParser INSTANCE = new FractionalParser();

    private FractionalParser() {
    }

    private final int parseDigits(String str, int i, int i2, Function1<? super Integer, Unit> function1) {
        int iMin = Math.min(i + i2, str.length());
        int i3 = i;
        int i4 = 0;
        while (i3 < iMin) {
            char cCharAt = str.charAt(i3);
            if (!('0' <= cCharAt && cCharAt < ':')) {
                break;
            }
            i4 = (i4 << 3) + (i4 << 1) + (cCharAt - '0');
            i3++;
        }
        for (int i5 = 0; i5 < i2 - (i3 - i); i5++) {
            i4 = (i4 << 3) + (i4 << 1);
        }
        function1.invoke(Integer.valueOf(i3));
        return i4;
    }

    public final long parse(String value, int startIndex, Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int iMin = Math.min(startIndex + 6, value.length());
        int i = startIndex;
        int i2 = 0;
        while (i < iMin) {
            char cCharAt = value.charAt(i);
            if (!('0' <= cCharAt && cCharAt < ':')) {
                break;
            }
            i2 = (i2 << 3) + (i2 << 1) + (cCharAt - '0');
            i++;
        }
        for (int i3 = 0; i3 < 6 - (i - startIndex); i3++) {
            i2 = (i2 << 1) + (i2 << 3);
        }
        int iMin2 = Math.min(i + 9, value.length());
        int i4 = 0;
        int i5 = i;
        while (i5 < iMin2) {
            char cCharAt2 = value.charAt(i5);
            if (!('0' <= cCharAt2 && cCharAt2 < ':')) {
                break;
            }
            i4 = (i4 << 3) + (i4 << 1) + (cCharAt2 - '0');
            i5++;
        }
        int i6 = 9 - (i5 - i);
        for (int i7 = 0; i7 < i6; i7++) {
            i4 = (i4 << 1) + (i4 << 3);
        }
        while (i5 < value.length()) {
            char cCharAt3 = value.charAt(i5);
            if (!('0' <= cCharAt3 && cCharAt3 < ':')) {
                break;
            }
            i5++;
        }
        callback.invoke(Integer.valueOf(i5));
        return (((long) i2) * ((long) 1000000000)) + ((long) i4);
    }
}
