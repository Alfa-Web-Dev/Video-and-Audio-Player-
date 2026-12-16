package ads_mobile_sdk;

import androidx.media3.common.PlaybackException;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.media3.muxer.WebmConstants;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.google.android.gms.cast.CastStatusCodes;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import es.dmoral.toasty.BuildConfig;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes.dex */
public final enum is0 extends Enum implements rk1.a {
    public static final is0 A = null;
    public static final is0 A0 = null;
    public static final is0 A1 = null;
    public static final is0 A2 = null;
    public static final is0 A3 = null;
    public static final is0 B = null;
    public static final is0 B0 = null;
    public static final is0 B1 = null;
    public static final is0 B2 = null;
    public static final is0 B3 = null;
    public static final is0 C = null;
    public static final is0 C0 = null;
    public static final is0 C1 = null;
    public static final is0 C2 = null;
    public static final is0 C3 = null;
    public static final is0 D = null;
    public static final is0 D0 = null;
    public static final is0 D1 = null;
    public static final is0 D2 = null;
    public static final is0 D3 = null;
    public static final is0 E = null;
    public static final is0 E0 = null;
    public static final is0 E1 = null;
    public static final is0 E2 = null;
    public static final is0 E3 = null;
    public static final is0 F = null;
    public static final is0 F0 = null;
    public static final is0 F1 = null;
    public static final is0 F2 = null;
    public static final /* synthetic */ is0[] F3 = null;
    public static final is0 G = null;
    public static final is0 G0 = null;
    public static final is0 G1 = null;
    public static final is0 G2 = null;
    public static final is0 H = null;
    public static final is0 H0 = null;
    public static final is0 H1 = null;
    public static final is0 H2 = null;
    public static final is0 I = null;
    public static final is0 I0 = null;
    public static final is0 I1 = null;
    public static final is0 I2 = null;
    public static final is0 J = null;
    public static final is0 J0 = null;
    public static final is0 J1 = null;
    public static final is0 J2 = null;
    public static final is0 K = null;
    public static final is0 K0 = null;
    public static final is0 K1 = null;
    public static final is0 K2 = null;
    public static final is0 L = null;
    public static final is0 L0 = null;
    public static final is0 L1 = null;
    public static final is0 L2 = null;
    public static final is0 M = null;
    public static final is0 M0 = null;
    public static final is0 M1 = null;
    public static final is0 M2 = null;
    public static final is0 N = null;
    public static final is0 N0 = null;
    public static final is0 N1 = null;
    public static final is0 N2 = null;
    public static final is0 O = null;
    public static final is0 O0 = null;
    public static final is0 O1 = null;
    public static final is0 O2 = null;
    public static final is0 P = null;
    public static final is0 P0 = null;
    public static final is0 P1 = null;
    public static final is0 P2 = null;
    public static final is0 Q = null;
    public static final is0 Q0 = null;
    public static final is0 Q1 = null;
    public static final is0 Q2 = null;
    public static final is0 R = null;
    public static final is0 R0 = null;
    public static final is0 R1 = null;
    public static final is0 R2 = null;
    public static final is0 S = null;
    public static final is0 S0 = null;
    public static final is0 S1 = null;
    public static final is0 S2 = null;
    public static final is0 T = null;
    public static final is0 T0 = null;
    public static final is0 T1 = null;
    public static final is0 T2 = null;
    public static final is0 U = null;
    public static final is0 U0 = null;
    public static final is0 U1 = null;
    public static final is0 U2 = null;
    public static final is0 V = null;
    public static final is0 V0 = null;
    public static final is0 V1 = null;
    public static final is0 V2 = null;
    public static final is0 W = null;
    public static final is0 W0 = null;
    public static final is0 W1 = null;
    public static final is0 W2 = null;
    public static final is0 X = null;
    public static final is0 X0 = null;
    public static final is0 X1 = null;
    public static final is0 X2 = null;
    public static final is0 Y = null;
    public static final is0 Y0 = null;
    public static final is0 Y1 = null;
    public static final is0 Y2 = null;
    public static final is0 Z = null;
    public static final is0 Z0 = null;
    public static final is0 Z1 = null;
    public static final is0 Z2 = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final is0 f7258a0 = null;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public static final is0 f7259a1 = null;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    public static final is0 f7260a2 = null;
    public static final is0 a3 = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final is0 f7261b = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final is0 f7262b0 = null;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public static final is0 f7263b1 = null;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public static final is0 f7264b2 = null;
    public static final is0 b3 = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final is0 f7265c = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final is0 f7266c0 = null;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public static final is0 f7267c1 = null;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    public static final is0 f7268c2 = null;
    public static final is0 c3 = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final is0 f7269d = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final is0 f7270d0 = null;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static final is0 f7271d1 = null;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    public static final is0 f7272d2 = null;
    public static final is0 d3 = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final is0 f7273e = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final is0 f7274e0 = null;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public static final is0 f7275e1 = null;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    public static final is0 f7276e2 = null;
    public static final is0 e3 = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final is0 f7277f = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final is0 f7278f0 = null;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public static final is0 f7279f1 = null;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    public static final is0 f7280f2 = null;
    public static final is0 f3 = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final is0 f7281g = null;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final is0 f7282g0 = null;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public static final is0 f7283g1 = null;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    public static final is0 f7284g2 = null;
    public static final is0 g3 = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final is0 f7285h = null;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final is0 f7286h0 = null;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public static final is0 f7287h1 = null;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    public static final is0 f7288h2 = null;
    public static final is0 h3 = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final is0 f7289i = null;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final is0 f7290i0 = null;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final is0 f7291i1 = null;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public static final is0 f7292i2 = null;
    public static final is0 i3 = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final is0 f7293j = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final is0 f7294j0 = null;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public static final is0 f7295j1 = null;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    public static final is0 f7296j2 = null;
    public static final is0 j3 = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final is0 f7297k = null;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final is0 f7298k0 = null;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public static final is0 f7299k1 = null;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    public static final is0 f7300k2 = null;
    public static final is0 k3 = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final is0 f7301l = null;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final is0 f7302l0 = null;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public static final is0 f7303l1 = null;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    public static final is0 f7304l2 = null;
    public static final is0 l3 = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final is0 f7305m = null;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final is0 f7306m0 = null;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public static final is0 f7307m1 = null;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    public static final is0 f7308m2 = null;
    public static final is0 m3 = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final is0 f7309n = null;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final is0 f7310n0 = null;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public static final is0 f7311n1 = null;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    public static final is0 f7312n2 = null;
    public static final is0 n3 = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final is0 f7313o = null;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final is0 f7314o0 = null;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public static final is0 f7315o1 = null;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    public static final is0 f7316o2 = null;
    public static final is0 o3 = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final is0 f7317p = null;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final is0 f7318p0 = null;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final is0 f7319p1 = null;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public static final is0 f7320p2 = null;
    public static final is0 p3 = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final is0 f7321q = null;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final is0 f7322q0 = null;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public static final is0 f7323q1 = null;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    public static final is0 f7324q2 = null;
    public static final is0 q3 = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final is0 f7325r = null;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final is0 f7326r0 = null;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public static final is0 f7327r1 = null;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    public static final is0 f7328r2 = null;
    public static final is0 r3 = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final is0 f7329s = null;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final is0 f7330s0 = null;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public static final is0 f7331s1 = null;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    public static final is0 f7332s2 = null;
    public static final is0 s3 = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final is0 f7333t = null;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final is0 f7334t0 = null;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public static final is0 f7335t1 = null;
    public static final is0 t2 = null;
    public static final is0 t3 = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final is0 f7336u = null;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final is0 f7337u0 = null;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public static final is0 f7338u1 = null;
    public static final is0 u2 = null;
    public static final is0 u3 = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final is0 f7339v = null;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final is0 f7340v0 = null;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public static final is0 f7341v1 = null;
    public static final is0 v2 = null;
    public static final is0 v3 = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final is0 f7342w = null;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final is0 f7343w0 = null;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public static final is0 f7344w1 = null;
    public static final is0 w2 = null;
    public static final is0 w3 = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final is0 f7345x = null;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final is0 f7346x0 = null;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public static final is0 f7347x1 = null;
    public static final is0 x2 = null;
    public static final is0 x3 = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final is0 f7348y = null;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final is0 f7349y0 = null;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public static final is0 f7350y1 = null;
    public static final is0 y2 = null;
    public static final is0 y3 = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final is0 f7351z = null;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final is0 f7352z0 = null;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public static final is0 f7353z1 = null;
    public static final is0 z2 = null;
    public static final is0 z3 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7354a;

    static {
        f7261b = new is0("EVENT_ID_UNSPECIFIED", 0, 0);
        f7265c = new is0("EVENT_ID_INITIALIZATION", 1, 1);
        f7269d = new is0("EVENT_ID_SIGNAL_QUERY", 2, 2);
        f7273e = new is0("EVENT_ID_SIGNAL_VIEW", 3, 3);
        f7277f = new is0("EVENT_ID_SIGNAL_CLICK", 4, 4);
        f7281g = new is0("EVENT_ID_INIT_FALLBACK_TO_DEFAULT_COLLECTOR", 5, 50);
        f7285h = new is0("EVENT_ID_INIT_APP_INFO_TRACKER", 6, 51);
        f7289i = new is0("EVENT_ID_INIT_GASS_TRACKER", 7, 52);
        f7293j = new is0("EVENT_ID_EARLY_INPUT_EVENT", 8, 53);
        f7297k = new is0("EVENT_ID_MINIMAL_SIGNAL_QUERY", 9, 54);
        f7301l = new is0("EVENT_ID_QUERY_SIGNAL_TIMEOUT", 10, 55);
        f7305m = new is0("EVENT_ID_VIEW_SIGNAL_TIMEOUT", 11, 56);
        f7309n = new is0("EVENT_ID_CLICK_SIGNAL_TIMEOUT", 12, 57);
        f7313o = new is0("EVENT_ID_ENCRYPTION", 13, 100);
        f7317p = new is0("EVENT_ID_ACTIVITY_SIGNALS_TASK", 14, 110);
        f7321q = new is0("EVENT_ID_AD_ATTEST_SIGNALS_TASK", 15, 111);
        f7325r = new is0("EVENT_ID_APP_INFO_SIGNALS_TASK", 16, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE);
        f7329s = new is0("EVENT_ID_DEVICE_INFO_SIGNALS_TASK", 17, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE);
        f7333t = new is0("EVENT_ID_DYNAMIC_DEVICE_SIGNALS_TASK", 18, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE);
        f7336u = new is0("EVENT_ID_ENV_VERSION_SIGNALS_TASK", 19, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE);
        f7339v = new is0("EVENT_ID_JAILBREAK_SIGNALS_TASK", 20, 116);
        f7342w = new is0("EVENT_ID_NETWORK_SIGNALS_TASK", 21, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
        f7345x = new is0("EVENT_ID_PROCESS_INFO_SIGNALS_TASK", 22, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE);
        f7348y = new is0("EVENT_ID_RECENT_FOREGROUND_TIME_SIGNALS_TASK", 23, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE);
        f7351z = new is0("EVENT_ID_SCREEN_SIGNALS_TASK", 24, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL);
        A = new is0("EVENT_ID_TIME_SIGNALS_TASK", 25, Sdk.SDKError.Reason.TPAT_ERROR_VALUE);
        B = new is0("EVENT_ID_TOUCH_SIGNALS_TASK", 26, 122);
        C = new is0("EVENT_ID_VIEW_SIGNALS_TASK", 27, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
        D = new is0("EVENT_ID_NAVIGATION_SIGNALS_TASK", 28, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
        E = new is0("EVENT_ID_INPUT_EVENT_INFO_SIGNALS_TASK", 29, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
        F = new is0("EVENT_ID_AD_ATTEST_SIGNALS_TASK_TIMEOUT", 30, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE);
        G = new is0("EVENT_ID_APP_INFO_SIGNALS_TASK_GASS_TIMEOUT", 31, 127);
        H = new is0("EVENT_ID_APP_INFO_SIGNALS_TASK_LOCAL_INT_TIMEOUT", 32, 128);
        I = new is0("EVENT_ID_FALLBACK_INIT_METHOD_PROVIDER", 33, 200);
        J = new is0("EVENT_ID_FALLBACK_INIT_OBFUSCATOR", 34, 201);
        K = new is0("EVENT_ID_FALLBACK_METHOD_SAVE_DEX_ERROR", 35, 300);
        L = new is0("EVENT_ID_FALLBACK_METHOD_NOT_FOUND_ERROR", 36, 301);
        M = new is0("EVENT_ID_FALLBACK_METHOD_TIMEOUT_ERROR", 37, 302);
        N = new is0("EVENT_ID_FALLBACK_METHOD_EXECUTION_ERROR", 38, 303);
        O = new is0("EVENT_ID_PRIMARY_UPDATE_PROGRAM", 39, 1001);
        P = new is0("EVENT_ID_PRIMARY_UPDATE_PROGRAM_NOOP_LOCAL_PROGRAM_STILL_VALID", 40, 1002);
        Q = new is0("EVENT_ID_PRIMARY_UPDATE_PROGRAM_NOOP_NO_NEW_PROGRAM", 41, 1003);
        R = new is0("EVENT_ID_PRIMARY_UPDATE_PROGRAM_FAILURE_INVALID_RESPONSE", 42, 1004);
        S = new is0("EVENT_ID_VM_INIT_EXCEPTION", 43, 2001);
        T = new is0("EVENT_ID_VM_INIT_PROGRAM_EXCEPTION", 44, 2002);
        U = new is0("EVENT_ID_VM_CLOSE_EXCEPTION", 45, 2003);
        V = new is0("EVENT_ID_VM_CREATE_EXCEPTION", 46, 2004);
        W = new is0("EVENT_ID_VM_TOUCH_EXCEPTION", 47, 2005);
        X = new is0("EVENT_ID_VM_LAST_CRASH_EXCEPTION", 48, 2006);
        Y = new is0("EVENT_ID_VM_SNAP_EXCEPTION", 49, 2007);
        Z = new is0("EVENT_ID_LOAD_CLASS_EXCEPTION", 50, 2008);
        f7258a0 = new is0("EVENT_ID_GASSDGCLIENT_EXCEPTION", 51, 2009);
        f7262b0 = new is0("EVENT_ID_GASSDGCLIENT_CONNECTED_EXCEPTION", 52, 2010);
        f7266c0 = new is0("EVENT_ID_GASS_DOWNLOADTASK_ARGS_EXCEPTION", 53, 2011);
        f7270d0 = new is0("EVENT_ID_GASS_DOWNLOADTASK_RESPONSE_EXCEPTION", 54, 2012);
        f7274e0 = new is0("EVENT_ID_GASS_PROGRAMFETCHER_EXCEPTION", 55, 2013);
        f7278f0 = new is0("EVENT_ID_GASS_FULL_SIGNALS_COLLECTION_EXCEPTION", 56, 2014);
        f7282g0 = new is0("EVENT_ID_SNAPSHOT_TIMEOUT_EXCEPTION", 57, 2015);
        f7286h0 = new is0("EVENT_ID_ADDTOUCH_TIMEOUT_EXCEPTION", 58, CastStatusCodes.DEVICE_CONNECTION_SUSPENDED);
        f7290i0 = new is0("EVENT_ID_INIT_TIMEOUT_EXCEPTION", 59, 2017);
        f7294j0 = new is0("EVENT_ID_INIT_EXCEPTION", 60, 2018);
        f7298k0 = new is0("EVENT_ID_GET_QUERY_SIGNALS_EXCEPTION", 61, 2019);
        f7302l0 = new is0("EVENT_ID_GET_VIEW_SIGNALS_EXCEPTION", 62, 2020);
        f7306m0 = new is0("EVENT_ID_GET_CLICK_SIGNALS_EXCEPTION", 63, 2021);
        f7310n0 = new is0("EVENT_ID_ADD_TOUCH_EVENT_EXCEPTION", 64, 2022);
        f7314o0 = new is0("EVENT_ID_UPDATE_PROGRAM_FROM_GASS_EXCEPTION", 65, 2023);
        f7318p0 = new is0("EVENT_ID_GET_SUPPORTED_ABIS_EXCEPTION", 66, 2024);
        f7322q0 = new is0("EVENT_ID_IMMUTABLE_ASYNC_SIGNALS_EXCEPTION", 67, 2025);
        f7326r0 = new is0("EVENT_ID_VM_VERIFICATION_EXCEPTION", 68, 2026);
        f7330s0 = new is0("EVENT_ID_FALLBACK_UPDATE_PROGRAM_EXCEPTION", 69, 2027);
        f7334t0 = new is0("EVENT_ID_CHECK_NETWORK_STATUS_EXCEPTION", 70, 2028);
        f7337u0 = new is0("EVENT_ID_PROGRAM_STORE_GET_REGISTRY_NPE", 71, 2029);
        f7340v0 = new is0("EVENT_ID_GASS_PROGRAM_PARSE_NPE", 72, 2030);
        f7343w0 = new is0("EVENT_ID_FALLBACK_TO_ADSHIELD1_NPE", 73, 2031);
        f7346x0 = new is0("EVENT_ID_PROGRAM_STORE_PARSE_METADATA_EXCEPTION", 74, 2032);
        f7349y0 = new is0("EVENT_ID_LATENCY_INIT_VM", 75, 3000);
        f7352z0 = new is0("EVENT_ID_LATENCY_CLOSE", 76, 3001);
        A0 = new is0("EVENT_ID_LATENCY_SNAPSHOT", 77, 3002);
        B0 = new is0("EVENT_ID_LATENCY_REPORT_TOUCH", 78, 3003);
        C0 = new is0("EVENT_ID_LATENCY_GASSDGCLIENT_GET_PROGRAM", 79, 3004);
        D0 = new is0("EVENT_ID_LATENCY_DETECT_DEVICE_ARCH", 80, 3005);
        E0 = new is0("EVENT_ID_LATENCY_DETECT_32BIT_LIB", 81, AuthApiStatusCodes.AUTH_APP_CERT_ERROR);
        F0 = new is0("EVENT_ID_ERROR_RUN_VM_INIT", 82, 4000);
        G0 = new is0("EVENT_ID_ERROR_LAST_CRASH", 83, 4001);
        H0 = new is0("EVENT_ID_ERROR_GET_PROGRAM", 84, 4002);
        I0 = new is0("EVENT_ID_ERROR_GASS_DOWNLOADTASK_FETCH", 85, 4003);
        J0 = new is0("EVENT_ID_ERROR_EMPTY_FULL_SIGNALS", 86, PlaybackException.ERROR_CODE_DECODING_FORMAT_EXCEEDS_CAPABILITIES);
        K0 = new is0("EVENT_ID_ERROR_EMPTY_FULL_SIGNALS_AFTER_RETRY", 87, PlaybackException.ERROR_CODE_DECODING_FORMAT_UNSUPPORTED);
        L0 = new is0("EVENT_ID_ERROR_PROGRAMFETCHER_NULL_RESPONSE", 88, PlaybackException.ERROR_CODE_DECODING_RESOURCES_RECLAIMED);
        M0 = new is0("EVENT_ID_ERROR_UNSUPPORTED_ARCHITECTURE", 89, 4007);
        N0 = new is0("EVENT_ID_GASS_SAVE_NEW_PROGRAM_FAILURE", 90, 4008);
        O0 = new is0("EVENT_ID_ADSHIELD_SAVE_NEW_PROGRAM_FAILURE", 91, 4009);
        P0 = new is0("EVENT_ID_INIT_VM_AND_PROGRAM_FAILURE", 92, 4010);
        Q0 = new is0("EVENT_ID_GASSDGCLIENT_CONNECTION_SUSPENDED", 93, 4011);
        R0 = new is0("EVENT_ID_GASSDGCLIENT_CONNECTION_FAILURE", 94, 4012);
        S0 = new is0("EVENT_ID_ADSHIELD_GET_INVALID_PROGRAM_FROM_CACHE", 95, 4013);
        T0 = new is0("EVENT_ID_PROGRAM_STORE_SAVE_PROGRAM_DUPLICATED_VM_CHECKSUM", 96, 4014);
        U0 = new is0("EVENT_ID_PROGRAM_STORE_SAVE_PROGRAM_CREATE_DIR_FAILURE", 97, 4015);
        V0 = new is0("EVENT_ID_PROGRAM_STORE_SAVE_PROGRAM_WRITE_VM_FAILURE", 98, 4016);
        W0 = new is0("EVENT_ID_PROGRAM_STORE_SAVE_PROGRAM_WRITE_BYTECODE_FAILURE", 99, 4017);
        X0 = new is0("EVENT_ID_PROGRAM_STORE_SAVE_PROGRAM_VERIFICATION_FAILURE", 100, 4018);
        Y0 = new is0("EVENT_ID_PROGRAM_STORE_SAVE_PROGRAM_UPDATE_METADATA_FAILURE", 101, 4019);
        Z0 = new is0("EVENT_ID_PROGRAM_STORE_SAVE_BYTECODE_WRITE_BYTECODE_FAILURE", 102, 4020);
        f7259a1 = new is0("EVENT_ID_PROGRAM_STORE_SAVE_BYTECODE_UPDATE_METADATA_FAILURE", 103, 4021);
        f7263b1 = new is0("EVENT_ID_PROGRAM_STORE_GET_PROGRAM_MISSING_VERSION", 104, 4022);
        f7267c1 = new is0("EVENT_ID_ERROR_PROGRAM_STORE_SAVE_PROGRAM_CREATE_DIR_ALREADY_EXISTS", 105, 4023);
        f7271d1 = new is0("EVENT_ID_ERROR_PROGRAM_STORE_SAVE_PROGRAM_CREATE_DIR_FAILURE_NO_PRV_DIR", 106, 4024);
        f7275e1 = new is0("EVENT_ID_PROGRAM_STORE_HAS_PROGRAM_MISSING_VERSION", 107, 4025);
        f7279f1 = new is0("EVENT_ID_PROGRAM_STORE_HAS_PROGRAM_MISSING_VM", 108, 4026);
        f7283g1 = new is0("EVENT_ID_PROGRAM_STORE_HAS_PROGRAM_MISSING_BYTECODE", 109, 4027);
        f7287h1 = new is0("EVENT_ID_CLICK_SIGNALS", 110, 5000);
        f7291i1 = new is0("EVENT_ID_QUERY_SIGNALS", 111, 5001);
        f7295j1 = new is0("EVENT_ID_VIEW_SIGNALS", Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED);
        f7299k1 = new is0("EVENT_ID_GASS_RETURN_PROGRAM", Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE, PlaybackException.ERROR_CODE_AUDIO_TRACK_OFFLOAD_WRITE_FAILED);
        f7303l1 = new is0("EVENT_ID_GASS_NO_PROGRAM", Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, PlaybackException.ERROR_CODE_AUDIO_TRACK_OFFLOAD_INIT_FAILED);
        f7307m1 = new is0("EVENT_ID_32BIT_APP_ON_64BIT_DEVICE", Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, 5005);
        f7311n1 = new is0("EVENT_ID_GASS_SUCCESS_FETCH_FULL_SIGNAL", 116, 5006);
        f7315o1 = new is0("EVENT_ID_GASS_SUCCESS_FETCH_PROGRAM", Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, 5007);
        f7319p1 = new is0("EVENT_ID_GASS_SAVE_NEW_PROGRAM_SUCCESS", Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 5008);
        f7323q1 = new is0("EVENT_ID_GET_EMPTY_PROGRAM_FROM_GASS", Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, 5009);
        f7327r1 = new is0("EVENT_ID_GET_OLD_PROGRAM_FROM_GASS", AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL, 5010);
        f7331s1 = new is0("EVENT_ID_GASSDGCLIENT_CONNECTED", Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 5011);
        f7335t1 = new is0("EVENT_ID_INIT_VM_AND_PROGRAM_SUCCESS", 122, 5012);
        f7338u1 = new is0("EVENT_ID_GASS_SKIPPED_FOR_INCREMENTAL", Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 5013);
        f7341v1 = new is0("EVENT_ID_PROGRAM_STORE_SAVE_PROGRAM_SUCCESS", Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 5014);
        f7344w1 = new is0("EVENT_ID_PROGRAM_STORE_SAVE_BYTECODE_SUCCESS", Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 5015);
        f7347x1 = new is0("EVENT_ID_PROGRAM_STORE_GET_PROGRAM_SUCCESS", Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE, 5016);
        f7350y1 = new is0("EVENT_ID_UNKNOWN_ARCHITECTURE", 127, 5017);
        f7353z1 = new is0("EVENT_ID_DETECTED_ARCHITECTURE", 128, 5018);
        A1 = new is0("EVENT_ID_PROGRAM_STORE_HAS_PROGRAM", 129, 5019);
        B1 = new is0("EVENT_ID_GASS_PROGRAM_DOWNLOAD_TOO_OFTEN", 130, 5020);
        C1 = new is0("EVENT_ID_NETWORK_STATUS", 131, 5021);
        D1 = new is0("EVENT_ID_AD_ATTEST_SAVE_EXCEPTION", 132, 11000);
        E1 = new is0("EVENT_ID_AD_ATTEST_ADD_TO_AFMA_EXCEPTION", Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 11001);
        F1 = new is0("EVENT_ID_AD_ATTEST_MISSING_INPUT", 134, 12000);
        G1 = new is0("EVENT_ID_AD_ATTEST_INVALID_BINDING_MAP", 135, 12001);
        H1 = new is0("EVENT_ID_AD_ATTEST_DG_SIGNAL_EMPTY", 136, 12002);
        I1 = new is0("EVENT_ID_AD_ATTEST_REQUEST_FAILURE", Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 12003);
        J1 = new is0("EVENT_ID_AD_ATTEST_RESPONSE_INVALID", 138, 12004);
        K1 = new is0("EVENT_ID_AD_ATTEST_RESPONSE_INVALID_AFTER_RETRY", 139, 12005);
        L1 = new is0("EVENT_ID_AD_ATTEST_ADD_TO_AFMA_FAILURE", 140, 12006);
        M1 = new is0("EVENT_ID_AD_ATTEST_EXECUTE_START", 141, 13000);
        N1 = new is0("EVENT_ID_AD_ATTEST_GET_DG_SIGNAL", 142, 13001);
        O1 = new is0("EVENT_ID_AD_ATTEST_REQUEST_CREATED", 143, 13002);
        P1 = new is0("EVENT_ID_AD_ATTEST_REQUEST_SUCCESS", IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 13003);
        Q1 = new is0("EVENT_ID_AD_ATTEST_RESPONSE_VALID", 145, 13004);
        R1 = new is0("EVENT_ID_AD_ATTEST_RESPONSE_VALID_AFTER_RETRY", 146, 13005);
        S1 = new is0("EVENT_ID_AD_ATTEST_SAVE", 147, 13006);
        T1 = new is0("EVENT_ID_AD_ATTEST_ADD_TO_AFMA_START", 148, 13007);
        U1 = new is0("EVENT_ID_AD_ATTEST_ADD_TO_AFMA_SUCCESS", 149, 13008);
        V1 = new is0("EVENT_ID_AD_ATTEST_SCHEDULE_TASK", BuildConfig.VERSION_CODE, 13009);
        W1 = new is0("EVENT_ID_AD_ATTEST_DB_WRITE", 151, 13010);
        X1 = new is0("EVENT_ID_AD_ATTEST_DB_READ", 152, 13011);
        Y1 = new is0("EVENT_ID_APPDIGEST_RECOMPUTED", 153, 14001);
        Z1 = new is0("EVENT_ID_APPDIGEST_SIGNED", WebmConstants.MkvEbmlElement.FLAG_INTERLACED, 14002);
        f7260a2 = new is0("EVENT_ID_APPDIGEST_PM_ERROR", 155, 14003);
        f7264b2 = new is0("EVENT_ID_APPDIGEST_EXEC_ERROR", 156, 14004);
        f7268c2 = new is0("EVENT_ID_APPDIGEST_CERT_ERROR", 157, 14005);
        f7272d2 = new is0("EVENT_ID_DG_ENGINE_INIT_VM_LOAD", 158, 15001);
        f7276e2 = new is0("EVENT_ID_DG_ENGINE_INIT_SKIP_INVALID_METADATA", WebmConstants.MkvEbmlElement.CHANNELS, 15002);
        f7280f2 = new is0("EVENT_ID_DG_ENGINE_NULL_HANDLE", 160, 15003);
        f7284g2 = new is0("EVENT_ID_DG_ENGINE_ERROR_REPORT_TOUCH_EVENT", WebmConstants.MkvEbmlElement.BLOCK, 15004);
        f7288h2 = new is0("EVENT_ID_DG_ENGINE_NULL_QUERY_SIGNALS", 162, 15005);
        f7292i2 = new is0("EVENT_ID_DG_ENGINE_NULL_VIEW_SIGNALS", WebmConstants.MkvEbmlElement.SIMPLE_BLOCK, 15006);
        f7296j2 = new is0("EVENT_ID_DG_ENGINE_NULL_CLICK_SIGNALS", 164, 15007);
        f7300k2 = new is0("EVENT_ID_DG_ENGINE_COMPOSE_STATE", WebmConstants.MkvEbmlElement.BLOCK_ADDITIONAL, 15008);
        f7304l2 = new is0("EVENT_ID_DG_ENGINE_COMPOSE_GASS_SIGNAL_STATE", WebmConstants.MkvEbmlElement.BLOCK_MORE, 15009);
        f7308m2 = new is0("EVENT_ID_DG_ENGINE_COMPOSE_LOCAL_INT_SIGNAL_STATE", 167, 15010);
        f7312n2 = new is0("EVENT_ID_DG_ENGINE_COMPOSE_GASS_SIGNAL_TIMEOUT", 168, 15011);
        f7316o2 = new is0("EVENT_ID_DG_ENGINE_COMPOSE_LOCAL_INT_SIGNAL_TIMEOUT", 169, 15012);
        f7320p2 = new is0("EVENT_ID_DG_VALIDATOR_INIT_METADATA_NOT_FOUND", 170, 15101);
        f7324q2 = new is0("EVENT_ID_DG_VALIDATOR_INIT_METADATA_ARCH_MISMATCH", WebmConstants.MkvEbmlElement.PREV_SIZE, 15102);
        f7328r2 = new is0("EVENT_ID_DG_VALIDATOR_UPDATE_METADATA_NOT_FOUND", TsExtractor.TS_STREAM_TYPE_AC4, 15103);
        f7332s2 = new is0("EVENT_ID_DG_VALIDATOR_UPDATE_METADATA_ARCH_MISMATCH", TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, 15104);
        t2 = new is0("EVENT_ID_DG_VALIDATOR_UPDATE_PROGRAM_ALMOST_EXPIRED", WebmConstants.MkvEbmlElement.TRACK_ENTRY, 15105);
        u2 = new is0("EVENT_ID_DG_FETCHER_FETCH_PROGRAM", 175, 15201);
        v2 = new is0("EVENT_ID_DG_FETCHER_GASS_CLIENT_INVOCATION", WebmConstants.MkvEbmlElement.PIXEL_WIDTH, 15202);
        w2 = new is0("EVENT_ID_DG_FETCHER_ARCH_NOT_SUPPORTED", 177, 15203);
        x2 = new is0("EVENT_ID_DG_FETCHER_INVALID_PROTOBUFFER", 178, 15204);
        y2 = new is0("EVENT_ID_DG_FETCHER_PROGRAM_SIGNATURE_VERIFICATION_FAILURE", WebmConstants.MkvEbmlElement.CUE_TIME, 15205);
        z2 = new is0("EVENT_ID_DG_FETCHER_PROGRAM_EMPTY_BYTECODE", 180, 15206);
        A2 = new is0("EVENT_ID_DG_FETCHER_PROGRAM_NO_UPDATE", WebmConstants.MkvEbmlElement.SAMPLING_FREQUENCY, 15207);
        B2 = new is0("EVENT_ID_DG_FETCHER_PROGRAM_SAME_CHECKSUM", 182, 15208);
        C2 = new is0("EVENT_ID_DG_FETCHER_NPE_PARSING_GASS_PROGRAM", WebmConstants.MkvEbmlElement.CUE_TRACK_POSITIONS, 15209);
        D2 = new is0("EVENT_ID_DG_STORAGE_GET_METADATA", 184, 15301);
        E2 = new is0("EVENT_ID_DG_STORAGE_UPDATE_METADATA", WebmConstants.MkvEbmlElement.FLAG_ENABLED, 15302);
        F2 = new is0("EVENT_ID_DG_STORAGE_GET_PROGRAM_BYTECODE", WebmConstants.MkvEbmlElement.PIXEL_HEIGHT, 15303);
        G2 = new is0("EVENT_ID_DG_STORAGE_UPDATE_PROGRAM_BYTECODE", WebmConstants.MkvEbmlElement.CUE_POINT, 15304);
        H2 = new is0("EVENT_ID_DG_STORAGE_GET_VM", TsExtractor.TS_PACKET_SIZE, 15305);
        I2 = new is0("EVENT_ID_DG_STORAGE_UPDATE_VM", 189, 15306);
        J2 = new is0("EVENT_ID_DG_STORAGE_METADATA_CORRUPTED", FacebookRequestErrorClassification.EC_INVALID_TOKEN, 15307);
        K2 = new is0("EVENT_ID_DG_STORAGE_VM_CORRUPTED", 191, 15308);
        L2 = new is0("EVENT_ID_DG_STORAGE_PROGRAM_BYTECODE_CORRUPTED", 192, 15309);
        M2 = new is0("EVENT_ID_DG_STORAGE_VM_RENAME_FAILED", 193, 15310);
        N2 = new is0("EVENT_ID_DG_STORAGE_PROGRAM_BYTECODE_RENAME_FAILED", 194, 15311);
        O2 = new is0("EVENT_ID_DG_STORAGE_METADATA_RENAME_FAILED", 195, 15312);
        P2 = new is0("EVENT_ID_DG_STORAGE_GET_PROGRAM", 196, 15313);
        Q2 = new is0("EVENT_ID_DG_STORAGE_PROGRAM_CACHE_GET_PROGRAM_BYTECODE_NOT_FOUND", 197, 15314);
        R2 = new is0("EVENT_ID_DG_STORAGE_PROGRAM_CACHE_SAVE_TEMP_PROGRAM_FAILURE", 198, 15315);
        S2 = new is0("EVENT_ID_DG_STORAGE_PROGRAM_CACHE_PARSE_METADATA_EXCEPTION", 199, 15316);
        T2 = new is0("EVENT_ID_DG_STORAGE_PROGRAM_CACHE_VM_RENAME_FAILED", 200, 15317);
        U2 = new is0("EVENT_ID_DG_STORAGE_PROGRAM_CACHE_PROGRAM_BYTECODE_RENAME_FAILED", 201, 15318);
        V2 = new is0("EVENT_ID_DG_STORAGE_PROGRAM_CACHE_PUSH_METADATA_FAILURE", 202, 15319);
        W2 = new is0("EVENT_ID_DG_STORAGE_UPDATE_VM_AND_PROGRAM_BYTECODE", 203, 15320);
        X2 = new is0("EVENT_ID_ORCAS_FETCHER_FETCH_PROGRAM", 204, 20001);
        Y2 = new is0("EVENT_ID_ORCAS_FETCHER_PROGRAM_ERROR_RESPONSE", 205, IjkMediaPlayer.FFP_PROP_INT64_SELECTED_AUDIO_STREAM);
        Z2 = new is0("EVENT_ID_ORCAS_FETCHER_PROGRAM_EMPTY_RESPONSE", 206, IjkMediaPlayer.FFP_PROP_INT64_VIDEO_DECODER);
        a3 = new is0("EVENT_ID_ORCAS_FETCHER_PROGRAM_DECODE_FAILURE", 207, IjkMediaPlayer.FFP_PROP_INT64_AUDIO_DECODER);
        b3 = new is0("EVENT_ID_ORCAS_FETCHER_PROGRAM_SIGNATURE_VERIFICATION_FAILURE", Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, IjkMediaPlayer.FFP_PROP_INT64_VIDEO_CACHED_DURATION);
        c3 = new is0("EVENT_ID_ORCAS_FETCHER_PROGRAM_UNKNOWN_HOST_EXCEPTION", Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, IjkMediaPlayer.FFP_PROP_INT64_AUDIO_CACHED_DURATION);
        d3 = new is0("EVENT_ID_ORCAS_FETCHER_PROGRAM_SOCKET_EXCEPTION", Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE, IjkMediaPlayer.FFP_PROP_INT64_VIDEO_CACHED_BYTES);
        e3 = new is0("EVENT_ID_ORCAS_ENGINE_INIT_VM_LOAD", 211, 20101);
        f3 = new is0("EVENT_ID_ORCAS_ENGINE_INIT_SKIP_INVALID_METADATA", Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE, 20102);
        g3 = new is0("EVENT_ID_ORCAS_ENGINE_REPORT_TOUCH_EVENT_ERROR", Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 20103);
        h3 = new is0("EVENT_ID_ORCAS_ENGINE_REPORT_TOUCH_EVENT_NULL_HOLDER", Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 20104);
        i3 = new is0("EVENT_ID_ORCAS_ENGINE_COMPOSE_STATE", 215, 20105);
        j3 = new is0("EVENT_ID_ORCAS_ENGINE_COMPOSE_GASS_SIGNAL_STATE", Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 20106);
        k3 = new is0("EVENT_ID_ORCAS_ENGINE_COMPOSE_LOCAL_INT_SIGNAL_STATE", Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE, 20107);
        l3 = new is0("EVENT_ID_ORCAS_ENGINE_COLLECT_SIGNAL_NULL_HOLDER", Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, 20108);
        m3 = new is0("EVENT_ID_ORCAS_ENGINE_COLLECT_SIGNAL_VM_INVOCATION", Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, 20109);
        n3 = new is0("EVENT_ID_ORCAS_ENGINE_COMPOSE_GASS_SIGNAL_TIMEOUT", Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, 20110);
        o3 = new is0("EVENT_ID_ORCAS_ENGINE_COMPOSE_LOCAL_INT_SIGNAL_TIMEOUT", Sdk.SDKError.Reason.AD_LOAD_FAIL_RETRY_AFTER_VALUE, 20111);
        p3 = new is0("EVENT_ID_ORCAS_VALIDATOR_UPDATE_METADATA_NOT_FOUND", Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, IjkMediaPlayer.FFP_PROP_INT64_ASYNC_STATISTIC_BUF_BACKWARDS);
        q3 = new is0("EVENT_ID_ORCAS_VALIDATOR_UPDATE_PROGRAM_ALMOST_EXPIRED", Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, IjkMediaPlayer.FFP_PROP_INT64_ASYNC_STATISTIC_BUF_FORWARDS);
        r3 = new is0("EVENT_ID_ORCAS_VALIDATOR_INIT_METADATA_NOT_FOUND", 224, IjkMediaPlayer.FFP_PROP_INT64_ASYNC_STATISTIC_BUF_CAPACITY);
        s3 = new is0("EVENT_ID_ORCAS_VALIDATOR_UPDATE_VM_VERSION_MISMATCH", 225, IjkMediaPlayer.FFP_PROP_INT64_TRAFFIC_STATISTIC_BYTE_COUNT);
        t3 = new is0("EVENT_ID_ORCAS_VALIDATOR_INIT_VM_VERSION_MISMATCH", Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE, IjkMediaPlayer.FFP_PROP_INT64_CACHE_STATISTIC_PHYSICAL_POS);
        u3 = new is0("EVENT_ID_ORCAS_STORAGE_GET_METADATA", Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE, 20301);
        v3 = new is0("EVENT_ID_ORCAS_STORAGE_UPDATE_METADATA", 228, 20302);
        w3 = new is0("EVENT_ID_ORCAS_STORAGE_GET_PROGRAM_BYTECODE", 229, 20303);
        x3 = new is0("EVENT_ID_ORCAS_STORAGE_UPDATE_PROGRAM_BYTECODE", 230, 20304);
        y3 = new is0("EVENT_ID_ORCAS_STORAGE_GET_VM", WebmConstants.MkvEbmlElement.TIMESTAMP, 20305);
        z3 = new is0("EVENT_ID_ORCAS_STORAGE_UPDATE_VM", 232, 20306);
        A3 = new is0("EVENT_ID_ORCAS_STORAGE_METADATA_CORRUPTED", 233, 20307);
        B3 = new is0("EVENT_ID_ORCAS_STORAGE_VM_CORRUPTED", 234, 20308);
        C3 = new is0("EVENT_ID_ORCAS_STORAGE_PROGRAM_BYTECODE_CORRUPTED", 235, 20309);
        D3 = new is0("EVENT_ID_ORCAS_STORAGE_GET_STATIC_PROGRAM_METADATA", WebmConstants.MkvEbmlElement.VOID, 20310);
        E3 = new is0("EVENT_ID_ORCAS_STORAGE_GET_STATIC_PROGRAM_BYTECODE", 237, 20311);
        F3 = d();
    }

    public is0(String r4, int r5, int r6) {
        super(r4, r5);
        this.f7354a = r6;
    }

    public static /* synthetic */ is0[] d() {
        return new is0[]{f7261b, f7265c, f7269d, f7273e, f7277f, f7281g, f7285h, f7289i, f7293j, f7297k, f7301l, f7305m, f7309n, f7313o, f7317p, f7321q, f7325r, f7329s, f7333t, f7336u, f7339v, f7342w, f7345x, f7348y, f7351z, A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, Z, f7258a0, f7262b0, f7266c0, f7270d0, f7274e0, f7278f0, f7282g0, f7286h0, f7290i0, f7294j0, f7298k0, f7302l0, f7306m0, f7310n0, f7314o0, f7318p0, f7322q0, f7326r0, f7330s0, f7334t0, f7337u0, f7340v0, f7343w0, f7346x0, f7349y0, f7352z0, A0, B0, C0, D0, E0, F0, G0, H0, I0, J0, K0, L0, M0, N0, O0, P0, Q0, R0, S0, T0, U0, V0, W0, X0, Y0, Z0, f7259a1, f7263b1, f7267c1, f7271d1, f7275e1, f7279f1, f7283g1, f7287h1, f7291i1, f7295j1, f7299k1, f7303l1, f7307m1, f7311n1, f7315o1, f7319p1, f7323q1, f7327r1, f7331s1, f7335t1, f7338u1, f7341v1, f7344w1, f7347x1, f7350y1, f7353z1, A1, B1, C1, D1, E1, F1, G1, H1, I1, J1, K1, L1, M1, N1, O1, P1, Q1, R1, S1, T1, U1, V1, W1, X1, Y1, Z1, f7260a2, f7264b2, f7268c2, f7272d2, f7276e2, f7280f2, f7284g2, f7288h2, f7292i2, f7296j2, f7300k2, f7304l2, f7308m2, f7312n2, f7316o2, f7320p2, f7324q2, f7328r2, f7332s2, t2, u2, v2, w2, x2, y2, z2, A2, B2, C2, D2, E2, F2, G2, H2, I2, J2, K2, L2, M2, N2, O2, P2, Q2, R2, S2, T2, U2, V2, W2, X2, Y2, Z2, a3, b3, c3, d3, e3, f3, g3, h3, i3, j3, k3, l3, m3, n3, o3, p3, q3, r3, s3, t3, u3, v3, w3, x3, y3, z3, A3, B3, C3, D3, E3};
    }

    public static is0[] values() {
        return (is0[]) F3.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f7354a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r4 = new StringBuilder("<");
        pg.a(is0.class, r4, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r4.append(" number=");
        r4.append(this.f7354a);
        r4.append(" name=");
        r4.append(name());
        r4.append('>');
        return r4.toString();
    }
}
