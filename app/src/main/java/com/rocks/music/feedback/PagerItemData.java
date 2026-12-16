package com.rocks.music.feedback;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\fR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/rocks/music/feedback/PagerItemData;", "", "", "title", "", "img", "info", "", "isSelected", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "d", "Z", "()Z", "e", "(Z)V", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PagerItemData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f63041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f63042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f63043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f63044d;

    public PagerItemData(String r3, int r4, String r5, boolean r6) {
        Intrinsics.h(r3, "title");
        Intrinsics.h(r5, "info");
        this.f63041a = r3;
        this.f63042b = r4;
        this.f63043c = r5;
        this.f63044d = r6;
    }

    public final int a() {
        return this.f63042b;
    }

    public final String b() {
        return this.f63043c;
    }

    public final String c() {
        return this.f63041a;
    }

    public final boolean d() {
        return this.f63044d;
    }

    public final void e(boolean r3) {
        this.f63044d = r3;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof PagerItemData) == true) goto L8;
        return false;
    L8:
        PagerItemData r6 = (PagerItemData) r5;
        if (Intrinsics.c(this.f63041a, r6.f63041a) == true) goto L12;
        return false;
    L12:
        if (this.f63042b == r6.f63042b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f63043c, r6.f63043c) == true) goto L18;
        return false;
    L18:
        if (this.f63044d == r6.f63044d) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((this.f63041a.hashCode() * 31) + Integer.hashCode(this.f63042b)) * 31) + this.f63043c.hashCode()) * 31) + Boolean.hashCode(this.f63044d);
    }

    public String toString() {
        return "PagerItemData(title=" + this.f63041a + ", img=" + this.f63042b + ", info=" + this.f63043c + ", isSelected=" + this.f63044d + ")";
    }
}
