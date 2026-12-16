package com.rocks.music.hamburger;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0013\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/rocks/music/hamburger/ExitSheetConfig;", "", "", "title1", "subTitle", "bigImageResId", "actionBtnText", "", "actionType", "<init>", "(IIIILjava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "d", "c", "Ljava/lang/String;", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExitSheetConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f65203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f65204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f65205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f65206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f65207e;

    public ExitSheetConfig(int r3, int r4, int r5, int r6, String r7) {
        Intrinsics.h(r7, "actionType");
        this.f65203a = r3;
        this.f65204b = r4;
        this.f65205c = r5;
        this.f65206d = r6;
        this.f65207e = r7;
    }

    public final int a() {
        return this.f65206d;
    }

    public final String b() {
        return this.f65207e;
    }

    public final int c() {
        return this.f65205c;
    }

    public final int d() {
        return this.f65204b;
    }

    public final int e() {
        return this.f65203a;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ExitSheetConfig) == true) goto L8;
        return false;
    L8:
        ExitSheetConfig r6 = (ExitSheetConfig) r5;
        if (this.f65203a == r6.f65203a) goto L12;
        return false;
    L12:
        if (this.f65204b == r6.f65204b) goto L15;
        return false;
    L15:
        if (this.f65205c == r6.f65205c) goto L18;
        return false;
    L18:
        if (this.f65206d == r6.f65206d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f65207e, r6.f65207e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f65203a) * 31) + Integer.hashCode(this.f65204b)) * 31) + Integer.hashCode(this.f65205c)) * 31) + Integer.hashCode(this.f65206d)) * 31) + this.f65207e.hashCode();
    }

    public String toString() {
        return "ExitSheetConfig(title1=" + this.f65203a + ", subTitle=" + this.f65204b + ", bigImageResId=" + this.f65205c + ", actionBtnText=" + this.f65206d + ", actionType=" + this.f65207e + ")";
    }
}
