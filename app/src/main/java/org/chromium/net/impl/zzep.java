package org.chromium.net.impl;

import android.util.Log;
import java.nio.ByteBuffer;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.Executor;
import org.chromium.net.ExperimentalUrlRequest;
import org.chromium.net.RequestFinishedInfo;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UrlRequest;

/* JADX INFO: loaded from: classes7.dex */
public final class zzep extends ExperimentalUrlRequest.Builder {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f98244x = "zzep";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CronetEngineBase f98245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f98246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final UrlRequest.Callback f98247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f98248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f98249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayList f98250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f98251g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f98252h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f98253i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Collection f98254j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private UploadDataProvider f98255k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Executor f98256l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f98257m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f98258n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f98259o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f98260p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f98261q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private RequestFinishedInfo.Listener f98262r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte[] f98263s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ByteBuffer f98264t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f98265u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f98266v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f98267w;

    static {
    }

    zzep(String r3, UrlRequest.Callback r4, Executor r5, CronetEngineBase r6) {
        this.f98250f = new ArrayList();
        this.f98253i = 3;
        this.f98265u = "";
        this.f98266v = -1;
        this.f98267w = 0;
        Objects.requireNonNull(r3, "URL is required.");
        this.f98246b = r3;
        Objects.requireNonNull(r4, "Callback is required.");
        this.f98247c = r4;
        Objects.requireNonNull(r5, "Executor is required.");
        this.f98248d = r5;
        Objects.requireNonNull(r6, "CronetEngine is required.");
        this.f98245a = r6;
    }

    public final zzep a(String r3, String r4) {
        Objects.requireNonNull(r3, "Invalid header name.");
        Objects.requireNonNull(r4, "Invalid header value.");
        if ("Accept-Encoding".equalsIgnoreCase(r3) == false) goto L8;
        String r5 = f98244x;
        if (Log.isLoggable(r5, 3) == false) goto L7;
        org.chromium.base.zzn.a(r5, "It's not necessary to set Accept-Encoding on requests - cronet will do this automatically for you, and setting it yourself has no effect. See https://crbug.com/581399 for details.", new Object[]{new Exception()});
    L7:
        return this;
    L8:
        this.f98250f.add(new AbstractMap.SimpleEntry(r3, r4));
        return this;
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder, org.chromium.net.UrlRequest.Builder
    public final /* bridge */ /* synthetic */ ExperimentalUrlRequest.Builder addHeader(String r3, String r4) {
        a(r3, r4);
        return this;
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder, org.chromium.net.UrlRequest.Builder
    public final /* bridge */ /* synthetic */ ExperimentalUrlRequest.Builder addRequestAnnotation(Object r3) {
        b(r3);
        return this;
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder, org.chromium.net.UrlRequest.Builder
    public final /* synthetic */ ExperimentalUrlRequest.Builder allowDirectExecutor() {
        this.f98257m = true;
        return this;
    }

    public final zzep b(Object r3) {
        Objects.requireNonNull(r3, "Invalid metrics annotation.");
        if (this.f98254j != null) goto L5;
        this.f98254j = new ArrayList();
    L5:
        this.f98254j.add(r3);
        return this;
    }

    @Override // org.chromium.net.UrlRequest.Builder
    public final /* synthetic */ UrlRequest.Builder bindToNetwork(long r3) {
        this.f98266v = r3;
        return this;
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder, org.chromium.net.UrlRequest.Builder
    public final ExperimentalUrlRequest build() {
        int r5 = this.f98253i;
        Collection r6 = this.f98254j;
        boolean r7 = this.f98251g;
        boolean r8 = this.f98252h;
        boolean r9 = this.f98257m;
        boolean r10 = this.f98258n;
        int r11 = this.f98259o;
        boolean r12 = this.f98260p;
        int r13 = this.f98261q;
        RequestFinishedInfo.Listener r14 = this.f98262r;
        int r15 = this.f98267w;
        long r3 = this.f98266v;
        String r4 = this.f98249e;
        if (r4 != null) goto L5;
        r4 = "GET";
    L5:
        String r18 = r4;
        UploadDataProvider r16 = this.f98255k;
        Executor r17 = this.f98256l;
        byte[] r19 = this.f98263s;
        ByteBuffer r20 = this.f98264t;
        String r21 = this.f98265u;
        ArrayList r22 = this.f98250f;
        return this.f98245a.b(this.f98246b, this.f98247c, this.f98248d, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r3, r18, r22, r16, r17, r19, r20, r21);
    }

    public final zzep c(int r3) {
        this.f98258n = true;
        this.f98259o = r3;
        return this;
    }

    public final zzep d(int r3) {
        this.f98260p = true;
        this.f98261q = r3;
        return this;
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder, org.chromium.net.UrlRequest.Builder
    public final /* synthetic */ ExperimentalUrlRequest.Builder disableCache() {
        this.f98251g = true;
        return this;
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder
    public final /* synthetic */ ExperimentalUrlRequest.Builder disableConnectionMigration() {
        this.f98252h = true;
        return this;
    }

    public final zzep e(UploadDataProvider r3, Executor r4) {
        Objects.requireNonNull(r3, "Invalid UploadDataProvider.");
        this.f98255k = r3;
        Objects.requireNonNull(r4, "Invalid UploadDataProvider Executor.");
        this.f98256l = r4;
        if (this.f98249e != null) goto L5;
        this.f98249e = "POST";
    L5:
        return this;
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder, org.chromium.net.UrlRequest.Builder
    public final ExperimentalUrlRequest.Builder setHttpMethod(String r3) {
        Objects.requireNonNull(r3, "Method is required.");
        this.f98249e = r3;
        return this;
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder
    public final /* synthetic */ ExperimentalUrlRequest.Builder setIdempotency(int r3) {
        this.f98267w = r3;
        return this;
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder, org.chromium.net.UrlRequest.Builder
    public final /* synthetic */ ExperimentalUrlRequest.Builder setPriority(int r3) {
        this.f98253i = r3;
        return this;
    }

    @Override // org.chromium.net.UrlRequest.Builder
    public final /* bridge */ /* synthetic */ UrlRequest.Builder setRawCompressionDictionary(byte[] r3, ByteBuffer r4, String r5) {
        Objects.requireNonNull(r3, "Hash is required");
        this.f98263s = r3;
        if (r3.length != 32) goto L7;
        Objects.requireNonNull(r4, "Dictionary is required");
        this.f98264t = r4;
        zzel.a(r4);
        Objects.requireNonNull(r5, "Dictionary ID cannot be null. If missing, pass an empty string");
        this.f98265u = r5;
        return this;
    L7:
        throw new IllegalArgumentException("SHA-256 hashes are supposed to be 32 bytes");
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder, org.chromium.net.UrlRequest.Builder
    public final /* synthetic */ ExperimentalUrlRequest.Builder setRequestFinishedListener(RequestFinishedInfo.Listener r3) {
        this.f98262r = r3;
        return this;
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder, org.chromium.net.UrlRequest.Builder
    public final /* bridge */ /* synthetic */ ExperimentalUrlRequest.Builder setTrafficStatsTag(int r3) {
        c(r3);
        return this;
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder, org.chromium.net.UrlRequest.Builder
    public final /* bridge */ /* synthetic */ ExperimentalUrlRequest.Builder setTrafficStatsUid(int r3) {
        d(r3);
        return this;
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder, org.chromium.net.UrlRequest.Builder
    public final /* bridge */ /* synthetic */ ExperimentalUrlRequest.Builder setUploadDataProvider(UploadDataProvider r3, Executor r4) {
        e(r3, r4);
        return this;
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder, org.chromium.net.UrlRequest.Builder
    public final /* bridge */ /* synthetic */ UrlRequest.Builder addHeader(String r3, String r4) {
        a(r3, r4);
        return this;
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder, org.chromium.net.UrlRequest.Builder
    public final /* bridge */ /* synthetic */ UrlRequest.Builder addRequestAnnotation(Object r3) {
        b(r3);
        return this;
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder, org.chromium.net.UrlRequest.Builder
    public final /* synthetic */ UrlRequest.Builder allowDirectExecutor() {
        this.f98257m = true;
        return this;
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder, org.chromium.net.UrlRequest.Builder
    public final /* bridge */ /* synthetic */ UrlRequest build() {
        return build();
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder, org.chromium.net.UrlRequest.Builder
    public final /* synthetic */ UrlRequest.Builder disableCache() {
        this.f98251g = true;
        return this;
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder, org.chromium.net.UrlRequest.Builder
    public final /* bridge */ /* synthetic */ UrlRequest.Builder setHttpMethod(String r3) {
        setHttpMethod(r3);
        return this;
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder, org.chromium.net.UrlRequest.Builder
    public final /* synthetic */ UrlRequest.Builder setPriority(int r3) {
        this.f98253i = r3;
        return this;
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder, org.chromium.net.UrlRequest.Builder
    public final /* synthetic */ UrlRequest.Builder setRequestFinishedListener(RequestFinishedInfo.Listener r3) {
        this.f98262r = r3;
        return this;
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder, org.chromium.net.UrlRequest.Builder
    public final /* bridge */ /* synthetic */ UrlRequest.Builder setTrafficStatsTag(int r3) {
        c(r3);
        return this;
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder, org.chromium.net.UrlRequest.Builder
    public final /* bridge */ /* synthetic */ UrlRequest.Builder setTrafficStatsUid(int r3) {
        d(r3);
        return this;
    }

    @Override // org.chromium.net.ExperimentalUrlRequest.Builder, org.chromium.net.UrlRequest.Builder
    public final /* bridge */ /* synthetic */ UrlRequest.Builder setUploadDataProvider(UploadDataProvider r3, Executor r4) {
        e(r3, r4);
        return this;
    }
}
