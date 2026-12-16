package com.inmobi.media.ads.network.common.model;

import androidx.annotation.Keep;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.inmobi.media.A8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003JW\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0013\u0010#\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0015R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0017\u0010\u0015R\u001e\u0010\n\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0012\"\u0004\b\u0019\u0010\u001a¨\u0006("}, d2 = {"Lcom/inmobi/media/ads/network/common/model/InlineParams;", "", "url", "", "referrer", "listing", "overlay", "", "callerBundleId", "targetBundleId", "pingInWebView", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Z)V", "getUrl", "()Ljava/lang/String;", "getReferrer", "getListing", "getOverlay", "()Z", "getCallerBundleId", "setCallerBundleId", "(Ljava/lang/String;)V", "getTargetBundleId", "setTargetBundleId", "getPingInWebView", "setPingInWebView", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InlineParams {

    @A8
    @Nullable
    private String callerBundleId;

    @Nullable
    private final String listing;
    private final boolean overlay;

    @A8
    private boolean pingInWebView;

    @Nullable
    private final String referrer;

    @A8
    @Nullable
    private String targetBundleId;

    @NotNull
    private final String url;

    public InlineParams() {
        String r3 = null;
        String r4 = null;
        String r5 = null;
        boolean r6 = false;
        String r7 = null;
        String r8 = null;
        boolean r9 = false;
        this(r3, r4, r5, r6, r7, r8, r9, 127, null);
    }

    public static /* synthetic */ InlineParams copy$default(InlineParams r3, String r4, String r5, String r6, boolean r7, String r8, String r9, boolean r10, int r11, Object r12) {
        if ((r11 & 1) == 0) goto L6;
        r4 = r3.url;
    L6:
        if ((r11 & 2) == 0) goto L9;
        r5 = r3.referrer;
    L9:
        if ((r11 & 4) == 0) goto L12;
        r6 = r3.listing;
    L12:
        if ((r11 & 8) == 0) goto L15;
        r7 = r3.overlay;
    L15:
        if ((r11 & 16) == 0) goto L18;
        r8 = r3.callerBundleId;
    L18:
        if ((r11 & 32) == 0) goto L21;
        r9 = r3.targetBundleId;
    L21:
        if ((r11 & 64) == 0) goto L23;
        r10 = r3.pingInWebView;
    L23:
        String r13 = r9;
        boolean r14 = r10;
        boolean r15 = r7;
        String r16 = r8;
        String r17 = r6;
        String r18 = r4;
        return r3.copy(r18, r5, r17, r15, r16, r13, r14);
    }

    @NotNull
    public final String component1() {
        return this.url;
    }

    @Nullable
    public final String component2() {
        return this.referrer;
    }

    @Nullable
    public final String component3() {
        return this.listing;
    }

    public final boolean component4() {
        return this.overlay;
    }

    @Nullable
    public final String component5() {
        return this.callerBundleId;
    }

    @Nullable
    public final String component6() {
        return this.targetBundleId;
    }

    public final boolean component7() {
        return this.pingInWebView;
    }

    @NotNull
    public final InlineParams copy(@NotNull String r10, @Nullable String r11, @Nullable String r12, boolean r13, @Nullable String r14, @Nullable String r15, boolean r16) {
        Intrinsics.h(r10, "url");
        return new InlineParams(r10, r11, r12, r13, r14, r15, r16);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof InlineParams) == true) goto L8;
        return false;
    L8:
        InlineParams r6 = (InlineParams) r5;
        if (Intrinsics.c(this.url, r6.url) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.referrer, r6.referrer) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.listing, r6.listing) == true) goto L18;
        return false;
    L18:
        if (this.overlay == r6.overlay) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.callerBundleId, r6.callerBundleId) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.targetBundleId, r6.targetBundleId) == true) goto L27;
        return false;
    L27:
        if (this.pingInWebView == r6.pingInWebView) goto L29;
        return false;
    L29:
        return true;
    }

    @Nullable
    public final String getCallerBundleId() {
        return this.callerBundleId;
    }

    @Nullable
    public final String getListing() {
        return this.listing;
    }

    public final boolean getOverlay() {
        return this.overlay;
    }

    public final boolean getPingInWebView() {
        return this.pingInWebView;
    }

    @Nullable
    public final String getReferrer() {
        return this.referrer;
    }

    @Nullable
    public final String getTargetBundleId() {
        return this.targetBundleId;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int r3 = this.url.hashCode() * 31;
        String r4 = this.referrer;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.listing;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (Boolean.hashCode(this.overlay) + ((r7 + r9) * 31)) * 31;
        String r11 = this.callerBundleId;
        if (r11 != null) goto L13;
        int r12 = 0;
    L14:
        int r13 = (r10 + r12) * 31;
        String r14 = this.targetBundleId;
        if (r14 == null) goto L19;
        r5 = r14.hashCode();
    L19:
        return Boolean.hashCode(this.pingInWebView) + ((r13 + r5) * 31);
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

    public final void setCallerBundleId(@Nullable String r3) {
        this.callerBundleId = r3;
    }

    public final void setPingInWebView(boolean r3) {
        this.pingInWebView = r3;
    }

    public final void setTargetBundleId(@Nullable String r3) {
        this.targetBundleId = r3;
    }

    @NotNull
    public String toString() {
        return "InlineParams(url=" + this.url + ", referrer=" + this.referrer + ", listing=" + this.listing + ", overlay=" + this.overlay + ", callerBundleId=" + this.callerBundleId + ", targetBundleId=" + this.targetBundleId + ", pingInWebView=" + this.pingInWebView + ")";
    }

    public InlineParams(@NotNull String r3, @Nullable String r4, @Nullable String r5, boolean r6, @Nullable String r7, @Nullable String r8, boolean r9) {
        Intrinsics.h(r3, "url");
        this.url = r3;
        this.referrer = r4;
        this.listing = r5;
        this.overlay = r6;
        this.callerBundleId = r7;
        this.targetBundleId = r8;
        this.pingInWebView = r9;
    }

    public /* synthetic */ InlineParams(String r3, String r4, String r5, boolean r6, String r7, String r8, boolean r9, int r10, DefaultConstructorMarker r11) {
        if ((r10 & 1) == 0) goto L6;
        r3 = "https://play.google.com/d?";
    L6:
        if ((r10 & 2) == 0) goto L9;
        r4 = null;
    L9:
        if ((r10 & 4) == 0) goto L12;
        r5 = null;
    L12:
        if ((r10 & 8) == 0) goto L15;
        r6 = true;
    L15:
        if ((r10 & 16) == 0) goto L18;
        r7 = null;
    L18:
        if ((r10 & 32) == 0) goto L21;
        r8 = null;
    L21:
        if ((r10 & 64) == 0) goto L23;
        r9 = false;
    L23:
        String r12 = r8;
        boolean r13 = r9;
        String r14 = r7;
        String r15 = r5;
        String r16 = r3;
        this(r16, r4, r15, r6, r14, r12, r13);
    }
}
