package kotlin.time;

import com.itextpdf.text.html.HtmlTags;
import com.mohen.edu.main.action.SysInfo;
import com.mohen.edu.main.response.JSONDataFlag;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.mozilla.thirdparty.com.google.android.exoplayer2.C2419C;

/* JADX INFO: compiled from: Duration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m95d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b-\u001a)\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\u0080\u0004b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b¢\u0006\u0002\u0010\u0005\u001a)\u0010\u0000\u001a\u00020\u0001*\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\u0080\u0004b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b¢\u0006\u0002\u0010\n\u001a)\u0010\u0000\u001a\u00020\u0001*\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\u0080\u0004b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b¢\u0006\u0002\u0010\f\u001a/\u0010\r\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0001H\u0087\u008a\u0004b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\bb\u0002\b\u0011¢\u0006\u0004\b\u000f\u0010\u0010\u001a/\u0010\r\u001a\u00020\u0001*\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0001H\u0087\u008a\u0004b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\bb\u0002\b\u0011¢\u0006\u0004\b\u0012\u0010\u0013\u001a)\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0082\u0080\u0004¢\u0006\u0002\u0010\u001a\u001a'\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0082\u0080\u0004¢\u0006\u0002\u0010\u001d\u001a/\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0082\u0080\u0004¢\u0006\u0002\u0010 \u001a\u0016\u0010!\u001a\u00020\t*\u00020\t2\u0006\u0010\"\u001a\u00020\tH\u0082\u0080\u0004\u001a\u0012\u0010#\u001a\u00020\u0018*\u00020\tH\u0083\u0088\u0004b\u0002\b\u0011\u001a\u0012\u0010$\u001a\u00020\u0018*\u00020\tH\u0083\u0088\u0004b\u0002\b\u0011\u001a\u001e\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\tH\u0083\u0088\u0004b\u0002\b\u0011\u001a&\u0010(\u001a\u00020\t*\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0082\u0080\u0004\u001a\u0016\u0010*\u001a\u00020\t*\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0004H\u0082\u0080\u0004\u001a%\u0010+\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010,\u001a\u00020\u0016H\u0083\u0088\u0004b\u0002\b\u0011¢\u0006\u0002\u0010-\u001a'\u0010.\u001a\u0004\u0018\u00010\u0001*\u00020\u00012\u000e\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000100H\u0082\u0088\u0004¢\u0006\u0004\b1\u00102\u001a\u0018\u00103\u001a\u0004\u0018\u00010\u0004*\u00020\u00162\u0006\u00104\u001a\u00020\u0002H\u0082\u0080\u0004\u001a\u0018\u00105\u001a\u0004\u0018\u00010\u0004*\u00020\u00162\u0006\u00104\u001a\u00020\u0002H\u0082\u0080\u0004\u001a\u0012\u0010A\u001a\u00020\t*\u00020\tH\u0083\u0088\u0004b\u0002\b\u0011\u001a\u0012\u0010A\u001a\u00020\u0002*\u00020\u0002H\u0083\u0088\u0004b\u0002\b\u0011\u001a\u0012\u0010N\u001a\u00020\t2\u0006\u0010O\u001a\u00020\tH\u0082\u0080\u0004\u001a\u0012\u0010P\u001a\u00020\t2\u0006\u0010Q\u001a\u00020\tH\u0082\u0080\u0004\u001a\u0017\u0010R\u001a\u00020\u00012\u0006\u0010S\u001a\u00020\tH\u0082\u0080\u0004¢\u0006\u0002\u0010T\u001a\u0017\u0010U\u001a\u00020\u00012\u0006\u0010V\u001a\u00020\tH\u0082\u0080\u0004¢\u0006\u0002\u0010T\u001a\u001f\u0010W\u001a\u00020\u00012\u0006\u0010X\u001a\u00020\t2\u0006\u0010Y\u001a\u00020\u0002H\u0082\u0080\u0004¢\u0006\u0002\u0010Z\u001a\u0017\u0010[\u001a\u00020\u00012\u0006\u0010O\u001a\u00020\tH\u0082\u0080\u0004¢\u0006\u0002\u0010T\u001a\u0017\u0010\\\u001a\u00020\u00012\u0006\u0010Q\u001a\u00020\tH\u0082\u0080\u0004¢\u0006\u0002\u0010T\"\u001f\u00106\u001a\u00020\u000b*\u00020\u00048BX\u0082\u0084\b¢\u0006\f\u0012\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0019\u0010;\u001a\u00020\t*\u00020\u00048BX\u0082\u0084\b¢\u0006\u0006\u001a\u0004\b<\u0010=\"\u0019\u0010>\u001a\u00020\u0002*\u00020\u00048BX\u0082\u0084\b¢\u0006\u0006\u001a\u0004\b?\u0010@\"\u000f\u0010B\u001a\u00020\u0002X\u0080Ô\b¢\u0006\u0002\n\u0000\"\u000f\u0010C\u001a\u00020\tX\u0080Ô\b¢\u0006\u0002\n\u0000\"\u000f\u0010D\u001a\u00020\tX\u0080Ô\b¢\u0006\u0002\n\u0000\"\u000f\u0010E\u001a\u00020\tX\u0080Ô\b¢\u0006\u0002\n\u0000\"\u000f\u0010F\u001a\u00020\tX\u0080Ô\b¢\u0006\u0002\n\u0000\"\u000f\u0010G\u001a\u00020\tX\u0082Ô\b¢\u0006\u0002\n\u0000\"\u000f\u0010H\u001a\u00020\tX\u0080Ô\b¢\u0006\u0002\n\u0000\"\u000f\u0010I\u001a\u00020\tX\u0080Ô\b¢\u0006\u0002\n\u0000\"\u000f\u0010J\u001a\u00020\tX\u0080Ô\b¢\u0006\u0002\n\u0000\"\u000f\u0010K\u001a\u00020\tX\u0080Ô\b¢\u0006\u0002\n\u0000\"\u000f\u0010L\u001a\u00020\u0016X\u0082Ô\b¢\u0006\u0002\n\u0000\"\u000f\u0010M\u001a\u00020\u0002X\u0082Ô\b¢\u0006\u0002\n\u0000¨\u0006]"}, m96d2 = {"toDuration", "Lkotlin/time/Duration;", "", "unit", "Lkotlin/time/DurationUnit;", "(ILkotlin/time/DurationUnit;)J", "Lkotlin/SinceKotlin;", SysInfo._NAME_LAUNCHER_VERSION, "1.6", "", "(JLkotlin/time/DurationUnit;)J", "", "(DLkotlin/time/DurationUnit;)J", LatexConstant._Multiplication, "duration", "times-mvk6XK0", "(IJ)J", "Lkotlin/internal/InlineOnly;", "times-kIfJnKk", "(DJ)J", "parseDuration", "value", "", "strictIso", "", "throwException", "(Ljava/lang/String;ZZ)J", "parseIsoStringFormat", "startIndex", "(Ljava/lang/String;IZ)J", "parseDefaultStringFormat", "hasSign", "(Ljava/lang/String;IZZ)J", "addMillisWithoutOverflow", "other", "isInfiniteMillis", "isFiniteMillis", "sameSign", HtmlTags.f215A, HtmlTags.f216B, "parseFractionFallback", "endIndex", "fractionDigitsToNanos", "handleError", JSONDataFlag.JSON_FLAG_MESSAGE, "(ZLjava/lang/String;)J", "onInvalid", "block", "Lkotlin/Function0;", "onInvalid-ge6A_vg", "(JLkotlin/jvm/functions/Function0;)Lkotlin/time/Duration;", "defaultDurationUnitByShortNameOrNull", "start", "isoDurationUnitByShortNameOrNull", "fractionMultiplier", "getFractionMultiplier$annotations", "(Lkotlin/time/DurationUnit;)V", "getFractionMultiplier", "(Lkotlin/time/DurationUnit;)D", "fallbackFractionMultiplier", "getFallbackFractionMultiplier", "(Lkotlin/time/DurationUnit;)J", "shortNameLength", "getShortNameLength", "(Lkotlin/time/DurationUnit;)I", "multiplyBy10", "NANOS_IN_MILLIS", "MICROS_IN_MILLIS", "NANOS_IN_MICROS", "MAX_NANOS", "MAX_MILLIS", "MAX_NANOS_IN_MILLIS", "MILLIS_IN_SECOND", "MILLIS_IN_MINUTE", "MILLIS_IN_HOUR", "MILLIS_IN_DAY", "INFINITY_STRING", "FRACTION_LIMIT", "nanosToMillis", "nanos", "millisToNanos", "millis", "durationOfNanos", "normalNanos", "(J)J", "durationOfMillis", "normalMillis", "durationOf", "normalValue", "unitDiscriminator", "(JI)J", "durationOfNanosNormalized", "durationOfMillisNormalized", "kotlin-stdlib"}, m97k = 2, m98mv = {2, 4, 0}, m100xi = 48)
public final class DurationKt {
    private static final int FRACTION_LIMIT = 15;
    private static final String INFINITY_STRING = "Infinity";
    public static final long MAX_MILLIS = 4611686018427387903L;
    public static final long MAX_NANOS = 4611686018426999999L;
    private static final long MAX_NANOS_IN_MILLIS = 4611686018426L;
    public static final long MICROS_IN_MILLIS = 1000;
    public static final long MILLIS_IN_DAY = 86400000;
    public static final long MILLIS_IN_HOUR = 3600000;
    public static final long MILLIS_IN_MINUTE = 60000;
    public static final long MILLIS_IN_SECOND = 1000;
    public static final long NANOS_IN_MICROS = 1000;
    public static final int NANOS_IN_MILLIS = 1000000;

    /* JADX INFO: compiled from: Duration.kt */
    @Metadata(m97k = 3, m98mv = {2, 4, 0}, m100xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DurationUnit.values().length];
            try {
                iArr[DurationUnit.MICROSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DurationUnit.NANOSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DurationUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DurationUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DurationUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DurationUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[DurationUnit.DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static /* synthetic */ void getFractionMultiplier$annotations(DurationUnit durationUnit) {
    }

    private static final boolean isFiniteMillis(long j) {
        return -4611686018427387903L < j && j < MAX_MILLIS;
    }

    private static final boolean isInfiniteMillis(long j) {
        return j == MAX_MILLIS || j == -4611686018427387903L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long millisToNanos(long j) {
        return j * ((long) NANOS_IN_MILLIS);
    }

    private static final int multiplyBy10(int i) {
        return (i << 3) + (i << 1);
    }

    private static final long multiplyBy10(long j) {
        return (j << 3) + (j << 1);
    }

    private static final boolean sameSign(long j, long j2) {
        return (j ^ j2) >= 0;
    }

    public static final long toDuration(int i, DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (unit.compareTo(DurationUnit.SECONDS) <= 0) {
            return durationOfNanos(DurationUnitKt.convertDurationUnitOverflow(i, unit, DurationUnit.NANOSECONDS));
        }
        return toDuration(i, unit);
    }

    public static final long toDuration(long j, DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        long jConvertDurationUnitOverflow = DurationUnitKt.convertDurationUnitOverflow(MAX_NANOS, DurationUnit.NANOSECONDS, unit);
        boolean z = false;
        if ((-jConvertDurationUnitOverflow) <= j && j <= jConvertDurationUnitOverflow) {
            z = true;
        }
        if (z) {
            return durationOfNanos(DurationUnitKt.convertDurationUnitOverflow(j, unit, DurationUnit.NANOSECONDS));
        }
        if (unit.compareTo(DurationUnit.MILLISECONDS) >= 0) {
            return durationOfMillis(((long) MathKt.getSign(j)) * DurationUnitKt.convertDurationUnitToMilliseconds(Math.abs(RangesKt.coerceAtLeast(j, C2419C.TIME_UNSET)), unit));
        }
        return durationOfMillis(RangesKt.coerceIn(DurationUnitKt.convertDurationUnit(j, unit, DurationUnit.MILLISECONDS), -4611686018427387903L, MAX_MILLIS));
    }

    public static final long toDuration(double d, DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        double dConvertDurationUnit = DurationUnitKt.convertDurationUnit(d, unit, DurationUnit.NANOSECONDS);
        if (!(!Double.isNaN(dConvertDurationUnit))) {
            throw new IllegalArgumentException("Duration value cannot be NaN.".toString());
        }
        long jRoundToLong = MathKt.roundToLong(dConvertDurationUnit);
        if (-4611686018426999999L <= jRoundToLong && jRoundToLong < 4611686018427000000L) {
            return durationOfNanos(jRoundToLong);
        }
        return durationOfMillisNormalized(MathKt.roundToLong(DurationUnitKt.convertDurationUnit(d, unit, DurationUnit.MILLISECONDS)));
    }

    /* JADX INFO: renamed from: times-mvk6XK0, reason: not valid java name */
    private static final long m1907timesmvk6XK0(int i, long j) {
        return Duration.m1836timesUwyO8pc(j, i);
    }

    /* JADX INFO: renamed from: times-kIfJnKk, reason: not valid java name */
    private static final long m1906timeskIfJnKk(double d, long j) {
        return Duration.m1835timesUwyO8pc(j, d);
    }

    static /* synthetic */ long parseDuration$default(String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = true;
        }
        return parseDuration(str, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long parseDuration(String str, boolean z, boolean z2) {
        int i;
        int i2;
        long defaultStringFormat;
        if (str.length() == 0) {
            if (z2) {
                throw new IllegalArgumentException("The string is empty");
            }
            return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
        }
        char cCharAt = str.charAt(0);
        if (cCharAt != '+') {
            i2 = cCharAt != '-' ? 0 : 1;
            i = i2;
        } else {
            i = 0;
            i2 = 1;
        }
        boolean z3 = i2 > 0;
        if (str.length() <= i2) {
            if (z2) {
                throw new IllegalArgumentException("No components");
            }
            return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
        }
        if (str.charAt(i2) == 'P') {
            defaultStringFormat = parseIsoStringFormat(str, i2 + 1, z2);
        } else {
            if (z) {
                if (z2) {
                    throw new IllegalArgumentException("");
                }
                return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
            }
            if (StringsKt.regionMatches(str, i2, INFINITY_STRING, 0, Math.max(str.length() - i2, 8), true)) {
                defaultStringFormat = Duration.INSTANCE.m1897getINFINITEUwyO8pc();
            } else {
                defaultStringFormat = parseDefaultStringFormat(str, i2, z3, z2);
            }
        }
        return (i == 0 || Duration.m1810equalsimpl0(defaultStringFormat, Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib())) ? defaultStringFormat : Duration.m1849unaryMinusUwyO8pc(defaultStringFormat);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x014e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0160  */
    /* JADX WARN: Code duplicated, block: B:110:0x016f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0172 A[LOOP:4: B:104:0x015e->B:112:0x0172, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x0185 A[LOOP:5: B:114:0x0183->B:115:0x0185, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x019b  */
    /* JADX WARN: Code duplicated, block: B:123:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ad A[LOOP:6: B:117:0x0199->B:125:0x01ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x01c0 A[LOOP:7: B:127:0x01be->B:128:0x01c0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:131:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:135:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:137:0x01e0 A[LOOP:8: B:129:0x01c8->B:137:0x01e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:146:0x0209  */
    /* JADX WARN: Code duplicated, block: B:148:0x0210  */
    /* JADX WARN: Code duplicated, block: B:154:0x0235  */
    /* JADX WARN: Code duplicated, block: B:156:0x023c  */
    /* JADX WARN: Code duplicated, block: B:158:0x0242  */
    /* JADX WARN: Code duplicated, block: B:168:0x0262 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x0266  */
    /* JADX WARN: Code duplicated, block: B:172:0x026d  */
    /* JADX WARN: Code duplicated, block: B:174:0x0273  */
    /* JADX WARN: Code duplicated, block: B:175:0x027b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:177:0x027f  */
    /* JADX WARN: Code duplicated, block: B:179:0x0286  */
    /* JADX WARN: Code duplicated, block: B:181:0x028c  */
    /* JADX WARN: Code duplicated, block: B:184:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:186:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:188:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:209:0x021c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x0264 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x027d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x02a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x017e A[EDGE_INSN: B:228:0x017e->B:113:0x017e BREAK  A[LOOP:4: B:104:0x015e->B:112:0x0172], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x01b9 A[EDGE_INSN: B:231:0x01b9->B:126:0x01b9 BREAK  A[LOOP:6: B:117:0x0199->B:125:0x01ad], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x01e3 A[EDGE_INSN: B:234:0x01e3->B:138:0x01e3 BREAK  A[LOOP:8: B:129:0x01c8->B:137:0x01e0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    private static final long parseIsoStringFormat(String str, int i, boolean z) {
        int i2;
        int i3;
        char c;
        long j;
        boolean z2;
        int i4;
        long j2;
        DurationUnit durationUnitIsoDurationUnitByShortNameOrNull;
        String str2;
        long jAddMillisWithoutOverflow;
        int i5;
        int iMin;
        int i6;
        int i7;
        int i8;
        int iMin2;
        int i9;
        int i10;
        int i11;
        int i12;
        char cCharAt;
        boolean z3;
        char cCharAt2;
        boolean z4;
        char cCharAt3;
        boolean z5;
        int i13 = i;
        if (i13 == str.length()) {
            if (z) {
                throw new IllegalArgumentException("");
            }
            return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
        }
        DurationUnit durationUnit = null;
        long jConvertDurationUnitToMilliseconds = 0;
        long jFractionDigitsToNanos = 0;
        boolean z6 = false;
        while (i13 < str.length()) {
            char cCharAt4 = str.charAt(i13);
            if (cCharAt4 == 'T') {
                if (z6 || (i13 = i13 + 1) == str.length()) {
                    if (z) {
                        throw new IllegalArgumentException("");
                    }
                    return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
                }
                z6 = true;
            } else {
                LongParser iso = LongParser.INSTANCE.getIso();
                if (iso.allowSign) {
                    char cCharAt5 = str.charAt(i13);
                    if (cCharAt5 == '+') {
                        i2 = i13 + 1;
                        i3 = 1;
                    } else if (cCharAt5 != '-') {
                        i2 = i13;
                        i3 = 1;
                    } else {
                        i3 = -1;
                        i2 = i13 + 1;
                    }
                } else {
                    i2 = i13;
                    i3 = 1;
                }
                int i14 = i2;
                while (true) {
                    c = '0';
                    if (i14 >= str.length()) {
                        break;
                    }
                    if (!(str.charAt(i14) == '0')) {
                        break;
                    }
                    i14++;
                }
                long j3 = 0;
                while (true) {
                    if (i14 < str.length()) {
                        char cCharAt6 = str.charAt(i14);
                        if (c <= cCharAt6 && cCharAt6 < ':') {
                            int i15 = cCharAt6 - '0';
                            if (j3 <= iso.overflowThreshold) {
                                if (j3 == iso.overflowThreshold) {
                                    j = jConvertDurationUnitToMilliseconds;
                                    if (i15 > iso.lastDigitMax) {
                                    }
                                } else {
                                    j = jConvertDurationUnitToMilliseconds;
                                }
                                j3 = (j3 << 3) + (j3 << 1) + ((long) i15);
                                i14++;
                                jConvertDurationUnitToMilliseconds = j;
                                c = '0';
                            } else {
                                j = jConvertDurationUnitToMilliseconds;
                            }
                            z2 = true;
                            i4 = i14;
                            while (i4 < str.length()) {
                                char cCharAt7 = str.charAt(i4);
                                if (!('0' <= cCharAt7 && cCharAt7 < ':')) {
                                    break;
                                }
                                i4++;
                            }
                            if (i4 != str.length()) {
                                if (i4 != i13 + ((cCharAt4 == '+' || cCharAt4 == '-') ? 1 : 0)) {
                                    j3 = iso.overflowLimit;
                                }
                            }
                            if (z) {
                                throw new IllegalArgumentException("");
                            }
                            return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
                        }
                        j2 = j3;
                        if (str.charAt(i4) == '.') {
                            i5 = i4 + 1;
                            FractionalParser fractionalParser = FractionalParser.INSTANCE;
                            iMin = Math.min(i5 + 6, str.length());
                            i6 = i5;
                            i7 = 0;
                            while (i6 < iMin) {
                                cCharAt3 = str.charAt(i6);
                                if ('0' <= cCharAt3 || cCharAt3 >= ':') {
                                    z5 = false;
                                } else {
                                    z5 = z2;
                                }
                                if (z5) {
                                    break;
                                }
                                i7 = (i7 << 3) + (i7 << 1) + (cCharAt3 - '0');
                                i6++;
                            }
                            for (i8 = 0; i8 < 6 - (i6 - i5); i8++) {
                                i7 = (i7 << 1) + (i7 << 3);
                            }
                            iMin2 = Math.min(i6 + 9, str.length());
                            i9 = i6;
                            i10 = 0;
                            while (i9 < iMin2) {
                                cCharAt2 = str.charAt(i9);
                                if ('0' <= cCharAt2 || cCharAt2 >= ':') {
                                    z4 = false;
                                } else {
                                    z4 = z2;
                                }
                                if (z4) {
                                    break;
                                }
                                i10 = (i10 << 3) + (i10 << 1) + (cCharAt2 - '0');
                                i9++;
                            }
                            i11 = 9 - (i9 - i6);
                            for (i12 = 0; i12 < i11; i12++) {
                                i10 = (i10 << 1) + (i10 << 3);
                            }
                            while (i9 < str.length()) {
                                cCharAt = str.charAt(i9);
                                if ('0' <= cCharAt || cCharAt >= ':') {
                                    z3 = false;
                                } else {
                                    z3 = z2;
                                }
                                if (z3) {
                                    break;
                                }
                                i9++;
                            }
                            if (i9 != i5 || i9 == str.length() || str.charAt(i9) != 'S') {
                                if (z) {
                                    throw new IllegalArgumentException("");
                                }
                                return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
                            }
                            i4 = i9;
                            jFractionDigitsToNanos = ((long) i3) * fractionDigitsToNanos((((long) i7) * ((long) 1000000000)) + ((long) i10), DurationUnit.SECONDS);
                        }
                        durationUnitIsoDurationUnitByShortNameOrNull = isoDurationUnitByShortNameOrNull(str, i4);
                        if (durationUnitIsoDurationUnitByShortNameOrNull == null) {
                            str2 = "Unknown duration unit short name: " + str.charAt(i4);
                            if (z) {
                                throw new IllegalArgumentException(str2);
                            }
                            return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
                        }
                        if (durationUnit == null && durationUnit.compareTo(durationUnitIsoDurationUnitByShortNameOrNull) <= 0) {
                            if (z) {
                                throw new IllegalArgumentException("Unexpected order of duration components");
                            }
                            return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
                        }
                        if (durationUnitIsoDurationUnitByShortNameOrNull == DurationUnit.DAYS) {
                            if (z6) {
                                if (z) {
                                    throw new IllegalArgumentException("");
                                }
                                return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
                            }
                            jConvertDurationUnitToMilliseconds = ((long) i3) * DurationUnitKt.convertDurationUnitToMilliseconds(j2, durationUnitIsoDurationUnitByShortNameOrNull);
                        } else {
                            if (!z6) {
                                if (z) {
                                    throw new IllegalArgumentException("");
                                }
                                return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
                            }
                            jAddMillisWithoutOverflow = addMillisWithoutOverflow(j, ((long) i3) * DurationUnitKt.convertDurationUnitToMilliseconds(j2, durationUnitIsoDurationUnitByShortNameOrNull));
                            if (jAddMillisWithoutOverflow == Duration.INVALID_RAW_VALUE) {
                                if (z) {
                                    throw new IllegalArgumentException("");
                                }
                                return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
                            }
                            jConvertDurationUnitToMilliseconds = jAddMillisWithoutOverflow;
                        }
                        i13 = i4 + 1;
                        durationUnit = durationUnitIsoDurationUnitByShortNameOrNull;
                    }
                    j = jConvertDurationUnitToMilliseconds;
                    z2 = true;
                    i4 = i14;
                    if (i4 != str.length()) {
                        if (i4 == i13 + ((cCharAt4 == '+' || cCharAt4 == '-') ? 1 : 0)) {
                        }
                        j2 = j3;
                        if (str.charAt(i4) == '.') {
                            i5 = i4 + 1;
                            FractionalParser fractionalParser2 = FractionalParser.INSTANCE;
                            iMin = Math.min(i5 + 6, str.length());
                            i6 = i5;
                            i7 = 0;
                            while (i6 < iMin) {
                                cCharAt3 = str.charAt(i6);
                                if ('0' <= cCharAt3) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                if (z5) {
                                    break;
                                    break;
                                }
                                i7 = (i7 << 3) + (i7 << 1) + (cCharAt3 - '0');
                                i6++;
                            }
                            while (i8 < 6 - (i6 - i5)) {
                                i7 = (i7 << 1) + (i7 << 3);
                            }
                            iMin2 = Math.min(i6 + 9, str.length());
                            i9 = i6;
                            i10 = 0;
                            while (i9 < iMin2) {
                                cCharAt2 = str.charAt(i9);
                                if ('0' <= cCharAt2) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    break;
                                    break;
                                }
                                i10 = (i10 << 3) + (i10 << 1) + (cCharAt2 - '0');
                                i9++;
                            }
                            i11 = 9 - (i9 - i6);
                            while (i12 < i11) {
                                i10 = (i10 << 1) + (i10 << 3);
                            }
                            while (i9 < str.length()) {
                                cCharAt = str.charAt(i9);
                                if ('0' <= cCharAt) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    break;
                                    break;
                                }
                                i9++;
                            }
                            if (i9 != i5) {
                            }
                            if (z) {
                                return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
                            }
                            throw new IllegalArgumentException("");
                        }
                        durationUnitIsoDurationUnitByShortNameOrNull = isoDurationUnitByShortNameOrNull(str, i4);
                        if (durationUnitIsoDurationUnitByShortNameOrNull == null) {
                            str2 = "Unknown duration unit short name: " + str.charAt(i4);
                            if (z) {
                                return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
                            }
                            throw new IllegalArgumentException(str2);
                        }
                        if (durationUnit == null) {
                        }
                        if (durationUnitIsoDurationUnitByShortNameOrNull == DurationUnit.DAYS) {
                            if (z6) {
                                if (z) {
                                    return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
                                }
                                throw new IllegalArgumentException("");
                            }
                            jConvertDurationUnitToMilliseconds = ((long) i3) * DurationUnitKt.convertDurationUnitToMilliseconds(j2, durationUnitIsoDurationUnitByShortNameOrNull);
                        } else {
                            if (!z6) {
                                if (z) {
                                    return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
                                }
                                throw new IllegalArgumentException("");
                            }
                            jAddMillisWithoutOverflow = addMillisWithoutOverflow(j, ((long) i3) * DurationUnitKt.convertDurationUnitToMilliseconds(j2, durationUnitIsoDurationUnitByShortNameOrNull));
                            if (jAddMillisWithoutOverflow == Duration.INVALID_RAW_VALUE) {
                                if (z) {
                                    return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
                                }
                                throw new IllegalArgumentException("");
                            }
                            jConvertDurationUnitToMilliseconds = jAddMillisWithoutOverflow;
                        }
                        i13 = i4 + 1;
                        durationUnit = durationUnitIsoDurationUnitByShortNameOrNull;
                    }
                    if (z) {
                        throw new IllegalArgumentException("");
                    }
                    return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
                }
            }
        }
        return Duration.m1834plusLRDsOJo(toDuration(jConvertDurationUnitToMilliseconds, DurationUnit.MILLISECONDS), toDuration(jFractionDigitsToNanos, DurationUnit.NANOSECONDS));
    }

    private static final long parseDefaultStringFormat(String str, int i, boolean z, boolean z2) {
        boolean z3;
        int i2;
        char c;
        int i3;
        long j;
        long j2;
        long j3;
        long jFractionDigitsToNanos;
        int i4;
        char cCharAt;
        int length = str.length();
        boolean z4 = !z;
        if (z && str.charAt(i) == '(' && str.charAt(length - 1) == ')') {
            i2 = i + 1;
            length--;
            if (i2 == length) {
                if (z2) {
                    throw new IllegalArgumentException("No components");
                }
                return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
            }
            z3 = true;
        } else {
            z3 = z4;
            i2 = i;
        }
        DurationUnit durationUnit = null;
        long jAddMillisWithoutOverflow = 0;
        long j4 = 0;
        boolean z5 = true;
        while (i2 < length) {
            if (!z5 && z3) {
                while (i2 < str.length()) {
                    if (!(str.charAt(i2) == ' ')) {
                        break;
                    }
                    i2++;
                }
            }
            LongParser longParser = LongParser.INSTANCE.getDefault();
            int i5 = (longParser.allowSign && ((cCharAt = str.charAt(i2)) == '+' || cCharAt == '-')) ? i2 + 1 : i2;
            while (true) {
                c = '0';
                if (i5 >= str.length()) {
                    break;
                }
                if (!(str.charAt(i5) == '0')) {
                    break;
                }
                i5++;
            }
            long j5 = jAddMillisWithoutOverflow;
            long j6 = 0;
            while (i5 < str.length()) {
                char cCharAt2 = str.charAt(i5);
                if (!('0' <= cCharAt2 && cCharAt2 < ':')) {
                    break;
                }
                int i6 = cCharAt2 - '0';
                if (j6 > longParser.overflowThreshold || (j6 == longParser.overflowThreshold && i6 > longParser.lastDigitMax)) {
                    while (i5 < str.length()) {
                        char cCharAt3 = str.charAt(i5);
                        if (!('0' <= cCharAt3 && cCharAt3 < ':')) {
                            break;
                        }
                        i5++;
                    }
                    if (z2) {
                        throw new IllegalArgumentException("");
                    }
                    return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
                }
                j6 = (j6 << 3) + (j6 << 1) + ((long) i6);
                i5++;
                z3 = z3;
            }
            boolean z6 = z3;
            if (i5 == i2 || i5 == length) {
                if (z2) {
                    throw new IllegalArgumentException("");
                }
                return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
            }
            boolean z7 = str.charAt(i5) == '.';
            if (z7) {
                int i7 = i5 + 1;
                FractionalParser fractionalParser = FractionalParser.INSTANCE;
                int iMin = Math.min(i7 + 6, str.length());
                int i8 = i7;
                int i9 = 0;
                while (i8 < iMin) {
                    int i10 = iMin;
                    char cCharAt4 = str.charAt(i8);
                    if (!(c <= cCharAt4 && cCharAt4 < ':')) {
                        break;
                    }
                    i9 = (i9 << 3) + (i9 << 1) + (cCharAt4 - '0');
                    i8++;
                    iMin = i10;
                    c = '0';
                }
                for (int i11 = 0; i11 < 6 - (i8 - i7); i11++) {
                    i9 = (i9 << 3) + (i9 << 1);
                }
                int iMin2 = Math.min(i8 + 9, str.length());
                int i12 = i8;
                int i13 = 0;
                while (true) {
                    if (i12 >= iMin2) {
                        i4 = i5;
                        break;
                    }
                    int i14 = iMin2;
                    char cCharAt5 = str.charAt(i12);
                    i4 = i5;
                    if (!('0' <= cCharAt5 && cCharAt5 < ':')) {
                        break;
                    }
                    i13 = (i13 << 3) + (i13 << 1) + (cCharAt5 - '0');
                    i12++;
                    iMin2 = i14;
                    i5 = i4;
                }
                int i15 = 9 - (i12 - i8);
                int i16 = i13;
                for (int i17 = 0; i17 < i15; i17++) {
                    i16 = (i16 << 3) + (i16 << 1);
                }
                while (i12 < str.length()) {
                    char cCharAt6 = str.charAt(i12);
                    if (!('0' <= cCharAt6 && cCharAt6 < ':')) {
                        break;
                    }
                    i12++;
                }
                if (i12 == i7 || i12 == length) {
                    if (z2) {
                        throw new IllegalArgumentException("");
                    }
                    return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
                }
                j = (((long) i9) * ((long) 1000000000)) + ((long) i16);
                i5 = i12;
                i3 = i4;
            } else {
                i3 = -1;
                j = 0;
            }
            DurationUnit durationUnitDefaultDurationUnitByShortNameOrNull = defaultDurationUnitByShortNameOrNull(str, i5);
            if (durationUnitDefaultDurationUnitByShortNameOrNull == null) {
                String str2 = "Unknown duration unit short name: " + str.charAt(i5);
                if (z2) {
                    throw new IllegalArgumentException(str2);
                }
                return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
            }
            if (durationUnit != null && durationUnit.compareTo(durationUnitDefaultDurationUnitByShortNameOrNull) <= 0) {
                if (z2) {
                    throw new IllegalArgumentException("Unexpected order of duration components");
                }
                return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
            }
            int i18 = WhenMappings.$EnumSwitchMapping$0[durationUnitDefaultDurationUnitByShortNameOrNull.ordinal()];
            if (i18 == 1) {
                j2 = j5 + (j6 / 1000);
                if (j2 <= MAX_NANOS_IN_MILLIS) {
                    j3 = (j6 % 1000) * 1000;
                    jAddMillisWithoutOverflow = j2;
                    j4 = j3;
                } else {
                    jAddMillisWithoutOverflow = j2;
                    j4 = j4;
                }
            } else if (i18 == 2) {
                long j7 = NANOS_IN_MILLIS;
                j2 = j5 + (j6 / j7);
                j3 = j4 + (j6 % j7);
                jAddMillisWithoutOverflow = j2;
                j4 = j3;
            } else {
                jAddMillisWithoutOverflow = addMillisWithoutOverflow(j5, DurationUnitKt.convertDurationUnitToMilliseconds(j6, durationUnitDefaultDurationUnitByShortNameOrNull));
                j4 = j4;
            }
            int shortNameLength = getShortNameLength(durationUnitDefaultDurationUnitByShortNameOrNull) + i5;
            if (z7) {
                if (shortNameLength < length) {
                    if (z2) {
                        throw new IllegalArgumentException("Fractional component must be last");
                    }
                    return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
                }
                if (durationUnitDefaultDurationUnitByShortNameOrNull.compareTo(DurationUnit.MINUTES) >= 0 && shortNameLength - i3 > 15) {
                    jFractionDigitsToNanos = parseFractionFallback(str, i3, shortNameLength - getShortNameLength(durationUnitDefaultDurationUnitByShortNameOrNull), durationUnitDefaultDurationUnitByShortNameOrNull);
                } else {
                    jFractionDigitsToNanos = fractionDigitsToNanos(j, durationUnitDefaultDurationUnitByShortNameOrNull);
                }
                j4 += jFractionDigitsToNanos;
            }
            i2 = shortNameLength;
            durationUnit = durationUnitDefaultDurationUnitByShortNameOrNull;
            z3 = z6;
            z5 = false;
        }
        return Duration.m1834plusLRDsOJo(toDuration(jAddMillisWithoutOverflow, DurationUnit.MILLISECONDS), toDuration(j4, DurationUnit.NANOSECONDS));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long addMillisWithoutOverflow(long j, long j2) {
        if (!(j == MAX_MILLIS || j == -4611686018427387903L)) {
            return j2 == MAX_MILLIS || j2 == -4611686018427387903L ? j2 : RangesKt.coerceIn(j + j2, -4611686018427387903L, MAX_MILLIS);
        }
        if (-4611686018427387903L < j2 && j2 < MAX_MILLIS) {
            return j;
        }
        return (j2 ^ j) >= 0 ? j : Duration.INVALID_RAW_VALUE;
    }

    private static final long parseFractionFallback(String str, int i, int i2, DurationUnit durationUnit) {
        Intrinsics.checkNotNull(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i, i2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return MathKt.roundToLong(Double.parseDouble(strSubstring) * getFallbackFractionMultiplier(durationUnit));
    }

    private static final long fractionDigitsToNanos(long j, DurationUnit durationUnit) {
        return MathKt.roundToLong(j * getFractionMultiplier(durationUnit));
    }

    private static final long handleError(boolean z, String str) {
        if (z) {
            throw new IllegalArgumentException(str);
        }
        return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
    }

    static /* synthetic */ long handleError$default(boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        if (z) {
            throw new IllegalArgumentException(str);
        }
        return Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib();
    }

    /* JADX INFO: renamed from: onInvalid-ge6A_vg, reason: not valid java name */
    private static final Duration m1905onInvalidge6A_vg(long j, Function0<Duration> function0) {
        return Duration.m1810equalsimpl0(j, Duration.INSTANCE.m1898getINVALIDUwyO8pc$kotlin_stdlib()) ? function0.invoke() : Duration.m1803boximpl(j);
    }

    private static final DurationUnit defaultDurationUnitByShortNameOrNull(String str, int i) {
        char cCharAt = str.charAt(i);
        char cCharAt2 = i < StringsKt.getLastIndex(str) ? str.charAt(i + 1) : (char) 0;
        if (cCharAt == 'd') {
            return DurationUnit.DAYS;
        }
        if (cCharAt == 'h') {
            return DurationUnit.HOURS;
        }
        if (cCharAt == 's') {
            return DurationUnit.SECONDS;
        }
        if (cCharAt == 'u') {
            if (cCharAt2 == 's') {
                return DurationUnit.MICROSECONDS;
            }
            return null;
        }
        if (cCharAt == 'm') {
            return cCharAt2 == 's' ? DurationUnit.MILLISECONDS : DurationUnit.MINUTES;
        }
        if (cCharAt == 'n' && cCharAt2 == 's') {
            return DurationUnit.NANOSECONDS;
        }
        return null;
    }

    private static final DurationUnit isoDurationUnitByShortNameOrNull(String str, int i) {
        char cCharAt = str.charAt(i);
        if (cCharAt == 'D') {
            return DurationUnit.DAYS;
        }
        if (cCharAt == 'H') {
            return DurationUnit.HOURS;
        }
        if (cCharAt == 'M') {
            return DurationUnit.MINUTES;
        }
        if (cCharAt != 'S') {
            return null;
        }
        return DurationUnit.SECONDS;
    }

    private static final double getFractionMultiplier(DurationUnit durationUnit) {
        switch (WhenMappings.$EnumSwitchMapping$0[durationUnit.ordinal()]) {
            case 1:
                return 1.0E-12d;
            case 2:
                return 1.0E-15d;
            case 3:
                return 1.0E-9d;
            case 4:
                return 1.0E-6d;
            case 5:
                return 6.0E-5d;
            case 6:
                return 0.0036d;
            case 7:
                return 0.0864d;
            default:
                throw new IllegalStateException(("Unknown unit: " + durationUnit).toString());
        }
    }

    private static final long getFallbackFractionMultiplier(DurationUnit durationUnit) {
        int i = WhenMappings.$EnumSwitchMapping$0[durationUnit.ordinal()];
        if (i == 5) {
            return 60000000000L;
        }
        if (i == 6) {
            return 3600000000000L;
        }
        if (i == 7) {
            return 86400000000000L;
        }
        throw new IllegalStateException(("Invalid unit: " + durationUnit + " for fallback fraction multiplier").toString());
    }

    private static final int getShortNameLength(DurationUnit durationUnit) {
        int i = WhenMappings.$EnumSwitchMapping$0[durationUnit.ordinal()];
        return (i == 1 || i == 2 || i == 3) ? 2 : 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long nanosToMillis(long j) {
        return j / ((long) NANOS_IN_MILLIS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long durationOfNanos(long j) {
        return Duration.INSTANCE.m1896fromRawValueUwyO8pc$kotlin_stdlib(j << 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long durationOfMillis(long j) {
        return Duration.INSTANCE.m1896fromRawValueUwyO8pc$kotlin_stdlib((j << 1) + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long durationOf(long j, int i) {
        return Duration.INSTANCE.m1896fromRawValueUwyO8pc$kotlin_stdlib((j << 1) + ((long) i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long durationOfNanosNormalized(long j) {
        boolean z = false;
        if (-4611686018426999999L <= j && j < 4611686018427000000L) {
            z = true;
        }
        if (z) {
            return durationOfNanos(j);
        }
        return durationOfMillis(nanosToMillis(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long durationOfMillisNormalized(long j) {
        boolean z = false;
        if (-4611686018426L <= j && j < 4611686018427L) {
            z = true;
        }
        if (z) {
            return durationOfNanos(millisToNanos(j));
        }
        return durationOfMillis(RangesKt.coerceIn(j, -4611686018427387903L, MAX_MILLIS));
    }
}
