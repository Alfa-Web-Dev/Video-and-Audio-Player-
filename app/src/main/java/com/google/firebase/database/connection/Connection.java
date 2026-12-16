package com.google.firebase.database.connection;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.firebase.database.logging.LogWrapper;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class Connection implements WebsocketConnection.Delegate {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static long f42988f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HostInfo f42989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WebsocketConnection f42990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Delegate f42991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private State f42992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LogWrapper f42993e;

    public interface Delegate {
        void b(Map r3);

        void f(String r3);

        void i(long r3, String r4);

        void k(DisconnectReason r3);

        void m(String r3);
    }

    public static final enum DisconnectReason extends Enum<DisconnectReason> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final DisconnectReason f42994a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final DisconnectReason f42995b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ DisconnectReason[] f42996c = null;

        static {
            f42994a = new DisconnectReason("SERVER_RESET", 0);
            f42995b = new DisconnectReason("OTHER", 1);
            f42996c = d();
        }

        private DisconnectReason(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ DisconnectReason[] d() {
            return new DisconnectReason[]{f42994a, f42995b};
        }

        public static DisconnectReason valueOf(String r3) {
            return (DisconnectReason) Enum.valueOf(DisconnectReason.class, r3);
        }

        public static DisconnectReason[] values() {
            return (DisconnectReason[]) f42996c.clone();
        }
    }

    private static final enum State extends Enum<State> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final State f42997a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final State f42998b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final State f42999c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ State[] f43000d = null;

        static {
            f42997a = new State("REALTIME_CONNECTING", 0);
            f42998b = new State("REALTIME_CONNECTED", 1);
            f42999c = new State("REALTIME_DISCONNECTED", 2);
            f43000d = d();
        }

        private State(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ State[] d() {
            return new State[]{f42997a, f42998b, f42999c};
        }

        public static State valueOf(String r3) {
            return (State) Enum.valueOf(State.class, r3);
        }

        public static State[] values() {
            return (State[]) f43000d.clone();
        }
    }

    static {
    }

    public Connection(ConnectionContext r8, HostInfo r9, String r10, Delegate r11, String r12, String r13) {
        long r3 = f42988f;
        f42988f = 1 + r3;
        this.f42989a = r9;
        this.f42991c = r11;
        this.f42993e = new LogWrapper(r8.f(), "Connection", "conn_" + r3);
        this.f42992d = State.f42997a;
        this.f42990b = new WebsocketConnection(r8, r9, r10, r13, this, r12);
    }

    private void e(long r4, String r6) {
        if (this.f42993e.f() == false) goto L5;
        this.f42993e.b("realtime connection established", new Object[0]);
    L5:
        this.f42992d = State.f42998b;
        this.f42991c.i(r4, r6);
    }

    private void f(String r4) {
        if (this.f42993e.f() == false) goto L5;
        this.f42993e.b("Connection shutdown command received. Shutting down...", new Object[0]);
    L5:
        this.f42991c.m(r4);
        c();
    }

    private void g(Map r5) {
        if (this.f42993e.f() == false) goto L36;
        this.f42993e.b("Got control message: " + r5.toString(), new Object[0]);
    L36:
        String r3 = (String) r5.get("t");     // Catch: ClassCastException -> L12
        if (r3 == null) goto L27;
        if (r3.equals(CmcdData.STREAMING_FORMAT_SS) == false) goto L15;
        f((String) r5.get("d"));     // Catch: ClassCastException -> L12
        return;
    L15:
        if (r3.equals("r") == false) goto L19;
        j((String) r5.get("d"));     // Catch: ClassCastException -> L12
        return;
    L19:
        if (r3.equals(CmcdData.STREAMING_FORMAT_HLS) == false) goto L23;
        i((Map) r5.get("d"));     // Catch: ClassCastException -> L12
        return;
    L23:
        if (this.f42993e.f() == false) goto L37;
        this.f42993e.b("Ignoring unknown control message: " + r3, new Object[0]);     // Catch: ClassCastException -> L12
        return;
    L37:
        return;
    L27:
        if (this.f42993e.f() == false) goto L29;
        this.f42993e.b("Got invalid control message: " + r5.toString(), new Object[0]);     // Catch: ClassCastException -> L12
    L29:
        c();     // Catch: ClassCastException -> L12
        return;
    L12:
        e = move-exception;
        if (this.f42993e.f() == false) goto L34;
        this.f42993e.b("Failed to parse control message: " + e.toString(), new Object[0]);
    L34:
        c();
    }

    private void h(Map r4) {
        if (this.f42993e.f() == false) goto L5;
        this.f42993e.b("received data message: " + r4.toString(), new Object[0]);
    L5:
        this.f42991c.b(r4);
    }

    private void i(Map r5) {
        long r3 = ((Long) r5.get("ts")).longValue();
        String r4 = (String) r5.get(CmcdData.STREAMING_FORMAT_HLS);
        this.f42991c.f(r4);
        String r6 = (String) r5.get(CmcdData.STREAMING_FORMAT_SS);
        if (this.f42992d != State.f42997a) goto L6;
        this.f42990b.y();
        e(r3, r6);
        return;
    }

    private void j(String r4) {
        if (this.f42993e.f() == false) goto L5;
        this.f42993e.b("Got a reset; killing connection to " + this.f42989a.b() + "; Updating internalHost to " + r4, new Object[0]);
    L5:
        this.f42991c.f(r4);
        d(DisconnectReason.f42994a);
    }

    private void l(Map r4, boolean r5) {
        if (this.f42992d == State.f42998b) goto L6;
        this.f42993e.b("Tried to send on an unconnected connection", new Object[0]);
        return;
    L6:
        if (r5 == false) goto L8;
        this.f42993e.b("Sending data (contents hidden)", new Object[0]);
    L9:
        this.f42990b.v(r4);
        return;
    L8:
        this.f42993e.b("Sending data: %s", new Object[]{r4});
        goto L9
    }

    @Override // com.google.firebase.database.connection.WebsocketConnection.Delegate
    public void a(Map r5) {
        String r3 = (String) r5.get("t");     // Catch: ClassCastException -> L9
        if (r3 == null) goto L20;
        if (r3.equals("d") == false) goto L12;
        h((Map) r5.get("d"));     // Catch: ClassCastException -> L9
        return;
    L12:
        if (r3.equals("c") == false) goto L16;
        g((Map) r5.get("d"));     // Catch: ClassCastException -> L9
        return;
    L16:
        if (this.f42993e.f() == false) goto L30;
        this.f42993e.b("Ignoring unknown server message type: " + r3, new Object[0]);     // Catch: ClassCastException -> L9
        return;
    L30:
        return;
    L20:
        if (this.f42993e.f() == false) goto L22;
        this.f42993e.b("Failed to parse server message: missing message type:" + r5.toString(), new Object[0]);     // Catch: ClassCastException -> L9
    L22:
        c();     // Catch: ClassCastException -> L9
        return;
    L9:
        e = move-exception;
        if (this.f42993e.f() == false) goto L27;
        this.f42993e.b("Failed to parse server message: " + e.toString(), new Object[0]);
    L27:
        c();
    }

    @Override // com.google.firebase.database.connection.WebsocketConnection.Delegate
    public void b(boolean r3) {
        this.f42990b = null;
        if (r3 == true) goto L10;
        if (this.f42992d != State.f42997a) goto L10;
        if (this.f42993e.f() == false) goto L12;
        this.f42993e.b("Realtime connection failed", new Object[0]);
    L12:
        c();
        return;
    L10:
        if (this.f42993e.f() == false) goto L12;
        this.f42993e.b("Realtime connection lost", new Object[0]);
        goto L12
    }

    public void c() {
        d(DisconnectReason.f42995b);
    }

    public void d(DisconnectReason r5) {
        State r3 = this.f42992d;
        State r4 = State.f42999c;
        if (r3 != r4) goto L5;
        return;
    L5:
        if (this.f42993e.f() == false) goto L7;
        this.f42993e.b("closing realtime connection", new Object[0]);
    L7:
        this.f42992d = r4;
        WebsocketConnection r6 = this.f42990b;
        if (r6 == null) goto L10;
        r6.k();
        this.f42990b = null;
    L10:
        this.f42991c.k(r5);
    }

    public void k() {
        if (this.f42993e.f() == false) goto L5;
        this.f42993e.b("Opening a connection", new Object[0]);
    L5:
        this.f42990b.t();
    }

    public void m(Map r4, boolean r5) {
        HashMap r3 = new HashMap();
        r3.put("t", "d");
        r3.put("d", r4);
        l(r3, r5);
    }
}
