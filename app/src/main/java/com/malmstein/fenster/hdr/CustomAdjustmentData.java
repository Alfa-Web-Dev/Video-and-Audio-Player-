package com.malmstein.fenster.hdr;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0016R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0016R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0016¨\u0006\u001f"}, d2 = {"Lcom/malmstein/fenster/hdr/CustomAdjustmentData;", "", "", "brightness", "contrast", "saturation", "sharpness", "temperature", "<init>", "(IIIII)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "f", "(I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "g", "c", CmcdData.STREAMING_FORMAT_HLS, "d", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "e", "j", "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomAdjustmentData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f50577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f50578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f50579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f50580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f50581e;

    public CustomAdjustmentData(int r3, int r4, int r5, int r6, int r7) {
        this.f50577a = r3;
        this.f50578b = r4;
        this.f50579c = r5;
        this.f50580d = r6;
        this.f50581e = r7;
    }

    public final int a() {
        return this.f50577a;
    }

    public final int b() {
        return this.f50578b;
    }

    public final int c() {
        return this.f50579c;
    }

    public final int d() {
        return this.f50580d;
    }

    public final int e() {
        return this.f50581e;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof CustomAdjustmentData) == true) goto L8;
        return false;
    L8:
        CustomAdjustmentData r6 = (CustomAdjustmentData) r5;
        if (this.f50577a == r6.f50577a) goto L12;
        return false;
    L12:
        if (this.f50578b == r6.f50578b) goto L15;
        return false;
    L15:
        if (this.f50579c == r6.f50579c) goto L18;
        return false;
    L18:
        if (this.f50580d == r6.f50580d) goto L21;
        return false;
    L21:
        if (this.f50581e == r6.f50581e) goto L23;
        return false;
    L23:
        return true;
    }

    public final void f(int r3) {
        this.f50577a = r3;
    }

    public final void g(int r3) {
        this.f50578b = r3;
    }

    public final void h(int r3) {
        this.f50579c = r3;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f50577a) * 31) + Integer.hashCode(this.f50578b)) * 31) + Integer.hashCode(this.f50579c)) * 31) + Integer.hashCode(this.f50580d)) * 31) + Integer.hashCode(this.f50581e);
    }

    public final void i(int r3) {
        this.f50580d = r3;
    }

    public final void j(int r3) {
        this.f50581e = r3;
    }

    public String toString() {
        return "CustomAdjustmentData(brightness=" + this.f50577a + ", contrast=" + this.f50578b + ", saturation=" + this.f50579c + ", sharpness=" + this.f50580d + ", temperature=" + this.f50581e + ")";
    }

    public /* synthetic */ CustomAdjustmentData(int r3, int r4, int r5, int r6, int r7, int r8, DefaultConstructorMarker r9) {
        if ((r8 & 1) == 0) goto L6;
        r3 = 100;
    L6:
        if ((r8 & 2) == 0) goto L9;
        r4 = 100;
    L9:
        if ((r8 & 4) == 0) goto L12;
        r5 = 100;
    L12:
        if ((r8 & 8) == 0) goto L15;
        r6 = 0;
    L15:
        if ((r8 & 16) == 0) goto L18;
        int r10 = 100;
    L17:
        int r11 = r6;
        int r12 = r5;
        this(r3, r4, r12, r11, r10);
        return;
    L18:
        r10 = r7;
        goto L17
    }
}
