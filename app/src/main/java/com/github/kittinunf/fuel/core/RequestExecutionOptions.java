package com.github.kittinunf.fuel.core;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u001f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fj\u0002`\u000e\u0012\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010j\u0002`\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0019\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010)\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b\u0019\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010,\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010(R\"\u00102\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u0010 \"\u0004\b0\u00101R\"\u00106\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010.\u001a\u0004\b4\u0010 \"\u0004\b5\u00101R$\u0010<\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b3\u00109\"\u0004\b:\u0010;R$\u0010>\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u00108\u001a\u0004\b*\u00109\"\u0004\b=\u0010;R$\u0010B\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u00108\u001a\u0004\b@\u00109\"\u0004\bA\u0010;R8\u0010J\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00170\fj\u0002`D0C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bE\u0010G\"\u0004\bH\u0010IR\"\u0010O\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010K\u001a\u0004\b7\u0010L\"\u0004\bM\u0010NR2\u0010W\u001a\u0012\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\"0\fj\u0002`P8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR'\u0010X\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00170\fj\u0002`D8\u0006¢\u0006\f\n\u0004\b+\u0010R\u001a\u0004\b?\u0010TR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b-\u0010[R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bS\u0010\\\u001a\u0004\b]\u0010^R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b]\u0010_\u001a\u0004\b\u0018\u0010`R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b/\u0010a\u001a\u0004\bb\u0010cR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b4\u0010d\u001a\u0004\be\u0010fR'\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fj\u0002`\u000e8\u0006¢\u0006\f\n\u0004\b@\u0010R\u001a\u0004\bQ\u0010TR8\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010j\u0002`\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010g\u001a\u0004\bY\u0010h\"\u0004\bi\u0010j¨\u0006k"}, d2 = {"Lcom/github/kittinunf/fuel/core/RequestExecutionOptions;", "", "Lcom/github/kittinunf/fuel/core/Client;", "client", "Ljavax/net/ssl/SSLSocketFactory;", "socketFactory", "Ljavax/net/ssl/HostnameVerifier;", "hostnameVerifier", "Ljava/util/concurrent/ExecutorService;", "executorService", "Ljava/util/concurrent/Executor;", "callbackExecutor", "Lkotlin/Function1;", "Lcom/github/kittinunf/fuel/core/Request;", "Lcom/github/kittinunf/fuel/core/RequestTransformer;", "requestTransformer", "Lkotlin/Function2;", "Lcom/github/kittinunf/fuel/core/Response;", "Lcom/github/kittinunf/fuel/core/ResponseTransformer;", "responseTransformer", "<init>", "(Lcom/github/kittinunf/fuel/core/Client;Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/HostnameVerifier;Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/Function0;", "", "f", "a", "(Lkotlin/jvm/functions/Function0;)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/github/kittinunf/fuel/core/Progress;", "Lcom/github/kittinunf/fuel/core/Progress;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/github/kittinunf/fuel/core/Progress;", "requestProgress", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, CampaignEx.JSON_KEY_AD_K, "responseProgress", "c", "I", "o", CmcdData.STREAMING_FORMAT_SS, "(I)V", "timeoutInMillisecond", "d", "p", "t", "timeoutReadInMillisecond", "e", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setDecodeContent", "(Ljava/lang/Boolean;)V", "decodeContent", "setAllowRedirects", "allowRedirects", "g", CampaignEx.JSON_KEY_AD_Q, "setUseHttpCache", "useHttpCache", "", "Lcom/github/kittinunf/fuel/core/InterruptCallback;", CmcdData.STREAMING_FORMAT_HLS, "Ljava/util/Collection;", "()Ljava/util/Collection;", "setInterruptCallbacks", "(Ljava/util/Collection;)V", "interruptCallbacks", "Z", "()Z", "r", "(Z)V", "forceMethods", "Lcom/github/kittinunf/fuel/core/ResponseValidator;", "j", "Lkotlin/jvm/functions/Function1;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lkotlin/jvm/functions/Function1;", "setResponseValidator", "(Lkotlin/jvm/functions/Function1;)V", "responseValidator", "interruptCallback", CmcdData.STREAM_TYPE_LIVE, "Lcom/github/kittinunf/fuel/core/Client;", "()Lcom/github/kittinunf/fuel/core/Client;", "Ljavax/net/ssl/SSLSocketFactory;", "n", "()Ljavax/net/ssl/SSLSocketFactory;", "Ljavax/net/ssl/HostnameVerifier;", "()Ljavax/net/ssl/HostnameVerifier;", "Ljava/util/concurrent/ExecutorService;", "getExecutorService", "()Ljava/util/concurrent/ExecutorService;", "Ljava/util/concurrent/Executor;", "getCallbackExecutor", "()Ljava/util/concurrent/Executor;", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "setResponseTransformer", "(Lkotlin/jvm/functions/Function2;)V", "fuel"}, k = 1, mv = {1, 4, 0})
public final class RequestExecutionOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Progress f32281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Progress f32282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f32283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f32284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f32285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f32286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Boolean f32287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Collection f32288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f32289i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Function1 f32290j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Function1 f32291k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Client f32292l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final SSLSocketFactory f32293m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final HostnameVerifier f32294n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ExecutorService f32295o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Executor f32296p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Function1 f32297q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Function2 f32298r;

    public RequestExecutionOptions(Client r3, SSLSocketFactory r4, HostnameVerifier r5, ExecutorService r6, Executor r7, Function1 r8, Function2 r9) {
        Intrinsics.h(r3, "client");
        Intrinsics.h(r6, "executorService");
        Intrinsics.h(r7, "callbackExecutor");
        Intrinsics.h(r8, "requestTransformer");
        Intrinsics.h(r9, "responseTransformer");
        this.f32292l = r3;
        this.f32293m = r4;
        this.f32294n = r5;
        this.f32295o = r6;
        this.f32296p = r7;
        this.f32297q = r8;
        this.f32298r = r9;
        this.f32281a = new Progress(null, 1, null);
        this.f32282b = new Progress(null, 1, null);
        this.f32283c = 15000;
        this.f32284d = 15000;
        this.f32288h = new ArrayList();
        this.f32290j = RequestExecutionOptions$responseValidator$1.f32302i;
        this.f32291k = new RequestExecutionOptions$interruptCallback$1(this);
    }

    public final void a(final Function0 r3) {
        Intrinsics.h(r3, "f");
        this.f32296p.execute(new RequestExecutionOptionsKt$sam$java_lang_Runnable$0(r3));
    }

    public final Boolean b() {
        return this.f32286f;
    }

    public final Client c() {
        return this.f32292l;
    }

    public final Boolean d() {
        return this.f32285e;
    }

    public final boolean e() {
        return this.f32289i;
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L4;
        return true;
    L4:
        if ((r3 instanceof RequestExecutionOptions) == false) goto L20;
        RequestExecutionOptions r4 = (RequestExecutionOptions) r3;
        if (Intrinsics.c(this.f32292l, r4.f32292l) == true) goto L8;
        return false;
    L8:
        if (Intrinsics.c(this.f32293m, r4.f32293m) == true) goto L10;
        return false;
    L10:
        if (Intrinsics.c(this.f32294n, r4.f32294n) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f32295o, r4.f32295o) == true) goto L14;
        return false;
    L14:
        if (Intrinsics.c(this.f32296p, r4.f32296p) == true) goto L16;
        return false;
    L16:
        if (Intrinsics.c(this.f32297q, r4.f32297q) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f32298r, r4.f32298r) == true) goto L31;
        return false;
    L31:
        return true;
    L20:
        return false;
    }

    public final HostnameVerifier f() {
        return this.f32294n;
    }

    public final Function1 g() {
        return this.f32291k;
    }

    public final Collection h() {
        return this.f32288h;
    }

    public int hashCode() {
        Client r3 = this.f32292l;
        int r4 = 0;
        if (r3 == null) goto L5;
        int r5 = r3.hashCode();
    L6:
        int r6 = r5 * 31;
        SSLSocketFactory r7 = this.f32293m;
        if (r7 == null) goto L9;
        int r8 = r7.hashCode();
    L10:
        int r9 = (r6 + r8) * 31;
        HostnameVerifier r10 = this.f32294n;
        if (r10 == null) goto L13;
        int r11 = r10.hashCode();
    L14:
        int r12 = (r9 + r11) * 31;
        ExecutorService r13 = this.f32295o;
        if (r13 == null) goto L17;
        int r14 = r13.hashCode();
    L18:
        int r15 = (r12 + r14) * 31;
        Executor r16 = this.f32296p;
        if (r16 == null) goto L21;
        int r17 = r16.hashCode();
    L22:
        int r18 = (r15 + r17) * 31;
        Function1 r19 = this.f32297q;
        if (r19 == null) goto L25;
        int r20 = r19.hashCode();
    L26:
        int r21 = (r18 + r20) * 31;
        Function2 r22 = this.f32298r;
        if (r22 == null) goto L30;
        r4 = r22.hashCode();
    L30:
        return r21 + r4;
    L25:
        r20 = 0;
        goto L26
    L21:
        r17 = 0;
        goto L22
    L17:
        r14 = 0;
        goto L18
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

    public final Progress i() {
        return this.f32281a;
    }

    public final Function1 j() {
        return this.f32297q;
    }

    public final Progress k() {
        return this.f32282b;
    }

    public final Function2 l() {
        return this.f32298r;
    }

    public final Function1 m() {
        return this.f32290j;
    }

    public final SSLSocketFactory n() {
        return this.f32293m;
    }

    public final int o() {
        return this.f32283c;
    }

    public final int p() {
        return this.f32284d;
    }

    public final Boolean q() {
        return this.f32287g;
    }

    public final void r(boolean r3) {
        this.f32289i = r3;
    }

    public final void s(int r3) {
        this.f32283c = r3;
    }

    public final void t(int r3) {
        this.f32284d = r3;
    }

    public String toString() {
        return "RequestExecutionOptions(client=" + this.f32292l + ", socketFactory=" + this.f32293m + ", hostnameVerifier=" + this.f32294n + ", executorService=" + this.f32295o + ", callbackExecutor=" + this.f32296p + ", requestTransformer=" + this.f32297q + ", responseTransformer=" + this.f32298r + ")";
    }
}
