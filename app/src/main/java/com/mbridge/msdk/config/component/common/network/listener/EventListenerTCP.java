package com.mbridge.msdk.config.component.common.network.listener;

import com.mbridge.msdk.config.component.nori.monitor.a;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.system.NoProGuard;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class EventListenerTCP implements NoProGuard {
    private static final String TAG = "EventListenerTCP";
    private a monitorLink;

    public EventListenerTCP(a r3) {
        this.monitorLink = r3;
    }

    public void callEnd() {
        q0.b(TAG, "callEnd");
        a r3 = this.monitorLink;
        if (r3 == null) goto L6;
        r3.a();
        return;
    }

    public void callFailed(IOException r3) {
        q0.b(TAG, "callFailed");
        a r4 = this.monitorLink;
        if (r4 == null) goto L6;
        r4.a(r3);
        return;
    }

    public void callStart() {
        q0.b(TAG, "callStart");
        a r3 = this.monitorLink;
        if (r3 == null) goto L6;
        r3.b();
        return;
    }

    public void connectEnd(InetSocketAddress r3) {
        q0.b(TAG, "connectEnd");
        a r4 = this.monitorLink;
        if (r4 == null) goto L6;
        r4.c();
        return;
    }

    public void connectFailed(InetSocketAddress r3, IOException r4) {
        q0.b(TAG, "connectFailed");
        a r5 = this.monitorLink;
        if (r5 == null) goto L6;
        r5.d();
        return;
    }

    public void connectStart(InetSocketAddress r3) {
        q0.b(TAG, "connectStart");
        a r4 = this.monitorLink;
        if (r4 == null) goto L6;
        r4.e();
        return;
    }

    public void connectionAcquired() {
        q0.b(TAG, "connectionAcquired");
        a r3 = this.monitorLink;
        if (r3 == null) goto L6;
        r3.f();
        return;
    }

    public void connectionReleased() {
        q0.b(TAG, "connectionReleased");
        a r3 = this.monitorLink;
        if (r3 == null) goto L6;
        r3.g();
        return;
    }

    public void dnsEnd(String r3, List<InetAddress> r4) {
        q0.b(TAG, "dnsEnd");
        a r5 = this.monitorLink;
        if (r5 == null) goto L6;
        r5.h();
        return;
    }

    public void dnsStart() {
        q0.b(TAG, "dnsStart");
        a r3 = this.monitorLink;
        if (r3 == null) goto L6;
        r3.i();
        return;
    }

    public void markParsingEnd() {
        q0.b(TAG, "markParsingEnd");
    }

    public void markParsingStart() {
        q0.b(TAG, "markParsingStart");
    }

    public void requestBodyEnd(long r3) {
        q0.b(TAG, "requestBodyEnd");
        a r4 = this.monitorLink;
        if (r4 == null) goto L6;
        r4.a(r3);
        return;
    }

    public void requestBodyStart() {
        q0.b(TAG, "requestBodyStart");
        a r3 = this.monitorLink;
        if (r3 == null) goto L6;
        r3.n();
        return;
    }

    public void requestHeadersEnd() {
        q0.b(TAG, "requestHeadersEnd");
        a r3 = this.monitorLink;
        if (r3 == null) goto L6;
        r3.o();
        return;
    }

    public void requestHeadersStart() {
        q0.b(TAG, "requestHeadersStart");
        a r3 = this.monitorLink;
        if (r3 == null) goto L6;
        r3.p();
        return;
    }

    public void responseBodyEnd(long r3) {
        q0.b(TAG, "responseBodyEnd");
        a r4 = this.monitorLink;
        if (r4 == null) goto L6;
        r4.b(r3);
        return;
    }

    public void responseBodyStart() {
        q0.b(TAG, "responseBodyStart");
        a r3 = this.monitorLink;
        if (r3 == null) goto L6;
        r3.q();
        return;
    }

    public void responseHeadersEnd() {
        q0.b(TAG, "responseHeadersEnd");
        a r3 = this.monitorLink;
        if (r3 == null) goto L6;
        r3.r();
        return;
    }

    public void responseHeadersStart() {
        q0.b(TAG, "responseHeadersStart");
        a r3 = this.monitorLink;
        if (r3 == null) goto L6;
        r3.s();
        return;
    }

    public void secureConnectEnd() {
        q0.b(TAG, "secureConnectEnd");
        a r3 = this.monitorLink;
        if (r3 == null) goto L6;
        r3.t();
        return;
    }

    public void secureConnectStart() {
        q0.b(TAG, "secureConnectStart");
        a r3 = this.monitorLink;
        if (r3 == null) goto L6;
        r3.u();
        return;
    }
}
