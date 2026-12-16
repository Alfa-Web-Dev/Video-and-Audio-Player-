package com.unity3d.ads.network.model;

import androidx.media3.exoplayer.RendererCapabilities;
import com.facebook.appevents.iap.InAppPurchaseConstants;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 <2\u00020\u0001:\u0001<B\u009f\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000b0\n\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\u001b\u0010-\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000b0\nHÆ\u0003J\u0015\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010\"J\t\u00101\u001a\u00020\u000fHÆ\u0003J\t\u00102\u001a\u00020\u000fHÆ\u0003J\t\u00103\u001a\u00020\u000fHÆ\u0003J\t\u00104\u001a\u00020\u000fHÆ\u0003J¦\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000b0\n2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n2\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u000fHÆ\u0001¢\u0006\u0002\u00106J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u000fHÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR#\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0011\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0011\u0010\u0012\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0011\u0010\u0013\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%¨\u0006="}, d2 = {"Lcom/unity3d/ads/network/model/HttpRequest;", "", "baseURL", "", "path", "method", "Lcom/unity3d/ads/network/model/RequestType;", "body", "Lcom/unity3d/ads/network/model/HttpBody;", "headers", "", "", "parameters", "scheme", "port", "", "connectTimeout", "readTimeout", "writeTimeout", "callTimeout", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/ads/network/model/RequestType;Lcom/unity3d/ads/network/model/HttpBody;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Integer;IIII)V", "getBaseURL", "()Ljava/lang/String;", "getPath", "getMethod", "()Lcom/unity3d/ads/network/model/RequestType;", "getBody", "()Lcom/unity3d/ads/network/model/HttpBody;", "getHeaders", "()Ljava/util/Map;", "getParameters", "getScheme", "getPort", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getConnectTimeout", "()I", "getReadTimeout", "getWriteTimeout", "getCallTimeout", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/ads/network/model/RequestType;Lcom/unity3d/ads/network/model/HttpBody;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Integer;IIII)Lcom/unity3d/ads/network/model/HttpRequest;", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpRequest {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final String DEFAULT_SCHEME = "https";
    private static final int DEFAULT_TIMEOUT = 30000;

    @NotNull
    private final String baseURL;

    @NotNull
    private final HttpBody body;
    private final int callTimeout;
    private final int connectTimeout;

    @NotNull
    private final Map<String, List<String>> headers;

    @NotNull
    private final RequestType method;

    @NotNull
    private final Map<String, String> parameters;

    @NotNull
    private final String path;

    @Nullable
    private final Integer port;
    private final int readTimeout;

    @NotNull
    private final String scheme;
    private final int writeTimeout;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/unity3d/ads/network/model/HttpRequest$Companion;", "", "<init>", "()V", "DEFAULT_TIMEOUT", "", "DEFAULT_SCHEME", "", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r17) {
        Intrinsics.h(r17, "baseURL");
        String r3 = null;
        RequestType r4 = null;
        HttpBody r5 = null;
        Map r6 = null;
        Map r7 = null;
        String r8 = null;
        Integer r9 = null;
        int r10 = 0;
        int r11 = 0;
        int r12 = 0;
        int r13 = 0;
        this(r17, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, 4094, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HttpRequest copy$default(HttpRequest r3, String r4, String r5, RequestType r6, HttpBody r7, Map r8, Map r9, String r10, Integer r11, int r12, int r13, int r14, int r15, int r16, Object r17) {
        if ((r16 & 1) == 0) goto L6;
        r4 = r3.baseURL;
    L6:
        if ((r16 & 2) == 0) goto L9;
        r5 = r3.path;
    L9:
        if ((r16 & 4) == 0) goto L12;
        r6 = r3.method;
    L12:
        if ((r16 & 8) == 0) goto L15;
        r7 = r3.body;
    L15:
        if ((r16 & 16) == 0) goto L18;
        r8 = r3.headers;
    L18:
        if ((r16 & 32) == 0) goto L21;
        r9 = r3.parameters;
    L21:
        if ((r16 & 64) == 0) goto L24;
        r10 = r3.scheme;
    L24:
        if ((r16 & 128) == 0) goto L27;
        r11 = r3.port;
    L27:
        if ((r16 & 256) == 0) goto L30;
        r12 = r3.connectTimeout;
    L30:
        if ((r16 & 512) == 0) goto L33;
        r13 = r3.readTimeout;
    L33:
        if ((r16 & 1024) == 0) goto L36;
        r14 = r3.writeTimeout;
    L36:
        if ((r16 & 2048) == 0) goto L38;
        r15 = r3.callTimeout;
    L38:
        int r18 = r14;
        int r19 = r15;
        int r110 = r12;
        int r111 = r13;
        String r20 = r10;
        Integer r112 = r11;
        Map r21 = r8;
        Map r22 = r9;
        RequestType r23 = r6;
        HttpBody r24 = r7;
        return r3.copy(r4, r5, r23, r24, r21, r22, r20, r112, r110, r111, r18, r19);
    }

    @NotNull
    public final String component1() {
        return this.baseURL;
    }

    public final int component10() {
        return this.readTimeout;
    }

    public final int component11() {
        return this.writeTimeout;
    }

    public final int component12() {
        return this.callTimeout;
    }

    @NotNull
    public final String component2() {
        return this.path;
    }

    @NotNull
    public final RequestType component3() {
        return this.method;
    }

    @NotNull
    public final HttpBody component4() {
        return this.body;
    }

    @NotNull
    public final Map<String, List<String>> component5() {
        return this.headers;
    }

    @NotNull
    public final Map<String, String> component6() {
        return this.parameters;
    }

    @NotNull
    public final String component7() {
        return this.scheme;
    }

    @Nullable
    public final Integer component8() {
        return this.port;
    }

    public final int component9() {
        return this.connectTimeout;
    }

    @NotNull
    public final HttpRequest copy(@NotNull String r15, @NotNull String r16, @NotNull RequestType r17, @NotNull HttpBody r18, @NotNull Map<String, ? extends List<String>> r19, @NotNull Map<String, String> r20, @NotNull String r21, @Nullable Integer r22, int r23, int r24, int r25, int r26) {
        Intrinsics.h(r15, "baseURL");
        Intrinsics.h(r16, "path");
        Intrinsics.h(r17, "method");
        Intrinsics.h(r18, "body");
        Intrinsics.h(r19, "headers");
        Intrinsics.h(r20, "parameters");
        Intrinsics.h(r21, "scheme");
        return new HttpRequest(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof HttpRequest) == true) goto L8;
        return false;
    L8:
        HttpRequest r6 = (HttpRequest) r5;
        if (Intrinsics.c(this.baseURL, r6.baseURL) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.path, r6.path) == true) goto L15;
        return false;
    L15:
        if (this.method == r6.method) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.body, r6.body) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.headers, r6.headers) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.parameters, r6.parameters) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.scheme, r6.scheme) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.port, r6.port) == true) goto L33;
        return false;
    L33:
        if (this.connectTimeout == r6.connectTimeout) goto L36;
        return false;
    L36:
        if (this.readTimeout == r6.readTimeout) goto L39;
        return false;
    L39:
        if (this.writeTimeout == r6.writeTimeout) goto L42;
        return false;
    L42:
        if (this.callTimeout == r6.callTimeout) goto L44;
        return false;
    L44:
        return true;
    }

    @NotNull
    public final String getBaseURL() {
        return this.baseURL;
    }

    @NotNull
    public final HttpBody getBody() {
        return this.body;
    }

    public final int getCallTimeout() {
        return this.callTimeout;
    }

    public final int getConnectTimeout() {
        return this.connectTimeout;
    }

    @NotNull
    public final Map<String, List<String>> getHeaders() {
        return this.headers;
    }

    @NotNull
    public final RequestType getMethod() {
        return this.method;
    }

    @NotNull
    public final Map<String, String> getParameters() {
        return this.parameters;
    }

    @NotNull
    public final String getPath() {
        return this.path;
    }

    @Nullable
    public final Integer getPort() {
        return this.port;
    }

    public final int getReadTimeout() {
        return this.readTimeout;
    }

    @NotNull
    public final String getScheme() {
        return this.scheme;
    }

    public final int getWriteTimeout() {
        return this.writeTimeout;
    }

    public int hashCode() {
        int r3 = ((((((((((((this.baseURL.hashCode() * 31) + this.path.hashCode()) * 31) + this.method.hashCode()) * 31) + this.body.hashCode()) * 31) + this.headers.hashCode()) * 31) + this.parameters.hashCode()) * 31) + this.scheme.hashCode()) * 31;
        Integer r4 = this.port;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return ((((((((r3 + r5) * 31) + Integer.hashCode(this.connectTimeout)) * 31) + Integer.hashCode(this.readTimeout)) * 31) + Integer.hashCode(this.writeTimeout)) * 31) + Integer.hashCode(this.callTimeout);
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "HttpRequest(baseURL=" + this.baseURL + ", path=" + this.path + ", method=" + this.method + ", body=" + this.body + ", headers=" + this.headers + ", parameters=" + this.parameters + ", scheme=" + this.scheme + ", port=" + this.port + ", connectTimeout=" + this.connectTimeout + ", readTimeout=" + this.readTimeout + ", writeTimeout=" + this.writeTimeout + ", callTimeout=" + this.callTimeout + ')';
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r17, @NotNull String r18) {
        Intrinsics.h(r17, "baseURL");
        Intrinsics.h(r18, "path");
        RequestType r4 = null;
        HttpBody r5 = null;
        Map r6 = null;
        Map r7 = null;
        String r8 = null;
        Integer r9 = null;
        int r10 = 0;
        int r11 = 0;
        int r12 = 0;
        int r13 = 0;
        this(r17, r18, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, 4092, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r17, @NotNull String r18, @NotNull RequestType r19) {
        Intrinsics.h(r17, "baseURL");
        Intrinsics.h(r18, "path");
        Intrinsics.h(r19, "method");
        HttpBody r5 = null;
        Map r6 = null;
        Map r7 = null;
        String r8 = null;
        Integer r9 = null;
        int r10 = 0;
        int r11 = 0;
        int r12 = 0;
        int r13 = 0;
        this(r17, r18, r19, r5, r6, r7, r8, r9, r10, r11, r12, r13, 4088, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r17, @NotNull String r18, @NotNull RequestType r19, @NotNull HttpBody r20) {
        Intrinsics.h(r17, "baseURL");
        Intrinsics.h(r18, "path");
        Intrinsics.h(r19, "method");
        Intrinsics.h(r20, "body");
        Map r6 = null;
        Map r7 = null;
        String r8 = null;
        Integer r9 = null;
        int r10 = 0;
        int r11 = 0;
        int r12 = 0;
        int r13 = 0;
        this(r17, r18, r19, r20, r6, r7, r8, r9, r10, r11, r12, r13, 4080, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r17, @NotNull String r18, @NotNull RequestType r19, @NotNull HttpBody r20, @NotNull Map<String, ? extends List<String>> r21) {
        Intrinsics.h(r17, "baseURL");
        Intrinsics.h(r18, "path");
        Intrinsics.h(r19, "method");
        Intrinsics.h(r20, "body");
        Intrinsics.h(r21, "headers");
        Map r7 = null;
        String r8 = null;
        Integer r9 = null;
        int r10 = 0;
        int r11 = 0;
        int r12 = 0;
        int r13 = 0;
        this(r17, r18, r19, r20, r21, r7, r8, r9, r10, r11, r12, r13, 4064, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r17, @NotNull String r18, @NotNull RequestType r19, @NotNull HttpBody r20, @NotNull Map<String, ? extends List<String>> r21, @NotNull Map<String, String> r22) {
        Intrinsics.h(r17, "baseURL");
        Intrinsics.h(r18, "path");
        Intrinsics.h(r19, "method");
        Intrinsics.h(r20, "body");
        Intrinsics.h(r21, "headers");
        Intrinsics.h(r22, "parameters");
        String r8 = null;
        Integer r9 = null;
        int r10 = 0;
        int r11 = 0;
        int r12 = 0;
        int r13 = 0;
        this(r17, r18, r19, r20, r21, r22, r8, r9, r10, r11, r12, r13, 4032, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r17, @NotNull String r18, @NotNull RequestType r19, @NotNull HttpBody r20, @NotNull Map<String, ? extends List<String>> r21, @NotNull Map<String, String> r22, @NotNull String r23) {
        Intrinsics.h(r17, "baseURL");
        Intrinsics.h(r18, "path");
        Intrinsics.h(r19, "method");
        Intrinsics.h(r20, "body");
        Intrinsics.h(r21, "headers");
        Intrinsics.h(r22, "parameters");
        Intrinsics.h(r23, "scheme");
        Integer r9 = null;
        int r10 = 0;
        int r11 = 0;
        int r12 = 0;
        int r13 = 0;
        this(r17, r18, r19, r20, r21, r22, r23, r9, r10, r11, r12, r13, 3968, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r17, @NotNull String r18, @NotNull RequestType r19, @NotNull HttpBody r20, @NotNull Map<String, ? extends List<String>> r21, @NotNull Map<String, String> r22, @NotNull String r23, @Nullable Integer r24) {
        Intrinsics.h(r17, "baseURL");
        Intrinsics.h(r18, "path");
        Intrinsics.h(r19, "method");
        Intrinsics.h(r20, "body");
        Intrinsics.h(r21, "headers");
        Intrinsics.h(r22, "parameters");
        Intrinsics.h(r23, "scheme");
        int r10 = 0;
        int r11 = 0;
        int r12 = 0;
        int r13 = 0;
        this(r17, r18, r19, r20, r21, r22, r23, r24, r10, r11, r12, r13, 3840, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r17, @NotNull String r18, @NotNull RequestType r19, @NotNull HttpBody r20, @NotNull Map<String, ? extends List<String>> r21, @NotNull Map<String, String> r22, @NotNull String r23, @Nullable Integer r24, int r25) {
        Intrinsics.h(r17, "baseURL");
        Intrinsics.h(r18, "path");
        Intrinsics.h(r19, "method");
        Intrinsics.h(r20, "body");
        Intrinsics.h(r21, "headers");
        Intrinsics.h(r22, "parameters");
        Intrinsics.h(r23, "scheme");
        int r11 = 0;
        int r12 = 0;
        int r13 = 0;
        this(r17, r18, r19, r20, r21, r22, r23, r24, r25, r11, r12, r13, RendererCapabilities.AUDIO_OFFLOAD_SUPPORT_MASK, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r17, @NotNull String r18, @NotNull RequestType r19, @NotNull HttpBody r20, @NotNull Map<String, ? extends List<String>> r21, @NotNull Map<String, String> r22, @NotNull String r23, @Nullable Integer r24, int r25, int r26) {
        Intrinsics.h(r17, "baseURL");
        Intrinsics.h(r18, "path");
        Intrinsics.h(r19, "method");
        Intrinsics.h(r20, "body");
        Intrinsics.h(r21, "headers");
        Intrinsics.h(r22, "parameters");
        Intrinsics.h(r23, "scheme");
        int r12 = 0;
        int r13 = 0;
        this(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r12, r13, 3072, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r17, @NotNull String r18, @NotNull RequestType r19, @NotNull HttpBody r20, @NotNull Map<String, ? extends List<String>> r21, @NotNull Map<String, String> r22, @NotNull String r23, @Nullable Integer r24, int r25, int r26, int r27) {
        Intrinsics.h(r17, "baseURL");
        Intrinsics.h(r18, "path");
        Intrinsics.h(r19, "method");
        Intrinsics.h(r20, "body");
        Intrinsics.h(r21, "headers");
        Intrinsics.h(r22, "parameters");
        Intrinsics.h(r23, "scheme");
        int r13 = 0;
        this(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r13, 2048, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public HttpRequest(@NotNull String r3, @NotNull String r4, @NotNull RequestType r5, @NotNull HttpBody r6, @NotNull Map<String, ? extends List<String>> r7, @NotNull Map<String, String> r8, @NotNull String r9, @Nullable Integer r10, int r11, int r12, int r13, int r14) {
        Intrinsics.h(r3, "baseURL");
        Intrinsics.h(r4, "path");
        Intrinsics.h(r5, "method");
        Intrinsics.h(r6, "body");
        Intrinsics.h(r7, "headers");
        Intrinsics.h(r8, "parameters");
        Intrinsics.h(r9, "scheme");
        this.baseURL = r3;
        this.path = r4;
        this.method = r5;
        this.body = r6;
        this.headers = r7;
        this.parameters = r8;
        this.scheme = r9;
        this.port = r10;
        this.connectTimeout = r11;
        this.readTimeout = r12;
        this.writeTimeout = r13;
        this.callTimeout = r14;
    }

    public /* synthetic */ HttpRequest(String r13, String r14, RequestType r15, HttpBody r16, Map r17, Map r18, String r19, Integer r20, int r21, int r22, int r23, int r24, int r25, DefaultConstructorMarker r26) {
        if ((r25 & 2) == 0) goto L5;
        String r3 = "";
    L7:
        if ((r25 & 4) == 0) goto L9;
        RequestType r4 = RequestType.GET;
    L11:
        if ((r25 & 8) == 0) goto L13;
        HttpBody r5 = HttpBody.EmptyBody.INSTANCE;
    L15:
        if ((r25 & 16) == 0) goto L17;
        Map r6 = MapsKt.j();
    L19:
        if ((r25 & 32) == 0) goto L21;
        Map r7 = MapsKt.j();
    L23:
        if ((r25 & 64) == 0) goto L25;
        String r8 = "https";
    L27:
        if ((r25 & 128) == 0) goto L29;
        Integer r9 = null;
    L31:
        if ((r25 & 256) == 0) goto L33;
        int r10 = 30000;
    L35:
        if ((r25 & 512) == 0) goto L37;
        int r11 = 30000;
    L39:
        if ((r25 & 1024) == 0) goto L41;
        int r12 = 30000;
    L43:
        if ((r25 & 2048) == 0) goto L46;
        int r27 = 30000;
    L47:
        this(r13, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r27);
        return;
    L46:
        r27 = r24;
        goto L47
    L41:
        r12 = r23;
        goto L43
    L37:
        r11 = r22;
        goto L39
    L33:
        r10 = r21;
        goto L35
    L29:
        r9 = r20;
        goto L31
    L25:
        r8 = r19;
        goto L27
    L21:
        r7 = r18;
        goto L23
    L17:
        r6 = r17;
        goto L19
    L13:
        r5 = r16;
        goto L15
    L9:
        r4 = r15;
        goto L11
    L5:
        r3 = r14;
        goto L7
    }
}
