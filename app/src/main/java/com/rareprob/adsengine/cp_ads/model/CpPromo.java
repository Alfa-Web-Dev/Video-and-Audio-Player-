package com.rareprob.adsengine.cp_ads.model;

import androidx.annotation.ColorInt;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\b\u0001\u0010\r\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u000eHÆ\u0003J\t\u00104\u001a\u00020\u000eHÆ\u0003J\u0081\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0003\u0010\r\u001a\u00020\u000e2\b\b\u0003\u0010\u000f\u001a\u00020\u000eHÆ\u0001J\u0013\u00106\u001a\u00020!2\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\u000eHÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010 \u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b \u0010\"R\u0011\u0010#\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b#\u0010\"R\u0011\u0010$\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b$\u0010\"R\u0011\u0010%\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006:"}, d2 = {"Lcom/rareprob/adsengine/cp_ads/model/CpPromo;", "", "appName", "", "packageName", "layoutType", "appUrl", "iconUrl", "appBannerUrl", "appDetail", "headerTitle", "subHeader", "actionButtonText", "bgColor", "", "actionButtonBgColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getAppName", "()Ljava/lang/String;", "getPackageName", "getLayoutType", "getAppUrl", "getIconUrl", "getAppBannerUrl", "getAppDetail", "getHeaderTitle", "getSubHeader", "getActionButtonText", "getBgColor", "()I", "getActionButtonBgColor", "isLargeLayout", "", "()Z", "isMediumLayout", "isCompactLayout", "resolvedLayoutSize", "Lcom/rareprob/adsengine/cp_ads/model/CpLayoutSize;", "getResolvedLayoutSize", "()Lcom/rareprob/adsengine/cp_ads/model/CpLayoutSize;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "ads-engine_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CpPromo {
    private final int actionButtonBgColor;

    @NotNull
    private final String actionButtonText;

    @NotNull
    private final String appBannerUrl;

    @NotNull
    private final String appDetail;

    @NotNull
    private final String appName;

    @NotNull
    private final String appUrl;
    private final int bgColor;

    @NotNull
    private final String headerTitle;

    @NotNull
    private final String iconUrl;

    @NotNull
    private final String layoutType;

    @NotNull
    private final String packageName;

    @NotNull
    private final String subHeader;

    public CpPromo(@NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8, @NotNull String r9, @NotNull String r10, @NotNull String r11, @NotNull String r12, @ColorInt int r13, @ColorInt int r14) {
        Intrinsics.h(r3, "appName");
        Intrinsics.h(r4, "packageName");
        Intrinsics.h(r5, "layoutType");
        Intrinsics.h(r6, "appUrl");
        Intrinsics.h(r7, "iconUrl");
        Intrinsics.h(r8, "appBannerUrl");
        Intrinsics.h(r9, "appDetail");
        Intrinsics.h(r10, "headerTitle");
        Intrinsics.h(r11, "subHeader");
        Intrinsics.h(r12, "actionButtonText");
        this.appName = r3;
        this.packageName = r4;
        this.layoutType = r5;
        this.appUrl = r6;
        this.iconUrl = r7;
        this.appBannerUrl = r8;
        this.appDetail = r9;
        this.headerTitle = r10;
        this.subHeader = r11;
        this.actionButtonText = r12;
        this.bgColor = r13;
        this.actionButtonBgColor = r14;
    }

    public static /* synthetic */ CpPromo copy$default(CpPromo r3, String r4, String r5, String r6, String r7, String r8, String r9, String r10, String r11, String r12, String r13, int r14, int r15, int r16, Object r17) {
        if ((r16 & 1) == 0) goto L6;
        r4 = r3.appName;
    L6:
        if ((r16 & 2) == 0) goto L9;
        r5 = r3.packageName;
    L9:
        if ((r16 & 4) == 0) goto L12;
        r6 = r3.layoutType;
    L12:
        if ((r16 & 8) == 0) goto L15;
        r7 = r3.appUrl;
    L15:
        if ((r16 & 16) == 0) goto L18;
        r8 = r3.iconUrl;
    L18:
        if ((r16 & 32) == 0) goto L21;
        r9 = r3.appBannerUrl;
    L21:
        if ((r16 & 64) == 0) goto L24;
        r10 = r3.appDetail;
    L24:
        if ((r16 & 128) == 0) goto L27;
        r11 = r3.headerTitle;
    L27:
        if ((r16 & 256) == 0) goto L30;
        r12 = r3.subHeader;
    L30:
        if ((r16 & 512) == 0) goto L33;
        r13 = r3.actionButtonText;
    L33:
        if ((r16 & 1024) == 0) goto L36;
        r14 = r3.bgColor;
    L36:
        if ((r16 & 2048) == 0) goto L38;
        r15 = r3.actionButtonBgColor;
    L38:
        int r18 = r14;
        int r19 = r15;
        String r110 = r12;
        String r111 = r13;
        String r20 = r10;
        String r112 = r11;
        String r21 = r8;
        String r22 = r9;
        String r23 = r6;
        String r24 = r7;
        return r3.copy(r4, r5, r23, r24, r21, r22, r20, r112, r110, r111, r18, r19);
    }

    @NotNull
    public final String component1() {
        return this.appName;
    }

    @NotNull
    public final String component10() {
        return this.actionButtonText;
    }

    public final int component11() {
        return this.bgColor;
    }

    public final int component12() {
        return this.actionButtonBgColor;
    }

    @NotNull
    public final String component2() {
        return this.packageName;
    }

    @NotNull
    public final String component3() {
        return this.layoutType;
    }

    @NotNull
    public final String component4() {
        return this.appUrl;
    }

    @NotNull
    public final String component5() {
        return this.iconUrl;
    }

    @NotNull
    public final String component6() {
        return this.appBannerUrl;
    }

    @NotNull
    public final String component7() {
        return this.appDetail;
    }

    @NotNull
    public final String component8() {
        return this.headerTitle;
    }

    @NotNull
    public final String component9() {
        return this.subHeader;
    }

    @NotNull
    public final CpPromo copy(@NotNull String r15, @NotNull String r16, @NotNull String r17, @NotNull String r18, @NotNull String r19, @NotNull String r20, @NotNull String r21, @NotNull String r22, @NotNull String r23, @NotNull String r24, @ColorInt int r25, @ColorInt int r26) {
        Intrinsics.h(r15, "appName");
        Intrinsics.h(r16, "packageName");
        Intrinsics.h(r17, "layoutType");
        Intrinsics.h(r18, "appUrl");
        Intrinsics.h(r19, "iconUrl");
        Intrinsics.h(r20, "appBannerUrl");
        Intrinsics.h(r21, "appDetail");
        Intrinsics.h(r22, "headerTitle");
        Intrinsics.h(r23, "subHeader");
        Intrinsics.h(r24, "actionButtonText");
        return new CpPromo(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof CpPromo) == true) goto L8;
        return false;
    L8:
        CpPromo r6 = (CpPromo) r5;
        if (Intrinsics.c(this.appName, r6.appName) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.packageName, r6.packageName) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.layoutType, r6.layoutType) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.appUrl, r6.appUrl) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.iconUrl, r6.iconUrl) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.appBannerUrl, r6.appBannerUrl) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.appDetail, r6.appDetail) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.headerTitle, r6.headerTitle) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.subHeader, r6.subHeader) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.actionButtonText, r6.actionButtonText) == true) goto L39;
        return false;
    L39:
        if (this.bgColor == r6.bgColor) goto L42;
        return false;
    L42:
        if (this.actionButtonBgColor == r6.actionButtonBgColor) goto L44;
        return false;
    L44:
        return true;
    }

    public final int getActionButtonBgColor() {
        return this.actionButtonBgColor;
    }

    @NotNull
    public final String getActionButtonText() {
        return this.actionButtonText;
    }

    @NotNull
    public final String getAppBannerUrl() {
        return this.appBannerUrl;
    }

    @NotNull
    public final String getAppDetail() {
        return this.appDetail;
    }

    @NotNull
    public final String getAppName() {
        return this.appName;
    }

    @NotNull
    public final String getAppUrl() {
        return this.appUrl;
    }

    public final int getBgColor() {
        return this.bgColor;
    }

    @NotNull
    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    @NotNull
    public final String getIconUrl() {
        return this.iconUrl;
    }

    @NotNull
    public final String getLayoutType() {
        return this.layoutType;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }

    @NotNull
    public final CpLayoutSize getResolvedLayoutSize() {
        if (isLargeLayout() == false) goto L7;
        return CpLayoutSize.LARGE;
    L7:
        if (isMediumLayout() == false) goto L11;
        return CpLayoutSize.MEDIUM;
    L11:
        return CpLayoutSize.COMPACT;
    }

    @NotNull
    public final String getSubHeader() {
        return this.subHeader;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.appName.hashCode() * 31) + this.packageName.hashCode()) * 31) + this.layoutType.hashCode()) * 31) + this.appUrl.hashCode()) * 31) + this.iconUrl.hashCode()) * 31) + this.appBannerUrl.hashCode()) * 31) + this.appDetail.hashCode()) * 31) + this.headerTitle.hashCode()) * 31) + this.subHeader.hashCode()) * 31) + this.actionButtonText.hashCode()) * 31) + Integer.hashCode(this.bgColor)) * 31) + Integer.hashCode(this.actionButtonBgColor);
    }

    public final boolean isCompactLayout() {
        if (StringsKt.L(this.layoutType, "compact", true) == false) goto L5;
    L13:
        return true;
    L5:
        if (StringsKt.L(this.layoutType, "small", true) == true) goto L13;
        if (isLargeLayout() == false) goto L9;
        return false;
    L9:
        if (isMediumLayout() == false) goto L13;
        return false;
    }

    public final boolean isLargeLayout() {
        return StringsKt.L(this.layoutType, "large", true);
    }

    public final boolean isMediumLayout() {
        return StringsKt.L(this.layoutType, "medium", true);
    }

    @NotNull
    public String toString() {
        return "CpPromo(appName=" + this.appName + ", packageName=" + this.packageName + ", layoutType=" + this.layoutType + ", appUrl=" + this.appUrl + ", iconUrl=" + this.iconUrl + ", appBannerUrl=" + this.appBannerUrl + ", appDetail=" + this.appDetail + ", headerTitle=" + this.headerTitle + ", subHeader=" + this.subHeader + ", actionButtonText=" + this.actionButtonText + ", bgColor=" + this.bgColor + ", actionButtonBgColor=" + this.actionButtonBgColor + ")";
    }
}
