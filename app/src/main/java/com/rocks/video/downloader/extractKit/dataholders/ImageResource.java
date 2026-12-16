package com.rocks.video.downloader.extractKit.dataholders;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u000bR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0013\u0010\u001b\"\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/rocks/video/downloader/extractKit/dataholders/ImageResource;", "", "", "url", "mimeType", "resolution", "", "size", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getMimeType", "c", "getResolution", "d", "J", "()J", "(J)V", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ImageResource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f76828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f76829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f76830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f76831d;

    public ImageResource(String r3, String r4, String r5, long r6) {
        Intrinsics.h(r3, "url");
        Intrinsics.h(r4, "mimeType");
        Intrinsics.h(r5, "resolution");
        this.f76828a = r3;
        this.f76829b = r4;
        this.f76830c = r5;
        this.f76831d = r6;
    }

    public final long a() {
        return this.f76831d;
    }

    public final String b() {
        return this.f76828a;
    }

    public final void c(long r3) {
        this.f76831d = r3;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof ImageResource) == true) goto L8;
        return false;
    L8:
        ImageResource r9 = (ImageResource) r8;
        if (Intrinsics.c(this.f76828a, r9.f76828a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f76829b, r9.f76829b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f76830c, r9.f76830c) == true) goto L18;
        return false;
    L18:
        if (this.f76831d == r9.f76831d) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((this.f76828a.hashCode() * 31) + this.f76829b.hashCode()) * 31) + this.f76830c.hashCode()) * 31) + Long.hashCode(this.f76831d);
    }

    public String toString() {
        return "ImageResource(url=" + this.f76828a + ", mimeType=" + this.f76829b + ", resolution=" + this.f76830c + ", size=" + this.f76831d + ")";
    }

    public /* synthetic */ ImageResource(String r7, String r8, String r9, long r10, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 2) == 0) goto L5;
        r8 = "image/jpeg";
    L5:
        String r3 = r8;
        if ((r12 & 4) == 0) goto L8;
        r9 = "--";
    L8:
        String r4 = r9;
        if ((r12 & 8) == 0) goto L11;
        r10 = 0;
    L11:
        this(r7, r3, r4, r10);
    }
}
