package kotlin.time;

import com.mohen.edu.main.note.NoteItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Duration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m95d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0019\bB\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007Jw\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2K\u0010\u000f\u001aG\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u0010H\u0086\u0088\u0004ø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0003 \u0001R\u000f\u0010\u0002\u001a\u00020\u0003X\u0082\u0084\b¢\u0006\u0002\n\u0000R\u000f\u0010\u0004\u001a\u00020\u0005X\u0082\u0084\b¢\u0006\u0002\n\u0000R\u000f\u0010\b\u001a\u00020\u0003X\u0082\u0084\b¢\u0006\u0002\n\u0000R\u000f\u0010\t\u001a\u00020\u0003X\u0082\u0084\b¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0018"}, m96d2 = {"Lkotlin/time/LongParser;", "", "overflowLimit", "", "allowSign", "", "<init>", "(JZ)V", "overflowThreshold", "lastDigitMax", "parse", "value", "", "startIndex", "", "callback", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "endIndex", "sign", "hasOverflow", "", "Companion", "kotlin-stdlib"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
public final class LongParser {
    private final boolean allowSign;
    private final long lastDigitMax;
    private final long overflowLimit;
    private final long overflowThreshold;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final LongParser iso = new LongParser(DurationKt.MAX_MILLIS, true);

    /* JADX INFO: renamed from: default, reason: not valid java name */
    private static final LongParser f1889default = new LongParser(Long.MAX_VALUE, false);

    private LongParser(long j, boolean z) {
        this.overflowLimit = j;
        this.allowSign = z;
        long j2 = 10;
        this.overflowThreshold = j / j2;
        this.lastDigitMax = j % j2;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final long parse(java.lang.String r13, int r14, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Boolean, kotlin.Unit> r15) {
        /*
            r12 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            boolean r0 = access$getAllowSign$p(r12)
            r1 = 1
            if (r0 == 0) goto L22
            char r0 = r13.charAt(r14)
            r2 = 43
            if (r0 == r2) goto L20
            r2 = 45
            if (r0 == r2) goto L1e
            goto L22
        L1e:
            r0 = -1
            goto L37
        L20:
            int r14 = r14 + 1
        L22:
            r0 = r1
        L23:
            int r2 = r13.length()
            r3 = 48
            r4 = 0
            if (r14 >= r2) goto L3a
            char r2 = r13.charAt(r14)
            if (r2 != r3) goto L34
            r2 = r1
            goto L35
        L34:
            r2 = r4
        L35:
            if (r2 == 0) goto L3a
        L37:
            int r14 = r14 + 1
            goto L23
        L3a:
            r5 = 0
        L3c:
            int r2 = r13.length()
            if (r14 >= r2) goto La1
            char r2 = r13.charAt(r14)
            r7 = 58
            if (r3 > r2) goto L4e
            if (r2 >= r7) goto L4e
            r8 = r1
            goto L4f
        L4e:
            r8 = r4
        L4f:
            if (r8 == 0) goto La1
            int r2 = r2 + (-48)
            long r8 = access$getOverflowThreshold$p(r12)
            int r8 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r8 > 0) goto L77
            long r8 = access$getOverflowThreshold$p(r12)
            int r8 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r8 != 0) goto L6d
            long r8 = (long) r2
            long r10 = access$getLastDigitMax$p(r12)
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 <= 0) goto L6d
            goto L77
        L6d:
            r7 = 3
            long r7 = r5 << r7
            long r5 = r5 << r1
            long r7 = r7 + r5
            long r5 = (long) r2
            long r5 = r5 + r7
            int r14 = r14 + 1
            goto L3c
        L77:
            int r2 = r13.length()
            if (r14 >= r2) goto L8d
            char r2 = r13.charAt(r14)
            if (r3 > r2) goto L87
            if (r2 >= r7) goto L87
            r2 = r1
            goto L88
        L87:
            r2 = r4
        L88:
            if (r2 == 0) goto L8d
            int r14 = r14 + 1
            goto L77
        L8d:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r14)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r15.invoke(r13, r14, r0)
            long r13 = access$getOverflowLimit$p(r12)
            return r13
        La1:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r14)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            r15.invoke(r13, r14, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.LongParser.parse(java.lang.String, int, kotlin.jvm.functions.Function3):long");
    }

    /* JADX INFO: compiled from: Duration.kt */
    @Metadata(m95d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\bB¢\u0006\u0004\b\u0002\u0010\u0003R\u0015\u0010\u0004\u001a\u00020\u0005X\u0086\u0084\b¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0015\u0010\b\u001a\u00020\u0005X\u0086\u0084\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, m96d2 = {"Lkotlin/time/LongParser$Companion;", "", "<init>", "()V", "iso", "Lkotlin/time/LongParser;", "getIso", "()Lkotlin/time/LongParser;", NoteItem._NOTE_DEFAULT_NAME, "getDefault", "kotlin-stdlib"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LongParser getIso() {
            return LongParser.iso;
        }

        public final LongParser getDefault() {
            return LongParser.f1889default;
        }
    }
}
