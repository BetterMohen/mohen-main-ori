package kotlin;

import com.mohen.edu.main.net.NetConfig;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: KotlinVersion.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m95d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\t\bB¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u0005H\u0087\u0080\u0004b\u0002\b\u0006¨\u0006\u0007"}, m96d2 = {"Lkotlin/KotlinVersionCurrentValue;", "", "<init>", "()V", NetConfig.MODULE_FILE_MODE_KEY, "Lkotlin/KotlinVersion;", "Lkotlin/jvm/JvmStatic;", "kotlin-stdlib"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
final class KotlinVersionCurrentValue {
    public static final KotlinVersionCurrentValue INSTANCE = new KotlinVersionCurrentValue();

    private KotlinVersionCurrentValue() {
    }

    @JvmStatic
    public static final KotlinVersion get() {
        return new KotlinVersion(2, 4, 0);
    }
}
