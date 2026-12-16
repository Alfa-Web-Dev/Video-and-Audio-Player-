package com.google.api.client.http;

import com.google.api.client.util.Preconditions;
import com.google.api.client.util.StringUtils;
import cz.msebera.android.httpclient.message.TokenParser;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class HttpResponseException extends IOException {
    private static final long serialVersionUID = -1875819453475890043L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f35243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f35244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient HttpHeaders f35245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f35246d;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f35247a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f35248b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        HttpHeaders f35249c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f35250d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f35251e;

        public Builder(int r3, String r4, HttpHeaders r5) {
            d(r3);
            e(r4);
            b(r5);
        }

        public Builder a(String r3) {
            this.f35250d = r3;
            return this;
        }

        public Builder b(HttpHeaders r3) {
            this.f35249c = (HttpHeaders) Preconditions.d(r3);
            return this;
        }

        public Builder c(String r3) {
            this.f35251e = r3;
            return this;
        }

        public Builder d(int r3) {
            if (r3 < 0) goto L4;
            boolean r4 = true;
        L5:
            Preconditions.a(r4);
            this.f35247a = r3;
            return this;
        L4:
            r4 = false;
            goto L5
        }

        public Builder e(String r3) {
            this.f35248b = r3;
            return this;
        }

        public Builder(HttpResponse r4) {
            this(r4.h(), r4.i(), r4.f());
            String r3 = r4.n();     // Catch: IOException -> L7
            this.f35250d = r3;     // Catch: IOException -> L7
            if (r3.length() != 0) goto L9;
            this.f35250d = null;     // Catch: IOException -> L7
        L9:
            StringBuilder r5 = HttpResponseException.a(r4);
            if (this.f35250d == null) goto L12;
            r5.append(StringUtils.f35607a);
            r5.append(this.f35250d);
        L12:
            this.f35251e = r5.toString();
            return;
        L7:
            e = move-exception;
            e.printStackTrace();
            goto L9
        }
    }

    public HttpResponseException(HttpResponse r3) {
        this(new Builder(r3));
    }

    public static StringBuilder a(HttpResponse r3) {
        StringBuilder r4 = new StringBuilder();
        int r5 = r3.h();
        if (r5 == 0) goto L5;
        r4.append(r5);
    L5:
        String r6 = r3.i();
        if (r6 == null) goto L10;
        if (r5 == 0) goto L9;
        r4.append(TokenParser.SP);
    L9:
        r4.append(r6);
    L10:
        return r4;
    }

    public final int d() {
        return this.f35243a;
    }

    protected HttpResponseException(Builder r3) {
        super(r3.f35251e);
        this.f35243a = r3.f35247a;
        this.f35244b = r3.f35248b;
        this.f35245c = r3.f35249c;
        this.f35246d = r3.f35250d;
    }
}
