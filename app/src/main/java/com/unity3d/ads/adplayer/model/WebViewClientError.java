package com.unity3d.ads.adplayer.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ0\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/unity3d/ads/adplayer/model/WebViewClientError;", "", "url", "", "reason", "Lcom/unity3d/ads/adplayer/model/ErrorReason;", "statusCode", "", "<init>", "(Ljava/lang/String;Lcom/unity3d/ads/adplayer/model/ErrorReason;Ljava/lang/Integer;)V", "getUrl", "()Ljava/lang/String;", "getReason", "()Lcom/unity3d/ads/adplayer/model/ErrorReason;", "getStatusCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Lcom/unity3d/ads/adplayer/model/ErrorReason;Ljava/lang/Integer;)Lcom/unity3d/ads/adplayer/model/WebViewClientError;", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebViewClientError {

    @NotNull
    private final ErrorReason reason;

    @Nullable
    private final Integer statusCode;

    @Nullable
    private final String url;

    public WebViewClientError(@Nullable String r3, @NotNull ErrorReason r4, @Nullable Integer r5) {
        Intrinsics.h(r4, "reason");
        this.url = r3;
        this.reason = r4;
        this.statusCode = r5;
    }

    public static /* synthetic */ WebViewClientError copy$default(WebViewClientError r3, String r4, ErrorReason r5, Integer r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r4 = r3.url;
    L6:
        if ((r7 & 2) == 0) goto L9;
        r5 = r3.reason;
    L9:
        if ((r7 & 4) == 0) goto L12;
        r6 = r3.statusCode;
    L12:
        return r3.copy(r4, r5, r6);
    }

    @Nullable
    public final String component1() {
        return this.url;
    }

    @NotNull
    public final ErrorReason component2() {
        return this.reason;
    }

    @Nullable
    public final Integer component3() {
        return this.statusCode;
    }

    @NotNull
    public final WebViewClientError copy(@Nullable String r3, @NotNull ErrorReason r4, @Nullable Integer r5) {
        Intrinsics.h(r4, "reason");
        return new WebViewClientError(r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof WebViewClientError) == true) goto L8;
        return false;
    L8:
        WebViewClientError r6 = (WebViewClientError) r5;
        if (Intrinsics.c(this.url, r6.url) == true) goto L12;
        return false;
    L12:
        if (this.reason == r6.reason) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.statusCode, r6.statusCode) == true) goto L17;
        return false;
    L17:
        return true;
    }

    @NotNull
    public final ErrorReason getReason() {
        return this.reason;
    }

    @Nullable
    public final Integer getStatusCode() {
        return this.statusCode;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String r3 = this.url;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = ((r5 * 31) + this.reason.hashCode()) * 31;
        Integer r7 = this.statusCode;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 + r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "WebViewClientError(url=" + this.url + ", reason=" + this.reason + ", statusCode=" + this.statusCode + ')';
    }

    public /* synthetic */ WebViewClientError(String r3, ErrorReason r4, Integer r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 1) == 0) goto L6;
        r3 = null;
    L6:
        if ((r6 & 4) == 0) goto L8;
        r5 = null;
    L8:
        this(r3, r4, r5);
    }
}
