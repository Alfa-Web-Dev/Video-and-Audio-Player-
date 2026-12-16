package com.rocks.music.paid.billingstorage;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Entity;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Entity
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b\u001e\u0010\u000fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001c\u0010\u000f¨\u0006!"}, d2 = {"Lcom/rocks/music/paid/billingstorage/AugmentedSkuDetails;", "", "", "canPurchase", "", "sku", "type", "price", "title", "description", "originalJson", "freeTrial", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "f", "c", CmcdData.STREAMING_FORMAT_HLS, "d", "e", "g", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AugmentedSkuDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f67335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f67336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f67337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f67338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f67339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f67340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f67341g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f67342h;

    public AugmentedSkuDetails(boolean r3, String r4, String r5, String r6, String r7, String r8, String r9, String r10) {
        Intrinsics.h(r4, "sku");
        this.f67335a = r3;
        this.f67336b = r4;
        this.f67337c = r5;
        this.f67338d = r6;
        this.f67339e = r7;
        this.f67340f = r8;
        this.f67341g = r9;
        this.f67342h = r10;
    }

    public final boolean a() {
        return this.f67335a;
    }

    public final String b() {
        return this.f67340f;
    }

    public final String c() {
        return this.f67342h;
    }

    public final String d() {
        return this.f67341g;
    }

    public final String e() {
        return this.f67338d;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AugmentedSkuDetails) == true) goto L8;
        return false;
    L8:
        AugmentedSkuDetails r6 = (AugmentedSkuDetails) r5;
        if (this.f67335a == r6.f67335a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f67336b, r6.f67336b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f67337c, r6.f67337c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f67338d, r6.f67338d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f67339e, r6.f67339e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f67340f, r6.f67340f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f67341g, r6.f67341g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.f67342h, r6.f67342h) == true) goto L32;
        return false;
    L32:
        return true;
    }

    public final String f() {
        return this.f67336b;
    }

    public final String g() {
        return this.f67339e;
    }

    public final String h() {
        return this.f67337c;
    }

    public int hashCode() {
        int r3 = ((Boolean.hashCode(this.f67335a) * 31) + this.f67336b.hashCode()) * 31;
        String r4 = this.f67337c;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.f67338d;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 + r9) * 31;
        String r11 = this.f67339e;
        if (r11 != null) goto L13;
        int r12 = 0;
    L14:
        int r13 = (r10 + r12) * 31;
        String r14 = this.f67340f;
        if (r14 != null) goto L17;
        int r15 = 0;
    L18:
        int r16 = (r13 + r15) * 31;
        String r17 = this.f67341g;
        if (r17 != null) goto L21;
        int r18 = 0;
    L22:
        int r19 = (r16 + r18) * 31;
        String r20 = this.f67342h;
        if (r20 == null) goto L27;
        r5 = r20.hashCode();
    L27:
        return r19 + r5;
    L21:
        r18 = r17.hashCode();
        goto L22
    L17:
        r15 = r14.hashCode();
        goto L18
    L13:
        r12 = r11.hashCode();
        goto L14
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public String toString() {
        return "AugmentedSkuDetails(canPurchase=" + this.f67335a + ", sku=" + this.f67336b + ", type=" + this.f67337c + ", price=" + this.f67338d + ", title=" + this.f67339e + ", description=" + this.f67340f + ", originalJson=" + this.f67341g + ", freeTrial=" + this.f67342h + ")";
    }
}
