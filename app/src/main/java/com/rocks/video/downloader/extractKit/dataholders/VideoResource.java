package com.rocks.video.downloader.extractKit.dataholders;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\rR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/rocks/video/downloader/extractKit/dataholders/VideoResource;", "", "", "url", "mimeType", "quality", "", "size", "", "hasAudio", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZ)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getMimeType", "d", "(Ljava/lang/String;)V", "J", "()J", "e", "(J)V", "Z", "getHasAudio", "()Z", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VideoResource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f76832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f76833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f76834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f76835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f76836e;

    public VideoResource(String r3, String r4, String r5, long r6, boolean r7) {
        Intrinsics.h(r3, "url");
        Intrinsics.h(r4, "mimeType");
        Intrinsics.h(r5, "quality");
        this.f76832a = r3;
        this.f76833b = r4;
        this.f76834c = r5;
        this.f76835d = r6;
        this.f76836e = r7;
    }

    public final String a() {
        return this.f76834c;
    }

    public final long b() {
        return this.f76835d;
    }

    public final String c() {
        return this.f76832a;
    }

    public final void d(String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f76834c = r3;
    }

    public final void e(long r3) {
        this.f76835d = r3;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof VideoResource) == true) goto L8;
        return false;
    L8:
        VideoResource r9 = (VideoResource) r8;
        if (Intrinsics.c(this.f76832a, r9.f76832a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f76833b, r9.f76833b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f76834c, r9.f76834c) == true) goto L18;
        return false;
    L18:
        if (this.f76835d == r9.f76835d) goto L21;
        return false;
    L21:
        if (this.f76836e == r9.f76836e) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        return (((((((this.f76832a.hashCode() * 31) + this.f76833b.hashCode()) * 31) + this.f76834c.hashCode()) * 31) + Long.hashCode(this.f76835d)) * 31) + Boolean.hashCode(this.f76836e);
    }

    public String toString() {
        return "VideoResource(url=" + this.f76832a + ", mimeType=" + this.f76833b + ", quality=" + this.f76834c + ", size=" + this.f76835d + ", hasAudio=" + this.f76836e + ")";
    }

    public /* synthetic */ VideoResource(String r8, String r9, String r10, long r11, boolean r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 4) == 0) goto L5;
        r10 = "N/A";
    L5:
        String r3 = r10;
        if ((r14 & 8) == 0) goto L8;
        r11 = 0;
    L8:
        long r4 = r11;
        if ((r14 & 16) == 0) goto L11;
        r13 = true;
    L11:
        this(r8, r9, r3, r4, r13);
    }
}
