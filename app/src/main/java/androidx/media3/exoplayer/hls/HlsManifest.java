package androidx.media3.exoplayer.hls;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class HlsManifest {
    public final HlsMediaPlaylist mediaPlaylist;
    public final HlsMultivariantPlaylist multivariantPlaylist;

    HlsManifest(HlsMultivariantPlaylist r3, HlsMediaPlaylist r4) {
        this.multivariantPlaylist = r3;
        this.mediaPlaylist = r4;
    }
}
