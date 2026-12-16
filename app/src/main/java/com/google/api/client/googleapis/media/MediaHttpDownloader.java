package com.google.api.client.googleapis.media;

import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestFactory;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.util.IOUtils;
import com.google.api.client.util.Preconditions;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class MediaHttpDownloader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpRequestFactory f35085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpTransport f35086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f35087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediaHttpDownloaderProgressListener f35088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f35089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f35090f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DownloadState f35091g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f35092h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f35093i;

    public static final enum DownloadState extends Enum<DownloadState> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final DownloadState f35094a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final DownloadState f35095b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final DownloadState f35096c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ DownloadState[] f35097d = null;

        static {
            DownloadState r3 = new DownloadState("NOT_STARTED", 0);
            f35094a = r3;
            DownloadState r4 = new DownloadState("MEDIA_IN_PROGRESS", 1);
            f35095b = r4;
            DownloadState r5 = new DownloadState("MEDIA_COMPLETE", 2);
            f35096c = r5;
            f35097d = new DownloadState[]{r3, r4, r5};
        }

        private DownloadState(String r3, int r4) {
            super(r3, r4);
        }

        public static DownloadState valueOf(String r3) {
            return (DownloadState) Enum.valueOf(DownloadState.class, r3);
        }

        public static DownloadState[] values() {
            return (DownloadState[]) f35097d.clone();
        }
    }

    public MediaHttpDownloader(HttpTransport r3, HttpRequestInitializer r4) {
        this.f35087c = false;
        this.f35089e = 33554432;
        this.f35091g = DownloadState.f35094a;
        this.f35093i = -1;
        this.f35086b = (HttpTransport) Preconditions.d(r3);
        if (r4 != null) goto L5;
        HttpRequestFactory r5 = r3.c();
    L6:
        this.f35085a = r5;
        return;
    L5:
        r5 = r3.d(r4);
        goto L6
    }

    private HttpResponse b(long r5, GenericUrl r7, HttpHeaders r8, OutputStream r9) {
        HttpRequest r10 = this.f35085a.a(r7);
        if (r8 == null) goto L6;
        r10.e().putAll(r8);
    L6:
        if (this.f35092h == 0) goto L8;
    L9:
        StringBuilder r11 = new StringBuilder();
        r11.append("bytes=");
        r11.append(this.f35092h);
        r11.append("-");
        if (r5 == (-1)) goto L12;
        r11.append(r5);
    L12:
        r10.e().O(r11.toString());
    L13:
        HttpResponse r6 = r10.a();
        IOUtils.b(r6.c(), r9);     // Catch: Throwable -> L17
        r6.a();
        return r6;
    L17:
        th = move-exception;
        r6.a();
        throw th;
    L8:
        if (r5 == (-1)) goto L13;
        goto L9
    }

    private long c(String r5) {
        if (r5 != null) goto L6;
        return 0;
    L6:
        return Long.parseLong(r5.substring(r5.indexOf(45) + 1, r5.indexOf(47))) + 1;
    }

    private void d(String r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (this.f35090f != 0) goto L8;
        this.f35090f = Long.parseLong(r5.substring(r5.indexOf(47) + 1));
        return;
    }

    private void e(DownloadState r3) {
        this.f35091g = r3;
        MediaHttpDownloaderProgressListener r4 = this.f35088d;
        if (r4 == null) goto L6;
        r4.a(this);
        return;
    }

    public void a(GenericUrl r9, HttpHeaders r10, OutputStream r11) {
        if (this.f35091g != DownloadState.f35094a) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.a(r3);
        r9.put("alt", "media");
        if (this.f35087c == false) goto L11;
        e(DownloadState.f35095b);
        long r12 = b(this.f35093i, r9, r10, r11).f().l().longValue();
        this.f35090f = r12;
        this.f35092h = r12;
        e(DownloadState.f35096c);
        return;
    L11:
        long r13 = (this.f35092h + ((long) this.f35089e)) - 1;
        long r4 = this.f35093i;
        if (r4 == (-1)) goto L14;
        r13 = Math.min(r4, r13);
    L14:
        String r14 = b(r13, r9, r10, r11).f().m();
        long r15 = c(r14);
        d(r14);
        long r5 = this.f35090f;
        if (r5 <= r15) goto L16;
        this.f35092h = r15;
        e(DownloadState.f35095b);
        goto L11
    L16:
        this.f35092h = r5;
        e(DownloadState.f35096c);
        return;
    L5:
        r3 = false;
        goto L6
    }
}
