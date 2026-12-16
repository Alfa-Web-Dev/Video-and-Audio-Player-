package com.google.api.client.googleapis.media;

import androidx.webkit.ProxyConfig;
import com.google.api.client.googleapis.MethodOverride;
import com.google.api.client.http.AbstractInputStreamContent;
import com.google.api.client.http.ByteArrayContent;
import com.google.api.client.http.EmptyContent;
import com.google.api.client.http.GZipEncoding;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpContent;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestFactory;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.InputStreamContent;
import com.google.api.client.http.MultipartContent;
import com.google.api.client.util.ByteStreams;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.Sleeper;
import cz.msebera.android.httpclient.client.methods.HttpPatch;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class MediaHttpUploader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UploadState f35098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractInputStreamContent f35099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HttpRequestFactory f35100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HttpTransport f35101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HttpContent f35102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f35103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f35104g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f35105h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private HttpHeaders f35106i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private HttpRequest f35107j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private InputStream f35108k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f35109l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MediaHttpUploaderProgressListener f35110m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    String f35111n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f35112o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f35113p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Byte f35114q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f35115r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f35116s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private byte[] f35117t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f35118u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    Sleeper f35119v;

    public static final enum UploadState extends Enum<UploadState> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final UploadState f35120a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final UploadState f35121b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final UploadState f35122c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final UploadState f35123d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final UploadState f35124e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ UploadState[] f35125f = null;

        static {
            UploadState r3 = new UploadState("NOT_STARTED", 0);
            f35120a = r3;
            UploadState r4 = new UploadState("INITIATION_STARTED", 1);
            f35121b = r4;
            UploadState r5 = new UploadState("INITIATION_COMPLETE", 2);
            f35122c = r5;
            UploadState r6 = new UploadState("MEDIA_IN_PROGRESS", 3);
            f35123d = r6;
            UploadState r7 = new UploadState("MEDIA_COMPLETE", 4);
            f35124e = r7;
            f35125f = new UploadState[]{r3, r4, r5, r6, r7};
        }

        private UploadState(String r3, int r4) {
            super(r3, r4);
        }

        public static UploadState valueOf(String r3) {
            return (UploadState) Enum.valueOf(UploadState.class, r3);
        }

        public static UploadState[] values() {
            return (UploadState[]) f35125f.clone();
        }
    }

    public MediaHttpUploader(AbstractInputStreamContent r3, HttpTransport r4, HttpRequestInitializer r5) {
        this.f35098a = UploadState.f35120a;
        this.f35105h = "POST";
        this.f35106i = new HttpHeaders();
        this.f35111n = ProxyConfig.MATCH_ALL_SCHEMES;
        this.f35113p = 10485760;
        this.f35119v = Sleeper.f35606a;
        this.f35099b = (AbstractInputStreamContent) Preconditions.d(r3);
        this.f35101d = (HttpTransport) Preconditions.d(r4);
        if (r5 != null) goto L5;
        HttpRequestFactory r6 = r4.c();
    L6:
        this.f35100c = r6;
        return;
    L5:
        r6 = r4.d(r5);
        goto L6
    }

    private HttpResponse a(GenericUrl r7) {
        o(UploadState.f35123d);
        HttpContent r3 = this.f35099b;
        if (this.f35102e == null) goto L5;
        r3 = new MultipartContent().h(Arrays.asList(new HttpContent[]{this.f35102e, this.f35099b}));
        r7.put("uploadType", "multipart");
    L6:
        HttpRequest r8 = this.f35100c.d(this.f35105h, r7, r3);
        r8.e().putAll(this.f35106i);
        HttpResponse r9 = b(r8);
    L10:
        th = move-exception;
        r9.a();
        throw th;
    L8:
        if (g() == false) goto L12;
        this.f35112o = e();     // Catch: Throwable -> L10
    L12:
        o(UploadState.f35124e);     // Catch: Throwable -> L10
        return r9;
    L5:
        r7.put("uploadType", "media");
        goto L6
    }

    private HttpResponse b(HttpRequest r3) {
        if (this.f35118u == true) goto L8;
        if ((r3.b() instanceof EmptyContent) == true) goto L8;
        r3.s(new GZipEncoding());
    L8:
        return c(r3);
    }

    private HttpResponse c(HttpRequest r3) {
        new MethodOverride().a(r3);
        r3.y(false);
        return r3.a();
    }

    private HttpResponse d(GenericUrl r4) {
        o(UploadState.f35121b);
        r4.put("uploadType", "resumable");
        HttpContent r3 = this.f35102e;
        if (r3 != null) goto L5;
        r3 = new EmptyContent();
    L5:
        HttpRequest r5 = this.f35100c.d(this.f35105h, r4, r3);
        this.f35106i.x("X-Upload-Content-Type", this.f35099b.getType());
        if (g() == false) goto L8;
        this.f35106i.x("X-Upload-Content-Length", Long.valueOf(e()));
    L8:
        r5.e().putAll(this.f35106i);
        HttpResponse r6 = b(r5);
        o(UploadState.f35122c);     // Catch: Throwable -> L11
        return r6;
    L11:
        th = move-exception;
        r6.a();
        throw th;
    }

    private long e() {
        if (this.f35104g == true) goto L6;
        this.f35103f = this.f35099b.getLength();
        this.f35104g = true;
    L6:
        return this.f35103f;
    }

    private long f(String r5) {
        if (r5 != null) goto L6;
        return 0;
    L6:
        return Long.parseLong(r5.substring(r5.indexOf(45) + 1)) + 1;
    }

    private boolean g() {
        if (e() < 0) goto L6;
        return true;
    L6:
        return false;
    }

    private HttpResponse h(GenericUrl r14) {
        HttpResponse r15 = d(r14);
        if (r15.l() == true) goto L54;
        return r15;
    L54:
        GenericUrl r3 = new GenericUrl(r15.f().getLocation());     // Catch: Throwable -> L51
        r15.a();
        InputStream r16 = this.f35099b.c();
        this.f35108k = r16;
        if (r16.markSupported() == true) goto L11;
        if (g() == false) goto L11;
        this.f35108k = new BufferedInputStream(this.f35108k);
    L11:
        this.f35107j = this.f35100c.c(r3, null);
        j();
        new MediaUploadErrorHandler(this, this.f35107j);
        if (g() == false) goto L14;
        HttpResponse r17 = c(this.f35107j);
    L56:
    L20:
        th = move-exception;
        r17.a();
        throw th;
    L16:
        if (r17.l() == true) goto L17;
        if (r17.h() != 308) goto L26;
        String r4 = r17.f().getLocation();     // Catch: Throwable -> L20
        if (r4 == null) goto L30;
        r3 = new GenericUrl(r4);     // Catch: Throwable -> L20
    L30:
        long r5 = f(r17.f().q());     // Catch: Throwable -> L20
        long r6 = r5 - this.f35112o;     // Catch: Throwable -> L20
        boolean r9 = false;
        if (r6 >= 0) goto L33;
    L35:
        boolean r8 = false;
    L36:
        Preconditions.g(r8);     // Catch: Throwable -> L20
        long r11 = ((long) this.f35116s) - r6;     // Catch: Throwable -> L20
        if (g() == false) goto L45;
        if (r11 <= 0) goto L47;
        this.f35108k.reset();     // Catch: Throwable -> L20
        if (r6 != this.f35108k.skip(r6)) goto L43;
        r9 = true;
    L43:
        Preconditions.g(r9);     // Catch: Throwable -> L20
    L47:
        this.f35112o = r5;     // Catch: Throwable -> L20
        o(UploadState.f35123d);     // Catch: Throwable -> L20
        r17.a();
        goto L11
    L45:
        if (r11 != 0) goto L47;
        this.f35117t = null;     // Catch: Throwable -> L20
        goto L47
    L33:
        if (r6 > this.f35116s) goto L35;
        r8 = true;
        goto L36
    L26:
        return r17;
    L17:
        this.f35112o = e();     // Catch: Throwable -> L20
        if (this.f35099b.b() == false) goto L22;
        this.f35108k.close();     // Catch: Throwable -> L20
    L22:
        o(UploadState.f35124e);     // Catch: Throwable -> L20
        return r17;
    L14:
        r17 = b(this.f35107j);
    L51:
        th = move-exception;
        r15.a();
        throw th;
    }

    private void j() {
        if (g() == false) goto L5;
        int r3 = (int) Math.min(this.f35113p, e() - this.f35112o);
    L7:
        if (g() == false) goto L9;
        this.f35108k.mark(r3);
        long r4 = r3;
        HttpContent r5 = new InputStreamContent(this.f35099b.getType(), ByteStreams.b(this.f35108k, r4)).h(true).g(r4).f(false);
        this.f35111n = String.valueOf(e());
    L33:
        this.f35116s = r3;
        this.f35107j.r(r5);
        if (r3 != 0) goto L41;
        HttpHeaders r6 = this.f35107j.e();
        String r7 = String.valueOf(this.f35111n);
        if (r7.length() == 0) goto L38;
        String r8 = "bytes */".concat(r7);
    L39:
        r6.E(r8);
        return;
    L38:
        r8 = new String("bytes */");
        goto L39
    L41:
        HttpHeaders r9 = this.f35107j.e();
        long r10 = this.f35112o;
        long r11 = (((long) r3) + r10) - 1;
        String r12 = String.valueOf(this.f35111n);
        StringBuilder r13 = new StringBuilder(r12.length() + 48);
        r13.append("bytes ");
        r13.append(r10);
        r13.append("-");
        r13.append(r11);
        r13.append("/");
        r13.append(r12);
        r9.E(r13.toString());
        return;
    L9:
        byte[] r14 = this.f35117t;
        if (r14 != null) goto L19;
        Byte r15 = this.f35114q;
        if (r15 != null) goto L14;
        int r16 = r3 + 1;
    L15:
        byte[] r17 = new byte[r3 + 1];
        this.f35117t = r17;
        if (r15 == null) goto L18;
        r17[0] = r15.byteValue();
    L18:
        int r18 = 0;
    L23:
        int r19 = ByteStreams.c(this.f35108k, this.f35117t, (r3 + 1) - r16, r16);
        if (r19 >= r16) goto L31;
        int r20 = r18 + Math.max(0, r19);
        if (this.f35114q == null) goto L28;
        r20 = r20 + 1;
        this.f35114q = null;
    L28:
        r3 = r20;
        if (this.f35111n.equals(ProxyConfig.MATCH_ALL_SCHEMES) == false) goto L32;
        this.f35111n = String.valueOf(this.f35112o + ((long) r3));
    L32:
        r5 = new ByteArrayContent(this.f35099b.getType(), this.f35117t, 0, r3);
        this.f35115r = this.f35112o + ((long) r3);
        goto L33
    L31:
        this.f35114q = Byte.valueOf(this.f35117t[r3]);
        goto L32
    L14:
        r16 = r3;
        goto L15
    L19:
        int r21 = (int) (this.f35115r - this.f35112o);
        System.arraycopy(r14, this.f35116s - r21, r14, 0, r21);
        Byte r22 = this.f35114q;
        if (r22 == null) goto L22;
        this.f35117t[r21] = r22.byteValue();
    L22:
        r16 = r3 - r21;
        r18 = r21;
        goto L23
    L5:
        r3 = this.f35113p;
        goto L7
    }

    private void o(UploadState r3) {
        this.f35098a = r3;
        MediaHttpUploaderProgressListener r4 = this.f35110m;
        if (r4 == null) goto L6;
        r4.a(this);
        return;
    }

    void i() {
        Preconditions.e(this.f35107j, "The current request should not be null");
        this.f35107j.r(new EmptyContent());
        HttpHeaders r3 = this.f35107j.e();
        String r4 = String.valueOf(this.f35111n);
        if (r4.length() == 0) goto L5;
        String r5 = "bytes */".concat(r4);
    L6:
        r3.E(r5);
        return;
    L5:
        r5 = new String("bytes */");
        goto L6
    }

    public MediaHttpUploader k(boolean r3) {
        this.f35118u = r3;
        return this;
    }

    public MediaHttpUploader l(HttpHeaders r3) {
        this.f35106i = r3;
        return this;
    }

    public MediaHttpUploader m(String r3) {
        if (r3.equals("POST") == false) goto L5;
    L10:
        boolean r4 = true;
    L11:
        Preconditions.a(r4);
        this.f35105h = r3;
        return this;
    L5:
        if (r3.equals("PUT") == true) goto L10;
        if (r3.equals(HttpPatch.METHOD_NAME) == true) goto L10;
        r4 = false;
        goto L11
    }

    public MediaHttpUploader n(HttpContent r3) {
        this.f35102e = r3;
        return this;
    }

    public HttpResponse p(GenericUrl r3) {
        if (this.f35098a != UploadState.f35120a) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.a(r4);
        if (this.f35109l == false) goto L11;
        return a(r3);
    L11:
        return h(r3);
    L5:
        r4 = false;
        goto L6
    }
}
