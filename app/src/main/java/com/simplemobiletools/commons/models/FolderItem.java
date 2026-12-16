package com.simplemobiletools.commons.models;

import android.graphics.drawable.Drawable;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011\"\u0004\b \u0010!R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0019\u001a\u0004\b\"\u0010\u0013\"\u0004\b#\u0010\u001cR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010$\u001a\u0004\b\u0018\u0010%\"\u0004\b&\u0010'R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b(\u0010\u0013\"\u0004\b)\u0010\u001cR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b\u001d\u0010,\"\u0004\b-\u0010.R\"\u0010\f\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010+\u001a\u0004\b*\u0010,\"\u0004\b0\u0010.R\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001e\u001a\u0004\b/\u0010\u0011\"\u0004\b1\u0010!¨\u00062"}, d2 = {"Lcom/simplemobiletools/commons/models/FolderItem;", "", "", "id", "", "folderName", "folderIcon", "Landroid/graphics/drawable/Drawable;", "backgroundColor", "textColor", "", "ClickCount", "size", "sizeString", "<init>", "(ILjava/lang/String;ILandroid/graphics/drawable/Drawable;IJJLjava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "e", "setId", "(I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "d", "setFolderName", "(Ljava/lang/String;)V", "c", "setFolderIcon", "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", "setBackgroundColor", "(Landroid/graphics/drawable/Drawable;)V", CmcdData.STREAMING_FORMAT_HLS, "setTextColor", "f", "J", "()J", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(J)V", "g", "j", CampaignEx.JSON_KEY_AD_K, "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FolderItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f78821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f78822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f78823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Drawable f78824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f78825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f78826f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f78827g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f78828h;

    public FolderItem(int r3, String r4, int r5, Drawable r6, int r7, long r8, long r9, String r11) {
        Intrinsics.h(r4, "folderName");
        Intrinsics.h(r11, "sizeString");
        this.f78821a = r3;
        this.f78822b = r4;
        this.f78823c = r5;
        this.f78824d = r6;
        this.f78825e = r7;
        this.f78826f = r8;
        this.f78827g = r9;
        this.f78828h = r11;
    }

    public final Drawable a() {
        return this.f78824d;
    }

    public final long b() {
        return this.f78826f;
    }

    public final int c() {
        return this.f78823c;
    }

    public final String d() {
        return this.f78822b;
    }

    public final int e() {
        return this.f78821a;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof FolderItem) == true) goto L8;
        return false;
    L8:
        FolderItem r9 = (FolderItem) r8;
        if (this.f78821a == r9.f78821a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f78822b, r9.f78822b) == true) goto L15;
        return false;
    L15:
        if (this.f78823c == r9.f78823c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f78824d, r9.f78824d) == true) goto L21;
        return false;
    L21:
        if (this.f78825e == r9.f78825e) goto L24;
        return false;
    L24:
        if (this.f78826f == r9.f78826f) goto L27;
        return false;
    L27:
        if (this.f78827g == r9.f78827g) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.f78828h, r9.f78828h) == true) goto L32;
        return false;
    L32:
        return true;
    }

    public final long f() {
        return this.f78827g;
    }

    public final String g() {
        return this.f78828h;
    }

    public final int h() {
        return this.f78825e;
    }

    public int hashCode() {
        int r3 = ((((Integer.hashCode(this.f78821a) * 31) + this.f78822b.hashCode()) * 31) + Integer.hashCode(this.f78823c)) * 31;
        Drawable r4 = this.f78824d;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return ((((((((r3 + r5) * 31) + Integer.hashCode(this.f78825e)) * 31) + Long.hashCode(this.f78826f)) * 31) + Long.hashCode(this.f78827g)) * 31) + this.f78828h.hashCode();
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public final void i(long r3) {
        this.f78826f = r3;
    }

    public final void j(long r3) {
        this.f78827g = r3;
    }

    public final void k(String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f78828h = r3;
    }

    public String toString() {
        return "FolderItem(id=" + this.f78821a + ", folderName=" + this.f78822b + ", folderIcon=" + this.f78823c + ", backgroundColor=" + this.f78824d + ", textColor=" + this.f78825e + ", ClickCount=" + this.f78826f + ", size=" + this.f78827g + ", sizeString=" + this.f78828h + ")";
    }

    public /* synthetic */ FolderItem(int r15, String r16, int r17, Drawable r18, int r19, long r20, long r22, String r24, int r25, DefaultConstructorMarker r26) {
        if ((r25 & 64) == 0) goto L5;
        long r11 = 0;
    L7:
        if ((r25 & 128) == 0) goto L10;
        String r13 = "";
    L11:
        this(r15, r16, r17, r18, r19, r20, r11, r13);
        return;
    L10:
        r13 = r24;
        goto L11
    L5:
        r11 = r22;
        goto L7
    }
}
