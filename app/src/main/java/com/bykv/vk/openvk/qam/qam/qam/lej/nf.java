package com.bykv.vk.openvk.qam.qam.qam.lej;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class nf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f25933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f25934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f25935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f25936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f25937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f25938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f25939g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f25940h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f25941i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f25942j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private double f25943k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f25944l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f25945m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f25946n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f25947o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f25948p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f25949q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f25950r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f25951s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f25952t;

    public nf() {
        this.f25946n = -1.0f;
        this.f25947o = 0;
        this.f25948p = 0;
        this.f25949q = 0;
        this.f25950r = 0;
        this.f25951s = 307200;
        this.f25952t = 1;
    }

    public void A(int r3) {
        this.f25947o = r3;
    }

    public int B() {
        if (this.f25951s >= 0) goto L5;
        this.f25951s = 307200;
    L5:
        long r3 = this.f25951s;
        long r4 = this.f25935c;
        if (r3 <= r4) goto L9;
        this.f25951s = (int) r4;
    L9:
        return this.f25951s;
    }

    public JSONObject C() {
        JSONObject r3 = new JSONObject();
        r3.put("cover_height", m());     // Catch: Exception -> L7
        r3.put("cover_url", p());     // Catch: Exception -> L7
        r3.put("cover_width", i());     // Catch: Exception -> L7
        r3.put(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, t());     // Catch: Exception -> L7
        r3.put("file_hash", b());     // Catch: Exception -> L7
        r3.put("resolution", L());     // Catch: Exception -> L7
        r3.put("size", e());     // Catch: Exception -> L7
        r3.put("video_duration", I());     // Catch: Exception -> L7
        r3.put(CampaignEx.JSON_KEY_VIDEO_URL, c());     // Catch: Exception -> L7
        r3.put("playable_download_url", l());     // Catch: Exception -> L7
        r3.put("if_playable_loading_show", a());     // Catch: Exception -> L7
        r3.put("remove_loading_page_type", H());     // Catch: Exception -> L7
        r3.put("fallback_endcard_judge", u());     // Catch: Exception -> L7
        r3.put("video_preload_size", B());     // Catch: Exception -> L7
        r3.put("reward_video_cached_type", D());     // Catch: Exception -> L7
        r3.put("execute_cached_type", N());     // Catch: Exception -> L7
        r3.put("endcard_render", E());     // Catch: Exception -> L7
        r3.put("replay_time", d());     // Catch: Exception -> L7
        r3.put("play_speed_ratio", z());     // Catch: Exception -> L7
        if (r() <= 0.0d) goto L9;
        r3.put("start", r());     // Catch: Exception -> L7
        return r3;
    L9:
        return r3;
    L7:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOUE7Unyo9O0lE=", "becpkAyVZ8GP", "T+EHhgyyRsWK", 256);
        return r3;
    }

    public int D() {
        return this.f25949q;
    }

    public int E() {
        return this.f25945m;
    }

    public void F(int r3) {
        this.f25945m = r3;
    }

    public void G(String r3) {
        this.f25940h = r3;
    }

    public int H() {
        return this.f25948p;
    }

    public double I() {
        return this.f25936d;
    }

    public void J(int r3) {
        this.f25949q = r3;
    }

    public void K(String r3) {
        this.f25942j = r3;
    }

    public String L() {
        return this.f25937e;
    }

    public void M(int r3) {
        this.f25948p = r3;
    }

    public int N() {
        return this.f25950r;
    }

    public int a() {
        return this.f25947o;
    }

    public String b() {
        if (TextUtils.isEmpty(this.f25942j) == false) goto L6;
        this.f25942j = com.bykv.vk.openvk.qam.qam.qam.no.nf.a(this.f25939g);
    L6:
        return this.f25942j;
    }

    public String c() {
        return this.f25939g;
    }

    public int d() {
        return this.f25952t;
    }

    public long e() {
        return this.f25935c;
    }

    public void f(int r3) {
        this.f25951s = r3;
    }

    public void g(String r3) {
        this.f25941i = r3;
    }

    public boolean h() {
        if (this.f25949q != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public int i() {
        return this.f25934b;
    }

    public void j(int r3) {
        this.f25934b = r3;
    }

    public void k(String r3) {
        this.f25939g = r3;
    }

    public String l() {
        return this.f25941i;
    }

    public int m() {
        return this.f25933a;
    }

    public void n(int r3) {
        this.f25933a = r3;
    }

    public void o(String r3) {
        this.f25938f = r3;
    }

    public String p() {
        return this.f25938f;
    }

    public void q(int r3) {
        this.f25952t = Math.min(4, Math.max(1, r3));
    }

    public double r() {
        return this.f25943k;
    }

    public void s(int r3) {
        this.f25950r = r3;
    }

    public String t() {
        return this.f25940h;
    }

    public int u() {
        return this.f25944l;
    }

    public void v(double r3) {
        this.f25936d = r3;
    }

    public void w(int r3) {
        this.f25944l = r3;
    }

    public void x(long r3) {
        this.f25935c = r3;
    }

    public void y(String r3) {
        this.f25937e = r3;
    }

    public float z() {
        return this.f25946n;
    }
}
