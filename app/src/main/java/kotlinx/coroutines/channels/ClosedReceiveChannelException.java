package kotlinx.coroutines.channels;

import com.mohen.edu.main.response.JSONDataFlag;
import java.util.NoSuchElementException;
import kotlin.Metadata;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m95d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0002j\u0002`\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m96d2 = {"Lkotlinx/coroutines/channels/ClosedReceiveChannelException;", "Lkotlin/NoSuchElementException;", "Ljava/util/NoSuchElementException;", JSONDataFlag.JSON_FLAG_MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "kotlinx-coroutines-core"}, m97k = 1, m98mv = {2, 0, 0}, m100xi = 48)
public final class ClosedReceiveChannelException extends NoSuchElementException {
    public ClosedReceiveChannelException(String str) {
        super(str);
    }
}
