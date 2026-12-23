package kotlin.time;

import com.mohen.edu.main.action.SysInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.mozilla.thirdparty.com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: compiled from: Clocks.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m95d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aI\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\u0080\u0004b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\bb\u0010\b\t\u0012\f\b\n\u0012\b\b\fJ\u0004\b\t0\u000bb\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0005¢\u0006\u0002\b\u0005¨\u0006\u000e"}, m96d2 = {"asClock", "Lkotlin/time/Clock;", "Lkotlin/time/TimeSource;", TtmlNode.ATTR_TTS_ORIGIN, "Lkotlin/time/Instant;", "fromTimeSource", "Lkotlin/SinceKotlin;", SysInfo._NAME_LAUNCHER_VERSION, "2.3", "Lkotlin/WasExperimental;", "markerClass", "Lkotlin/time/ExperimentalTime;", "Lkotlin/jvm/JvmName;", "name", "kotlin-stdlib"}, m97k = 2, m98mv = {2, 4, 0}, m100xi = 48)
public final class ClocksKt {
    public static final Clock fromTimeSource(final TimeSource timeSource, final Instant origin) {
        Intrinsics.checkNotNullParameter(timeSource, "<this>");
        Intrinsics.checkNotNullParameter(origin, "origin");
        return new Clock(timeSource, origin) { // from class: kotlin.time.ClocksKt$asClock$1
            final /* synthetic */ Instant $origin;
            private final TimeMark startMark;

            {
                this.$origin = origin;
                this.startMark = timeSource.markNow();
            }

            @Override // kotlin.time.Clock
            public Instant now() {
                return this.$origin.m1910plusLRDsOJo(this.startMark.mo1792elapsedNowUwyO8pc());
            }
        };
    }
}
