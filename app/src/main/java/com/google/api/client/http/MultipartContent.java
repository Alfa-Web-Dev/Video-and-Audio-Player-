package com.google.api.client.http;

import com.google.api.client.util.Preconditions;
import com.google.api.client.util.StreamingContent;
import cz.msebera.android.httpclient.entity.mime.MIME;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class MultipartContent extends AbstractHttpContent {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList f35261c;

    public static final class Part {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        HttpContent f35262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        HttpHeaders f35263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        HttpEncoding f35264c;

        public Part(HttpContent r3) {
            this(null, r3);
        }

        public Part a(HttpContent r3) {
            this.f35262a = r3;
            return this;
        }

        public Part b(HttpHeaders r3) {
            this.f35263b = r3;
            return this;
        }

        public Part(HttpHeaders r3, HttpContent r4) {
            b(r3);
            a(r4);
        }
    }

    public MultipartContent() {
        super(new HttpMediaType("multipart/related").m("boundary", "__END_OF_PART__"));
        this.f35261c = new ArrayList();
    }

    @Override // com.google.api.client.http.AbstractHttpContent, com.google.api.client.http.HttpContent
    public boolean a() {
        Iterator r3 = this.f35261c.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        if (((Part) r3.next()).f35262a.a() == true) goto L4;
        return false;
    L9:
        return true;
    }

    public MultipartContent f(Part r3) {
        this.f35261c.add(Preconditions.d(r3));
        return this;
    }

    public final String g() {
        return e().f("boundary");
    }

    public MultipartContent h(Collection r3) {
        this.f35261c = new ArrayList(r3.size());
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        f(new Part((HttpContent) r4.next()));
        goto L4
    L6:
        return this;
    }

    @Override // com.google.api.client.http.HttpContent, com.google.api.client.util.StreamingContent
    public void writeTo(OutputStream r14) {
        OutputStreamWriter r3 = new OutputStreamWriter(r14, d());
        String r4 = g();
        Iterator r5 = this.f35261c.iterator();
    L4:
        if (r5.hasNext() == false) goto L22;
        Part r6 = (Part) r5.next();
        HttpHeaders r7 = new HttpHeaders().y(null);
        HttpHeaders r8 = r6.f35263b;
        if (r8 == null) goto L8;
        r7.e(r8);
    L8:
        r7.C(null).P(null).F(null).D(null).x(MIME.CONTENT_TRANSFER_ENC, null);
        HttpContent r9 = r6.f35262a;
        if (r9 == null) goto L17;
        r7.x(MIME.CONTENT_TRANSFER_ENC, Arrays.asList(new String[]{MIME.ENC_BINARY}));
        r7.F(r9.getType());
        HttpEncoding r10 = r6.f35264c;
        if (r10 != null) goto L13;
        long r11 = r9.getLength();
        StreamingContent r12 = r9;
    L14:
        StreamingContent r13 = r12;
        if (r11 == (-1)) goto L18;
        r7.D(Long.valueOf(r11));
        r13 = r12;
    L18:
        r3.write("--");
        r3.write(r4);
        r3.write("\r\n");
        HttpHeaders.w(r7, null, null, r3);
        if (r13 == null) goto L21;
        r3.write("\r\n");
        r3.flush();
        r13.writeTo(r14);
    L21:
        r3.write("\r\n");
        goto L4
    L13:
        r7.C(r10.getName());
        HttpEncodingStreamingContent r15 = new HttpEncodingStreamingContent(r9, r10);
        long r16 = AbstractHttpContent.c(r9);
        r12 = r15;
        r11 = r16;
        goto L14
    L17:
        r13 = null;
        goto L18
    L22:
        r3.write("--");
        r3.write(r4);
        r3.write("--");
        r3.write("\r\n");
        r3.flush();
    }
}
