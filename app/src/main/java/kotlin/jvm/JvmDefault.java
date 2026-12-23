package kotlin.jvm;

import com.mohen.edu.main.action.SysInfo;
import com.mohen.edu.main.response.JSONDataFlag;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.annotation.AnnotationTarget;

/* JADX INFO: compiled from: JvmDefault.kt */
/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.METHOD})
@Metadata(m95d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0002\bFÊ\u0001\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005Ê\u0001\u001a\b\u0006\u0012\u0016\b\u0007\u0012\u0012\b\fJ\u0006\b\n0\b8\tJ\u0006\b\n0\b8\nÊ\u0001\u0018\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\n\b\u000e\u0012\u0006\b\n0\u000f8\u0010¨\u0006\u0002"}, m96d2 = {"Lkotlin/jvm/JvmDefault;", "", "kotlin-stdlib", "Lkotlin/SinceKotlin;", SysInfo._NAME_LAUNCHER_VERSION, "1.2", "Lkotlin/annotation/Target;", "allowedTargets", "Lkotlin/annotation/AnnotationTarget;", "FUNCTION", "PROPERTY", "Lkotlin/Deprecated;", JSONDataFlag.JSON_FLAG_MESSAGE, "Switch to new -jvm-default modes: `enable` or `no-compatibility`", "level", "Lkotlin/DeprecationLevel;", "HIDDEN"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "Switch to new -jvm-default modes: `enable` or `no-compatibility`")
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.FUNCTION, AnnotationTarget.PROPERTY})
@Retention(RetentionPolicy.RUNTIME)
public @interface JvmDefault {
}
