package com.rocks.music.myactivity;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u000fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0018\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001a\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/rocks/music/myactivity/AvatarItem;", "", "", "key", "", "drawableRes", "imagePath", "", "isCustom", "presetIndex", "<init>", "(Ljava/lang/String;ILjava/lang/String;ZI)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "f", "(Ljava/lang/String;)V", "d", "Z", "e", "()Z", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AvatarItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f65945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f65946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f65947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f65948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f65949e;

    public AvatarItem(String r3, int r4, String r5, boolean r6, int r7) {
        Intrinsics.h(r3, "key");
        this.f65945a = r3;
        this.f65946b = r4;
        this.f65947c = r5;
        this.f65948d = r6;
        this.f65949e = r7;
    }

    public final int a() {
        return this.f65946b;
    }

    public final String b() {
        return this.f65947c;
    }

    public final String c() {
        return this.f65945a;
    }

    public final int d() {
        return this.f65949e;
    }

    public final boolean e() {
        return this.f65948d;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AvatarItem) == true) goto L8;
        return false;
    L8:
        AvatarItem r6 = (AvatarItem) r5;
        if (Intrinsics.c(this.f65945a, r6.f65945a) == true) goto L12;
        return false;
    L12:
        if (this.f65946b == r6.f65946b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f65947c, r6.f65947c) == true) goto L18;
        return false;
    L18:
        if (this.f65948d == r6.f65948d) goto L21;
        return false;
    L21:
        if (this.f65949e == r6.f65949e) goto L23;
        return false;
    L23:
        return true;
    }

    public final void f(String r3) {
        this.f65947c = r3;
    }

    public int hashCode() {
        int r3 = ((this.f65945a.hashCode() * 31) + Integer.hashCode(this.f65946b)) * 31;
        String r4 = this.f65947c;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return ((((r3 + r5) * 31) + Boolean.hashCode(this.f65948d)) * 31) + Integer.hashCode(this.f65949e);
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public String toString() {
        return "AvatarItem(key=" + this.f65945a + ", drawableRes=" + this.f65946b + ", imagePath=" + this.f65947c + ", isCustom=" + this.f65948d + ", presetIndex=" + this.f65949e + ")";
    }

    public /* synthetic */ AvatarItem(String r3, int r4, String r5, boolean r6, int r7, int r8, DefaultConstructorMarker r9) {
        if ((r8 & 2) == 0) goto L6;
        r4 = 0;
    L6:
        if ((r8 & 4) == 0) goto L9;
        r5 = null;
    L9:
        if ((r8 & 8) == 0) goto L12;
        r6 = false;
    L12:
        if ((r8 & 16) == 0) goto L14;
        r7 = -1;
    L14:
        int r10 = r7;
        boolean r11 = r6;
        this(r3, r4, r5, r11, r10);
    }
}
