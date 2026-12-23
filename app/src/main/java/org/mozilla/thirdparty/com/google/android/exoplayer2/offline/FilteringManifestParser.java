package org.mozilla.thirdparty.com.google.android.exoplayer2.offline;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import org.mozilla.thirdparty.com.google.android.exoplayer2.offline.FilterableManifest;
import org.mozilla.thirdparty.com.google.android.exoplayer2.upstream.ParsingLoadable;

/* JADX INFO: loaded from: classes3.dex */
public final class FilteringManifestParser<T extends FilterableManifest<T>> implements ParsingLoadable.Parser<T> {
    private final ParsingLoadable.Parser<? extends T> parser;
    private final List<StreamKey> streamKeys;

    public FilteringManifestParser(ParsingLoadable.Parser<? extends T> parser, List<StreamKey> list) {
        this.parser = parser;
        this.streamKeys = list;
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
    public T parse(Uri uri, InputStream inputStream) throws IOException {
        T t = this.parser.parse(uri, inputStream);
        List<StreamKey> list = this.streamKeys;
        return (list == null || list.isEmpty()) ? t : (T) t.copy(this.streamKeys);
    }
}
