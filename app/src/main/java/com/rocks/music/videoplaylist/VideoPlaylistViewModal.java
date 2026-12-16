package com.rocks.music.videoplaylist;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\b\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\b\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u000bJ\u001f\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00132\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00132\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00132\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\bH\u0016¢\u0006\u0004\b\u001a\u0010\u0015J\u001f\u0010\u001d\u001a\u00020\u00132\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\bH\u0016¢\u0006\u0004\b\u001d\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010\u0006R$\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R$\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\b\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010$R$\u0010\u0016\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\b\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010$R$\u0010&\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010$R0\u0010\u001c\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\b\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010$\u001a\u0004\b(\u0010\u000b\"\u0004\b)\u0010*R$\u00101\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/rocks/music/videoplaylist/VideoPlaylistViewModal;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/rocks/music/videoplaylist/VideoPlaylistDataRepo$PlaylistDataCallBack;", "Landroid/app/Application;", "aplication", "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/rocks/music/videoplaylist/PlaylistDbModel;", "u", "()Landroidx/lifecycle/MutableLiveData;", "", "playListName", "Lcom/malmstein/fenster/model/VideoFileInfo;", "w", "(Ljava/lang/String;)Landroidx/lifecycle/MutableLiveData;", "t", "playlistDbModels", "", "o", "(Ljava/util/List;)V", "videoList", "e", CmcdData.STREAM_TYPE_LIVE, "favList", "g", "", "videoCount", "c", "a", "Landroid/app/Application;", "getAplication", "()Landroid/app/Application;", "setAplication", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/lifecycle/MutableLiveData;", "d", "videoListDB", "f", "v", "setVideoCount", "(Landroidx/lifecycle/MutableLiveData;)V", "Lcom/rocks/music/videoplaylist/VideoPlaylistDataRepo;", "Lcom/rocks/music/videoplaylist/VideoPlaylistDataRepo;", "getRepo", "()Lcom/rocks/music/videoplaylist/VideoPlaylistDataRepo;", "setRepo", "(Lcom/rocks/music/videoplaylist/VideoPlaylistDataRepo;)V", "repo", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VideoPlaylistViewModal extends AndroidViewModel implements VideoPlaylistDataRepo.PlaylistDataCallBack {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Application f71584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MutableLiveData f71585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MutableLiveData f71586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MutableLiveData f71587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MutableLiveData f71588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MutableLiveData f71589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private VideoPlaylistDataRepo f71590g;

    public VideoPlaylistViewModal(@NotNull Application r3) {
        Intrinsics.h(r3, "aplication");
        super(r3);
        this.f71584a = r3;
        this.f71589f = new MutableLiveData();
        this.f71590g = new VideoPlaylistDataRepo(this.f71584a, this);
    }

    @Override // com.rocks.music.videoplaylist.VideoPlaylistDataRepo.PlaylistDataCallBack
    public void c(List r3) {
        MutableLiveData r4 = this.f71589f;
        if (r4 == null) goto L6;
        r4.setValue(r3);
        return;
    }

    @Override // com.rocks.music.videoplaylist.VideoPlaylistDataRepo.PlaylistDataCallBack
    public void e(List r3) {
        MutableLiveData r4 = this.f71587d;
        if (r4 == null) goto L6;
        r4.setValue(r3);
        return;
    }

    @Override // com.rocks.music.videoplaylist.VideoPlaylistDataRepo.PlaylistDataCallBack
    public void g(List r3) {
        MutableLiveData r4 = this.f71586c;
        if (r4 == null) goto L6;
        r4.setValue(r3);
        return;
    }

    @Override // com.rocks.music.videoplaylist.VideoPlaylistDataRepo.PlaylistDataCallBack
    public void l(List r3) {
        MutableLiveData r4 = this.f71588e;
        if (r4 == null) goto L6;
        r4.setValue(r3);
        return;
    }

    @Override // com.rocks.music.videoplaylist.VideoPlaylistDataRepo.PlaylistDataCallBack
    public void o(List r3) {
        MutableLiveData r4 = this.f71585b;
        if (r4 == null) goto L6;
        r4.setValue(r3);
        return;
    }

    public final MutableLiveData t() {
        this.f71586c = new MutableLiveData();
        VideoPlaylistDataRepo r3 = this.f71590g;
        if (r3 == null) goto L6;
        r3.c();
    L6:
        return this.f71586c;
    }

    public final MutableLiveData u() {
        if (this.f71585b != null) goto L5;
        this.f71585b = new MutableLiveData();
    L5:
        VideoPlaylistDataRepo r3 = this.f71590g;
        if (r3 == null) goto L9;
        r3.e();
    L9:
        return this.f71585b;
    }

    public final MutableLiveData v() {
        return this.f71589f;
    }

    public final MutableLiveData w(String r3) {
        Intrinsics.h(r3, "playListName");
        this.f71587d = new MutableLiveData();
        VideoPlaylistDataRepo r4 = this.f71590g;
        if (r4 == null) goto L6;
        r4.g(r3);
    L6:
        return this.f71587d;
    }
}
