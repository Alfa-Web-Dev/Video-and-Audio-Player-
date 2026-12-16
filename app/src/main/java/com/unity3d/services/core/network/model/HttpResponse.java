package com.unity3d.services.core.network.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B_\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0001HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0004HÆ\u0003J\u001b\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003Ja\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u00062\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0004HÖ\u0001J\t\u0010(\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R#\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/unity3d/services/core/network/model/HttpResponse;", "", "body", "statusCode", "", "headers", "", "", "", "urlString", "protocol", "client", "contentSize", "", "<init>", "(Ljava/lang/Object;ILjava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getBody", "()Ljava/lang/Object;", "getStatusCode", "()I", "getHeaders", "()Ljava/util/Map;", "getUrlString", "()Ljava/lang/String;", "getProtocol", "getClient", "getContentSize", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpResponse {

    @NotNull
    private final Object body;

    @NotNull
    private final String client;
    private final long contentSize;

    @NotNull
    private final Map<String, List<String>> headers;

    @NotNull
    private final String protocol;
    private final int statusCode;

    @NotNull
    private final String urlString;

    @JvmOverloads
    public HttpResponse(@NotNull Object r13) {
        Intrinsics.h(r13, "body");
        int r3 = 0;
        Map r4 = null;
        String r5 = null;
        String r6 = null;
        String r7 = null;
        long r8 = 0;
        this(r13, r3, r4, r5, r6, r7, r8, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HttpResponse copy$default(HttpResponse r3, Object r4, int r5, Map r6, String r7, String r8, String r9, long r10, int r11, Object r12) {
        if ((r11 & 1) == 0) goto L6;
        r4 = r3.body;
    L6:
        if ((r11 & 2) == 0) goto L9;
        r5 = r3.statusCode;
    L9:
        if ((r11 & 4) == 0) goto L12;
        r6 = r3.headers;
    L12:
        if ((r11 & 8) == 0) goto L15;
        r7 = r3.urlString;
    L15:
        if ((r11 & 16) == 0) goto L18;
        r8 = r3.protocol;
    L18:
        if ((r11 & 32) == 0) goto L21;
        r9 = r3.client;
    L21:
        if ((r11 & 64) == 0) goto L23;
        r10 = r3.contentSize;
    L23:
        long r13 = r10;
        String r14 = r8;
        String r15 = r9;
        Map r16 = r6;
        String r17 = r7;
        return r3.copy(r4, r5, r16, r17, r14, r15, r13);
    }

    @NotNull
    public final Object component1() {
        return this.body;
    }

    public final int component2() {
        return this.statusCode;
    }

    @NotNull
    public final Map<String, List<String>> component3() {
        return this.headers;
    }

    @NotNull
    public final String component4() {
        return this.urlString;
    }

    @NotNull
    public final String component5() {
        return this.protocol;
    }

    @NotNull
    public final String component6() {
        return this.client;
    }

    public final long component7() {
        return this.contentSize;
    }

    @NotNull
    public final HttpResponse copy(@NotNull Object r11, int r12, @NotNull Map<String, ? extends List<String>> r13, @NotNull String r14, @NotNull String r15, @NotNull String r16, long r17) {
        Intrinsics.h(r11, "body");
        Intrinsics.h(r13, "headers");
        Intrinsics.h(r14, "urlString");
        Intrinsics.h(r15, "protocol");
        Intrinsics.h(r16, "client");
        return new HttpResponse(r11, r12, r13, r14, r15, r16, r17);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof HttpResponse) == true) goto L8;
        return false;
    L8:
        HttpResponse r9 = (HttpResponse) r8;
        if (Intrinsics.c(this.body, r9.body) == true) goto L12;
        return false;
    L12:
        if (this.statusCode == r9.statusCode) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.headers, r9.headers) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.urlString, r9.urlString) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.protocol, r9.protocol) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.client, r9.client) == true) goto L27;
        return false;
    L27:
        if (this.contentSize == r9.contentSize) goto L29;
        return false;
    L29:
        return true;
    }

    @NotNull
    public final Object getBody() {
        return this.body;
    }

    @NotNull
    public final String getClient() {
        return this.client;
    }

    public final long getContentSize() {
        return this.contentSize;
    }

    @NotNull
    public final Map<String, List<String>> getHeaders() {
        return this.headers;
    }

    @NotNull
    public final String getProtocol() {
        return this.protocol;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    @NotNull
    public final String getUrlString() {
        return this.urlString;
    }

    public int hashCode() {
        return (((((((((((this.body.hashCode() * 31) + Integer.hashCode(this.statusCode)) * 31) + this.headers.hashCode()) * 31) + this.urlString.hashCode()) * 31) + this.protocol.hashCode()) * 31) + this.client.hashCode()) * 31) + Long.hashCode(this.contentSize);
    }

    @NotNull
    public String toString() {
        return "HttpResponse(body=" + this.body + ", statusCode=" + this.statusCode + ", headers=" + this.headers + ", urlString=" + this.urlString + ", protocol=" + this.protocol + ", client=" + this.client + ", contentSize=" + this.contentSize + ')';
    }

    @JvmOverloads
    public HttpResponse(@NotNull Object r13, int r14) {
        Intrinsics.h(r13, "body");
        Map r4 = null;
        String r5 = null;
        String r6 = null;
        String r7 = null;
        long r8 = 0;
        this(r13, r14, r4, r5, r6, r7, r8, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, null);
    }

    @JvmOverloads
    public HttpResponse(@NotNull Object r13, int r14, @NotNull Map<String, ? extends List<String>> r15) {
        Intrinsics.h(r13, "body");
        Intrinsics.h(r15, "headers");
        String r5 = null;
        String r6 = null;
        String r7 = null;
        long r8 = 0;
        this(r13, r14, r15, r5, r6, r7, r8, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL, null);
    }

    @JvmOverloads
    public HttpResponse(@NotNull Object r13, int r14, @NotNull Map<String, ? extends List<String>> r15, @NotNull String r16) {
        Intrinsics.h(r13, "body");
        Intrinsics.h(r15, "headers");
        Intrinsics.h(r16, "urlString");
        String r6 = null;
        String r7 = null;
        long r8 = 0;
        this(r13, r14, r15, r16, r6, r7, r8, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, null);
    }

    @JvmOverloads
    public HttpResponse(@NotNull Object r13, int r14, @NotNull Map<String, ? extends List<String>> r15, @NotNull String r16, @NotNull String r17) {
        Intrinsics.h(r13, "body");
        Intrinsics.h(r15, "headers");
        Intrinsics.h(r16, "urlString");
        Intrinsics.h(r17, "protocol");
        String r7 = null;
        long r8 = 0;
        this(r13, r14, r15, r16, r17, r7, r8, 96, null);
    }

    @JvmOverloads
    public HttpResponse(@NotNull Object r13, int r14, @NotNull Map<String, ? extends List<String>> r15, @NotNull String r16, @NotNull String r17, @NotNull String r18) {
        Intrinsics.h(r13, "body");
        Intrinsics.h(r15, "headers");
        Intrinsics.h(r16, "urlString");
        Intrinsics.h(r17, "protocol");
        Intrinsics.h(r18, "client");
        long r8 = 0;
        this(r13, r14, r15, r16, r17, r18, r8, 64, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public HttpResponse(@NotNull Object r3, int r4, @NotNull Map<String, ? extends List<String>> r5, @NotNull String r6, @NotNull String r7, @NotNull String r8, long r9) {
        Intrinsics.h(r3, "body");
        Intrinsics.h(r5, "headers");
        Intrinsics.h(r6, "urlString");
        Intrinsics.h(r7, "protocol");
        Intrinsics.h(r8, "client");
        this.body = r3;
        this.statusCode = r4;
        this.headers = r5;
        this.urlString = r6;
        this.protocol = r7;
        this.client = r8;
        this.contentSize = r9;
    }

    public /* synthetic */ HttpResponse(Object r8, int r9, Map r10, String r11, String r12, String r13, long r14, int r16, DefaultConstructorMarker r17) {
        if ((r16 & 2) == 0) goto L5;
        int r3 = 200;
    L7:
        if ((r16 & 4) == 0) goto L9;
        Map r4 = MapsKt.j();
    L10:
        String r5 = "";
        if ((r16 & 8) == 0) goto L13;
        String r6 = "";
    L15:
        if ((r16 & 16) != 0) goto L19;
        r5 = r12;
    L19:
        if ((r16 & 32) == 0) goto L21;
        String r7 = "unknown";
    L23:
        if ((r16 & 64) == 0) goto L26;
        long r18 = -1;
    L27:
        this(r8, r3, r4, r6, r5, r7, r18);
        return;
    L26:
        r18 = r14;
        goto L27
    L21:
        r7 = r13;
        goto L23
    L13:
        r6 = r11;
        goto L15
    L9:
        r4 = r10;
        goto L10
    L5:
        r3 = r9;
        goto L7
    }
}
