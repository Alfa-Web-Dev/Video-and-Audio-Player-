package com.google.api.client.googleapis.batch;

import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.LowLevelHttpRequest;
import com.google.api.client.http.LowLevelHttpResponse;
import java.io.FilterInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class BatchUnparsedResponse {

    /* JADX INFO: renamed from: com.google.api.client.googleapis.batch.BatchUnparsedResponse$1, reason: invalid class name */
    class AnonymousClass1 extends FilterInputStream {
        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    private static class FakeLowLevelHttpRequest extends LowLevelHttpRequest {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private InputStream f35062e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f35063f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private List f35064g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private List f35065h;

        FakeLowLevelHttpRequest(InputStream r3, int r4, List r5, List r6) {
            this.f35062e = r3;
            this.f35063f = r4;
            this.f35064g = r5;
            this.f35065h = r6;
        }

        @Override // com.google.api.client.http.LowLevelHttpRequest
        public void a(String r3, String r4) {
        }

        @Override // com.google.api.client.http.LowLevelHttpRequest
        public LowLevelHttpResponse b() {
            return new FakeLowLevelHttpResponse(this.f35062e, this.f35063f, this.f35064g, this.f35065h);
        }
    }

    private static class FakeLowLevelHttpResponse extends LowLevelHttpResponse {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private InputStream f35066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f35067b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f35068c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List f35069d;

        FakeLowLevelHttpResponse(InputStream r3, int r4, List r5, List r6) {
            this.f35068c = new ArrayList();
            new ArrayList();
            this.f35066a = r3;
            this.f35067b = r4;
            this.f35068c = r5;
            this.f35069d = r6;
        }

        @Override // com.google.api.client.http.LowLevelHttpResponse
        public InputStream b() {
            return this.f35066a;
        }

        @Override // com.google.api.client.http.LowLevelHttpResponse
        public String c() {
            return null;
        }

        @Override // com.google.api.client.http.LowLevelHttpResponse
        public String d() {
            return null;
        }

        @Override // com.google.api.client.http.LowLevelHttpResponse
        public int e() {
            return this.f35068c.size();
        }

        @Override // com.google.api.client.http.LowLevelHttpResponse
        public String f(int r3) {
            return (String) this.f35068c.get(r3);
        }

        @Override // com.google.api.client.http.LowLevelHttpResponse
        public String g(int r3) {
            return (String) this.f35069d.get(r3);
        }

        @Override // com.google.api.client.http.LowLevelHttpResponse
        public String h() {
            return null;
        }

        @Override // com.google.api.client.http.LowLevelHttpResponse
        public int i() {
            return this.f35067b;
        }

        @Override // com.google.api.client.http.LowLevelHttpResponse
        public String j() {
            return null;
        }
    }

    private static class FakeResponseHttpTransport extends HttpTransport {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f35070c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private InputStream f35071d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List f35072e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f35073f;

        @Override // com.google.api.client.http.HttpTransport
        protected LowLevelHttpRequest b(String r4, String r5) {
            return new FakeLowLevelHttpRequest(this.f35071d, this.f35070c, this.f35072e, this.f35073f);
        }
    }
}
