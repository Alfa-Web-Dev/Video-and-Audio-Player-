package com.bytedance.sdk.openadsdk.core.settings;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bytedance.sdk.component.utils.qz;
import com.bytedance.sdk.component.utils.vpf;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.cd;
import com.bytedance.sdk.openadsdk.core.model.a;
import com.bytedance.sdk.openadsdk.core.xp;
import com.bytedance.sdk.openadsdk.sh.qam.oe;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.il;
import com.bytedance.sdk.openadsdk.utils.wr;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class dvi implements xi.qam {
    private static final ConcurrentLinkedQueue<nih.qam> bb = null;
    private static boolean dvi;
    private static String gow;
    public static int jdl;
    public static final String lej = null;
    public static final String nf = null;
    static final ConcurrentHashMap<String, Integer> no = null;
    public static final String qam = null;
    public static String sh;
    public static String wc;
    private static final String xi = null;
    private final jdl.nf<Set<String>> as;
    private final AtomicBoolean cd;
    private final Set<String> ev;
    private final jdl.nf<Map<String, Integer>> jgs;
    private final qgq mug;
    private Set<String> nih;
    private final com.bytedance.sdk.openadsdk.core.settings.qam oe;
    jdl.nf<oe> qgq;
    private volatile boolean qi;
    private boolean qz;
    private int rmk;
    private jdl.nf<JSONObject> sks;
    private final Runnable vpf;
    private int xp;

    private static final class qam {
        static final dvi qam = null;

        static {
            qam = new dvi(null);
        }
    }

    static {
        qam = a.a("_", new CharSequence[]{"bus_con_collect", wr.ssv()});
        nf = a.a("_", new CharSequence[]{"bus_con", wr.ssv(), wr.xg(), "timeout"});
        lej = a.a("_", new CharSequence[]{"bus_con", wr.ssv(), wr.xg(), "alpha"});
        xi = wr.as();
        sh = "";
        jdl = -2;
        wc = AndroidTcfDataSource.TCF_TCSTRING_KEY;
        dvi = false;
        bb = new ConcurrentLinkedQueue();
        no = new ConcurrentHashMap();
    }

    /* synthetic */ dvi(AnonymousClass1 r3) {
        this();
    }

    public static boolean hv() {
        return dvi;
    }

    private Set<String> jwv() {
        return (Set) this.mug.qam("perf_con_applog_send", this.ev, this.as);
    }

    static /* synthetic */ AtomicBoolean lej(dvi r3) {
        return r3.cd;
    }

    static /* synthetic */ int nf(dvi r3, int r4) {
        r3.rmk = r4;
        return r4;
    }

    static /* synthetic */ String nj() {
        return xi;
    }

    static /* synthetic */ int qam(dvi r3, int r4) {
        r3.xp = r4;
        return r4;
    }

    public static String qw() {
        if (gow != null) goto L8;
        String r3 = com.bytedance.sdk.openadsdk.core.lej.qam().nf("settings_host_from_meta", "");
        gow = r3;
        if (r3 != null) goto L8;
        gow = "";
    L8:
        return gow;
    }

    static /* synthetic */ ConcurrentLinkedQueue to() {
        return bb;
    }

    private String ulz() {
        return this.mug.qam("force_language", "");
    }

    public String alu() {
        return this.mug.qam("target_region", "");
    }

    public boolean aqc() {
        if (this.mug.qam("privacy_debug_unlock", 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public int aqs() {
        int r3 = this.mug.qam("bus_con_auto_click_delay", 3000);
        if (r3 > 0) goto L5;
        return 3000;
    L5:
        return r3;
    }

    public boolean as() {
        return this.mug.qam(qam, false);
    }

    public boolean aww() {
        return this.cd.get();
    }

    public Set<String> ay() {
        return (Set) this.mug.qam("perf_con_drop2rt_skip_label_list", Collections.EMPTY_SET, jdl.nf);
    }

    public boolean bak() {
        if (this.mug.qam("perf_con_is_new_net_thread", 0) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public String bb() {
        return this.mug.qam("bus_con_express_host", "https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/");
    }

    public boolean bbf() {
        if (this.mug.qam("perf_con_adlog_turn_off_retry_stats", 0) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public int bko() {
        return this.mug.qam("ivrv_downward", 0);
    }

    public int cd() {
        jwv();
        return this.rmk;
    }

    public boolean cnh() {
        if (this.mug.qam("bus_con_sec_type", Integer.MAX_VALUE) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean cux() {
        if (com.bytedance.sdk.component.adexpress.sh.nf.qam(xp.qam()) == true) goto L6;
        return false;
    L6:
        return this.mug.qam("support_rtl", false);
    }

    public Set<String> cwp() {
        return (Set) this.mug.qam("token_adx_ids", Collections.EMPTY_SET, jdl.nf);
    }

    public int dvi() {
        return this.mug.qam("perf_con_drawable_code", 0);
    }

    public int eet() {
        return this.mug.qam("blank_detect_rate", 30);
    }

    public boolean ev() {
        if (this.mug.qam("bus_con_url_check", 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public void fa() {
        String r3 = ulz();
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        if (r3.equals("zh-Hant") == false) goto L7;
        com.bytedance.sdk.component.utils.oe.qam(xp.qam(), "zh", "tw");
    L13:
        TTAdDislikeToast.onResourceUpdated();     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "b9oekQiPbNOUQ9lanw==", "SOs5swyuasKsS9lamRCnLW/hH5AQs3zVg0//WIAB", 777);
        vpf.lej("TTAD.SdkSettings", th.getMessage());
        return;
    L7:
        com.bytedance.sdk.component.utils.oe.qam(xp.qam(), r3, null);
        goto L13
    }

    public int fj() {
        int r3 = this.mug.qam("fetch_tpl_timeout_ctrl", 3000);
        if (r3 > 0) goto L5;
        return 3000;
    L5:
        return r3;
    }

    public int fko() {
        return this.mug.qam("max", 50);
    }

    public boolean fs() {
        if (this.mug.qam("token_enable", 0) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public String fx() {
        return this.mug.qam("dc", "");
    }

    public boolean ge() {
        int r3 = this.mug.qam("privacy_ad_enable", Integer.MAX_VALUE);
        if (r3 != 1) goto L6;
        return true;
    L6:
        if (r3 != 0) goto L8;
        return false;
    L8:
        int r4 = wr.gow();
        if (r4 != 1) goto L11;
    L15:
        return true;
    L11:
        if (r4 == 2) goto L15;
        if (r4 == 3) goto L15;
        return false;
    }

    public String gml() {
        return this.mug.qam("app_log_url", "");
    }

    public Set<String> gn() {
        qgq r3 = this.mug;
        Set<String> r4 = Collections.EMPTY_SET;
        Set<String> r5 = (Set) r3.qam("dual_event_url_backup", r4, jdl.nf);
        if (r5 != null) goto L5;
    L8:
        return r4;
    L5:
        if (r5.size() == 0) goto L8;
        return r5;
    }

    public float gow() {
        return this.mug.qam(lej, 1.0f);
    }

    public boolean gvh() {
        int r3 = this.oe.qam("perf_con_apm", 100);
        if (r3 != 0) goto L6;
        return false;
    L6:
        if (r3 < 0) goto L13;
        if (r3 >= 100) goto L13;
        if (r3 <= ((int) (Math.random() * 100.0d))) goto L12;
        return true;
    L12:
        return false;
    L13:
        return true;
    }

    public JSONObject hb() {
        return (JSONObject) this.mug.qam("perf_con_thread_pool_config", new JSONObject(), this.sks);
    }

    public String hg() {
        return this.mug.qam("privacy_app_reg", "");
    }

    public String hvj() {
        return this.mug.qam("ab_test_param", "");
    }

    public boolean il() {
        return this.mug.lej();
    }

    public int jdl() {
        return this.mug.qam("max_tpl_cnts", 100);
    }

    public String jgs() {
        return this.mug.qam("bus_con_check_clz", "");
    }

    public int js() {
        int r3 = this.mug.qam("perf_con_webview_cache_count_v3", 0);
        if (r3 >= 0) goto L5;
        return 0;
    L5:
        return r3;
    }

    public String jyv() {
        return this.mug.qam("dc", "TX");
    }

    public long kjw() {
        long r3 = this.mug.qam("req_inter_min", 600000);
        if (r3 >= 0) goto L5;
    L8:
        return 600000;
    L5:
        if (r3 > 86400000) goto L8;
        return r3;
    }

    public wc kk() {
        return (wc) this.mug.qam("insert_js_config", wc.qam, new AnonymousClass5(this));
    }

    public boolean ln() {
        if (this.mug.qam("read_video_from_cache", 1) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public String mbw() {
        return this.mug.qam("dual_event_url", null);
    }

    public void mk() {
        jdl.qam r3 = this.mug.nf();
        r3.qam("settings_url", "");
        r3.qam();
        ssv("");
    }

    public int mru() {
        return this.mug.qam("vbtt", 5);
    }

    public int mug() {
        jwv();
        return this.xp;
    }

    public boolean mve() {
        if (this.mug.qam("bus_con_video_keep_screen_on", 1) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public int nih() {
        return this.mug.qam("splash_video_load_strategy", 0);
    }

    public long no() {
        return this.mug.qam("data_time", 0);
    }

    public String ny() {
        return this.mug.qam("dyn_draw_engine_url", xi);
    }

    public Set<String> oe() {
        return jwv();
    }

    public boolean ots() {
        if (this.mug.qam("perf_con_adlog_turn_off_retry_ad", 0) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public Set<String> oud() {
        qgq r3 = this.mug;
        Set<String> r4 = Collections.EMPTY_SET;
        Set<String> r5 = (Set) r3.qam("ads_url_backup", r4, jdl.nf);
        if (r5 != null) goto L5;
    L8:
        return r4;
    L5:
        if (r5.size() == 0) goto L8;
        return r5;
    }

    public int ouv() {
        int r3 = this.mug.qam("fetch_tpl_second", 0);
        if (r3 > 0) goto L5;
        return 0;
    L5:
        return r3;
    }

    public boolean pg() {
        if (this.mug.qam("global_rate", 1.0f) != 1.0f) goto L6;
        return true;
    L6:
        return false;
    }

    public void qgq() {
        this.mug.nf().qam("ab_test_param").qam();
    }

    public boolean qi() {
        return this.mug.qam("allow_blind_mode_request_ad", false);
    }

    public long qxk() {
        return this.mug.qam("last_req_time", 0);
    }

    public boolean qz() {
        return this.mug.qam("bus_con_adshow_check_enable", true);
    }

    public long ri() {
        return this.mug.qam("perf_con_adlog_expire_time", 0);
    }

    public oe rln() {
        return (oe) this.mug.qam("perf_con_track_url_strategy", oe.qam, this.qgq);
    }

    public boolean rmk() {
        return this.mug.qam("support_gzip", false);
    }

    public int rmr() {
        int r3 = this.mug.qam("perf_con_webview_cache_count", 0);
        if (r3 >= 0) goto L5;
        return 0;
    L5:
        return r3;
    }

    public boolean rr() {
        return this.qi;
    }

    public String sh() {
        return this.mug.qam("aes_key", "");
    }

    public int sks() {
        return this.mug.qam(nf, 10000);
    }

    public String sn() {
        return this.mug.qam("ads_url", "");
    }

    public String[] ssg() {
        Set<String> r3 = this.nih;     // Catch: Throwable -> L8
        if (r3 != null) goto L6;
    L10:
        JSONArray r4 = new JSONArray(this.mug.qam("gecko_hosts", null));     // Catch: Throwable -> L8
        if (r4.length() == 0) goto L16;
        int r5 = 0;
    L14:
        if (r5 >= r4.length()) goto L16;
        this.nih.add(r4.getString(r5));     // Catch: Throwable -> L8
        r5 = r5 + 1;     // Catch: Throwable -> L8
    L16:
        Set<String> r6 = qgq.qam(this.nih);     // Catch: Throwable -> L8
        this.nih = r6;     // Catch: Throwable -> L8
        if (r6 != null) goto L19;
    L23:
        return null;
    L19:
        if (r6.size() == 0) goto L23;
    L21:
        return (String[]) this.nih.toArray(new String[0]);
    L6:
        if (r3.size() != 0) goto L21;
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "b9oekQiPbNOUQ9lanw==", "XOs5sga/YsioRcRJnw==", 1301);
        return null;
    }

    public long ssv() {
        return this.mug.qam(TypedValues.TransitionType.S_DURATION, 10000);
    }

    public int sum() {
        int r3 = this.mug.qam("privacy_personalized_ad", Integer.MAX_VALUE);
        if (r3 == Integer.MAX_VALUE) goto L5;
        return r3;
    L5:
        int r4 = wr.gow();
        if (r4 == 1) goto L13;
        if (r4 == 2) goto L13;
        if (r4 == 3) goto L12;
        return 0;
    L12:
        return 1;
    L13:
        return 2;
    }

    public int szh() {
        return this.mug.qam("bus_con_slide_num", 2);
    }

    void tj() {
        cd.nf().removeCallbacks(this.vpf);
        long r3 = kjw();
        cd.nf().postDelayed(this.vpf, r3);
    }

    public boolean vkm() {
        if (this.mug.qam("perf_con_apm_native", Integer.MAX_VALUE) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public int vpf() {
        return this.mug.qam("bus_con_behavior_count", 300);
    }

    @Nullable
    public JSONObject wc() {
        return (JSONObject) this.mug.qam("digest", null, jdl.qam);
    }

    public String wr() {
        return this.mug.qam("settings_url", "");
    }

    public int xb() {
        return this.mug.qam("loadedCallbackOpportunity", 0);
    }

    public boolean xg() {
        if (this.mug.qam("landingpage_new_style", -1) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public String xi() {
        return this.mug.qam("ab_test_version", "");
    }

    public boolean xp() {
        return this.mug.qam("ad_revenue_enable", true);
    }

    public String yfq() {
        return this.mug.qam("policy_url", "");
    }

    public int zc() {
        return this.mug.qam("perf_con_sync_gaid", 0);
    }

    public Set<String> zr() {
        return (Set) this.mug.qam("privacy_fields_allowed", Collections.EMPTY_SET, jdl.nf);
    }

    private dvi() {
        this.nih = Collections.synchronizedSet(new HashSet());
        this.oe = new com.bytedance.sdk.openadsdk.core.settings.qam();
        this.mug = new qgq(new AnonymousClass1(this));
        this.cd = new AtomicBoolean(false);
        this.qi = false;
        this.rmk = 5000;
        this.xp = 10;
        this.vpf = new AnonymousClass7(this);
        this.jgs = new AnonymousClass8(this);
        this.ev = new HashSet();
        this.as = new AnonymousClass9(this);
        this.sks = new AnonymousClass10(this);
        this.qgq = new AnonymousClass2(this);
    }

    @Nullable
    private static SharedPreferences lej(Context r4) {
        return PreferenceManager.getDefaultSharedPreferences(r4);
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "b9oekQiPbNOUQ9lanw==", "XOs5sQa6aNKMXuRVjQOlLGv8KJMGrmzJg0/Ebo0XpQ==", 504);
        return null;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.core.settings.qam nf(dvi r3) {
        return r3.oe;
    }

    static /* synthetic */ qgq qam(dvi r3) {
        return r3.mug;
    }

    public static void ssv(String r3) {
        if (r3 != null) goto L4;
        r3 = "";
    L4:
        String r4 = qw();
        if (r4 != null) goto L7;
    L9:
        com.bytedance.sdk.openadsdk.core.lej.qam().qam("settings_host_from_meta", r3);
        gow = r3;
        nf().qam(8, true);
        return;
    L7:
        if (r4.equals(r3) == false) goto L9;
    }

    public int as(String r3) {
        return xb(r3).szh;
    }

    public JSONObject bb(String r6) {
        JSONObject r3 = null;
        JSONObject r4 = new JSONObject(this.mug.qam("core_settings", ""));     // Catch: JSONException -> L8
        r4.put("ad_slot_setting", xb(r6).kk);     // Catch: JSONException -> L6
        return r4;
    L6:
        e = e;
        r3 = r4;
    L9:
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "b9oekQiPbNOUQ9lanw==", "XOs5tgyubPSFXsNUghaKO1TgApcJ", 1041);
        vpf.lej("TTAD.SdkSettings", new Object[]{"getCoreSettingJsonObj", e.getMessage()});
        return r3;
    L8:
        e = e;
        goto L9
    }

    public int dvi(String r3) {
        return xb(r3).dvi;
    }

    public int ev(String r3) {
        return xb(r3).gow;
    }

    public boolean gow(String r3) {
        return xb(r3).ssv;
    }

    public boolean hvj(@NonNull String r5) {
        Set r3 = (Set) this.mug.qam("privacy_fields_allowed", Collections.EMPTY_SET, jdl.nf);
        if (r3.isEmpty() == false) goto L19;
        int r4 = wr.gow();
        if (r4 != 1) goto L7;
    L17:
        return true;
    L7:
        if (r4 == 2) goto L12;
        if (r4 == 3) goto L12;
        return false;
    L12:
        if ("mcc".equals(r5) == true) goto L17;
        if ("mnc".equals(r5) == true) goto L17;
        return false;
    L19:
        return r3.contains(r5);
    }

    public boolean jdl(String r4) {
        int r5 = xb(r4).jdl;
        if (r5 == 1) goto L12;
        if (r5 == 2) goto L8;
        return false;
    L8:
        if (qz.lej(xp.qam()) == 0) goto L10;
        return true;
    L10:
        return false;
    L12:
        return qz.sh(xp.qam());
    }

    public boolean jgs(String r3) {
        return xb(r3).jgs;
    }

    public int nih(String r3) {
        if (r3 != null) goto L6;
        return 5000;
    L6:
        return xb(r3).rmk;
    }

    public int no(String r3) {
        return xb(r3).qz;
    }

    public int oe(String r3) {
        return xb(r3).oe;
    }

    public boolean qgq(String r3) {
        if (r3 != null) goto L6;
        return true;
    L6:
        if (xb(r3).cd != 1) goto L8;
        return true;
    L8:
        return false;
    }

    public boolean qi(String r3) {
        if (cd(r3) == 1) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean qz(String r3) {
        if (r3 != null) goto L6;
        return true;
    L6:
        if (DeviceUtils.nih(xp.qam()) != 0) goto L9;
        return true;
    L9:
        if (xb(r3).mug != 1) goto L11;
        return true;
    L11:
        return false;
    }

    public int rmk(String r3) {
        return xb(r3).nih;
    }

    public boolean sh(String r3) {
        return xb(r3).hvj;
    }

    public int sks(String r3) {
        return xb(r3).xb;
    }

    public boolean szh(String r3) {
        if (xp.sh().xb(r3).qi != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public int vpf(String r3) {
        return xb(r3).vpf;
    }

    public boolean wc(String r3) {
        if (xb(r3).no != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @NonNull
    public nf xb(String r3) {
        return lej.qam(r3);
    }

    public boolean xg(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return false;
    L5:
        Set<String> r3 = cwp();
        if (r3 != null) goto L8;
    L12:
        return false;
    L8:
        if (r3.size() == 0) goto L12;
        return r3.contains(r4);
    }

    public int xi(String r3) {
        if (r3 != null) goto L6;
        return 1;
    L6:
        return xb(r3).cd;
    }

    public boolean xp(String r3) {
        if (xb(r3).ev != 0) goto L6;
        return true;
    L6:
        return false;
    }

    static /* synthetic */ boolean nf(boolean r3) {
        dvi = r3;
        return r3;
    }

    public int cd(String r3) {
        return xb(String.valueOf(r3)).qgq;
    }

    public boolean mug(String r5) {
        if (xb(r5).as == null) goto L12;
        return true;
    L12:
        return false;
    L6:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "b9oekQiPbNOUQ9lanw==", "U+87kDesZe6EWQ==", 888);
        return false;
    }

    public void qam() {
        lej.nf();     // Catch: Throwable -> L8
        this.mug.sh();     // Catch: Throwable -> L8
        this.oe.sh();     // Catch: Throwable -> L8
        Context r3 = xp.qam();     // Catch: Throwable -> L8
        File r4 = new File(new File(r3.getDataDir(), "shared_prefs"), "tt_sdk_settings.xml");     // Catch: Throwable -> L8
        if (r4.exists() == true) goto L5;
        return;
    L5:
        if (r4.isFile() == false) goto L15;
        r3.deleteSharedPreferences(r4.getName().replace(".xml", ""));     // Catch: Throwable -> L8
        return;
    L15:
        return;
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "b9oekQiPbNOUQ9lanw==", "WOIolBGdZcujS9RViQ==", 453);
    }

    public static String nf(Context r3) {
        if (r3 == null) goto L8;
        SharedPreferences r4 = lej(r3);
        if (r4 == null) goto L8;
        return r4.getString(wc, "");
    L8:
        return "";
    }

    @WorkerThread
    public synchronized void lej() {
        monitor-enter(this);
        SystemClock.elapsedRealtime();     // Catch: Throwable -> L7
        boolean r3 = this.qi;     // Catch: Throwable -> L7
        this.oe.qam(this.qi);     // Catch: Throwable -> L7
        this.mug.qam(this.qi);     // Catch: Throwable -> L7
        lej.qam(!r3);     // Catch: Throwable -> L7
        this.qi = true;     // Catch: Throwable -> L7
        SystemClock.elapsedRealtime();     // Catch: Throwable -> L7
        if (r3 == true) goto L9;
        cd.nf().postDelayed(new AnonymousClass3(this), 1000);     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static dvi nf() {
        return qam.qam;
    }

    public int nf(String r5) {
        Map r3 = (Map) this.mug.qam("perf_con_applog_rate", null, this.jgs);
        if (r3 == null) goto L12;
        Integer r6 = (Integer) r3.get(r5);
        if (r6 == null) goto L12;
        if (r6.intValue() < 0) goto L12;
        if (r6.intValue() > 100) goto L12;
        return r6.intValue();
    L12:
        return 100;
    }

    public int nf(int r3) {
        return xb(String.valueOf(r3)).nf;
    }

    public boolean lej(String r3) {
        if (xb(r3).lej != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public static int qam(Context r5) {
        if (r5 != null) goto L19;
    L18:
        return -2;
    L19:
        SharedPreferences r6 = lej(r5);     // Catch: Throwable -> L16
        if (r6 == null) goto L18;
        int r3 = r6.getInt("IABTCF_gdprApplies", Integer.MIN_VALUE);     // Catch: Throwable -> L16
        if (r3 == Integer.MIN_VALUE) goto L9;
        return r3;
    L9:
        int r4 = r6.getInt("IABTCF_CmpSdkID", Integer.MIN_VALUE);     // Catch: Throwable -> L16
        int r7 = r6.getInt("IABTCF_CmpSdkVersion", Integer.MIN_VALUE);     // Catch: Throwable -> L16
        if (r4 != Integer.MIN_VALUE) goto L14;
        if (r7 != Integer.MIN_VALUE) goto L21;
        return -2;
    L21:
        return -1;
    L14:
        return -1;
    L16:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "b9oekQiPbNOUQ9lanw==", "XOs5sieMW+aQWttUiQI=", 483);
        goto L18
    }

    public int lej(int r3) {
        return xb(String.valueOf(r3)).xi;
    }

    public void qam(JSONObject r6, jdl.qam r7) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.has("dyn_draw_engine_url") == false) goto L16;
        qgq r3 = this.mug;
        String r4 = xi;
        String r5 = r3.qam("dyn_draw_engine_url", r4);
        final String r8 = r6.optString("dyn_draw_engine_url", r4);
        if (TextUtils.isEmpty(r5) == false) goto L9;
    L13:
        r7.qam("dyn_draw_engine_url", r8);
        return;
    L9:
        if (TextUtils.isEmpty(r8) == true) goto L13;
        if (r8.equals(r5) == true) goto L13;
        cd.nf().postDelayed(new AnonymousClass4(this, r8), 5000);
        goto L13
    }

    public int qam(String r3) {
        if (r3 != null) goto L6;
        return 0;
    L6:
        return xp.sh().xb(r3).bb;
    }

    public int qam(int r3) {
        return xb(String.valueOf(r3)).fko;
    }

    public void qam(long r3) {
        this.mug.nf().qam("last_req_time", r3).qam();
    }

    public void qam(@TTSdkSettings.FETCH_REQUEST_SOURCE final int r10, boolean r11) {
        if (com.bytedance.sdk.openadsdk.core.nih.nf.qam().sh() == false) goto L6;
        return;
    L6:
        if (cd.jdl() == true) goto L35;
        if (r10 == 1) goto L35;
        if (r10 == 2) goto L35;
        if (r11 == false) goto L30;
        this.qz = true;
        return;
    L30:
        return;
    L35:
    L21:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "b9oekQiPbNOUQ9lanw==", "Xes5lguObMqPXtJuiBqTLU/6JJsErw==", 1418);
        ApmHelper.reportCustomError("settings request error", "settings", th);
        return;
    L14:
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.nih.nf().sh()) == false) goto L17;
        return;
    L17:
        if (this.qz == false) goto L23;
        this.qz = false;     // Catch: Throwable -> L21
        if (r11 == true) goto L23;
        r11 = true;
    L23:
        long r3 = qxk();     // Catch: Throwable -> L21
        long r5 = System.currentTimeMillis();     // Catch: Throwable -> L21
        long r7 = kjw();     // Catch: Throwable -> L21
        long r6 = r5 - r3;     // Catch: Throwable -> L21
        if (r11 == true) goto L29;
        if (r6 >= r7) goto L29;
        return;
    L29:
        if (this.cd.compareAndSet(false, true) == false) goto L39;
        final String r4 = "setting_req";
        il.lej(new AnonymousClass6(this, r4, r10));     // Catch: Throwable -> L21
        cd.nf().removeCallbacks(this.vpf);     // Catch: Throwable -> L21
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.xi.qam
    public void qam(boolean r4) {
        this.cd.set(false);
        tj();
        if (r4 == false) goto L23;
        HashMap r5 = new HashMap();
        Set<String> r3 = zr();
        if (r3 != null) goto L7;
    L9:
        String r6 = wr.qz();
        if (TextUtils.isEmpty(r6) == true) goto L13;
        r5.put(PglSSConfig.CUSTOMINFO_KEY_TRANSFER_HOST, r6);
    L13:
        if (com.bytedance.sdk.openadsdk.utils.nf.nf() == false) goto L20;
        Set<String> r7 = nf().oud();
        if (r7 != null) goto L17;
    L19:
        r5.put(PglSSConfig.CUSTOMINFO_KEY_ADS_URL_BACKUP, new HashSet());
    L21:
        r5.put(PglSSConfig.CUSTOMINFO_KEY_TARGET_IDC, alu());
        com.bytedance.sdk.openadsdk.core.dvi.lej.qam(r5);
        return;
    L17:
        if (r7.isEmpty() == true) goto L19;
        r5.put(PglSSConfig.CUSTOMINFO_KEY_ADS_URL_BACKUP, r7);
        goto L21
    L20:
        r5.put(PglSSConfig.CUSTOMINFO_KEY_ADS_URL_BACKUP, new HashSet());
        goto L21
    L7:
        if (r3.isEmpty() == true) goto L9;
        r5.put(PglSSConfig.CUSTOMINFO_KEY_ALLOWED_FIELDS, r3);
        goto L9
    }

    public static void qam(nih.qam r3) {
        ConcurrentLinkedQueue<nih.qam> r4 = bb;
        if (r4.contains(r3) == true) goto L6;
        r4.add(r3);
        return;
    }
}
