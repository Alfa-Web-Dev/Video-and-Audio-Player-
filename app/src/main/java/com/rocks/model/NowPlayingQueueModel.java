package com.rocks.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\r\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\fR\u0016\u0010\u0017\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/rocks/model/NowPlayingQueueModel;", "", "<init>", "()V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "Ljava/lang/String;", "songsname", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "postion", "", "c", "[J", "songList", "d", "seekPos", "", "e", "I", "repeatMode", "f", "shuffleMode", "g", "songId", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NowPlayingQueueModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f61121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f61122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f61123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f61124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f61125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f61126f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f61127g;

    public NowPlayingQueueModel() {
    }

    public String toString() {
        String r3 = this.f61121a;
        long r4 = this.f61122b;
        String r5 = Arrays.toString(this.f61123c);
        Intrinsics.g(r5, "toString(...)");
        return "NowPlayingQueueModel{songsname='" + r3 + "', Postion=" + r4 + ", songList=" + r5 + ", seekPos=" + this.f61124d + ", repeatMode=" + this.f61125e + ", shuffleMode=" + this.f61126f + "}";
    }
}
