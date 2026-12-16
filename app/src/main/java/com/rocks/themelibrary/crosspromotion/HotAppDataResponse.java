package com.rocks.themelibrary.crosspromotion;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.NativeProtocol;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001 J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/rocks/themelibrary/crosspromotion/HotAppDataResponse;", "Ljava/io/Serializable;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "response", "Ljava/lang/String;", "getResponse", "setResponse", "(Ljava/lang/String;)V", "status", "Ljava/lang/Integer;", "getStatus", "()Ljava/lang/Integer;", "setStatus", "(Ljava/lang/Integer;)V", "", "Lcom/rocks/themelibrary/crosspromotion/HotAppDataResponse$AppInfoData;", "appDataList", "Ljava/util/List;", "d", "()Ljava/util/List;", "setAppDataList", "(Ljava/util/List;)V", "AppInfoData", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HotAppDataResponse implements Serializable {

    @SerializedName("data")
    @Expose
    @Nullable
    private List<AppInfoData> appDataList;

    @SerializedName(PglCryptUtils.KEY_MESSAGE)
    @Expose
    @Nullable
    private String response;

    @SerializedName("status")
    @Expose
    @Nullable
    private Integer status;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b%\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004\"\u0004\b\u000f\u0010\u0010R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004\"\u0004\b\u0013\u0010\u0010R$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u0004\"\u0004\b\u0016\u0010\u0010R$\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004\"\u0004\b\u0019\u0010\u0010R$\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u0004\"\u0004\b\u001c\u0010\u0010R$\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\r\u001a\u0004\b\u001e\u0010\u0004\"\u0004\b\u001f\u0010\u0010R$\u0010 \u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010&\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\r\u001a\u0004\b'\u0010\u0004\"\u0004\b(\u0010\u0010R\"\u0010*\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/rocks/themelibrary/crosspromotion/HotAppDataResponse$AppInfoData;", "", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "appName", "Ljava/lang/String;", "a", "setAppName", "(Ljava/lang/String;)V", "packageName", "e", "setPackageName", "appUrl", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "setAppUrl", "iconUrl", "c", "setIconUrl", "appBannerUrl", "getAppBannerUrl", "setAppBannerUrl", "appDetail", "getAppDetail", "setAppDetail", "openWebView", "Ljava/lang/Boolean;", "d", "()Ljava/lang/Boolean;", "setOpenWebView", "(Ljava/lang/Boolean;)V", "webViewUrl", "f", "setWebViewUrl", "Z", "isShown", "()Z", "setShown", "(Z)V", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AppInfoData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f75434a;

        @SerializedName("app_banner_url")
        @Expose
        @Nullable
        private String appBannerUrl;

        @SerializedName("app_detail")
        @Expose
        @Nullable
        private String appDetail;

        @SerializedName(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING)
        @Expose
        @Nullable
        private String appName;

        @SerializedName("app_url")
        @Expose
        @Nullable
        private String appUrl;

        @SerializedName(CampaignEx.JSON_KEY_ICON_URL)
        @Expose
        @Nullable
        private String iconUrl;

        @SerializedName("open_webview")
        @Expose
        @Nullable
        private Boolean openWebView;

        @SerializedName("package_name")
        @Expose
        @Nullable
        private String packageName;

        @SerializedName("webview_url")
        @Expose
        @Nullable
        private String webViewUrl;

        public final String a() {
            return this.appName;
        }

        public final String b() {
            return this.appUrl;
        }

        public final String c() {
            return this.iconUrl;
        }

        public final Boolean d() {
            return this.openWebView;
        }

        public final String e() {
            return this.packageName;
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof AppInfoData) == true) goto L8;
            return false;
        L8:
            AppInfoData r6 = (AppInfoData) r5;
            if (Intrinsics.c(this.appName, r6.appName) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.packageName, r6.packageName) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.appUrl, r6.appUrl) == true) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.iconUrl, r6.iconUrl) == true) goto L21;
            return false;
        L21:
            if (Intrinsics.c(this.appBannerUrl, r6.appBannerUrl) == true) goto L24;
            return false;
        L24:
            if (Intrinsics.c(this.appDetail, r6.appDetail) == true) goto L27;
            return false;
        L27:
            if (Intrinsics.c(this.openWebView, r6.openWebView) == true) goto L30;
            return false;
        L30:
            if (Intrinsics.c(this.webViewUrl, r6.webViewUrl) == true) goto L33;
            return false;
        L33:
            if (this.f75434a == r6.f75434a) goto L35;
            return false;
        L35:
            return true;
        }

        public final String f() {
            return this.webViewUrl;
        }

        public int hashCode() {
            String r3 = this.appName;
            int r4 = 0;
            if (r3 != null) goto L5;
            int r5 = 0;
        L6:
            int r6 = r5 * 31;
            String r7 = this.packageName;
            if (r7 != null) goto L9;
            int r8 = 0;
        L10:
            int r9 = (r6 + r8) * 31;
            String r10 = this.appUrl;
            if (r10 != null) goto L13;
            int r11 = 0;
        L14:
            int r12 = (r9 + r11) * 31;
            String r13 = this.iconUrl;
            if (r13 != null) goto L17;
            int r14 = 0;
        L18:
            int r15 = (r12 + r14) * 31;
            String r16 = this.appBannerUrl;
            if (r16 != null) goto L21;
            int r17 = 0;
        L22:
            int r18 = (r15 + r17) * 31;
            String r19 = this.appDetail;
            if (r19 != null) goto L25;
            int r20 = 0;
        L26:
            int r21 = (r18 + r20) * 31;
            Boolean r22 = this.openWebView;
            if (r22 != null) goto L29;
            int r23 = 0;
        L30:
            int r24 = (r21 + r23) * 31;
            String r25 = this.webViewUrl;
            if (r25 == null) goto L35;
            r4 = r25.hashCode();
        L35:
            return ((r24 + r4) * 31) + Boolean.hashCode(this.f75434a);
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

        public String toString() {
            return "AppInfoData(appName=" + this.appName + ", packageName=" + this.packageName + ", appUrl=" + this.appUrl + ", iconUrl=" + this.iconUrl + ", appBannerUrl=" + this.appBannerUrl + ", appDetail=" + this.appDetail + ", openWebView=" + this.openWebView + ", webViewUrl=" + this.webViewUrl + ", isShown=" + this.f75434a + ")";
        }
    }

    public final List d() {
        return this.appDataList;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof HotAppDataResponse) == true) goto L8;
        return false;
    L8:
        HotAppDataResponse r6 = (HotAppDataResponse) r5;
        if (Intrinsics.c(this.response, r6.response) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.status, r6.status) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.appDataList, r6.appDataList) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        String r3 = this.response;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        Integer r7 = this.status;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        List<AppInfoData> r10 = this.appDataList;
        if (r10 == null) goto L15;
        r4 = r10.hashCode();
    L15:
        return r9 + r4;
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public String toString() {
        return "HotAppDataResponse(response=" + this.response + ", status=" + this.status + ", appDataList=" + this.appDataList + ")";
    }
}
