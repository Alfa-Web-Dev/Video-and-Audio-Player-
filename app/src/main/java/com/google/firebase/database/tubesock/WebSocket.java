package com.google.firebase.database.tubesock;

import android.net.SSLCertificateSocketFactory;
import android.net.SSLSessionCache;
import androidx.media3.exoplayer.ExoPlayer;
import com.google.firebase.database.connection.ConnectionContext;
import com.google.firebase.database.logging.LogWrapper;
import com.rareprob.adsengine.ListAdTypeShortCode;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.net.URI;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes4.dex */
public class WebSocket {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final AtomicInteger f43687l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Charset f43688m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static ThreadFactory f43689n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static ThreadInitializer f43690o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile State f43691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Socket f43692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WebSocketEventHandler f43693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final URI f43694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f43695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final WebSocketReceiver f43696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final WebSocketWriter f43697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final WebSocketHandshake f43698h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final LogWrapper f43699i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f43700j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Thread f43701k;

    /* JADX INFO: renamed from: com.google.firebase.database.tubesock.WebSocket$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f43703a = null;

        static {
            int[] r3 = new int[State.values().length];
            f43703a = r3;
            r3[State.f43704a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            f43703a[State.f43705b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L18:
            f43703a[State.f43706c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L22:
            f43703a[State.f43707d.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L16:
            f43703a[State.f43708e.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    private static final enum State extends Enum<State> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final State f43704a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final State f43705b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final State f43706c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final State f43707d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final State f43708e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ State[] f43709f = null;

        static {
            f43704a = new State(ListAdTypeShortCode.NONE, 0);
            f43705b = new State("CONNECTING", 1);
            f43706c = new State("CONNECTED", 2);
            f43707d = new State("DISCONNECTING", 3);
            f43708e = new State("DISCONNECTED", 4);
            f43709f = d();
        }

        private State(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ State[] d() {
            return new State[]{f43704a, f43705b, f43706c, f43707d, f43708e};
        }

        public static State valueOf(String r3) {
            return (State) Enum.valueOf(State.class, r3);
        }

        public static State[] values() {
            return (State[]) f43709f.clone();
        }
    }

    static {
        f43687l = new AtomicInteger(0);
        f43688m = Charset.forName("UTF-8");
        f43689n = Executors.defaultThreadFactory();
        f43690o = new AnonymousClass1();
    }

    public WebSocket(ConnectionContext r5, URI r6, String r7, Map r8) {
        this.f43691a = State.f43704a;
        this.f43692b = null;
        this.f43693c = null;
        int r3 = f43687l.incrementAndGet();
        this.f43700j = r3;
        this.f43701k = j().newThread(new AnonymousClass2(this));
        this.f43694d = r6;
        this.f43695e = r5.g();
        this.f43699i = new LogWrapper(r5.f(), "WebSocket", "sk_" + r3);
        this.f43698h = new WebSocketHandshake(r6, r7, r8);
        this.f43696f = new WebSocketReceiver(this);
        this.f43697g = new WebSocketWriter(this, "TubeSock", r3);
    }

    static /* synthetic */ void a(WebSocket r3) {
        r3.n();
    }

    private synchronized void d() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.f43691a != State.f43708e) goto L7;
        monitor-exit(this);
        return;
    L7:
        this.f43696f.h();     // Catch: Throwable -> L11
        this.f43697g.i();     // Catch: Throwable -> L11
        if (this.f43692b != null) goto L20;
    L15:
        this.f43691a = State.f43708e;     // Catch: Throwable -> L11
        this.f43693c.onClose();     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L20:
        this.f43692b.close();     // Catch: Throwable -> L11 Exception -> L13
    L13:
        e = move-exception;
        this.f43693c.c(new WebSocketException("Failed to close", e));     // Catch: Throwable -> L11
        goto L15
    }

    private Socket f() {
        String r3 = this.f43694d.getScheme();
        String r4 = this.f43694d.getHost();
        int r5 = this.f43694d.getPort();
        if (r3 != null) goto L5;
    L18:
        if (r3 == null) goto L45;
        if (r3.equals("wss") == false) goto L45;
        if (r5 != (-1)) goto L23;
        r5 = 443;
    L23:
        SSLSessionCache r6 = null;
    L28:
        e = move-exception;
        this.f43699i.a("Failed to initialize SSL session cache", e, new Object[0]);
    L50:
        SSLSocket r7 = (SSLSocket) SSLCertificateSocketFactory.getDefault(ExoPlayer.DEFAULT_STUCK_PLAYING_NOT_ENDING_TIMEOUT_MS, r6).createSocket(r4, r5);     // Catch: IOException -> L36 UnknownHostException -> L38
        if (HttpsURLConnection.getDefaultHostnameVerifier().verify(r4, r7.getSession()) == false) goto L35;
        return r7;
    L35:
        throw new WebSocketException("Error while verifying secure socket to " + this.f43694d);     // Catch: IOException -> L36 UnknownHostException -> L38
    L38:
        e = move-exception;
        throw new WebSocketException("unknown host: " + r4, e);
    L36:
        e = move-exception;
        throw new WebSocketException("error while creating secure socket to " + this.f43694d, e);
    L25:
        if (this.f43695e == null) goto L50;
        r6 = new SSLSessionCache(new File(this.f43695e));     // Catch: IOException -> L28
    L45:
        throw new WebSocketException("unsupported protocol: " + r3);
    L5:
        if (r3.equals("ws") == false) goto L18;
        if (r5 != (-1)) goto L48;
        r5 = 80;
    L48:
        return new Socket(r4, r5);
    L12:
        e = move-exception;
        throw new WebSocketException("unknown host: " + r4, e);
    L10:
        e = move-exception;
        throw new WebSocketException("error while creating socket to " + this.f43694d, e);
    }

    static ThreadInitializer i() {
        return f43690o;
    }

    static ThreadFactory j() {
        return f43689n;
    }

    private void n() {
        Socket r3 = f();     // Catch: Throwable -> L32 WebSocketException -> L34
        monitor-enter(this);     // Catch: Throwable -> L32 WebSocketException -> L34
        this.f43692b = r3;     // Catch: Throwable -> L12
        if (this.f43691a == State.f43708e) goto L61;
        monitor-exit(this);     // Catch: Throwable -> L12
        DataInputStream r4 = new DataInputStream(r3.getInputStream());     // Catch: Throwable -> L32 WebSocketException -> L34
        OutputStream r5 = r3.getOutputStream();     // Catch: Throwable -> L32 WebSocketException -> L34
        r5.write(this.f43698h.c());     // Catch: Throwable -> L32 WebSocketException -> L34
        byte[] r6 = new byte[1000];     // Catch: Throwable -> L32 WebSocketException -> L34
        ArrayList r7 = new ArrayList();     // Catch: Throwable -> L32 WebSocketException -> L34
        boolean r8 = false;
        int r9 = 0;
    L20:
        if (r8 == true) goto L42;
        int r10 = r4.read();     // Catch: Throwable -> L32 WebSocketException -> L34
        if (r10 == (-1)) goto L41;
        r6[r9] = (byte) r10;     // Catch: Throwable -> L32 WebSocketException -> L34
        int r11 = r9 + 1;     // Catch: Throwable -> L32 WebSocketException -> L34
        if (r6[r9] != 10) goto L36;
        if (r6[r9 - 1] != 13) goto L36;
        String r12 = new String(r6, f43688m);     // Catch: Throwable -> L32 WebSocketException -> L34
        if (r12.trim().equals("") == false) goto L30;
        r8 = true;
    L31:
        r6 = new byte[1000];     // Catch: Throwable -> L32 WebSocketException -> L34
        r9 = 0;
        goto L20
    L30:
        r7.add(r12.trim());     // Catch: Throwable -> L32 WebSocketException -> L34
    L36:
        if (r11 == 1000) goto L39;
        r9 = r11;
        goto L20
    L39:
        throw new WebSocketException("Unexpected long line in handshake: " + new String(r6, f43688m));     // Catch: Throwable -> L32 WebSocketException -> L34
    L41:
        throw new WebSocketException("Connection closed before handshake was complete");     // Catch: Throwable -> L32 WebSocketException -> L34
    L42:
        this.f43698h.f((String) r7.get(0));     // Catch: Throwable -> L32 WebSocketException -> L34
        r7.remove(0);     // Catch: Throwable -> L32 WebSocketException -> L34
        HashMap r13 = new HashMap();     // Catch: Throwable -> L32 WebSocketException -> L34
        Iterator r14 = r7.iterator();     // Catch: Throwable -> L32 WebSocketException -> L34
    L44:
        if (r14.hasNext() == false) goto L46;
        String[] r15 = ((String) r14.next()).split(": ", 2);     // Catch: Throwable -> L32 WebSocketException -> L34
        String r16 = r15[0];     // Catch: Throwable -> L32 WebSocketException -> L34
        Locale r17 = Locale.US;     // Catch: Throwable -> L32 WebSocketException -> L34
        r13.put(r16.toLowerCase(r17), r15[1].toLowerCase(r17));     // Catch: Throwable -> L32 WebSocketException -> L34
        goto L44
    L46:
        this.f43698h.e(r13);     // Catch: Throwable -> L32 WebSocketException -> L34
        this.f43697g.h(r5);     // Catch: Throwable -> L32 WebSocketException -> L34
        this.f43696f.g(r4);     // Catch: Throwable -> L32 WebSocketException -> L34
        this.f43691a = State.f43706c;     // Catch: Throwable -> L32 WebSocketException -> L34
        this.f43697g.d().start();     // Catch: Throwable -> L32 WebSocketException -> L34
        this.f43693c.d();     // Catch: Throwable -> L32 WebSocketException -> L34
        this.f43696f.f();     // Catch: Throwable -> L32 WebSocketException -> L34
        c();
        return;
    L61:
        this.f43692b.close();     // Catch: Throwable -> L12 IOException -> L14
    L8:
        this.f43692b = null;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        c();
        return;
    L14:
        e = move-exception;
        throw new RuntimeException(e);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L32 WebSocketException -> L34
    L53:
        th = move-exception;
        c();
        throw th;
    L34:
        e = move-exception;
        this.f43693c.c(e);     // Catch: Throwable -> L53
    L52:
        c();
        return;
    L32:
        th = move-exception;
        this.f43693c.c(new WebSocketException("error while connecting: " + th.getMessage(), th));     // Catch: Throwable -> L53
        goto L52
    }

    private synchronized void o(byte r3, byte[] r4) {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.f43691a == State.f43706c) goto L18;
        this.f43693c.c(new WebSocketException("error while sending data: not connected"));     // Catch: Throwable -> L7
    L13:
        monitor-exit(this);
        return;
    L18:
        this.f43697g.g(r3, true, r4);     // Catch: Throwable -> L7 IOException -> L11
    L11:
        e = move-exception;
        this.f43693c.c(new WebSocketException("Failed to send frame", e));     // Catch: Throwable -> L7
        c();     // Catch: Throwable -> L7
        goto L13
    }

    private void q() {
        this.f43691a = State.f43707d;     // Catch: IOException -> L4
        this.f43697g.i();     // Catch: IOException -> L4
        this.f43697g.g((byte) 8, true, new byte[0]);     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        this.f43693c.c(new WebSocketException("Failed to send close frame", e));
    }

    public void b() {
        if (this.f43697g.d().getState() == Thread.State.NEW) goto L5;
        this.f43697g.d().join();
    L5:
        h().join();
    }

    public synchronized void c() {
        monitor-enter(this);
        int r3 = AnonymousClass3.f43703a[this.f43691a.ordinal()];     // Catch: Throwable -> L23
        if (r3 != 1) goto L7;
        this.f43691a = State.f43708e;     // Catch: Throwable -> L23
        monitor-exit(this);
        return;
    L7:
        if (r3 != 2) goto L9;
        d();     // Catch: Throwable -> L23
        monitor-exit(this);
        return;
    L9:
        if (r3 != 3) goto L11;
        q();     // Catch: Throwable -> L23
        monitor-exit(this);
        return;
    L11:
        if (r3 != 4) goto L13;
        monitor-exit(this);
        return;
    L13:
        if (r3 == 5) goto L16;
        monitor-exit(this);
        return;
    L16:
        monitor-exit(this);
        return;
    L23:
        th = move-exception;
        throw th;
    }

    public synchronized void e() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f43691a == State.f43704a) goto L10;
        this.f43693c.c(new WebSocketException("connect() already called"));     // Catch: Throwable -> L8
        c();     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L10:
        i().a(h(), "TubeSockReader-" + this.f43700j);     // Catch: Throwable -> L8
        this.f43691a = State.f43705b;     // Catch: Throwable -> L8
        h().start();     // Catch: Throwable -> L8
        monitor-exit(this);
    }

    WebSocketEventHandler g() {
        return this.f43693c;
    }

    Thread h() {
        return this.f43701k;
    }

    void k(WebSocketException r3) {
        this.f43693c.c(r3);
        if (this.f43691a != State.f43706c) goto L5;
        c();
    L5:
        d();
    }

    void l() {
        d();
    }

    synchronized void m(byte[] r3) {
        monitor-enter(this);
        o((byte) 10, r3);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized void p(String r3) {
        monitor-enter(this);
        o((byte) 1, r3.getBytes(f43688m));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void r(WebSocketEventHandler r3) {
        this.f43693c = r3;
    }
}
