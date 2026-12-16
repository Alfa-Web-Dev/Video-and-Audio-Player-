package com.google.firebase.database.core;

import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.android.AndroidPlatform;
import com.google.firebase.database.connection.ConnectionContext;
import com.google.firebase.database.connection.ConnectionTokenProvider;
import com.google.firebase.database.connection.HostInfo;
import com.google.firebase.database.connection.PersistentConnection;
import com.google.firebase.database.core.persistence.NoopPersistenceManager;
import com.google.firebase.database.core.persistence.PersistenceManager;
import com.google.firebase.database.core.utilities.DefaultRunLoop;
import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.logging.Logger;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public class Context {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Logger f43159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected EventTarget f43160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected TokenProvider f43161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected TokenProvider f43162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected RunLoop f43163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f43164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected List f43165g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected String f43166h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected Logger.Level f43167i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected boolean f43168j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected long f43169k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected FirebaseApp f43170l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private PersistenceManager f43171m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f43172n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f43173o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Platform f43174p;

    /* JADX INFO: renamed from: com.google.firebase.database.core.Context$1, reason: invalid class name */
    class AnonymousClass1 implements TokenProvider.GetTokenCompletionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScheduledExecutorService f43175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ConnectionTokenProvider.GetTokenCallback f43176b;

        AnonymousClass1(ScheduledExecutorService r3, ConnectionTokenProvider.GetTokenCallback r4) {
            this.f43175a = r3;
            this.f43176b = r4;
        }

        public static /* synthetic */ void a(ConnectionTokenProvider.GetTokenCallback r3, String r4) {
            r3.onError(r4);
        }

        public static /* synthetic */ void b(ConnectionTokenProvider.GetTokenCallback r3, String r4) {
            r3.onSuccess(r4);
        }

        @Override // com.google.firebase.database.core.TokenProvider.GetTokenCompletionListener
        public void onError(final String r4) {
            ScheduledExecutorService r3 = this.f43175a;
            final ConnectionTokenProvider.GetTokenCallback r5 = this.f43176b;
            r3.execute(new c(r5, r4));
        }

        @Override // com.google.firebase.database.core.TokenProvider.GetTokenCompletionListener
        public void onSuccess(final String r4) {
            ScheduledExecutorService r3 = this.f43175a;
            final ConnectionTokenProvider.GetTokenCallback r5 = this.f43176b;
            r3.execute(new b(r5, r4));
        }
    }

    public Context() {
        this.f43167i = Logger.Level.f43617b;
        this.f43169k = 10485760;
        this.f43172n = false;
        this.f43173o = false;
    }

    private synchronized void A() {
        monitor-enter(this);
        this.f43174p = new AndroidPlatform(this.f43170l);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private void F() {
        this.f43160b.a();
        this.f43163e.a();
    }

    private static ConnectionTokenProvider H(final TokenProvider r3, final ScheduledExecutorService r4) {
        return new a(r3, r4);
    }

    public static /* synthetic */ void a(TokenProvider r3, ScheduledExecutorService r4, boolean r5, ConnectionTokenProvider.GetTokenCallback r6) {
        r3.b(r5, new AnonymousClass1(r4, r6));
    }

    private String c(String r4) {
        return "Firebase/" + CampaignEx.CLICKMODE_ON + "/" + FirebaseDatabase.h() + "/" + r4;
    }

    private void d() {
        Preconditions.checkNotNull(this.f43162d, "You must register an appCheckTokenProvider before initializing Context.");
    }

    private void e() {
        Preconditions.checkNotNull(this.f43161c, "You must register an authTokenProvider before initializing Context.");
    }

    private void f() {
        if (this.f43160b != null) goto L6;
        this.f43160b = u().a(this);
        return;
    }

    private void g() {
        if (this.f43159a != null) goto L6;
        this.f43159a = u().b(this, this.f43167i, this.f43165g);
        return;
    }

    private void h() {
        if (this.f43163e != null) goto L6;
        this.f43163e = this.f43174p.g(this);
        return;
    }

    private void i() {
        if (this.f43164f != null) goto L6;
        this.f43164f = "default";
        return;
    }

    private void j() {
        if (this.f43166h != null) goto L6;
        this.f43166h = c(u().f(this));
        return;
    }

    private ScheduledExecutorService p() {
        RunLoop r3 = v();
        if ((r3 instanceof DefaultRunLoop) == false) goto L7;
        return ((DefaultRunLoop) r3).d();
    L7:
        throw new RuntimeException("Custom run loops are not supported!");
    }

    private Platform u() {
        if (this.f43174p != null) goto L6;
        A();
    L6:
        return this.f43174p;
    }

    private void z() {
        g();
        u();
        j();
        f();
        h();
        i();
        e();
        d();
    }

    public boolean B() {
        return this.f43172n;
    }

    public boolean C() {
        return this.f43168j;
    }

    public PersistentConnection D(HostInfo r3, PersistentConnection.Delegate r4) {
        return u().e(this, n(), r3, r4);
    }

    public void E() {
        if (this.f43173o == false) goto L6;
        F();
        this.f43173o = false;
        return;
    }

    void G() {
        this.f43173o = true;
        this.f43160b.shutdown();
        this.f43163e.shutdown();
    }

    protected void b() {
        if (B() == true) goto L6;
        return;
    L6:
        throw new DatabaseException("Modifications to DatabaseConfig objects must occur before they are in use");
    }

    synchronized void k() {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.f43172n == true) goto L9;
        this.f43172n = true;     // Catch: Throwable -> L7
        z();     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
    }

    public TokenProvider l() {
        return this.f43162d;
    }

    public TokenProvider m() {
        return this.f43161c;
    }

    public ConnectionContext n() {
        return new ConnectionContext(r(), H(m(), p()), H(l(), p()), p(), C(), FirebaseDatabase.h(), y(), this.f43170l.n().c(), w().getAbsolutePath());
    }

    public EventTarget o() {
        return this.f43160b;
    }

    public LogWrapper q(String r3) {
        return new LogWrapper(this.f43159a, r3);
    }

    public Logger r() {
        return this.f43159a;
    }

    public long s() {
        return this.f43169k;
    }

    PersistenceManager t(String r3) {
        PersistenceManager r4 = this.f43171m;
        if (r4 == null) goto L6;
        return r4;
    L6:
        if (this.f43168j == false) goto L13;
        PersistenceManager r5 = this.f43174p.c(this, r3);
        if (r5 == null) goto L11;
        return r5;
    L11:
        throw new IllegalArgumentException("You have enabled persistence, but persistence is not supported on this platform.");
    L13:
        return new NoopPersistenceManager();
    }

    public RunLoop v() {
        return this.f43163e;
    }

    public File w() {
        return u().d();
    }

    public String x() {
        return this.f43164f;
    }

    public String y() {
        return this.f43166h;
    }
}
