package ads_mobile_sdk;

import androidx.media3.common.C;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ab extends z11 implements h02 {
    public static final int A = 26;
    public static final int B = 27;
    public static final int C = 28;
    public static final int D = 29;
    private static final ab DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f257c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f258d = 22;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f259e = 9;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f260f = 23;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f261g = 24;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f262h = 3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f263i = 25;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f264j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f265k = 5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f266l = 6;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f267m = 18;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f268n = 7;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f269o = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f270p = 10;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f271q = 11;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f272r = 12;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f273s = 13;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f274t = 14;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f275u = 15;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f276v = 16;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f277w = 17;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f278x = 19;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f279y = 20;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f280z = 21;
    private boolean allowFallbackToStaticProgram_;
    private boolean allowFallback_;
    private long appStartQuerySignalsTimeoutMs_;
    private long appStartWindowMs_;
    private int bitField0_;
    private boolean cancelQueuedSignalTaskOnTimeout_;
    private boolean clearDgArgsAfterUse_;
    private String debugInstallerCert_;
    private boolean enableAsyncInputEventProcessing_;
    private boolean enableDgProgramCache_;
    private boolean enableGassClient_;
    private boolean enableLazyScheduler_;
    private boolean enableMinimalAppStartQuerySignals_;
    private boolean enableMinimalCerSignal_;
    private boolean enableViewstringBinding_;
    private int fallbackAdshieldVersion_;
    private boolean forceInitializeWithStaticProgram_;
    private long gassSignalTimeoutMs_;
    private int hostType_;
    private String hostVersion_;
    private long httpRequestTimeoutMs_;
    private long localIntSignalTimeoutMs_;
    private ix1 loggingOptions_;
    private long methodTimeoutMs_;
    private String prodInstallerCert_;
    private e03 programUpdateOptions_;
    private int requestedAdshieldVersion_;
    private long signalsTimeoutMs_;
    private boolean skipProgramUpdateWithStaticProgram_;

    static {
        ab r3 = new ab();
        DEFAULT_INSTANCE = r3;
        z11.a(ab.class, r3);
    }

    public ab() {
        this.fallbackAdshieldVersion_ = 1;
        this.allowFallback_ = true;
        this.hostVersion_ = "unknown_host";
        this.enableGassClient_ = true;
        this.appStartQuerySignalsTimeoutMs_ = 100;
        this.signalsTimeoutMs_ = 2000;
        this.gassSignalTimeoutMs_ = 10;
        this.localIntSignalTimeoutMs_ = 100;
        this.httpRequestTimeoutMs_ = 20000;
        this.prodInstallerCert_ = "";
        this.debugInstallerCert_ = "";
        this.methodTimeoutMs_ = 500;
        this.appStartWindowMs_ = C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
        this.enableMinimalAppStartQuerySignals_ = true;
        this.clearDgArgsAfterUse_ = true;
        this.enableDgProgramCache_ = true;
        this.enableMinimalCerSignal_ = true;
        this.skipProgramUpdateWithStaticProgram_ = true;
    }

    static /* bridge */ /* synthetic */ void A(ab r3, int r4) {
        r3.bitField0_ = r4;
    }

    static /* bridge */ /* synthetic */ void B(ab r3, boolean r4) {
        r3.cancelQueuedSignalTaskOnTimeout_ = r4;
    }

    static /* bridge */ /* synthetic */ void C(ab r3, boolean r4) {
        r3.clearDgArgsAfterUse_ = r4;
    }

    static /* bridge */ /* synthetic */ void D(ab r3, boolean r4) {
        r3.enableAsyncInputEventProcessing_ = r4;
    }

    static /* bridge */ /* synthetic */ void E(ab r3, boolean r4) {
        r3.enableGassClient_ = r4;
    }

    static /* bridge */ /* synthetic */ void F(ab r3, boolean r4) {
        r3.enableLazyScheduler_ = r4;
    }

    static /* bridge */ /* synthetic */ void G(ab r3, boolean r4) {
        r3.enableMinimalAppStartQuerySignals_ = r4;
    }

    static /* bridge */ /* synthetic */ void H(ab r3, boolean r4) {
        r3.enableMinimalCerSignal_ = r4;
    }

    static /* bridge */ /* synthetic */ void I(ab r3, boolean r4) {
        r3.enableViewstringBinding_ = r4;
    }

    static /* bridge */ /* synthetic */ void J(ab r3, int r4) {
        r3.fallbackAdshieldVersion_ = r4;
    }

    static /* bridge */ /* synthetic */ void K(ab r3, boolean r4) {
        r3.forceInitializeWithStaticProgram_ = r4;
    }

    static /* bridge */ /* synthetic */ void L(ab r3, long r4) {
        r3.gassSignalTimeoutMs_ = r4;
    }

    static /* bridge */ /* synthetic */ void M(ab r3, int r4) {
        r3.hostType_ = r4;
    }

    static /* bridge */ /* synthetic */ void N(ab r3, long r4) {
        r3.httpRequestTimeoutMs_ = r4;
    }

    static /* bridge */ /* synthetic */ void O(ab r3, long r4) {
        r3.localIntSignalTimeoutMs_ = r4;
    }

    static /* bridge */ /* synthetic */ void P(ab r3, long r4) {
        r3.methodTimeoutMs_ = r4;
    }

    static /* bridge */ /* synthetic */ void Q(ab r3, int r4) {
        r3.requestedAdshieldVersion_ = r4;
    }

    static /* bridge */ /* synthetic */ void R(ab r3, long r4) {
        r3.signalsTimeoutMs_ = r4;
    }

    static /* bridge */ /* synthetic */ void S(ab r3, boolean r4) {
        r3.skipProgramUpdateWithStaticProgram_ = r4;
    }

    public static ya W() {
        return (ya) DEFAULT_INSTANCE.h();
    }

    static /* bridge */ /* synthetic */ ab X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ int v(ab r3) {
        return r3.bitField0_;
    }

    static /* bridge */ /* synthetic */ void w(ab r3, boolean r4) {
        r3.allowFallbackToStaticProgram_ = r4;
    }

    static /* bridge */ /* synthetic */ void x(ab r3, boolean r4) {
        r3.allowFallback_ = r4;
    }

    static /* bridge */ /* synthetic */ void y(ab r3, long r4) {
        r3.appStartQuerySignalsTimeoutMs_ = r4;
    }

    static /* bridge */ /* synthetic */ void z(ab r3, long r4) {
        r3.appStartWindowMs_ = r4;
    }

    public final xb T() {
        xb r3 = xb.a(this.requestedAdshieldVersion_);
        if (r3 == null) goto L5;
        return r3;
    L5:
        return xb.f18220b;
    }

    public final long U() {
        return this.signalsTimeoutMs_;
    }

    public final boolean V() {
        return this.skipProgramUpdateWithStaticProgram_;
    }

    public final void a(ix1 r3) {
        Objects.requireNonNull(r3);
        this.loggingOptions_ = r3;
        this.bitField0_ |= 256;
    }

    public final void b(String r3) {
        Objects.requireNonNull(r3);
        this.bitField0_ |= 131072;
        this.debugInstallerCert_ = r3;
    }

    public final void c(String r3) {
        Objects.requireNonNull(r3);
        this.bitField0_ |= 32;
        this.hostVersion_ = r3;
    }

    public final void d(String r3) {
        Objects.requireNonNull(r3);
        this.bitField0_ |= 65536;
        this.prodInstallerCert_ = r3;
    }

    public final boolean A() {
        return this.clearDgArgsAfterUse_;
    }

    public final String B() {
        return this.debugInstallerCert_;
    }

    public final boolean C() {
        return this.enableAsyncInputEventProcessing_;
    }

    public final boolean D() {
        return this.enableGassClient_;
    }

    public final boolean E() {
        return this.enableLazyScheduler_;
    }

    public final boolean F() {
        return this.enableMinimalAppStartQuerySignals_;
    }

    public final boolean G() {
        return this.enableMinimalCerSignal_;
    }

    public final boolean H() {
        return this.enableViewstringBinding_;
    }

    public final xb I() {
        xb r3 = xb.a(this.fallbackAdshieldVersion_);
        if (r3 == null) goto L5;
        return r3;
    L5:
        return xb.f18221c;
    }

    public final boolean J() {
        return this.forceInitializeWithStaticProgram_;
    }

    public final long K() {
        return this.gassSignalTimeoutMs_;
    }

    public final za L() {
        switch(this.hostType_) {
            case 0: goto L11;
            case 1: goto L10;
            case 2: goto L9;
            case 3: goto L8;
            case 4: goto L7;
            case 5: goto L6;
            case 6: goto L5;
            default: goto L4;
        };
    L4:
        za r3 = null;
    L12:
        if (r3 == null) goto L14;
        return r3;
    L14:
        return za.f19776i;
    L5:
        r3 = za.f19775h;
        goto L12
    L6:
        r3 = za.f19774g;
        goto L12
    L7:
        r3 = za.f19773f;
        goto L12
    L8:
        r3 = za.f19772e;
        goto L12
    L9:
        r3 = za.f19771d;
        goto L12
    L10:
        r3 = za.f19770c;
        goto L12
    L11:
        r3 = za.f19769b;
        goto L12
    }

    public final String M() {
        return this.hostVersion_;
    }

    public final long N() {
        return this.httpRequestTimeoutMs_;
    }

    public final long O() {
        return this.localIntSignalTimeoutMs_;
    }

    public final ix1 P() {
        ix1 r3 = this.loggingOptions_;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return ix1.v();
    }

    public final long Q() {
        return this.methodTimeoutMs_;
    }

    public final String R() {
        return this.prodInstallerCert_;
    }

    public final e03 S() {
        e03 r3 = this.programUpdateOptions_;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return e03.w();
    }

    public final boolean v() {
        return this.allowFallback_;
    }

    public final boolean w() {
        return this.allowFallbackToStaticProgram_;
    }

    public final long x() {
        return this.appStartQuerySignalsTimeoutMs_;
    }

    public final long y() {
        return this.appStartWindowMs_;
    }

    public final boolean z() {
        return this.cancelQueuedSignalTaskOnTimeout_;
    }

    public final void a(e03 r3) {
        Objects.requireNonNull(r3);
        this.programUpdateOptions_ = r3;
        this.bitField0_ |= 4096;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r33, Object r34, Object r35) {
        int r3 = xa.f18206a[r33.ordinal()];
        if (r3 == 1) goto L23;
        if (r3 == 2) goto L21;
        if (r3 != 3) goto L9;
        wb r4 = wb.f17520a;
        ab r5 = DEFAULT_INSTANCE;
        return z11.a(r5, "\u0004\u001c\u0000\u0001\u0001\u001d\u001c\u0000\u0000\u0000\u0001᠌\u0000\u0003ဈ\u0005\u0004ဇ\u0007\u0005ဉ\b\u0006ဇ\t\u0007ဂ\u000b\bဉ\f\tဇ\u0002\nဂ\r\u000bဂ\u000e\fဂ\u000f\rဈ\u0010\u000eဈ\u0011\u000fဂ\u0012\u0010ဂ\u0013\u0011ဇ\u0014\u0012ဂ\n\u0013ဇ\u0015\u0014ဇ\u0016\u0015ဇ\u0017\u0016᠌\u0001\u0017ဇ\u0003\u0018ဇ\u0004\u0019ဌ\u0006\u001aဇ\u0018\u001bဇ\u0019\u001cဇ\u001a\u001dဇ\u001b", new Object[]{"bitField0_", "requestedAdshieldVersion_", r4, "hostVersion_", "enableGassClient_", "loggingOptions_", "enableViewstringBinding_", "signalsTimeoutMs_", "programUpdateOptions_", "allowFallback_", "gassSignalTimeoutMs_", "localIntSignalTimeoutMs_", "httpRequestTimeoutMs_", "prodInstallerCert_", "debugInstallerCert_", "methodTimeoutMs_", "appStartWindowMs_", "enableMinimalAppStartQuerySignals_", "appStartQuerySignalsTimeoutMs_", "clearDgArgsAfterUse_", "enableDgProgramCache_", "enableLazyScheduler_", "fallbackAdshieldVersion_", r4, "allowFallbackToStaticProgram_", "forceInitializeWithStaticProgram_", "hostType_", "enableMinimalCerSignal_", "skipProgramUpdateWithStaticProgram_", "enableAsyncInputEventProcessing_", "cancelQueuedSignalTaskOnTimeout_"});
    L9:
        if (r3 == 4) goto L17;
        if (r3 == 5) goto L15;
        return null;
    L15:
        return z11.b(ab.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new ya();
    L23:
        return new ab();
    }
}
