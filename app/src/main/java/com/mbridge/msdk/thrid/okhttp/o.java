package com.mbridge.msdk.thrid.okhttp;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class o {
    public static final o NONE = null;

    static class a extends o {
        a() {
        }
    }

    static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o f56753a;

        b(o r3) {
            this.f56753a = r3;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.o.c
        public o a(d r3) {
            return this.f56753a;
        }
    }

    public interface c {
        o a(d r3);
    }

    static {
        NONE = new a();
    }

    public o() {
    }

    static c factory(o r3) {
        return new b(r3);
    }

    public void callEnd(d r3) {
    }

    public void callFailed(d r3, IOException r4) {
    }

    public void callStart(d r3) {
    }

    public void connectEnd(d r3, InetSocketAddress r4, Proxy r5, @Nullable w r6) {
    }

    public void connectFailed(d r3, InetSocketAddress r4, Proxy r5, @Nullable w r6, IOException r7) {
    }

    public void connectStart(d r3, InetSocketAddress r4, Proxy r5) {
    }

    public void connectionAcquired(d r3, h r4) {
    }

    public void connectionReleased(d r3, h r4) {
    }

    public void dnsEnd(d r3, String r4, List<InetAddress> r5) {
    }

    public void dnsStart(d r3, String r4) {
    }

    public void requestBodyEnd(d r3, long r4) {
    }

    public void requestBodyStart(d r3) {
    }

    public void requestHeadersEnd(d r3, y r4) {
    }

    public void requestHeadersStart(d r3) {
    }

    public void responseBodyEnd(d r3, long r4) {
    }

    public void responseBodyStart(d r3) {
    }

    public void responseHeadersEnd(d r3, a0 r4) {
    }

    public void responseHeadersStart(d r3) {
    }

    public void secureConnectEnd(d r3, @Nullable q r4) {
    }

    public void secureConnectStart(d r3) {
    }
}
