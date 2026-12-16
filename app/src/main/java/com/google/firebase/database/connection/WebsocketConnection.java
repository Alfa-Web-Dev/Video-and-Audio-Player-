package com.google.firebase.database.connection;

import com.google.firebase.database.connection.util.StringListReader;
import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.tubesock.WebSocket;
import com.google.firebase.database.tubesock.WebSocketEventHandler;
import com.google.firebase.database.tubesock.WebSocketException;
import com.google.firebase.database.tubesock.WebSocketMessage;
import com.google.firebase.database.util.JsonMapper;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
class WebsocketConnection {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static long f43085l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WSClient f43086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f43087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f43088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f43089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private StringListReader f43090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Delegate f43091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ScheduledFuture f43092g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ScheduledFuture f43093h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ConnectionContext f43094i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ScheduledExecutorService f43095j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final LogWrapper f43096k;

    public interface Delegate {
        void a(Map r3);

        void b(boolean r3);
    }

    private interface WSClient {
        void b(String r3);

        void close();

        void connect();
    }

    private class WSClientTubesock implements WSClient, WebSocketEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WebSocket f43099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ WebsocketConnection f43100b;

        /* synthetic */ WSClientTubesock(WebsocketConnection r3, WebSocket r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        private void e() {
            this.f43099a.c();
            this.f43099a.b();     // Catch: InterruptedException -> L5
            return;
        L5:
            e = move-exception;
            WebsocketConnection.c(this.f43100b).c("Interrupted while shutting down websocket threads", e);
        }

        @Override // com.google.firebase.database.tubesock.WebSocketEventHandler
        public void a(WebSocketMessage r4) {
            final String r5 = r4.a();
            if (WebsocketConnection.c(this.f43100b).f() == false) goto L5;
            WebsocketConnection.c(this.f43100b).b("ws message: " + r5, new Object[0]);
        L5:
            WebsocketConnection.e(this.f43100b).execute(new AnonymousClass2(this, r5));
        }

        @Override // com.google.firebase.database.connection.WebsocketConnection.WSClient
        public void b(String r3) {
            this.f43099a.p(r3);
        }

        @Override // com.google.firebase.database.tubesock.WebSocketEventHandler
        public void c(final WebSocketException r3) {
            WebsocketConnection.e(this.f43100b).execute(new AnonymousClass4(this, r3));
        }

        @Override // com.google.firebase.database.connection.WebsocketConnection.WSClient
        public void close() {
            this.f43099a.c();
        }

        @Override // com.google.firebase.database.connection.WebsocketConnection.WSClient
        public void connect() {
            this.f43099a.e();     // Catch: WebSocketException -> L4
            return;
        L4:
            e = move-exception;
            if (WebsocketConnection.c(this.f43100b).f() == false) goto L8;
            WebsocketConnection.c(this.f43100b).a("Error connecting", e, new Object[0]);
        L8:
            e();
        }

        @Override // com.google.firebase.database.tubesock.WebSocketEventHandler
        public void d() {
            WebsocketConnection.e(this.f43100b).execute(new AnonymousClass1(this));
        }

        @Override // com.google.firebase.database.tubesock.WebSocketEventHandler
        public void onClose() {
            WebsocketConnection.e(this.f43100b).execute(new AnonymousClass3(this));
        }

        private WSClientTubesock(WebsocketConnection r3, WebSocket r4) {
            this.f43100b = r3;
            this.f43099a = r4;
            r4.r(this);
        }
    }

    static {
    }

    public WebsocketConnection(ConnectionContext r5, HostInfo r6, String r7, String r8, Delegate r9, String r10) {
        this.f43087b = false;
        this.f43088c = false;
        this.f43089d = 0;
        this.f43094i = r5;
        this.f43095j = r5.e();
        this.f43091f = r9;
        long r3 = f43085l;
        f43085l = 1 + r3;
        this.f43096k = new LogWrapper(r5.f(), "WebSocket", "ws_" + r3);
        this.f43086a = m(r6, r7, r8, r10);
    }

    static /* synthetic */ ScheduledFuture a(WebsocketConnection r3) {
        return r3.f43093h;
    }

    static /* synthetic */ boolean b(WebsocketConnection r3, boolean r4) {
        r3.f43087b = r4;
        return r4;
    }

    static /* synthetic */ LogWrapper c(WebsocketConnection r3) {
        return r3.f43096k;
    }

    static /* synthetic */ void d(WebsocketConnection r3) {
        r3.u();
    }

    static /* synthetic */ ScheduledExecutorService e(WebsocketConnection r3) {
        return r3.f43095j;
    }

    static /* synthetic */ void f(WebsocketConnection r3, String r4) {
        r3.o(r4);
    }

    static /* synthetic */ void g(WebsocketConnection r3) {
        r3.s();
    }

    static /* synthetic */ void h(WebsocketConnection r3) {
        r3.l();
    }

    static /* synthetic */ WSClient i(WebsocketConnection r3) {
        return r3.f43086a;
    }

    private void j(String r5) {
        this.f43090e.b(r5);
        long r3 = this.f43089d - 1;
        this.f43089d = r3;
        if (r3 != 0) goto L18;
        this.f43090e.m();     // Catch: ClassCastException -> L7 IOException -> L9
        Map r6 = JsonMapper.a(this.f43090e.toString());     // Catch: ClassCastException -> L7 IOException -> L9
        this.f43090e = null;     // Catch: ClassCastException -> L7 IOException -> L9
        if (this.f43096k.f() == false) goto L11;
        this.f43096k.b("handleIncomingFrame complete frame: " + r6, new Object[0]);     // Catch: ClassCastException -> L7 IOException -> L9
    L11:
        this.f43091f.a(r6);     // Catch: ClassCastException -> L7 IOException -> L9
        return;
    L9:
        e = move-exception;
        this.f43096k.c("Error parsing frame: " + this.f43090e.toString(), e);
        k();
        w();
        return;
    L7:
        e = move-exception;
        this.f43096k.c("Error parsing frame (cast error): " + this.f43090e.toString(), e);
        k();
        w();
        return;
    }

    private void l() {
        if (this.f43087b == false) goto L5;
        return;
    L5:
        if (this.f43088c == false) goto L7;
        return;
    L7:
        if (this.f43096k.f() == false) goto L9;
        this.f43096k.b("timed out on connect", new Object[0]);
    L9:
        this.f43086a.close();
    }

    private WSClient m(HostInfo r3, String r4, String r5, String r6) {
        if (r4 != null) goto L5;
        r4 = r3.b();
    L5:
        URI r7 = HostInfo.a(r4, r3.d(), r3.c(), r6);
        HashMap r8 = new HashMap();
        r8.put("User-Agent", this.f43094i.h());
        r8.put("X-Firebase-GMPID", this.f43094i.b());
        r8.put("X-Firebase-AppCheck", r5);
        WebSocket r9 = new WebSocket(this.f43094i, r7, null, r8);
        return new WSClientTubesock(this, r9, null);
    }

    private String n(String r3) {
        if (r3.length() <= 6) goto L12;
    L9:
        p(1);
        return r3;
    L12:
        int r4 = Integer.parseInt(r3);     // Catch: NumberFormatException -> L11
        if (r4 <= 0) goto L14;
        p(r4);     // Catch: NumberFormatException -> L11
        return null;
    L14:
        return null;
    }

    private void o(String r3) {
        if (this.f43088c == true) goto L12;
        u();
        if (q() == false) goto L8;
        j(r3);
        return;
    L8:
        String r4 = n(r3);
        if (r4 == null) goto L13;
        j(r4);
        return;
    L13:
        return;
    }

    private void p(int r4) {
        this.f43089d = r4;
        this.f43090e = new StringListReader();
        if (this.f43096k.f() == false) goto L6;
        this.f43096k.b("HandleNewFrameCount: " + this.f43089d, new Object[0]);
        return;
    }

    private boolean q() {
        if (this.f43090e == null) goto L6;
        return true;
    L6:
        return false;
    }

    private Runnable r() {
        return new AnonymousClass2(this);
    }

    private void s() {
        if (this.f43088c == false) goto L5;
    L8:
        this.f43086a = null;
        ScheduledFuture r3 = this.f43092g;
        if (r3 == null) goto L12;
        r3.cancel(false);
        return;
    L12:
        return;
    L5:
        if (this.f43096k.f() == false) goto L7;
        this.f43096k.b("closing itself", new Object[0]);
    L7:
        w();
        goto L8
    }

    private void u() {
        if (this.f43088c == true) goto L14;
        ScheduledFuture r3 = this.f43092g;
        if (r3 == null) goto L10;
        r3.cancel(false);
        if (this.f43096k.f() == false) goto L12;
        this.f43096k.b("Reset keepAlive. Remaining: " + this.f43092g.getDelay(TimeUnit.MILLISECONDS), new Object[0]);
    L12:
        this.f43092g = this.f43095j.schedule(r(), 45000, TimeUnit.MILLISECONDS);
        return;
    L10:
        if (this.f43096k.f() == false) goto L12;
        this.f43096k.b("Reset keepAlive", new Object[0]);
        goto L12
    }

    private void w() {
        this.f43088c = true;
        this.f43091f.b(this.f43087b);
    }

    private static String[] x(String r4, int r5) {
        if (r4.length() <= r5) goto L5;
        ArrayList r3 = new ArrayList();
        int r6 = 0;
    L8:
        if (r6 >= r4.length()) goto L11;
        int r7 = r6 + r5;
        r3.add(r4.substring(r6, Math.min(r7, r4.length())));
        r6 = r7;
        goto L8
    L11:
        return (String[]) r3.toArray(new String[r3.size()]);
    L5:
        return new String[]{r4};
    }

    public void k() {
        if (this.f43096k.f() == false) goto L5;
        this.f43096k.b("websocket is being closed", new Object[0]);
    L5:
        this.f43088c = true;
        this.f43086a.close();
        ScheduledFuture r3 = this.f43093h;
        if (r3 == null) goto L8;
        r3.cancel(true);
    L8:
        ScheduledFuture r4 = this.f43092g;
        if (r4 == null) goto L12;
        r4.cancel(true);
        return;
    }

    public void t() {
        this.f43086a.connect();
        this.f43093h = this.f43095j.schedule(new AnonymousClass1(this), 30000, TimeUnit.MILLISECONDS);
    }

    public void v(Map r5) {
        u();
        String[] r3 = x(JsonMapper.c(r5), 16384);     // Catch: IOException -> L6
        if (r3.length <= 1) goto L8;
        this.f43086a.b("" + r3.length);     // Catch: IOException -> L6
    L8:
        int r4 = 0;
    L9:
        if (r4 >= r3.length) goto L13;
        this.f43086a.b(r3[r4]);     // Catch: IOException -> L6
        r4 = r4 + 1;
        goto L9
    L13:
        return;
    L6:
        e = move-exception;
        this.f43096k.c("Failed to serialize message: " + r5.toString(), e);
        w();
    }

    public void y() {
    }
}
