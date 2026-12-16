package com.rocks.themelibrary.paidDataClass;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\bn\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004\"\u0004\b\u000f\u0010\u0010R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004\"\u0004\b\u0013\u0010\u0010R$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u0004\"\u0004\b\u0016\u0010\u0010R$\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004\"\u0004\b\u0019\u0010\u0010R$\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u0004\"\u0004\b\u001c\u0010\u0010R$\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\r\u001a\u0004\b\u001e\u0010\u0004\"\u0004\b\u001f\u0010\u0010R$\u0010 \u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\r\u001a\u0004\b!\u0010\u0004\"\u0004\b\"\u0010\u0010R$\u0010#\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\r\u001a\u0004\b$\u0010\u0004\"\u0004\b%\u0010\u0010R$\u0010&\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\r\u001a\u0004\b'\u0010\u0004\"\u0004\b(\u0010\u0010R$\u0010)\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010\r\u001a\u0004\b*\u0010\u0004\"\u0004\b+\u0010\u0010R$\u0010,\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010\r\u001a\u0004\b-\u0010\u0004\"\u0004\b.\u0010\u0010R$\u00101\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\r\u001a\u0004\b/\u0010\u0004\"\u0004\b0\u0010\u0010R$\u00105\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\r\u001a\u0004\b3\u0010\u0004\"\u0004\b4\u0010\u0010R$\u00106\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b6\u0010\r\u001a\u0004\b7\u0010\u0004\"\u0004\b8\u0010\u0010R$\u00109\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010\r\u001a\u0004\b:\u0010\u0004\"\u0004\b;\u0010\u0010R$\u0010<\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010\r\u001a\u0004\b=\u0010\u0004\"\u0004\b>\u0010\u0010R$\u0010?\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010\r\u001a\u0004\b@\u0010\u0004\"\u0004\bA\u0010\u0010R$\u0010B\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010\r\u001a\u0004\bC\u0010\u0004\"\u0004\bD\u0010\u0010R$\u0010E\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bE\u0010\r\u001a\u0004\bF\u0010\u0004\"\u0004\bG\u0010\u0010R$\u0010H\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010\r\u001a\u0004\bI\u0010\u0004\"\u0004\bJ\u0010\u0010R$\u0010K\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bK\u0010\r\u001a\u0004\bL\u0010\u0004\"\u0004\bM\u0010\u0010R$\u0010N\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bN\u0010\r\u001a\u0004\bO\u0010\u0004\"\u0004\bP\u0010\u0010R$\u0010Q\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bQ\u0010\r\u001a\u0004\bR\u0010\u0004\"\u0004\bS\u0010\u0010R$\u0010T\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bT\u0010\r\u001a\u0004\bU\u0010\u0004\"\u0004\bV\u0010\u0010R$\u0010W\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bW\u0010\r\u001a\u0004\bX\u0010\u0004\"\u0004\bY\u0010\u0010R$\u0010Z\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bZ\u0010\r\u001a\u0004\b[\u0010\u0004\"\u0004\b\\\u0010\u0010R$\u0010]\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b]\u0010\r\u001a\u0004\b2\u0010\u0004\"\u0004\b^\u0010\u0010R$\u0010_\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b_\u0010\r\u001a\u0004\b`\u0010\u0004\"\u0004\ba\u0010\u0010R$\u0010b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bb\u0010\r\u001a\u0004\bc\u0010\u0004\"\u0004\bd\u0010\u0010R$\u0010e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\be\u0010\r\u001a\u0004\bf\u0010\u0004\"\u0004\bg\u0010\u0010R$\u0010h\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bh\u0010\r\u001a\u0004\bi\u0010\u0004\"\u0004\bj\u0010\u0010R$\u0010k\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bk\u0010\r\u001a\u0004\bl\u0010\u0004\"\u0004\bm\u0010\u0010R$\u0010n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bn\u0010\r\u001a\u0004\bo\u0010\u0004\"\u0004\bp\u0010\u0010R\"\u0010v\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010u¨\u0006w"}, d2 = {"Lcom/rocks/themelibrary/paidDataClass/PremiumDataClass;", "", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "Ljava/lang/String;", "a", "setActive", "(Ljava/lang/String;)V", "packName", "w", "setPackName", "productID", "y", "setProductID", "packId", "v", "setPackId", "subType", "C", "setSubType", "save", "z", "K", "offerName", CmcdData.STREAMING_FORMAT_SS, "setOfferName", "uiFlag", "getUiFlag", "setUiFlag", "offerDays", "p", "setOfferDays", "offerStartTime", "t", "H", "trialText", "F", "setTrialText", "x", "I", "price", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "L", "showPrice", "msgData", "n", "setMsgData", "freeTrialPackId", "g", "setFreeTrialPackId", "topImageUrl", ExifInterface.LONGITUDE_EAST, "setTopImageUrl", "bgImageUrl", "c", "setBgImageUrl", "head1Text", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "setHead1Text", "head1Color", CmcdData.STREAMING_FORMAT_HLS, "setHead1Color", "head2Text", CampaignEx.JSON_KEY_AD_K, "setHead2Text", "head2Color", "j", "setHead2Color", "head3Text", CmcdData.OBJECT_TYPE_MANIFEST, "setHead3Text", "head3Color", CmcdData.STREAM_TYPE_LIVE, "setHead3Color", "offerEndsSoonText", "r", "setOfferEndsSoonText", "offerEndsSoonColor", CampaignEx.JSON_KEY_AD_Q, "setOfferEndsSoonColor", "timerColor", "D", "setTimerColor", "actualPriceColor", "setActualPriceColor", "showPriceColor", "B", "setShowPriceColor", "onceTextColor", "u", "setOnceTextColor", "offerBoxBgColor", "o", "setOfferBoxBgColor", "btnBgColor", "d", "setBtnBgColor", "btnTextColor", "e", "setBtnTextColor", "closeBtnBgColor", "f", "setCloseBtnBgColor", "Z", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()Z", "J", "(Z)V", "isProBundle", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PremiumDataClass {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f76418a;

    @SerializedName("Active")
    @Expose
    @Nullable
    private String active;

    @SerializedName("actual_price_color")
    @Expose
    @Nullable
    private String actualPriceColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f76419b;

    @SerializedName("bg_image_url")
    @Expose
    @Nullable
    private String bgImageUrl;

    @SerializedName("btn_bg_color")
    @Expose
    @Nullable
    private String btnBgColor;

    @SerializedName("btn_text_color")
    @Expose
    @Nullable
    private String btnTextColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f76420c;

    @SerializedName("close_btn_bg_color")
    @Expose
    @Nullable
    private String closeBtnBgColor;

    @SerializedName("product_id_trial")
    @Expose
    @Nullable
    private String freeTrialPackId;

    @SerializedName("head_1_color")
    @Expose
    @Nullable
    private String head1Color;

    @SerializedName("head_1_text")
    @Expose
    @Nullable
    private String head1Text;

    @SerializedName("head_2_color")
    @Expose
    @Nullable
    private String head2Color;

    @SerializedName("head_2_text")
    @Expose
    @Nullable
    private String head2Text;

    @SerializedName("head_3_color")
    @Expose
    @Nullable
    private String head3Color;

    @SerializedName("head_3_text")
    @Expose
    @Nullable
    private String head3Text;

    @SerializedName("offer_msg")
    @Expose
    @Nullable
    private String msgData;

    @SerializedName("offer_box_bg_color")
    @Expose
    @Nullable
    private String offerBoxBgColor;

    @SerializedName("offer_days")
    @Expose
    @Nullable
    private String offerDays;

    @SerializedName("offer_ends_soon_color")
    @Expose
    @Nullable
    private String offerEndsSoonColor;

    @SerializedName("offer_ends_soon_text")
    @Expose
    @Nullable
    private String offerEndsSoonText;

    @SerializedName("Offer_Name")
    @Expose
    @Nullable
    private String offerName;

    @SerializedName("offer_start_time")
    @Expose
    @Nullable
    private String offerStartTime;

    @SerializedName("once_text_color")
    @Expose
    @Nullable
    private String onceTextColor;

    @SerializedName("ProductID_Purchase")
    @Expose
    @Nullable
    private String packId;

    @SerializedName("Pack Name")
    @Expose
    @Nullable
    private String packName;

    @SerializedName("ProductID_Price")
    @Expose
    @Nullable
    private String productID;

    @SerializedName("Offer")
    @Expose
    @Nullable
    private String save;

    @SerializedName("show_price_color")
    @Expose
    @Nullable
    private String showPriceColor;

    @SerializedName("SUB_TYPE")
    @Expose
    @Nullable
    private String subType;

    @SerializedName("timer_color")
    @Expose
    @Nullable
    private String timerColor;

    @SerializedName("top_image_url")
    @Expose
    @Nullable
    private String topImageUrl;

    @SerializedName("trial")
    @Expose
    @Nullable
    private String trialText;

    @SerializedName("Pack_type")
    @Expose
    @Nullable
    private String uiFlag;

    public final String A() {
        return this.f76419b;
    }

    public final String B() {
        return this.showPriceColor;
    }

    public final String C() {
        return this.subType;
    }

    public final String D() {
        return this.timerColor;
    }

    public final String E() {
        return this.topImageUrl;
    }

    public final String F() {
        return this.trialText;
    }

    public final boolean G() {
        return this.f76420c;
    }

    public final void H(String r3) {
        this.offerStartTime = r3;
    }

    public final void I(String r3) {
        this.f76418a = r3;
    }

    public final void J(boolean r3) {
        this.f76420c = r3;
    }

    public final void K(String r3) {
        this.save = r3;
    }

    public final void L(String r3) {
        this.f76419b = r3;
    }

    public final String a() {
        return this.active;
    }

    public final String b() {
        return this.actualPriceColor;
    }

    public final String c() {
        return this.bgImageUrl;
    }

    public final String d() {
        return this.btnBgColor;
    }

    public final String e() {
        return this.btnTextColor;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof PremiumDataClass) == true) goto L8;
        return false;
    L8:
        PremiumDataClass r6 = (PremiumDataClass) r5;
        if (Intrinsics.c(this.active, r6.active) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.packName, r6.packName) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.productID, r6.productID) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.packId, r6.packId) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.subType, r6.subType) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.save, r6.save) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.offerName, r6.offerName) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.uiFlag, r6.uiFlag) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.offerDays, r6.offerDays) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.offerStartTime, r6.offerStartTime) == true) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.trialText, r6.trialText) == true) goto L42;
        return false;
    L42:
        if (Intrinsics.c(this.f76418a, r6.f76418a) == true) goto L45;
        return false;
    L45:
        if (Intrinsics.c(this.f76419b, r6.f76419b) == true) goto L48;
        return false;
    L48:
        if (Intrinsics.c(this.msgData, r6.msgData) == true) goto L51;
        return false;
    L51:
        if (Intrinsics.c(this.freeTrialPackId, r6.freeTrialPackId) == true) goto L54;
        return false;
    L54:
        if (Intrinsics.c(this.topImageUrl, r6.topImageUrl) == true) goto L57;
        return false;
    L57:
        if (Intrinsics.c(this.bgImageUrl, r6.bgImageUrl) == true) goto L60;
        return false;
    L60:
        if (Intrinsics.c(this.head1Text, r6.head1Text) == true) goto L63;
        return false;
    L63:
        if (Intrinsics.c(this.head1Color, r6.head1Color) == true) goto L66;
        return false;
    L66:
        if (Intrinsics.c(this.head2Text, r6.head2Text) == true) goto L69;
        return false;
    L69:
        if (Intrinsics.c(this.head2Color, r6.head2Color) == true) goto L72;
        return false;
    L72:
        if (Intrinsics.c(this.head3Text, r6.head3Text) == true) goto L75;
        return false;
    L75:
        if (Intrinsics.c(this.head3Color, r6.head3Color) == true) goto L78;
        return false;
    L78:
        if (Intrinsics.c(this.offerEndsSoonText, r6.offerEndsSoonText) == true) goto L81;
        return false;
    L81:
        if (Intrinsics.c(this.offerEndsSoonColor, r6.offerEndsSoonColor) == true) goto L84;
        return false;
    L84:
        if (Intrinsics.c(this.timerColor, r6.timerColor) == true) goto L87;
        return false;
    L87:
        if (Intrinsics.c(this.actualPriceColor, r6.actualPriceColor) == true) goto L90;
        return false;
    L90:
        if (Intrinsics.c(this.showPriceColor, r6.showPriceColor) == true) goto L93;
        return false;
    L93:
        if (Intrinsics.c(this.onceTextColor, r6.onceTextColor) == true) goto L96;
        return false;
    L96:
        if (Intrinsics.c(this.offerBoxBgColor, r6.offerBoxBgColor) == true) goto L99;
        return false;
    L99:
        if (Intrinsics.c(this.btnBgColor, r6.btnBgColor) == true) goto L102;
        return false;
    L102:
        if (Intrinsics.c(this.btnTextColor, r6.btnTextColor) == true) goto L105;
        return false;
    L105:
        if (Intrinsics.c(this.closeBtnBgColor, r6.closeBtnBgColor) == true) goto L108;
        return false;
    L108:
        if (this.f76420c == r6.f76420c) goto L110;
        return false;
    L110:
        return true;
    }

    public final String f() {
        return this.closeBtnBgColor;
    }

    public final String g() {
        return this.freeTrialPackId;
    }

    public final String h() {
        return this.head1Color;
    }

    public int hashCode() {
        String r3 = this.active;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.packName;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.productID;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        String r13 = this.packId;
        if (r13 != null) goto L17;
        int r14 = 0;
    L18:
        int r15 = (r12 + r14) * 31;
        String r16 = this.subType;
        if (r16 != null) goto L21;
        int r17 = 0;
    L22:
        int r18 = (r15 + r17) * 31;
        String r19 = this.save;
        if (r19 != null) goto L25;
        int r20 = 0;
    L26:
        int r21 = (r18 + r20) * 31;
        String r22 = this.offerName;
        if (r22 != null) goto L29;
        int r23 = 0;
    L30:
        int r24 = (r21 + r23) * 31;
        String r25 = this.uiFlag;
        if (r25 != null) goto L33;
        int r26 = 0;
    L34:
        int r27 = (r24 + r26) * 31;
        String r28 = this.offerDays;
        if (r28 != null) goto L37;
        int r29 = 0;
    L38:
        int r30 = (r27 + r29) * 31;
        String r31 = this.offerStartTime;
        if (r31 != null) goto L41;
        int r32 = 0;
    L42:
        int r33 = (r30 + r32) * 31;
        String r34 = this.trialText;
        if (r34 != null) goto L45;
        int r35 = 0;
    L46:
        int r36 = (r33 + r35) * 31;
        String r37 = this.f76418a;
        if (r37 != null) goto L49;
        int r38 = 0;
    L50:
        int r39 = (r36 + r38) * 31;
        String r40 = this.f76419b;
        if (r40 != null) goto L53;
        int r41 = 0;
    L54:
        int r42 = (r39 + r41) * 31;
        String r43 = this.msgData;
        if (r43 != null) goto L57;
        int r44 = 0;
    L58:
        int r45 = (r42 + r44) * 31;
        String r46 = this.freeTrialPackId;
        if (r46 != null) goto L61;
        int r47 = 0;
    L62:
        int r48 = (r45 + r47) * 31;
        String r49 = this.topImageUrl;
        if (r49 != null) goto L65;
        int r50 = 0;
    L66:
        int r51 = (r48 + r50) * 31;
        String r52 = this.bgImageUrl;
        if (r52 != null) goto L69;
        int r53 = 0;
    L70:
        int r54 = (r51 + r53) * 31;
        String r55 = this.head1Text;
        if (r55 != null) goto L73;
        int r56 = 0;
    L74:
        int r57 = (r54 + r56) * 31;
        String r58 = this.head1Color;
        if (r58 != null) goto L77;
        int r59 = 0;
    L78:
        int r60 = (r57 + r59) * 31;
        String r61 = this.head2Text;
        if (r61 != null) goto L81;
        int r62 = 0;
    L82:
        int r63 = (r60 + r62) * 31;
        String r64 = this.head2Color;
        if (r64 != null) goto L85;
        int r65 = 0;
    L86:
        int r66 = (r63 + r65) * 31;
        String r67 = this.head3Text;
        if (r67 != null) goto L89;
        int r68 = 0;
    L90:
        int r69 = (r66 + r68) * 31;
        String r70 = this.head3Color;
        if (r70 != null) goto L93;
        int r71 = 0;
    L94:
        int r72 = (r69 + r71) * 31;
        String r73 = this.offerEndsSoonText;
        if (r73 != null) goto L97;
        int r74 = 0;
    L98:
        int r75 = (r72 + r74) * 31;
        String r76 = this.offerEndsSoonColor;
        if (r76 != null) goto L101;
        int r77 = 0;
    L102:
        int r78 = (r75 + r77) * 31;
        String r79 = this.timerColor;
        if (r79 != null) goto L105;
        int r80 = 0;
    L106:
        int r81 = (r78 + r80) * 31;
        String r82 = this.actualPriceColor;
        if (r82 != null) goto L109;
        int r83 = 0;
    L110:
        int r84 = (r81 + r83) * 31;
        String r85 = this.showPriceColor;
        if (r85 != null) goto L113;
        int r86 = 0;
    L114:
        int r87 = (r84 + r86) * 31;
        String r88 = this.onceTextColor;
        if (r88 != null) goto L117;
        int r89 = 0;
    L118:
        int r90 = (r87 + r89) * 31;
        String r91 = this.offerBoxBgColor;
        if (r91 != null) goto L121;
        int r92 = 0;
    L122:
        int r93 = (r90 + r92) * 31;
        String r94 = this.btnBgColor;
        if (r94 != null) goto L125;
        int r95 = 0;
    L126:
        int r96 = (r93 + r95) * 31;
        String r97 = this.btnTextColor;
        if (r97 != null) goto L129;
        int r98 = 0;
    L130:
        int r99 = (r96 + r98) * 31;
        String r100 = this.closeBtnBgColor;
        if (r100 == null) goto L135;
        r4 = r100.hashCode();
    L135:
        return ((r99 + r4) * 31) + Boolean.hashCode(this.f76420c);
    L129:
        r98 = r97.hashCode();
        goto L130
    L125:
        r95 = r94.hashCode();
        goto L126
    L121:
        r92 = r91.hashCode();
        goto L122
    L117:
        r89 = r88.hashCode();
        goto L118
    L113:
        r86 = r85.hashCode();
        goto L114
    L109:
        r83 = r82.hashCode();
        goto L110
    L105:
        r80 = r79.hashCode();
        goto L106
    L101:
        r77 = r76.hashCode();
        goto L102
    L97:
        r74 = r73.hashCode();
        goto L98
    L93:
        r71 = r70.hashCode();
        goto L94
    L89:
        r68 = r67.hashCode();
        goto L90
    L85:
        r65 = r64.hashCode();
        goto L86
    L81:
        r62 = r61.hashCode();
        goto L82
    L77:
        r59 = r58.hashCode();
        goto L78
    L73:
        r56 = r55.hashCode();
        goto L74
    L69:
        r53 = r52.hashCode();
        goto L70
    L65:
        r50 = r49.hashCode();
        goto L66
    L61:
        r47 = r46.hashCode();
        goto L62
    L57:
        r44 = r43.hashCode();
        goto L58
    L53:
        r41 = r40.hashCode();
        goto L54
    L49:
        r38 = r37.hashCode();
        goto L50
    L45:
        r35 = r34.hashCode();
        goto L46
    L41:
        r32 = r31.hashCode();
        goto L42
    L37:
        r29 = r28.hashCode();
        goto L38
    L33:
        r26 = r25.hashCode();
        goto L34
    L29:
        r23 = r22.hashCode();
        goto L30
    L25:
        r20 = r19.hashCode();
        goto L26
    L21:
        r17 = r16.hashCode();
        goto L22
    L17:
        r14 = r13.hashCode();
        goto L18
    L13:
        r11 = r10.hashCode();
        goto L14
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String i() {
        return this.head1Text;
    }

    public final String j() {
        return this.head2Color;
    }

    public final String k() {
        return this.head2Text;
    }

    public final String l() {
        return this.head3Color;
    }

    public final String m() {
        return this.head3Text;
    }

    public final String n() {
        return this.msgData;
    }

    public final String o() {
        return this.offerBoxBgColor;
    }

    public final String p() {
        return this.offerDays;
    }

    public final String q() {
        return this.offerEndsSoonColor;
    }

    public final String r() {
        return this.offerEndsSoonText;
    }

    public final String s() {
        return this.offerName;
    }

    public final String t() {
        return this.offerStartTime;
    }

    public String toString() {
        return "PremiumDataClass(active=" + this.active + ", packName=" + this.packName + ", productID=" + this.productID + ", packId=" + this.packId + ", subType=" + this.subType + ", save=" + this.save + ", offerName=" + this.offerName + ", uiFlag=" + this.uiFlag + ", offerDays=" + this.offerDays + ", offerStartTime=" + this.offerStartTime + ", trialText=" + this.trialText + ", price=" + this.f76418a + ", showPrice=" + this.f76419b + ", msgData=" + this.msgData + ", freeTrialPackId=" + this.freeTrialPackId + ", topImageUrl=" + this.topImageUrl + ", bgImageUrl=" + this.bgImageUrl + ", head1Text=" + this.head1Text + ", head1Color=" + this.head1Color + ", head2Text=" + this.head2Text + ", head2Color=" + this.head2Color + ", head3Text=" + this.head3Text + ", head3Color=" + this.head3Color + ", offerEndsSoonText=" + this.offerEndsSoonText + ", offerEndsSoonColor=" + this.offerEndsSoonColor + ", timerColor=" + this.timerColor + ", actualPriceColor=" + this.actualPriceColor + ", showPriceColor=" + this.showPriceColor + ", onceTextColor=" + this.onceTextColor + ", offerBoxBgColor=" + this.offerBoxBgColor + ", btnBgColor=" + this.btnBgColor + ", btnTextColor=" + this.btnTextColor + ", closeBtnBgColor=" + this.closeBtnBgColor + ", isProBundle=" + this.f76420c + ")";
    }

    public final String u() {
        return this.onceTextColor;
    }

    public final String v() {
        return this.packId;
    }

    public final String w() {
        return this.packName;
    }

    public final String x() {
        return this.f76418a;
    }

    public final String y() {
        return this.productID;
    }

    public final String z() {
        return this.save;
    }
}
