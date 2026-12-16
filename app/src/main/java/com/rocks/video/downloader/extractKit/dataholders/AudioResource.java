package com.rocks.video.downloader.extractKit.dataholders;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019\"\u0004\b\u0017\u0010\u001aR$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/rocks/video/downloader/extractKit/dataholders/AudioResource;", "", "", "url", "mimeType", "", "size", IjkMediaMeta.IJKM_KEY_BITRATE, "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getMimeType", "c", "J", "()J", "(J)V", "d", "Ljava/lang/Long;", "getBitrate", "()Ljava/lang/Long;", "setBitrate", "(Ljava/lang/Long;)V", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioResource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f76824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f76825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f76826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Long f76827d;

    public AudioResource(String r3, String r4, long r5, Long r6) {
        Intrinsics.h(r3, "url");
        Intrinsics.h(r4, "mimeType");
        this.f76824a = r3;
        this.f76825b = r4;
        this.f76826c = r5;
        this.f76827d = r6;
    }

    public final long a() {
        return this.f76826c;
    }

    public final String b() {
        return this.f76824a;
    }

    public final void c(long r3) {
        this.f76826c = r3;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof AudioResource) == true) goto L8;
        return false;
    L8:
        AudioResource r9 = (AudioResource) r8;
        if (Intrinsics.c(this.f76824a, r9.f76824a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f76825b, r9.f76825b) == true) goto L15;
        return false;
    L15:
        if (this.f76826c == r9.f76826c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f76827d, r9.f76827d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        int r3 = ((((this.f76824a.hashCode() * 31) + this.f76825b.hashCode()) * 31) + Long.hashCode(this.f76826c)) * 31;
        Long r4 = this.f76827d;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return r3 + r5;
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public String toString() {
        return "AudioResource(url=" + this.f76824a + ", mimeType=" + this.f76825b + ", size=" + this.f76826c + ", bitrate=" + this.f76827d + ")";
    }

    public /* synthetic */ AudioResource(String r7, String r8, long r9, Long r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 4) == 0) goto L5;
        r9 = 0;
    L5:
        long r3 = r9;
        if ((r12 & 8) == 0) goto L8;
        r11 = null;
    L8:
        this(r7, r8, r3, r11);
    }
}
