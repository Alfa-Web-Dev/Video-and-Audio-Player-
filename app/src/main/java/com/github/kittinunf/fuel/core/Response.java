package com.github.kittinunf.fuel.core;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.github.kittinunf.fuel.core.requests.DefaultBody;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import cz.msebera.android.httpclient.message.TokenParser;
import java.net.URL;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0012\n\u0002\b\u0004\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u00016BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\"\u0010\u0013\u001a\f\u0012\u0004\u0012\u00020\u00060\u0011j\u0002`\u00122\u0006\u0010\u0010\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016JL\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010%\u001a\u0004\b&\u0010\u0016R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\"\u0010\r\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010/\u001a\u0004\b'\u00100\"\u0004\b1\u00102R\u0011\u00105\u001a\u0002038F¢\u0006\u0006\u001a\u0004\b+\u00104¨\u00067"}, d2 = {"Lcom/github/kittinunf/fuel/core/Response;", "", "Ljava/net/URL;", "url", "", "statusCode", "", "responseMessage", "Lcom/github/kittinunf/fuel/core/Headers;", "headers", "", "contentLength", "Lcom/github/kittinunf/fuel/core/Body;", "body", "<init>", "(Ljava/net/URL;ILjava/lang/String;Lcom/github/kittinunf/fuel/core/Headers;JLcom/github/kittinunf/fuel/core/Body;)V", "header", "", "Lcom/github/kittinunf/fuel/core/HeaderValues;", "c", "(Ljava/lang/String;)Ljava/util/Collection;", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "(Ljava/net/URL;ILjava/lang/String;Lcom/github/kittinunf/fuel/core/Headers;JLcom/github/kittinunf/fuel/core/Body;)Lcom/github/kittinunf/fuel/core/Response;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/net/URL;", "getUrl", "()Ljava/net/URL;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "g", "Ljava/lang/String;", "f", "d", "Lcom/github/kittinunf/fuel/core/Headers;", "getHeaders", "()Lcom/github/kittinunf/fuel/core/Headers;", "e", "J", "getContentLength", "()J", "Lcom/github/kittinunf/fuel/core/Body;", "()Lcom/github/kittinunf/fuel/core/Body;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/github/kittinunf/fuel/core/Body;)V", "", "()[B", "data", "Companion", "fuel"}, k = 1, mv = {1, 4, 0})
public final class Response {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Companion f32304g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final URL f32305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f32306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f32307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Headers f32308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f32309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Body f32310f;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/github/kittinunf/fuel/core/Response$Companion;", "", "<init>", "()V", "Ljava/net/URL;", "url", "Lcom/github/kittinunf/fuel/core/Response;", "a", "(Ljava/net/URL;)Lcom/github/kittinunf/fuel/core/Response;", "fuel"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ Response b(Companion r3, URL r4, int r5, Object r6) {
            if ((r5 & 1) == 0) goto L6;
            r4 = new URL("http://.");
        L6:
            return r3.a(r4);
        }

        public final Response a(URL r12) {
            Intrinsics.h(r12, "url");
            int r3 = 0;
            String r4 = null;
            Headers r5 = null;
            long r6 = 0;
            Body r8 = null;
            return new Response(r12, r3, r4, r5, r6, r8, 62, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }
    }

    static {
        f32304g = new Companion(null);
    }

    public Response(URL r3, int r4, String r5, Headers r6, long r7, Body r8) {
        Intrinsics.h(r3, "url");
        Intrinsics.h(r5, "responseMessage");
        Intrinsics.h(r6, "headers");
        Intrinsics.h(r8, "body");
        this.f32305a = r3;
        this.f32306b = r4;
        this.f32307c = r5;
        this.f32308d = r6;
        this.f32309e = r7;
        this.f32310f = r8;
    }

    public static /* synthetic */ Response b(Response r3, URL r4, int r5, String r6, Headers r7, long r8, Body r9, int r10, Object r11) {
        if ((r10 & 1) == 0) goto L6;
        r4 = r3.f32305a;
    L6:
        if ((r10 & 2) == 0) goto L9;
        r5 = r3.f32306b;
    L9:
        if ((r10 & 4) == 0) goto L12;
        r6 = r3.f32307c;
    L12:
        if ((r10 & 8) == 0) goto L15;
        r7 = r3.f32308d;
    L15:
        if ((r10 & 16) == 0) goto L18;
        r8 = r3.f32309e;
    L18:
        if ((r10 & 32) == 0) goto L20;
        r9 = r3.f32310f;
    L20:
        Body r12 = r9;
        long r13 = r8;
        String r14 = r6;
        Headers r15 = r7;
        return r3.a(r4, r5, r14, r15, r13, r12);
    }

    public final Response a(URL r10, int r11, String r12, Headers r13, long r14, Body r16) {
        Intrinsics.h(r10, "url");
        Intrinsics.h(r12, "responseMessage");
        Intrinsics.h(r13, "headers");
        Intrinsics.h(r16, "body");
        return new Response(r10, r11, r12, r13, r14, r16);
    }

    public final Collection c(String r3) {
        Intrinsics.h(r3, "header");
        return this.f32308d.get(r3);
    }

    public final Body d() {
        return this.f32310f;
    }

    public final byte[] e() {
        return this.f32310f.toByteArray();
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L4;
        return true;
    L4:
        if ((r5 instanceof Response) == false) goto L18;
        Response r6 = (Response) r5;
        if (Intrinsics.c(this.f32305a, r6.f32305a) == true) goto L8;
        return false;
    L8:
        if (this.f32306b == r6.f32306b) goto L10;
        return false;
    L10:
        if (Intrinsics.c(this.f32307c, r6.f32307c) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f32308d, r6.f32308d) == true) goto L14;
        return false;
    L14:
        if (this.f32309e == r6.f32309e) goto L16;
        return false;
    L16:
        if (Intrinsics.c(this.f32310f, r6.f32310f) == true) goto L28;
        return false;
    L28:
        return true;
    L18:
        return false;
    }

    public final String f() {
        return this.f32307c;
    }

    public final int g() {
        return this.f32306b;
    }

    public final void h(Body r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f32310f = r3;
    }

    public int hashCode() {
        URL r3 = this.f32305a;
        int r4 = 0;
        if (r3 == null) goto L5;
        int r5 = r3.hashCode();
    L6:
        int r6 = ((r5 * 31) + this.f32306b) * 31;
        String r7 = this.f32307c;
        if (r7 == null) goto L9;
        int r8 = r7.hashCode();
    L10:
        int r9 = (r6 + r8) * 31;
        Headers r10 = this.f32308d;
        if (r10 == null) goto L13;
        int r11 = r10.hashCode();
    L14:
        int r12 = (r9 + r11) * 31;
        long r13 = this.f32309e;
        int r14 = (r12 + ((int) (r13 ^ (r13 >>> 32)))) * 31;
        Body r15 = this.f32310f;
        if (r15 == null) goto L18;
        r4 = r15.hashCode();
    L18:
        return r14 + r4;
    L13:
        r11 = 0;
        goto L14
    L9:
        r8 = 0;
        goto L10
    L5:
        r5 = 0;
        goto L6
    }

    public String toString() {
        final StringBuilder r3 = new StringBuilder();
        r3.append("<-- " + this.f32306b + TokenParser.SP + this.f32305a);
        Intrinsics.g(r3, "append(value)");
        StringsKt.q(r3);
        r3.append("Response : " + this.f32307c);
        Intrinsics.g(r3, "append(value)");
        StringsKt.q(r3);
        r3.append("Length : " + this.f32309e);
        Intrinsics.g(r3, "append(value)");
        StringsKt.q(r3);
        r3.append("Body : " + this.f32310f.c((String) CollectionsKt.E0(this.f32308d.get("Content-Type"))));
        Intrinsics.g(r3, "append(value)");
        StringsKt.q(r3);
        r3.append("Headers : (" + this.f32308d.size() + ')');
        Intrinsics.g(r3, "append(value)");
        StringsKt.q(r3);
        Headers.s(this.f32308d, new Response$toString$1$appendHeaderWithValue$1(r3), null, 2, null);
        String r4 = r3.toString();
        Intrinsics.g(r4, "StringBuilder().apply(builderAction).toString()");
        return r4;
    }

    public /* synthetic */ Response(URL r9, int r10, String r11, Headers r12, long r13, Body r15, int r16, DefaultConstructorMarker r17) {
        if ((r16 & 2) == 0) goto L5;
        r10 = -1;
    L5:
        int r3 = r10;
        if ((r16 & 4) == 0) goto L8;
        r11 = "";
    L8:
        String r4 = r11;
        if ((r16 & 8) == 0) goto L11;
        r12 = new Headers();
    L11:
        Headers r5 = r12;
        if ((r16 & 16) == 0) goto L14;
        long r6 = 0;
    L16:
        if ((r16 & 32) == 0) goto L19;
        Body r7 = new DefaultBody(null, null, null, 7, null);
    L20:
        this(r9, r3, r4, r5, r6, r7);
        return;
    L19:
        r7 = r15;
        goto L20
    L14:
        r6 = r13;
        goto L16
    }
}
