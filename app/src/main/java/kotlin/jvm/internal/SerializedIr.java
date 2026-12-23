package kotlin.jvm.internal;

import com.itextpdf.text.html.HtmlTags;
import com.mohen.edu.main.action.SysInfo;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;

/* JADX INFO: compiled from: SerializedIr.kt */
/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.TYPE})
@Metadata(m95d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0016\bF\u0012\u0012\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003B\u0002\b\fR)\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0007X\u0086\u0084\bz\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0005¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006Ê\u0001\u000e\b\n\u0012\n\b\u000b\u0012\u0006\b\n0\f8\rÊ\u0001\u0012\b\u000e\u0012\u000e\b\u000f\u0012\n\b\fJ\u0006\b\n0\u00108\u0011Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014¨\u0006\t"}, m96d2 = {"Lkotlin/jvm/internal/SerializedIr;", "", "bytes", "", "", HtmlTags.f216B, "()[Ljava/lang/String;", "Lkotlin/jvm/JvmName;", "name", "kotlin-stdlib", "Lkotlin/annotation/Retention;", "value", "Lkotlin/annotation/AnnotationRetention;", "BINARY", "Lkotlin/annotation/Target;", "allowedTargets", "Lkotlin/annotation/AnnotationTarget;", "CLASS", "Lkotlin/SinceKotlin;", SysInfo._NAME_LAUNCHER_VERSION, "1.6"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.CLASS})
@Retention(RetentionPolicy.CLASS)
@kotlin.annotation.Retention(AnnotationRetention.BINARY)
public @interface SerializedIr {
    /* JADX INFO: renamed from: b */
    String[] m123b() default {};
}
