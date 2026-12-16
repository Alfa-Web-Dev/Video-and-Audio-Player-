package com.example.asd_cleaner.whatsapphub.move;

import android.net.Uri;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJD\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/example/asd_cleaner/whatsapphub/move/MediaFolder;", "", "", "name", "relativePath", "absolutePath", "", "itemCount", "Landroid/net/Uri;", "thumbnailUri", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILandroid/net/Uri;)V", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILandroid/net/Uri;)Lcom/example/asd_cleaner/whatsapphub/move/MediaFolder;", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "c", "d", "I", "Landroid/net/Uri;", "g", "()Landroid/net/Uri;", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaFolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f27705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f27706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f27707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f27708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Uri f27709e;

    public MediaFolder(String r3, String r4, String r5, int r6, Uri r7) {
        Intrinsics.h(r3, "name");
        Intrinsics.h(r4, "relativePath");
        Intrinsics.h(r5, "absolutePath");
        this.f27705a = r3;
        this.f27706b = r4;
        this.f27707c = r5;
        this.f27708d = r6;
        this.f27709e = r7;
    }

    public static /* synthetic */ MediaFolder b(MediaFolder r3, String r4, String r5, String r6, int r7, Uri r8, int r9, Object r10) {
        if ((r9 & 1) == 0) goto L6;
        r4 = r3.f27705a;
    L6:
        if ((r9 & 2) == 0) goto L9;
        r5 = r3.f27706b;
    L9:
        if ((r9 & 4) == 0) goto L12;
        r6 = r3.f27707c;
    L12:
        if ((r9 & 8) == 0) goto L15;
        r7 = r3.f27708d;
    L15:
        if ((r9 & 16) == 0) goto L17;
        r8 = r3.f27709e;
    L17:
        int r11 = r7;
        Uri r12 = r8;
        String r13 = r6;
        String r14 = r4;
        return r3.a(r14, r5, r13, r11, r12);
    }

    public final MediaFolder a(String r8, String r9, String r10, int r11, Uri r12) {
        Intrinsics.h(r8, "name");
        Intrinsics.h(r9, "relativePath");
        Intrinsics.h(r10, "absolutePath");
        return new MediaFolder(r8, r9, r10, r11, r12);
    }

    public final String c() {
        return this.f27707c;
    }

    public final int d() {
        return this.f27708d;
    }

    public final String e() {
        return this.f27705a;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof MediaFolder) == true) goto L8;
        return false;
    L8:
        MediaFolder r6 = (MediaFolder) r5;
        if (Intrinsics.c(this.f27705a, r6.f27705a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f27706b, r6.f27706b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f27707c, r6.f27707c) == true) goto L18;
        return false;
    L18:
        if (this.f27708d == r6.f27708d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f27709e, r6.f27709e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public final String f() {
        return this.f27706b;
    }

    public final Uri g() {
        return this.f27709e;
    }

    public int hashCode() {
        int r3 = ((((((this.f27705a.hashCode() * 31) + this.f27706b.hashCode()) * 31) + this.f27707c.hashCode()) * 31) + Integer.hashCode(this.f27708d)) * 31;
        Uri r4 = this.f27709e;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return r3 + r5;
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public String toString() {
        return "MediaFolder(name=" + this.f27705a + ", relativePath=" + this.f27706b + ", absolutePath=" + this.f27707c + ", itemCount=" + this.f27708d + ", thumbnailUri=" + this.f27709e + ")";
    }
}
