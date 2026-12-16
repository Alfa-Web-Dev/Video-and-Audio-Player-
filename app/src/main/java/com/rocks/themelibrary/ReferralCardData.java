package com.rocks.themelibrary;

import androidx.core.app.FrameMetricsAggregator;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001c\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001d\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001e\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001f\u0010\u0010R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b \u0010\u0010R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b!\u0010\u0010R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\"\u0010\u0010¨\u0006#"}, d2 = {"Lcom/rocks/themelibrary/ReferralCardData;", "", "", "visibilityStatus", "", "imageUrl", "shareUrl", "shareMsg", "appLogoUrl", "appImageUrl", "appHeading", "appSubheading", "appButtonColor", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Z", "Ljava/lang/String;", "f", CmcdData.STREAMING_FORMAT_HLS, "g", "d", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "e", "a", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReferralCardData {

    @SerializedName("app_button_color")
    @Nullable
    private final String appButtonColor;

    @SerializedName("app_heading")
    @Nullable
    private final String appHeading;

    @SerializedName("app_image_url")
    @Nullable
    private final String appImageUrl;

    @SerializedName("app_logo_url")
    @Nullable
    private final String appLogoUrl;

    @SerializedName("app_subheading")
    @Nullable
    private final String appSubheading;

    @SerializedName(CampaignEx.JSON_KEY_IMAGE_URL)
    @Nullable
    private final String imageUrl;

    @SerializedName("share_msg")
    @Nullable
    private final String shareMsg;

    @SerializedName("share_url")
    @Nullable
    private final String shareUrl;

    @SerializedName("visibility_status")
    private final boolean visibilityStatus;

    public ReferralCardData() {
        boolean r3 = false;
        String r4 = null;
        String r5 = null;
        String r6 = null;
        String r7 = null;
        String r8 = null;
        String r9 = null;
        String r10 = null;
        String r11 = null;
        this(r3, r4, r5, r6, r7, r8, r9, r10, r11, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public final String a() {
        return this.appButtonColor;
    }

    public final String b() {
        return this.appHeading;
    }

    public final String c() {
        return this.appImageUrl;
    }

    public final String d() {
        return this.appLogoUrl;
    }

    public final String e() {
        return this.appSubheading;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReferralCardData) == true) goto L8;
        return false;
    L8:
        ReferralCardData r6 = (ReferralCardData) r5;
        if (this.visibilityStatus == r6.visibilityStatus) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.imageUrl, r6.imageUrl) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.shareUrl, r6.shareUrl) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.shareMsg, r6.shareMsg) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.appLogoUrl, r6.appLogoUrl) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.appImageUrl, r6.appImageUrl) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.appHeading, r6.appHeading) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.appSubheading, r6.appSubheading) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.appButtonColor, r6.appButtonColor) == true) goto L35;
        return false;
    L35:
        return true;
    }

    public final String f() {
        return this.imageUrl;
    }

    public final String g() {
        return this.shareMsg;
    }

    public final String h() {
        return this.shareUrl;
    }

    public int hashCode() {
        int r3 = Boolean.hashCode(this.visibilityStatus) * 31;
        String r4 = this.imageUrl;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.shareUrl;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 + r9) * 31;
        String r11 = this.shareMsg;
        if (r11 != null) goto L13;
        int r12 = 0;
    L14:
        int r13 = (r10 + r12) * 31;
        String r14 = this.appLogoUrl;
        if (r14 != null) goto L17;
        int r15 = 0;
    L18:
        int r16 = (r13 + r15) * 31;
        String r17 = this.appImageUrl;
        if (r17 != null) goto L21;
        int r18 = 0;
    L22:
        int r19 = (r16 + r18) * 31;
        String r20 = this.appHeading;
        if (r20 != null) goto L25;
        int r21 = 0;
    L26:
        int r22 = (r19 + r21) * 31;
        String r23 = this.appSubheading;
        if (r23 != null) goto L29;
        int r24 = 0;
    L30:
        int r25 = (r22 + r24) * 31;
        String r26 = this.appButtonColor;
        if (r26 == null) goto L35;
        r5 = r26.hashCode();
    L35:
        return r25 + r5;
    L29:
        r24 = r23.hashCode();
        goto L30
    L25:
        r21 = r20.hashCode();
        goto L26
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

    public final boolean i() {
        return this.visibilityStatus;
    }

    public String toString() {
        return "ReferralCardData(visibilityStatus=" + this.visibilityStatus + ", imageUrl=" + this.imageUrl + ", shareUrl=" + this.shareUrl + ", shareMsg=" + this.shareMsg + ", appLogoUrl=" + this.appLogoUrl + ", appImageUrl=" + this.appImageUrl + ", appHeading=" + this.appHeading + ", appSubheading=" + this.appSubheading + ", appButtonColor=" + this.appButtonColor + ")";
    }

    public ReferralCardData(boolean r3, String r4, String r5, String r6, String r7, String r8, String r9, String r10, String r11) {
        this.visibilityStatus = r3;
        this.imageUrl = r4;
        this.shareUrl = r5;
        this.shareMsg = r6;
        this.appLogoUrl = r7;
        this.appImageUrl = r8;
        this.appHeading = r9;
        this.appSubheading = r10;
        this.appButtonColor = r11;
    }

    public /* synthetic */ ReferralCardData(boolean r3, String r4, String r5, String r6, String r7, String r8, String r9, String r10, String r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 1) == 0) goto L6;
        r3 = true;
    L6:
        if ((r12 & 2) == 0) goto L9;
        r4 = null;
    L9:
        if ((r12 & 4) == 0) goto L12;
        r5 = null;
    L12:
        if ((r12 & 8) == 0) goto L15;
        r6 = null;
    L15:
        if ((r12 & 16) == 0) goto L18;
        r7 = null;
    L18:
        if ((r12 & 32) == 0) goto L21;
        r8 = null;
    L21:
        if ((r12 & 64) == 0) goto L24;
        r9 = null;
    L24:
        if ((r12 & 128) == 0) goto L27;
        r10 = null;
    L27:
        if ((r12 & 256) == 0) goto L29;
        String r14 = null;
    L30:
        this(r3, r4, r5, r6, r7, r8, r9, r10, r14);
        return;
    L29:
        r14 = r11;
        goto L30
    }
}
