package com.rocks.music.videoplaylist;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\nJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\nJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u000eJ\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/rocks/music/videoplaylist/VideoPlaylistDataRepo;", "", "Landroid/content/Context;", "context", "Lcom/rocks/music/videoplaylist/VideoPlaylistDataRepo$PlaylistDataCallBack;", "mCallBack", "<init>", "(Landroid/content/Context;Lcom/rocks/music/videoplaylist/VideoPlaylistDataRepo$PlaylistDataCallBack;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "", "playListName", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)V", "f", "e", "g", "c", "a", "Landroid/content/Context;", "Lcom/rocks/music/videoplaylist/VideoPlaylistDataRepo$PlaylistDataCallBack;", "d", "()Lcom/rocks/music/videoplaylist/VideoPlaylistDataRepo$PlaylistDataCallBack;", "setMCallBack", "(Lcom/rocks/music/videoplaylist/VideoPlaylistDataRepo$PlaylistDataCallBack;)V", "PlaylistDataCallBack", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VideoPlaylistDataRepo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f71566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PlaylistDataCallBack f71567b;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0002H&¢\u0006\u0004\b\n\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H&¢\u0006\u0004\b\u000b\u0010\u0007J\u001f\u0010\r\u001a\u00020\u00052\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0002H&¢\u0006\u0004\b\r\u0010\u0007J\u001f\u0010\u0010\u001a\u00020\u00052\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0002H&¢\u0006\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/rocks/music/videoplaylist/VideoPlaylistDataRepo$PlaylistDataCallBack;", "", "", "Lcom/rocks/music/videoplaylist/PlaylistDbModel;", "playlistDbModels", "", "o", "(Ljava/util/List;)V", "Lcom/malmstein/fenster/model/VideoFileInfo;", "videoList", "e", CmcdData.STREAM_TYPE_LIVE, "favList", "g", "", "videoCount", "c", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface PlaylistDataCallBack {
        void c(List r3);

        void e(List r3);

        void g(List r3);

        void l(List r3);

        void o(List r3);
    }

    public VideoPlaylistDataRepo(Context r3, PlaylistDataCallBack r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "mCallBack");
        this.f71566a = r3;
        this.f71567b = r4;
    }

    public static final /* synthetic */ Context a(VideoPlaylistDataRepo r3) {
        return r3.f71566a;
    }

    private final void b() {
        new VideoPlaylistDataRepo$getFavVideoAsyncTask$1(this).execute();
    }

    private final void f() {
        new VideoPlaylistDataRepo$getPlaylistAsyncTask$1(this).execute();     // Catch: Exception -> L4
        return;
    }

    private final void h(final String r3) {
        new VideoPlaylistDataRepo$getVideoFromPlaylistAsyncTask$1(this, r3).execute();
    }

    public final void c() {
        b();
    }

    public final PlaylistDataCallBack d() {
        return this.f71567b;
    }

    public final void e() {
        f();
    }

    public final void g(String r3) {
        Intrinsics.h(r3, "playListName");
        h(r3);
    }
}
