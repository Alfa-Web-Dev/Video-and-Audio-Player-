package com.unity3d.ads.network.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0001HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0004HÆ\u0003J\u0015\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/unity3d/ads/network/model/HttpResponse;", "", "body", "statusCode", "", "headers", "", "", "urlString", "<init>", "(Ljava/lang/Object;ILjava/util/Map;Ljava/lang/String;)V", "getBody", "()Ljava/lang/Object;", "getStatusCode", "()I", "getHeaders", "()Ljava/util/Map;", "getUrlString", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpResponse {

    @NotNull
    private final Object body;

    @NotNull
    private final Map<String, Object> headers;
    private final int statusCode;

    @NotNull
    private final String urlString;

    @JvmOverloads
    public HttpResponse(@NotNull Object r9) {
        Intrinsics.h(r9, "body");
        int r3 = 0;
        Map r4 = null;
        String r5 = null;
        this(r9, r3, r4, r5, 14, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HttpResponse copy$default(HttpResponse r3, Object r4, int r5, Map r6, String r7, int r8, Object r9) {
        if ((r8 & 1) == 0) goto L6;
        r4 = r3.body;
    L6:
        if ((r8 & 2) == 0) goto L9;
        r5 = r3.statusCode;
    L9:
        if ((r8 & 4) == 0) goto L12;
        r6 = r3.headers;
    L12:
        if ((r8 & 8) == 0) goto L15;
        r7 = r3.urlString;
    L15:
        return r3.copy(r4, r5, r6, r7);
    }

    @NotNull
    public final Object component1() {
        return this.body;
    }

    public final int component2() {
        return this.statusCode;
    }

    @NotNull
    public final Map<String, Object> component3() {
        return this.headers;
    }

    @NotNull
    public final String component4() {
        return this.urlString;
    }

    @NotNull
    public final HttpResponse copy(@NotNull Object r3, int r4, @NotNull Map<String, ? extends Object> r5, @NotNull String r6) {
        Intrinsics.h(r3, "body");
        Intrinsics.h(r5, "headers");
        Intrinsics.h(r6, "urlString");
        return new HttpResponse(r3, r4, r5, r6);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof HttpResponse) == true) goto L8;
        return false;
    L8:
        HttpResponse r6 = (HttpResponse) r5;
        if (Intrinsics.c(this.body, r6.body) == true) goto L12;
        return false;
    L12:
        if (this.statusCode == r6.statusCode) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.headers, r6.headers) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.urlString, r6.urlString) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @NotNull
    public final Object getBody() {
        return this.body;
    }

    @NotNull
    public final Map<String, Object> getHeaders() {
        return this.headers;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    @NotNull
    public final String getUrlString() {
        return this.urlString;
    }

    public int hashCode() {
        return (((((this.body.hashCode() * 31) + Integer.hashCode(this.statusCode)) * 31) + this.headers.hashCode()) * 31) + this.urlString.hashCode();
    }

    @NotNull
    public String toString() {
        return "HttpResponse(body=" + this.body + ", statusCode=" + this.statusCode + ", headers=" + this.headers + ", urlString=" + this.urlString + ')';
    }

    @JvmOverloads
    public HttpResponse(@NotNull Object r9, int r10) {
        Intrinsics.h(r9, "body");
        Map r4 = null;
        String r5 = null;
        this(r9, r10, r4, r5, 12, null);
    }

    @JvmOverloads
    public HttpResponse(@NotNull Object r9, int r10, @NotNull Map<String, ? extends Object> r11) {
        Intrinsics.h(r9, "body");
        Intrinsics.h(r11, "headers");
        String r5 = null;
        this(r9, r10, r11, r5, 8, null);
    }

    @JvmOverloads
    public HttpResponse(@NotNull Object r3, int r4, @NotNull Map<String, ? extends Object> r5, @NotNull String r6) {
        Intrinsics.h(r3, "body");
        Intrinsics.h(r5, "headers");
        Intrinsics.h(r6, "urlString");
        this.body = r3;
        this.statusCode = r4;
        this.headers = r5;
        this.urlString = r6;
    }

    public /* synthetic */ HttpResponse(Object r3, int r4, Map r5, String r6, int r7, DefaultConstructorMarker r8) {
        if ((r7 & 2) == 0) goto L6;
        r4 = 200;
    L6:
        if ((r7 & 4) == 0) goto L9;
        r5 = MapsKt.j();
    L9:
        if ((r7 & 8) == 0) goto L11;
        r6 = "";
    L11:
        this(r3, r4, r5, r6);
    }
}
