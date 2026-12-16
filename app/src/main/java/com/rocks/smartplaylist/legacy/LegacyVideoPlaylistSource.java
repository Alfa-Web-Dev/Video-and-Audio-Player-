package com.rocks.smartplaylist.legacy;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H&¢\u0006\u0004\b\u000b\u0010\u0005J\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\rH&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0006H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H&¢\u0006\u0004\b\u001b\u0010\u0017J/\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u00062\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H&¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/rocks/smartplaylist/legacy/LegacyVideoPlaylistSource;", "", "", "Lcom/rocks/smartplaylist/legacy/LegacyPlaylist;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/List;", "", "playlistName", "Lcom/rocks/smartplaylist/legacy/LegacyMediaItem;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Ljava/util/List;", "g", "filePath", "", "isFavorite", "(Ljava/lang/String;)Z", "favorite", "", "d", "(Ljava/lang/String;Z)V", "oldName", "newName", "c", "(Ljava/lang/String;Ljava/lang/String;)V", "name", "a", "(Ljava/lang/String;)V", "e", "coverPath", "items", "f", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "smart_playlist_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface LegacyVideoPlaylistSource {
    void a(String r3);

    List b();

    void c(String r3, String r4);

    void d(String r3, boolean r4);

    void e(String r3, String r4);

    void f(String r3, String r4, List r5);

    List g();

    List h(String r3);

    boolean isFavorite(String r3);
}
