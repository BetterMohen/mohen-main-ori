package org.mozilla.thirdparty.com.google.android.exoplayer2.source.hls.playlist;

import org.mozilla.thirdparty.com.google.android.exoplayer2.upstream.ParsingLoadable;

/* JADX INFO: loaded from: classes3.dex */
public interface HlsPlaylistParserFactory {
    ParsingLoadable.Parser<HlsPlaylist> createPlaylistParser();

    ParsingLoadable.Parser<HlsPlaylist> createPlaylistParser(HlsMasterPlaylist hlsMasterPlaylist);
}
