package com.bytedance.sdk.openadsdk.ev;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.facebook.GraphResponse;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class qgq {
    private float alu;
    private String aqc;
    private String aqs;
    private boolean as;
    private Context aww;
    private Map<String, String> ay;
    private com.bytedance.sdk.openadsdk.ev.qam bak;
    private Set<String> bb;
    private int bbf;
    private volatile boolean biz;
    private String bko;
    private int cbl;
    private Runnable cd;
    private int cf;
    private int cnh;

    @Nullable
    private WebView cux;
    private float cwp;
    private Runnable dvi;
    private JSONObject eet;
    private String eqf;
    private boolean ev;
    private long fa;
    private long fj;
    private long fko;
    private JSONObject fs;
    private List<JSONObject> ft;
    private boolean fx;
    private int ge;
    private String gml;
    private String gn;
    private String gow;
    private WeakReference<View> gvh;

    /* JADX INFO: renamed from: hb, reason: collision with root package name */
    private lej f26034hb;
    private boolean hg;
    private String hv;
    private int hvj;
    private boolean iji;
    private long il;
    private boolean iuy;
    private String izs;
    public final String jdl;
    private String jgs;
    private long js;
    private int jwv;
    private int jyv;
    private int kjw;
    private long kk;
    public final String lej;
    private boolean lgj;
    private int ln;
    private int lul;
    private JSONObject mbw;
    private String mk;
    private int mru;
    private Runnable mug;
    private String mve;
    public final String nf;
    private Runnable nih;
    private int nj;
    private final String no;
    private int ny;
    private final Handler oe;
    private String ofy;
    private int ots;
    private float oud;
    private long ouv;
    private boolean ow;
    private int pg;
    public final String qam;
    private final Handler qgq;
    private nf qi;
    private int qw;
    private int qxk;
    private boolean qz;
    private wc ri;
    private String rln;
    private boolean rmk;
    private int rmr;
    private int rr;
    private volatile boolean sbi;
    public final String sh;
    private boolean sks;
    private long sn;
    private String sox;
    private long ssg;
    private long ssv;
    private int sum;
    private long szh;
    private qam tj;
    private int to;
    private boolean tuo;

    /* JADX INFO: renamed from: tv, reason: collision with root package name */
    private boolean f26035tv;
    private int ulz;
    private int vh;
    private int vkm;
    private String vpf;
    private final String wc;
    private boolean wja;
    private String wr;
    private long xb;
    private int xf;
    private long xg;
    private Runnable xi;
    private boolean xp;
    private int ya;
    private String yfq;
    private ViewTreeObserver.OnGlobalLayoutListener yg;
    private String yip;
    private JSONObject zc;
    private boolean zi;
    private boolean zj;
    private String zr;
    private boolean zz;

    public static final enum qam extends Enum<qam> {
        private static final /* synthetic */ qam[] jdl = null;
        public static final qam lej = null;
        public static final qam nf = null;
        public static final qam qam = null;
        public static final qam sh = null;

        static {
            qam r3 = new qam("LAND_PAGE", 0);
            qam = r3;
            qam r4 = new qam("FEED", 1);
            nf = r4;
            qam r5 = new qam("OTHER", 2);
            lej = r5;
            qam r6 = new qam("FEED_AWEME", 3);
            sh = r6;
            jdl = new qam[]{r3, r4, r5, r6};
        }

        private qam(String r3, int r4) {
            super(r3, r4);
        }

        public static qam valueOf(String r3) {
            return (qam) Enum.valueOf(qam.class, r3);
        }

        public static qam[] values() {
            return (qam[]) jdl.clone();
        }
    }

    private qgq(Context r9, WebView r10, lej r11, com.bytedance.sdk.openadsdk.ev.qam r12, qam r13) {
        this.wc = "playable_stuck_check_ping";
        this.no = "playable_apply_media_permission_callback";
        this.qgq = new Handler(Looper.getMainLooper());
        this.oe = new Handler(Looper.getMainLooper());
        this.rmk = true;
        this.xp = true;
        this.qz = true;
        this.qam = "PL_sdk_playable_global_viewable";
        this.nf = "PL_sdk_page_screen_blank";
        this.lej = "PL_sdk_playable_destroy_analyze_summary";
        this.sh = "PL_sdk_playable_hardware_dialog_cancel";
        this.jdl = "PL_sdk_playable_hardware_dialog_setting";
        this.bb = new HashSet(Arrays.asList(new String[]{"adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"}));
        this.vpf = null;
        this.jgs = "embeded_ad";
        this.ev = true;
        this.as = true;
        this.sks = false;
        this.gow = "";
        this.szh = 10;
        this.xb = 10;
        this.hvj = 700;
        this.xg = 0;
        this.ssv = 0;
        this.fko = -1;
        this.kk = -1;
        this.fj = -1;
        this.ouv = -1;
        this.fa = -1;
        this.il = -1;
        this.sn = -1;
        this.wr = "";
        this.gml = "";
        this.yfq = "";
        this.bko = "";
        this.ny = 0;
        this.jyv = 0;
        this.fx = false;
        this.mru = 0;
        this.ge = -1;
        this.sum = 0;
        this.vkm = 0;
        this.cnh = 0;
        this.aqc = null;
        this.hg = false;
        this.rr = 0;
        this.pg = 0;
        this.ln = 0;
        this.rmr = 0;
        this.js = 0;
        this.ssg = 0;
        this.kjw = -2;
        this.qxk = 0;
        this.ots = 0;
        this.bbf = 0;
        this.mbw = new JSONObject();
        this.ay = new HashMap();
        this.zc = new JSONObject();
        this.zr = "";
        this.cwp = 0.0f;
        this.oud = 0.0f;
        this.zi = false;
        this.wja = false;
        this.iuy = false;
        this.ft = new ArrayList();
        this.iji = true;
        this.biz = true;
        this.sbi = true;
        this.yg = new AnonymousClass1(this);
        this.ya = -1;
        this.kjw = 0;
        this.tj = r13;
        this.cux = r10;
        xi.qam(r10);
        qam(r10);
        qam(r9, r11, r12);
    }

    private void bko() {
        this.qi.qam(System.currentTimeMillis());
        Handler r3 = this.oe;
        if (r3 == null) goto L18;
        int r4 = this.kjw;
        if (r4 != 0) goto L10;
        Runnable r5 = this.mug;
        if (r5 == null) goto L10;
        r3.post(r5);
    L16:
        this.qi.qam(500);
        return;
    L10:
        if (r4 != 1) goto L12;
    L13:
        Runnable r6 = this.cd;
        if (r6 == null) goto L16;
        r3.post(r6);
        goto L16
    L12:
        if (r4 != 2) goto L16;
    }

    static /* synthetic */ int dvi(qgq r3) {
        return r3.hvj;
    }

    private void gml() {
        this.qi = new nf(this, this.hvj);
        this.xi = new AnonymousClass5(this);
        this.nih = new AnonymousClass6(this);
        this.mug = new AnonymousClass7(this);
        this.cd = new AnonymousClass8(this);
        this.dvi = new AnonymousClass9(this);
    }

    static /* synthetic */ Runnable jdl(qgq r3) {
        return r3.xi;
    }

    static /* synthetic */ Runnable lej(qgq r3) {
        return r3.nih;
    }

    static /* synthetic */ int mug(qgq r3) {
        int r4 = r3.jyv;
        r3.jyv = r4 + 1;
        return r4;
    }

    static /* synthetic */ long nf(qgq r3, long r4) {
        r3.ssg = r4;
        return r4;
    }

    static /* synthetic */ long nih(qgq r3) {
        return r3.js;
    }

    static /* synthetic */ nf no(qgq r3) {
        return r3.qi;
    }

    static /* synthetic */ int oe(qgq r3) {
        int r4 = r3.ny;
        r3.ny = r4 + 1;
        return r4;
    }

    static /* synthetic */ long qam(qgq r3, long r4) {
        r3.js = r4;
        return r4;
    }

    static /* synthetic */ Handler qgq(qgq r3) {
        return r3.oe;
    }

    static /* synthetic */ Handler sh(qgq r3) {
        return r3.qgq;
    }

    static /* synthetic */ WebView wc(qgq r3) {
        return r3.cux;
    }

    static /* synthetic */ long xi(qgq r3) {
        return r3.ssg;
    }

    private void yfq() {
        if (this.zc == null) goto L17;
        String r3 = this.hv;
        if (r3 != null) goto L7;
        return;
    L7:
        if (r3.contains("/cid_") == true) goto L20;
        String r4 = this.zc.optString("cid");
        if (TextUtils.isEmpty(r4) == true) goto L19;
        String r5 = Uri.parse(this.hv).getHost();
        if (TextUtils.isEmpty(r5) == false) goto L15;
        this.hv += "/cid_" + r4;
        return;
    L15:
        this.hv = this.hv.replace(r5, r5 + "/cid_" + r4);
        return;
    L19:
        return;
    L20:
        return;
    }

    public void as() {
        JSONObject r3 = new JSONObject();     // Catch: JSONException -> L6
        if (this.fa <= 0) goto L8;
        r3.put("playable_material_interactable_duration", System.currentTimeMillis() - this.fa);     // Catch: JSONException -> L6
    L11:
        if (this.fj <= 0) goto L13;
        long r4 = System.currentTimeMillis() - this.fj;     // Catch: JSONException -> L6
        this.sn = r4;     // Catch: JSONException -> L6
        r3.put("playable_material_interactable_load_duration", r4);     // Catch: JSONException -> L6
    L14:
        lej("PL_sdk_material_interactable", r3);     // Catch: JSONException -> L6
        return;
    L13:
        r3.put("playable_material_interactable_load_duration", 0);     // Catch: JSONException -> L6
        goto L14
    L8:
        r3.put("playable_material_interactable_duration", 0);     // Catch: JSONException -> L6
    L6:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "V+EskS69YMmzSdJTiQ==", 1623);
    }

    public JSONObject bb() {
        return this.zc;
    }

    public JSONObject cd() {
        boolean r3 = true;
        if (Build.VERSION.SDK_INT < 33) goto L7;
        boolean r4 = jdl.qam(this.aww, "android.permission.READ_MEDIA_IMAGES");     // Catch: Throwable -> L5
        boolean r5 = true;
    L8:
        JSONObject r6 = new JSONObject();     // Catch: Throwable -> L5
        r6.put("isHasRead", r4);     // Catch: Throwable -> L5
        r6.put("isHasWrite", r5);     // Catch: Throwable -> L5
        if (r4 == false) goto L12;
        if (r5 == false) goto L12;
    L13:
        r6.put("result", r3);     // Catch: Throwable -> L5
        return r6;
    L12:
        r3 = false;
        goto L13
    L7:
        r4 = jdl.qam(this.aww, "android.permission.READ_EXTERNAL_STORAGE");     // Catch: Throwable -> L5
        r5 = jdl.qam(this.aww, "android.permission.WRITE_EXTERNAL_STORAGE");     // Catch: Throwable -> L5
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "XOs5sBuobNWOS9tumB6yKVzr", 971);
        no.qam("PlayablePlugin", "getCameraPermission error", th);
        return new JSONObject();
    }

    public void ev() {
        com.bytedance.sdk.openadsdk.ev.qam r3 = this.bak;
        if (r3 == null) goto L6;
        r3.lej();
        return;
    }

    public void fa() {
        if (this.iuy == false) goto L5;
        return;
    L5:
        this.iuy = true;
        this.ssv = 0;
        this.xp = true;
        ouv();
        View r3 = this.gvh.get();     // Catch: Throwable -> L10
        if (r3 == null) goto L54;
        r3.getViewTreeObserver().removeOnGlobalLayoutListener(this.yg);     // Catch: Throwable -> L10
    L54:
        this.ri.nf();     // Catch: Throwable -> L14
    L58:
        nf r4 = this.qi;     // Catch: Throwable -> L20
        if (r4 == null) goto L22;
        r4.qam();     // Catch: Throwable -> L20
        this.qi = null;     // Catch: Throwable -> L20
    L22:
        Handler r5 = this.oe;     // Catch: Throwable -> L20
        if (r5 == null) goto L56;
        r5.removeCallbacksAndMessages(null);     // Catch: Throwable -> L20
    L56:
    L34:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "WOIolBE=", 2669);
    L52:
    L45:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "WOIolBE=", 2686);
    L50:
        this.biz = false;
        this.sbi = false;
        this.qgq.removeCallbacks(this.xi);
        this.qgq.removeCallbacks(this.nih);
        this.qgq.removeCallbacksAndMessages(null);
        return;
    L41:
        if (TextUtils.isEmpty(this.hv) == true) goto L50;
        if (this.fko == (-1)) goto L47;
        this.xg += System.currentTimeMillis() - this.fko;     // Catch: Throwable -> L45
        this.fko = -1;     // Catch: Throwable -> L45
    L47:
        JSONObject r6 = new JSONObject();     // Catch: Throwable -> L45
        r6.put("playable_user_play_duration", this.xg);     // Catch: Throwable -> L45
        lej("PL_sdk_user_play_duration", r6);     // Catch: Throwable -> L45
        goto L50
    L29:
        if (TextUtils.isEmpty(this.hv) == true) goto L52;
        JSONObject r7 = new JSONObject();     // Catch: Throwable -> L34
        r7.put("playable_all_times", this.ny);     // Catch: Throwable -> L34
        r7.put("playable_hit_times", this.jyv);     // Catch: Throwable -> L34
        int r8 = this.ny;     // Catch: Throwable -> L34
        if (r8 <= 0) goto L36;
        r7.put("playable_hit_ratio", ((double) this.jyv) / (((double) r8) * 1.0d));     // Catch: Throwable -> L34
    L37:
        lej("PL_sdk_preload_times", r7);     // Catch: Throwable -> L34
        goto L52
    L36:
        r7.put("playable_hit_ratio", 0);     // Catch: Throwable -> L34
    L20:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "WOIolBE=", 2652);
        th.toString();
    L14:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "WOIolBE=", 2642);
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "WOIolBE=", 2637);
        goto L54
    }

    public void fj() {
        nf r3 = this.qi;     // Catch: Throwable -> L5
        if (r3 == null) goto L7;
        r3.qam();     // Catch: Throwable -> L5
    L7:
        Handler r4 = this.oe;     // Catch: Throwable -> L5
        if (r4 == null) goto L15;
        r4.removeCallbacksAndMessages(null);     // Catch: Throwable -> L5
        return;
    L15:
        return;
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "SPoihSCuaNSIad9Yjxo=", 2525);
        th.toString();
    }

    public void fko() {
        this.sbi = false;
        this.qgq.removeCallbacks(this.nih);
        JSONObject r3 = new JSONObject();     // Catch: JSONException -> L7
        if (this.fj <= 0) goto L9;
        r3.put("playable_jssdk_load_success_duration", System.currentTimeMillis() - this.fj);     // Catch: JSONException -> L7
    L10:
        lej("PL_sdk_jssdk_load_success", r3);     // Catch: JSONException -> L7
        return;
    L9:
        r3.put("playable_jssdk_load_success_duration", 0);     // Catch: JSONException -> L7
    L7:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "Uf0BmgK4T86OQ8RV", 2163);
    }

    public void gow() {
        this.hg = true;
    }

    public void hvj() {
        JSONObject r3 = new JSONObject();     // Catch: JSONException -> L6
        if (this.fa <= 0) goto L8;
        r3.put("playable_material_first_frame_show_duration", System.currentTimeMillis() - this.fa);     // Catch: JSONException -> L6
    L11:
        if (this.fj <= 0) goto L13;
        r3.put("playable_material_first_frame_load_duration", System.currentTimeMillis() - this.fj);     // Catch: JSONException -> L6
    L14:
        lej("PL_sdk_material_first_frame_show", r3);     // Catch: JSONException -> L6
        return;
    L13:
        r3.put("playable_material_first_frame_load_duration", 0);     // Catch: JSONException -> L6
        goto L14
    L8:
        r3.put("playable_material_first_frame_show_duration", 0);     // Catch: JSONException -> L6
    L6:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "Xec/hheae8aNT+RVgwY=", 1755);
    }

    public int il() {
        if (this.kk != (-1)) goto L5;
        return 1;
    L5:
        if (this.zj == false) goto L10;
        return 2;
    L10:
        return 1;
    }

    public void jgs() {
        com.bytedance.sdk.openadsdk.ev.qam r3 = this.bak;
        if (r3 == null) goto L6;
        r3.nf();
        return;
    }

    public void kk() {
        if (this.as == false) goto L41;
        this.il = System.currentTimeMillis();
        if (this.tj != qam.sh) goto L22;
        if (this.zj == true) goto L10;
        return;
    L10:
        if (this.qxk != 3) goto L36;
        nf r3 = this.qi;
        if (r3 == null) goto L18;
        if (r3.nf() == false) goto L18;
        bko();
        return;
    L18:
        if (this.qi != null) goto L37;
        this.qi = new nf(this, this.hvj);
        bko();
        return;
    L37:
        return;
    L36:
        return;
    L22:
        if (this.zj == true) goto L24;
        return;
    L24:
        if (this.qxk != 2) goto L39;
        nf r4 = this.qi;
        if (r4 == null) goto L32;
        if (r4.nf() == false) goto L32;
        bko();
        return;
    L32:
        if (this.qi != null) goto L40;
        this.qi = new nf(this, this.hvj);
        bko();
        return;
    L40:
        return;
    L39:
        return;
    }

    public void ouv() {
        this.ots = 0;
        this.bbf = 0;
        this.alu = 0.0f;
        this.qw = 0;
        this.to = 0;
        this.nj = 0;
        this.ulz = 0;
        this.jwv = 0;
        this.cbl = 0;
        this.lul = 0;
        this.xf = 0;
        this.vh = 0;
        this.cf = 0;
    }

    public JSONObject qi() {
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L4
        r3.put("scene_type", this.tj.ordinal());     // Catch: Throwable -> L4
        r3.put("safe_area_top_height", this.cwp);     // Catch: Throwable -> L4
        r3.put("safe_area_bottom_height", this.oud);     // Catch: Throwable -> L4
        r3.put("playable_enter_from", this.vkm);     // Catch: Throwable -> L4
        r3.put("playable_retry_count", this.sum);     // Catch: Throwable -> L4
        r3.put("playable_card_session", this.wr);     // Catch: Throwable -> L4
        r3.put("playable_video_session", this.gml);     // Catch: Throwable -> L4
        r3.put("playable_network_type", rmk());     // Catch: Throwable -> L4
        r3.put("aweme_id", this.bko);     // Catch: Throwable -> L4
        return r3;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "S+IsjAK+ZcKpRNFS", AnalyticsListener.EVENT_DRM_SESSION_RELEASED);
        no.qam("PlayablePlugin", "playableInfo error", th);
        return new JSONObject();
    }

    public JSONObject qz() {
        if (this.mbw.isNull("width") == false) goto L10;
        View r3 = this.gvh.get();
        if (r3 == null) goto L7;
        nf(r3);
        goto L10
    L7:
        return this.mbw;
    L10:
        return this.mbw;
    }

    public String rmk() {
        if (TextUtils.isEmpty(this.yfq) == false) goto L8;
        com.bytedance.sdk.openadsdk.ev.qam r3 = this.bak;
        if (r3 == null) goto L8;
        this.yfq = r3.qam().toString();
    L8:
        return this.yfq;
    }

    public void sks() {
        this.ge = 2;
    }

    public String sn() {
        return "function playable_callJS(){return \"Android call the JS method is callJS\";}";
    }

    public void ssv() {
        int r3 = this.kjw;
        if (r3 == 0) goto L7;
        if (r3 == 1) goto L7;
        if (r3 == 2) goto L7;
        return;
    L7:
        if (this.biz == false) goto L10;
        this.qgq.postDelayed(this.xi, this.szh * 1000);
    L10:
        if (this.sbi == true) goto L12;
    L13:
        int r4 = this.kjw;
        if (r4 == 1) goto L18;
        if (r4 == 2) goto L18;
        return;
    L18:
        this.qgq.postDelayed(this.nih, this.xb * 1000);
        return;
    L12:
        if (oe(this.hv) == true) goto L18;
        goto L13
    }

    public void szh() {
        if (this.bak == null) goto L6;
        qam r3 = qam.qam;
        return;
    }

    public JSONObject vpf() {
        JSONObject r4 = new JSONObject();
        r4.put("devicePixelRatio", this.alu);     // Catch: Throwable -> L5
        JSONObject r5 = new JSONObject();     // Catch: Throwable -> L5
        r5.put("width", this.qw);     // Catch: Throwable -> L5
        r5.put("height", this.to);     // Catch: Throwable -> L5
        r4.put("screen", r5);     // Catch: Throwable -> L5
        JSONObject r6 = new JSONObject();     // Catch: Throwable -> L5
        r6.put("x", this.ulz);     // Catch: Throwable -> L5
        r6.put("y", this.nj);     // Catch: Throwable -> L5
        r6.put("width", this.jwv);     // Catch: Throwable -> L5
        r6.put("height", this.cbl);     // Catch: Throwable -> L5
        r4.put("webview", r6);     // Catch: Throwable -> L5
        JSONObject r7 = new JSONObject();     // Catch: Throwable -> L5
        r7.put("x", this.xf);     // Catch: Throwable -> L5
        r7.put("y", this.lul);     // Catch: Throwable -> L5
        r7.put("width", this.vh);     // Catch: Throwable -> L5
        r7.put("height", this.cf);     // Catch: Throwable -> L5
        r4.put("visible", r7);     // Catch: Throwable -> L5
        return r4;
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "XOs5owq5ftePWMM=", 1571);
        no.qam("PlayablePlugin", "getViewport error", th);
        return r4;
    }

    public int wr() {
        return this.ya;
    }

    public void xb() {
        if (this.bak == null) goto L6;
        qam r3 = qam.qam;
        return;
    }

    public void xg() {
        this.ssg = System.currentTimeMillis();
        int r3 = this.kjw;
        if (r3 != 1) goto L5;
    L6:
        nf r4 = this.qi;
        if (r4 == null) goto L11;
        r4.qam(System.currentTimeMillis());
        return;
    L11:
        return;
    L5:
        if (r3 == 2) goto L6;
    }

    public com.bytedance.sdk.openadsdk.ev.qam xp() {
        return this.bak;
    }

    static /* synthetic */ boolean nf(qgq r3) {
        return r3.ev;
    }

    private boolean oe(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return false;
    L5:
        if (r3.contains("/union-fe/playable/") == false) goto L7;
        return true;
    L7:
        if (r3.contains("/union-fe-sg/playable/") == false) goto L9;
        return true;
    L9:
        if (r3.contains("/union-fe-i18n/playable/") == false) goto L16;
        return true;
    L16:
        return false;
    }

    static /* synthetic */ WeakReference qam(qgq r3) {
        return r3.gvh;
    }

    public Set<String> dvi() {
        return this.ri.qam();
    }

    public String jdl() {
        return this.gn;
    }

    public JSONObject lej() {
        return this.fs;
    }

    public JSONObject mug() {
        boolean r3 = jdl.qam(this.aww, "android.permission.CAMERA");     // Catch: Throwable -> L4
        JSONObject r4 = new JSONObject();     // Catch: Throwable -> L4
        r4.put("result", r3);     // Catch: Throwable -> L4
        return r4;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "XOs5tgKxbNWBetJPgRizO1LhIw==", 949);
        no.qam("PlayablePlugin", "getCameraPermission error", th);
        return new JSONObject();
    }

    public JSONObject nih() {
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L4
        r3.put("send_click", this.zz);     // Catch: Throwable -> L4
        return r3;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "XOs5pQ+9cMaCRtJ+gBijI2j6LIEWrw==", 903);
        no.qam("PlayablePlugin", "getPlayableClickStatus error", th);
        return new JSONObject();
    }

    public String no() {
        return this.eqf;
    }

    public boolean qgq() {
        return this.f26035tv;
    }

    public String sh() {
        return this.aqs;
    }

    public String wc() {
        return this.rln;
    }

    public boolean xi() {
        return this.zj;
    }

    static /* synthetic */ boolean nf(qgq r3, boolean r4) {
        r3.biz = r4;
        return r4;
    }

    static /* synthetic */ void qam(qgq r3, View r4) {
        r3.nf(r4);
    }

    public void dvi(String r3) {
        this.qgq.post(new AnonymousClass3(this));
    }

    public qgq jdl(String r3) {
        this.eqf = r3;
        return this;
    }

    public qgq lej(String r5) {
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L4
        r3.put("playable_style", r5);     // Catch: Throwable -> L4
        this.fs = r3;     // Catch: Throwable -> L4
        return this;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "SOs5pQ+9cMaCRtJumAisLQ==", 634);
        no.qam("PlayablePlugin", "setPlayableStyle error", th);
        return this;
    }

    public qgq no(String r9) {
        this.zr = r9;
        Uri r3 = Uri.parse(r9);     // Catch: Throwable -> L15
        String r4 = r3.getScheme();     // Catch: Throwable -> L15
        if ("http".equalsIgnoreCase(r4) == false) goto L7;
    L34:
        nf(0);     // Catch: Throwable -> L15
        if (r9 == null) goto L41;
        int r5 = r9.indexOf("?");     // Catch: Throwable -> L15
        if (r5 == (-1)) goto L41;
        r9 = r9.substring(0, r5);     // Catch: Throwable -> L15
    L41:
        this.hv = r9;
        return this;
    L7:
        if ("https".equalsIgnoreCase(r4) == true) goto L34;
        String r6 = r3.getHost();     // Catch: Throwable -> L15
        if ("webview".equalsIgnoreCase(r6) == true) goto L26;
        if (r6 == null) goto L18;
        if (r6.contains("webview") == true) goto L26;
    L18:
        if ("lynxview".equalsIgnoreCase(r6) == true) goto L23;
        if (r6 == null) goto L41;
        if (r6.contains("lynxview") == false) goto L41;
    L23:
        if (this.kjw != (-1)) goto L25;
        nf(2);     // Catch: Throwable -> L15
        goto L41
    L25:
        nf(1);     // Catch: Throwable -> L15
    L26:
        nf(0);     // Catch: Throwable -> L15
        String r7 = r3.getQueryParameter("url");     // Catch: Throwable -> L15
        if (TextUtils.isEmpty(r7) == true) goto L41;
        String r8 = Uri.decode(r7);     // Catch: Throwable -> L15
        if (r8 == null) goto L41;
        int r10 = r8.indexOf("?");     // Catch: Throwable -> L15
        if (r10 == (-1)) goto L33;
        r9 = r8.substring(0, r10);     // Catch: Throwable -> L15
        goto L41
    L33:
        r9 = r8;
    L15:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "SOs5oBGw", 1320);
        goto L41
    }

    public JSONObject oe() {
        boolean r3 = jdl.qam(this.aww, "android.permission.RECORD_AUDIO");     // Catch: Throwable -> L4
        JSONObject r4 = new JSONObject();     // Catch: Throwable -> L4
        r4.put("result", r3);     // Catch: Throwable -> L4
        return r4;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "XOs5pwa/ZtWEa8JZhR6QLUnjJIYQtWbJ", 936);
        no.qam("PlayablePlugin", "getCameraPermission error", th);
        return new JSONObject();
    }

    public JSONObject qgq(JSONObject r6) {
        if (r6 == null) goto L4;
        int r7 = r6.optInt("type", 0);
        JSONObject r3 = new JSONObject();
        if (r7 != 1) goto L8;
        r3.put("result", jdl.nf(this.aww, "android.permission.RECORD_AUDIO"));     // Catch: JSONException -> L14
        return r3;
    L8:
        if (r7 != 2) goto L10;
        r3.put("result", jdl.nf(this.aww, "android.permission.CAMERA"));     // Catch: JSONException -> L14
        return r3;
    L10:
        if (r7 == 3) goto L12;
        return r3;
    L12:
        r3.put("result", jdl.qam(this.aww));     // Catch: JSONException -> L14
        return r3;
    L14:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "S+IsjAK+ZcKwT8VQhQKzIVTgCJsCvmXC", 1859);
        return r3;
    L4:
        return new JSONObject();
    }

    public qgq sh(String r3) {
        this.rln = r3;
        return this;
    }

    public qgq wc(String r3) {
        this.jgs = r3;
        return this;
    }

    public void xi(String r13) {
        if (this.qxk != (-1)) goto L5;
        boolean r3 = true;
    L6:
        this.qxk = 2;
        if (r3 == true) goto L18;
        this.mve = r13;
        JSONObject r14 = new JSONObject();
        long r6 = System.currentTimeMillis();     // Catch: Throwable -> L15
        this.ouv = r6;     // Catch: Throwable -> L15
        long r8 = this.fj;     // Catch: Throwable -> L15
        if (r8 == (-1)) goto L12;
        long r7 = r6 - r8;     // Catch: Throwable -> L15
    L13:
        r14.put("playable_html_load_start_duration", r7);     // Catch: Throwable -> L15
        r14.put("playable_has_show", il());     // Catch: Throwable -> L15
    L17:
        lej("PL_sdk_html_load_finish", r14);
        goto L18
    L12:
        r7 = 0;
    L15:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "Ses9mhGoXNWMZthciDepJlL9JQ==", 2070);
        no.qam("PlayablePlugin", "reportUrlLoadFinish error", th);
    L18:
        this.biz = false;
        this.qgq.removeCallbacks(this.xi);
    L26:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "Ses9mhGoXNWMZthciDepJlL9JQ==", 2091);
        no.qam("PlayablePlugin", "crashMonitor error", th);
        return;
    L20:
        if (this.kjw == 0) goto L22;
        return;
    L22:
        if (this.rmk == false) goto L28;
        WebView r15 = this.cux;     // Catch: Throwable -> L26
        if (r15 == null) goto L28;
        this.rmk = false;     // Catch: Throwable -> L26
        r15.evaluateJavascript(sn(), new AnonymousClass11(this));     // Catch: Throwable -> L26
    L28:
        kk();     // Catch: Throwable -> L26
        return;
    L5:
        r3 = false;
        goto L6
    }

    private void nf(View r5) {
        if (r5 == null) goto L17;
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "Ses+kBeKYMKXbtZJjTuzJ1XMNKMKuX4=", 596);
        no.qam("PlayablePlugin", "resetViewDataJsonByView error", th);
        return;
    L5:
        if (this.ots == r5.getWidth()) goto L7;
    L11:
        this.ots = r5.getWidth();     // Catch: Throwable -> L9
        this.bbf = r5.getHeight();     // Catch: Throwable -> L9
        JSONObject r6 = new JSONObject();     // Catch: Throwable -> L9
        r6.put("width", this.ots);     // Catch: Throwable -> L9
        r6.put("height", this.bbf);     // Catch: Throwable -> L9
        qam("resize", r6);     // Catch: Throwable -> L9
        this.mbw = r6;     // Catch: Throwable -> L9
        return;
    L7:
        if (this.bbf != r5.getHeight()) goto L11;
        return;
    }

    static /* synthetic */ boolean qam(qgq r3, boolean r4) {
        r3.ev = r4;
        return r4;
    }

    public void jdl(JSONObject r4) {
        this.eet = r4;
        this.cnh++;
        fj();
        this.qgq.removeCallbacks(this.dvi);
        if (this.as == true) goto L5;
        return;
    L5:
        this.il = System.currentTimeMillis();
        this.js = System.currentTimeMillis();
        this.ssg = 0;
        int r5 = this.kjw;
        if (r5 != 0) goto L10;
        WebView r6 = this.cux;
        if (r6 == null) goto L14;
        r6.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new AnonymousClass10(this));
    L14:
        this.qgq.postDelayed(this.dvi, this.hvj);
        return;
    L10:
        if (r5 != 1) goto L12;
    L13:
        qam("playable_stuck_check_ping", new JSONObject());
        goto L14
    L12:
        if (r5 != 2) goto L14;
        goto L13
    }

    public qgq sh(boolean r5) {
        this.zz = r5;
        JSONObject r6 = new JSONObject();     // Catch: Throwable -> L5
        r6.put("send_click", this.zz);     // Catch: Throwable -> L5
        qam("change_playable_click", r6);     // Catch: Throwable -> L5
        return this;
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "SOs5pQ+9cMaCRtJ+gBijIw==", 892);
        no.qam("PlayablePlugin", "setPlayableClick error", th);
        return this;
    }

    public void wc(JSONObject r3) {
        String r4 = "The material directly invokes the exception pocket mask on the client";
        if (r3 == null) goto L5;
        r4 = r3.optString("error_msg", "The material directly invokes the exception pocket mask on the client");
    L5:
        nf(2, r4);
    }

    private void qam(Context r3, lej r4, com.bytedance.sdk.openadsdk.ev.qam r5) {
        this.vpf = UUID.randomUUID().toString();
        this.aww = r3;
        this.bak = r5;
        this.f26034hb = r4;
        nih.qam(r5);
        this.ri = new wc(this);
        gml();
        if (this.cux != null) goto L6;
        this.ya = 4;
        this.qgq.post(new AnonymousClass4(this));
        return;
    }

    public void nih(String r3) {
        this.qgq.post(new AnonymousClass2(this));
    }

    public void wc(boolean r3) {
        this.tuo = r3;
    }

    public qgq lej(boolean r10) {
        if (this.ya != (-1)) goto L6;
    L56:
        return this;
    L6:
        if (this.zj == r10) goto L56;
        this.zj = r10;
        JSONObject r11 = new JSONObject();
    L13:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "SOs5owq5fsaCRtI=", 818);
    L16:
        if (this.zj == false) goto L18;
        String r3 = "PL_sdk_viewable_true";
    L19:
        lej(r3, r11);
        if (this.kk != (-1)) goto L36;
        if (this.zj == false) goto L36;
        this.kk = System.currentTimeMillis();
        JSONObject r12 = new JSONObject();
    L32:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "SOs5owq5fsaCRtI=", 835);
    L34:
        lej("PL_sdk_page_show", r12);
        goto L36
    L25:
        if (this.ya != 1) goto L27;
        int r6 = 1;
    L28:
        r12.put("render_type", r6);     // Catch: JSONException -> L32
        int r5 = this.ya;     // Catch: JSONException -> L32
        if (r5 == (-1)) goto L34;
        r12.put("webview_state", r5);     // Catch: JSONException -> L32
        goto L34
    L27:
        r6 = 2;
    L36:
        if (this.kk == (-1)) goto L43;
        if (this.zj == true) goto L43;
        if (this.zi == true) goto L43;
        this.zi = true;
    L43:
        if (this.zj == false) goto L46;
        this.fko = System.currentTimeMillis();
    L57:
        JSONObject r13 = new JSONObject();     // Catch: Throwable -> L50
        r13.put("viewStatus", this.zj);     // Catch: Throwable -> L50
        qam("viewableChange", r13);     // Catch: Throwable -> L50
    L53:
        if (this.zj == false) goto L55;
        kk();
        goto L56
    L55:
        fj();
    L50:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "SOs5owq5fsaCRtI=", 871);
        no.qam("PlayablePlugin", "setViewable error", th);
        goto L53
    L46:
        if (this.fko == (-1)) goto L57;
        this.xg += System.currentTimeMillis() - this.fko;
        this.fko = -1;
        goto L57
    L18:
        r3 = "PL_sdk_viewable_false";
        goto L19
    L10:
        if (this.zj == true) goto L16;
        r11.put("playable_background_show_type", this.pg);     // Catch: JSONException -> L13
        goto L16
    }

    public void sh(JSONObject r3) {
        if (r3 == null) goto L5;
        this.aqc = r3.optString("section");
        return;
    }

    private String sh(String r3, String r4) {
        String r5 = String.format("rubeex://playable-minigamelite?id=%1s&schema=%2s", new Object[]{r3, Uri.encode(r4)});
        this.hv = r5;
        return r5;
    }

    public void qgq(String r12) {
        this.qxk = 1;
        JSONObject r4 = new JSONObject();
        long r5 = System.currentTimeMillis();     // Catch: Throwable -> L9
        this.fj = r5;     // Catch: Throwable -> L9
        long r7 = this.kk;     // Catch: Throwable -> L9
        if (r7 == (-1)) goto L6;
        long r6 = r5 - r7;     // Catch: Throwable -> L9
    L7:
        r4.put("playable_page_show_duration", r6);     // Catch: Throwable -> L9
    L11:
        lej("PL_sdk_html_load_start", r4);
        this.biz = true;
        this.sbi = true;
        if (this.iji == false) goto L15;
        ssv();
        this.biz = false;
        this.sbi = false;
    L15:
        if (this.xp == false) goto L60;
        StringBuffer r3 = new StringBuffer();     // Catch: Throwable -> L22
        StringBuffer r8 = new StringBuffer();     // Catch: Throwable -> L22
        StringBuffer r9 = new StringBuffer();     // Catch: Throwable -> L22
        if (jdl.qam(this.aww, jdl.oe) == false) goto L25;
        r3.append("Microphone_");     // Catch: Throwable -> L22
        r8.append("1");     // Catch: Throwable -> L22
        if (jdl.nf(this.aww, "android.permission.RECORD_AUDIO") == false) goto L24;
        r9.append("1");     // Catch: Throwable -> L22
    L27:
        if (jdl.qam(this.aww, jdl.dvi) == false) goto L29;
        r3.append("Magetometer_");     // Catch: Throwable -> L22
        r8.append("1");     // Catch: Throwable -> L22
        r9.append("1");     // Catch: Throwable -> L22
    L31:
        if (jdl.qam(this.aww, jdl.nih) == false) goto L33;
        r3.append("Accelerometer_");     // Catch: Throwable -> L22
        r8.append("1");     // Catch: Throwable -> L22
        r9.append("1");     // Catch: Throwable -> L22
    L35:
        if (jdl.qam(this.aww, jdl.xi) == false) goto L37;
        r3.append("Gyro_");     // Catch: Throwable -> L22
        r8.append("1");     // Catch: Throwable -> L22
        r9.append("1");     // Catch: Throwable -> L22
    L39:
        if (jdl.qam(this.aww, jdl.qgq) == false) goto L44;
        r3.append("Camera_");     // Catch: Throwable -> L22
        r8.append("1");     // Catch: Throwable -> L22
        if (jdl.nf(this.aww, "android.permission.CAMERA") == false) goto L43;
        r9.append("1");     // Catch: Throwable -> L22
    L46:
        if (jdl.qam(this.aww, jdl.no) == false) goto L51;
        r3.append("Photo");     // Catch: Throwable -> L22
        r8.append("1");     // Catch: Throwable -> L22
        if (jdl.qam(this.aww) == false) goto L50;
        r9.append("1");     // Catch: Throwable -> L22
    L52:
        JSONObject r10 = new JSONObject();     // Catch: Throwable -> L22
        r10.put("playable_available_hardware_name", r3.toString());     // Catch: Throwable -> L22
        r10.put("playable_available_hardware_code", r8.toString());     // Catch: Throwable -> L22
        r10.put("playable_available_hardware_auth_code", r9.toString());     // Catch: Throwable -> L22
        lej("PL_sdk_hardware_detect", r10);     // Catch: Throwable -> L22
        this.xp = false;     // Catch: Throwable -> L22
        return;
    L50:
        r9.append("0");     // Catch: Throwable -> L22
        goto L52
    L51:
        r8.append("0");     // Catch: Throwable -> L22
        r9.append("0");     // Catch: Throwable -> L22
        goto L52
    L43:
        r9.append("0");     // Catch: Throwable -> L22
        goto L46
    L44:
        r8.append("0");     // Catch: Throwable -> L22
        r9.append("0");     // Catch: Throwable -> L22
        goto L46
    L37:
        r8.append("0");     // Catch: Throwable -> L22
        r9.append("0");     // Catch: Throwable -> L22
        goto L39
    L33:
        r8.append("0");     // Catch: Throwable -> L22
        r9.append("0");     // Catch: Throwable -> L22
        goto L35
    L29:
        r8.append("0");     // Catch: Throwable -> L22
        r9.append("0");     // Catch: Throwable -> L22
        goto L31
    L24:
        r9.append("0");     // Catch: Throwable -> L22
        goto L27
    L25:
        r8.append("0");     // Catch: Throwable -> L22
        r9.append("0");     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "Ses9mhGoXNWMZthciCK0KUn6", 2033);
        no.qam("PlayablePlugin", "Hardware detect error", th);
        return;
    L60:
        return;
    L6:
        r6 = 0;
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "Ses9mhGoXNWMZthciCK0KUn6", 1948);
        no.qam("PlayablePlugin", "reportUrlLoadStart error", th);
        goto L11
    }

    public JSONObject sh(String r3, JSONObject r4) {
        System.currentTimeMillis();
        if (no.qam() == false) goto L6;
        if (r4 == null) goto L6;
        r4.toString();
    L6:
        JSONObject r5 = this.ri.qam(r3, r4);
        if (no.qam() == false) goto L11;
        System.currentTimeMillis();
        if (r5 == null) goto L11;
        r5.toString();
    L11:
        return r5;
    }

    public Map<String, String> nf() {
        return this.ay;
    }

    public qgq nf(String r3) {
        this.aqs = r3;
        return this;
    }

    public void qam(View r5) {
        if (r5 != null) goto L9;
        return;
    L9:
        this.gvh = new WeakReference(r5);     // Catch: Throwable -> L6
        nf(r5);     // Catch: Throwable -> L6
        r5.getViewTreeObserver().addOnGlobalLayoutListener(this.yg);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "SOs5owq5fuGPWORenhSlJmjnN5A=", 576);
        no.qam("PlayablePlugin", "setViewForScreenSize error", th);
    }

    public qgq nf(boolean r3) {
        this.ow = r3;
        return this;
    }

    private void jdl(String r4, JSONObject r5) {
        int r6 = this.kjw;     // Catch: JSONException -> L10
        if (r6 != 0) goto L14;
        if (this.tj != qam.qam) goto L8;
    L12:
        r5.put("playable_url", this.hv);     // Catch: JSONException -> L10
    L24:
        r5.put("playable_render_type", this.kjw);     // Catch: JSONException -> L10
        if (this.bak != null) goto L27;
        return;
    L27:
        if (this.kjw != 0) goto L35;
        if (this.tj == qam.qam) goto L31;
    L32:
        this.bak.qam(r5);     // Catch: JSONException -> L10
        return;
    L31:
        if (oe(this.hv) == true) goto L32;
    L35:
        if (this.kjw == 0) goto L42;
        this.bak.qam(r5);     // Catch: JSONException -> L10
        return;
    L42:
        return;
    L8:
        if (oe(this.hv) == true) goto L12;
        yfq();     // Catch: JSONException -> L10
        goto L12
    L14:
        if (r6 != 3) goto L16;
    L23:
        r5.put("playable_url", sh(this.sox, this.yip));     // Catch: JSONException -> L10
        goto L24
    L16:
        if (r6 == 4) goto L23;
        if (r6 != 1) goto L21;
    L22:
        r5.put("playable_url", lej(this.ofy, this.izs));     // Catch: JSONException -> L10
        goto L24
    L21:
        if (r6 != 2) goto L24;
    L10:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "Ses9mhGoQ/Szbvx4mhSuPA==", 2328);
    }

    public qgq nf(long r3) {
        if (r3 > 0) goto L6;
        this.xb = 10;
        return this;
    L6:
        this.xb = r3;
        return this;
    }

    public void nf(JSONObject r5) {
        if (this.bak == null) goto L11;
        r5.optBoolean("isPrevent", false);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "S/wogwayffOPX9RVqQelJk8=", 1007);
        return;
    }

    public Context qam() {
        return this.aww;
    }

    public qgq qam(String r3, String r4) {
        this.ay.put(r3, r4);
        return this;
    }

    public void nf(String r3, String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L10;
        Bitmap r5 = jdl.qam(r4);
        if (r5 == null) goto L9;
        MediaStore.Images.Media.insertImage(this.aww.getContentResolver(), r5, r3, "");
        return;
    L9:
        return;
    }

    public qgq qam(String r3) {
        this.gn = r3;
        return this;
    }

    public qgq qam(boolean r5) {
        this.f26035tv = r5;
        JSONObject r6 = new JSONObject();     // Catch: Throwable -> L5
        r6.put("endcard_mute", this.f26035tv);     // Catch: Throwable -> L5
        qam("volumeChange", r6);     // Catch: Throwable -> L5
        return this;
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "SOs5vBCRfNOF", 672);
        no.qam("PlayablePlugin", "setIsMute error", th);
        return this;
    }

    public JSONObject no(JSONObject r3) {
        if (r3 == null) goto L4;
        int r4 = r3.optInt("type", 0);
        JSONObject r5 = new JSONObject();
        if (r4 == 1) goto L17;
        if (r4 == 2) goto L15;
        if (r4 == 3) goto L13;
        return r5;
    L13:
        return cd();
    L15:
        return mug();
    L17:
        return oe();
    L4:
        return new JSONObject();
    }

    public void xi(JSONObject r3) {
        if (r3 == null) goto L12;
        boolean r4 = r3.optBoolean(GraphResponse.SUCCESS_KEY, true);
        if (r4 == false) goto L6;
        this.qxk = 3;
        kk();
    L7:
        if (r4 == false) goto L9;
        return;
    L9:
        if (this.ev == false) goto L14;
        this.ev = false;
        this.biz = false;
        this.sbi = false;
        this.qgq.removeCallbacks(this.xi);
        this.qgq.removeCallbacks(this.nih);
        qam(4, "CaseRenderFail");
        return;
    L14:
        return;
    L6:
        this.qxk = -2;
        goto L7
    }

    public qgq nf(int r3) {
        this.kjw = r3;
        return this;
    }

    public void nf(int r6, String r7) {
        this.ge = r6;
        if (this.eet != null) goto L20;
        this.eet = new JSONObject();
    L20:
        this.eet.put("playable_stuck_type", r6);     // Catch: Throwable -> L9
        this.eet.put("playable_stuck_reason", r7);     // Catch: Throwable -> L9
        if (this.il <= 0) goto L11;
        long r3 = System.currentTimeMillis() - this.il;     // Catch: Throwable -> L9
        this.eet.put("playable_stuck_duration", r3);     // Catch: Throwable -> L9
    L14:
        lej("PL_sdk_page_stuck", this.eet);
        fj();
        if (this.bak != null) goto L17;
        return;
    L17:
        if (r6 != 2) goto L22;
        this.eet = new JSONObject();
        return;
    L22:
        return;
    L11:
        this.eet.put("playable_stuck_duration", 0);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "Ses9mhGoWcaHT+RJmRKr", 2233);
        goto L14
    }

    public qgq qam(long r3) {
        if (r3 > 0) goto L6;
        this.szh = 10;
        return this;
    L6:
        this.szh = r3;
        return this;
    }

    public qgq jdl(boolean r3) {
        this.iji = r3;
        return this;
    }

    public void no(boolean r3) {
        this.lgj = r3;
    }

    public void qam(int r3) {
        this.ya = r3;
    }

    public void qam(JSONObject r5) {
        com.bytedance.sdk.openadsdk.ev.qam r3 = this.bak;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.nf(r5) == true) goto L15;
        if (r5 == null) goto L16;
        String r4 = r5.optString("resource_base64");
        if (TextUtils.isEmpty(r4) == true) goto L18;
        int r6 = r5.optInt("resource_type", -1);
        String r7 = r5.optString("resource_name", "playable_media");
        if (r6 != 1) goto L17;
        nf(r7, r4);
        return;
    L17:
        return;
    L18:
        return;
    L16:
        return;
    }

    public void qam(String r3, JSONObject r4) {
        if (this.lgj == false) goto L10;
        if (no.qam() == false) goto L18;
        if (r4 == null) goto L17;
        r4.toString();
        return;
    L17:
        return;
    L18:
        return;
    L10:
        if (no.qam() == false) goto L13;
        if (r4 == null) goto L13;
        r4.toString();
    L13:
        lej r5 = this.f26034hb;
        if (r5 == null) goto L19;
        r5.qam(r3, r4);
        return;
    }

    public qgq lej(JSONObject r3) {
        this.zc = r3;
        return this;
    }

    protected void nf(String r3, JSONObject r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        jdl(r3, r4);
    }

    private void lej(int r3, String r4) {
        com.bytedance.sdk.openadsdk.ev.qam r5 = this.bak;
        if (r5 == null) goto L6;
        r5.qam(r3, r4);
        return;
    }

    private String lej(String r6, String r7) {
        if (TextUtils.isEmpty(this.mk) == false) goto L19;
        if (TextUtils.isEmpty(this.zr) == true) goto L19;
        Uri r8 = Uri.parse(this.zr);
        String r9 = r8.getHost();
        if ("lynxview".equalsIgnoreCase(r9) == true) goto L13;
        if (r9 != null) goto L10;
    L12:
        String r3 = "";
        String r4 = "";
    L14:
        Uri.Builder r10 = new Uri.Builder().scheme(r8.getScheme()).authority(r9).appendQueryParameter("surl", r3);
        if (TextUtils.isEmpty(r4) == true) goto L17;
        r10.appendQueryParameter("playable_hash", r4);
    L17:
        this.mk = r10.toString();
        goto L19
    L10:
        if (r9.contains("lynxview") == false) goto L12;
    L13:
        r3 = r8.getQueryParameter("surl");
        r4 = r8.getQueryParameter("playable_hash");
    L19:
        return this.mk;
    }

    public qgq qam(float r3) {
        this.alu = r3;
        return this;
    }

    protected void qam(int r5, String r6) {
        fj();
        lej(r5, r6);
        JSONObject r3 = new JSONObject();
        r3.put("playable_code", r5);     // Catch: Throwable -> L5
        r3.put("playable_msg", r6);     // Catch: Throwable -> L5
    L7:
        lej("PL_sdk_global_faild", r3);
        return;
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "Ses9mhGoTsuPSNZRqhCpJF8=", 2211);
        no.qam("PlayablePlugin", "reportRenderFatal error", th);
        goto L7
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void lej(String r8, JSONObject r9) {
        if (TextUtils.isEmpty(r8) == true) goto L92;
        if (r9 != null) goto L86;
        r9 = new JSONObject();
    L86:
    L12:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "Ses9mhGoTNGFRMM=", 2441);
        no.qam("PlayablePlugin", "reportEvent error", th);
        return;
    L8:
        if (this.fx == true) goto L15;
        if (this.jyv <= 0) goto L15;
        this.fx = true;     // Catch: Throwable -> L12
    L15:
        if ("PL_sdk_html_load_start".equals(r8) == false) goto L17;
    L20:
        r9.put("usecache", this.tuo ? 1 : 0);     // Catch: Throwable -> L12
    L21:
        r9.put("playable_event", r8);     // Catch: Throwable -> L12
        r9.put("playable_ts", System.currentTimeMillis());     // Catch: Throwable -> L12
        r9.put("playable_viewable", this.zj);     // Catch: Throwable -> L12
        r9.put("playable_session_id", this.vpf);     // Catch: Throwable -> L12
        int r10 = this.kjw;     // Catch: Throwable -> L12
        if (r10 != 0) goto L31;
        if (this.tj != qam.qam) goto L27;
    L29:
        r9.put("playable_url", this.hv);     // Catch: Throwable -> L12
    L39:
        r9.put("playable_full_url", this.zr);     // Catch: Throwable -> L12
        r9.put("playable_replay_count", this.mru);     // Catch: Throwable -> L12
        r9.put("playable_is_prerender", this.ow);     // Catch: Throwable -> L12
        r9.put("playable_is_preload", this.fx);     // Catch: Throwable -> L12
        r9.put("playable_render_type", this.kjw);     // Catch: Throwable -> L12
        r9.put("playable_scenes_type", this.tj.ordinal());     // Catch: Throwable -> L12
        String r6 = "";
        if (TextUtils.isEmpty(this.ofy) == false) goto L43;
        String r4 = "";
    L44:
        r9.put("playable_gecko_key", r4);     // Catch: Throwable -> L12
        if (TextUtils.isEmpty(this.izs) == true) goto L48;
        r6 = this.izs;     // Catch: Throwable -> L12
    L48:
        r9.put("playable_gecko_channel", r6);     // Catch: Throwable -> L12
        r9.put("playable_sdk_version", "6.6.0");     // Catch: Throwable -> L12
        r9.put("playable_minigamelite_id", this.sox);     // Catch: Throwable -> L12
        r9.put("playable_minigamelite_schema", this.yip);     // Catch: Throwable -> L12
        r9.put("playable_is_debug", this.wja);     // Catch: Throwable -> L12
        r9.put("playable_retry_count", this.sum);     // Catch: Throwable -> L12
        r9.put("playable_enter_from", this.vkm);     // Catch: Throwable -> L12
        r9.put("playable_sequence", this.cnh);     // Catch: Throwable -> L12
        r9.put("playable_current_section", this.aqc);     // Catch: Throwable -> L12
        r9.put("is_playable_finish", this.hg);     // Catch: Throwable -> L12
        r9.put("playable_card_session", this.wr);     // Catch: Throwable -> L12
        r9.put("playable_video_session", this.gml);     // Catch: Throwable -> L12
        r9.put("playable_network_type", rmk());     // Catch: Throwable -> L12
        r9.put("playable_lynx_version", this.gow);     // Catch: Throwable -> L12
        JSONObject r11 = new JSONObject();     // Catch: Throwable -> L12
        r11.put("adExtraData", r9);     // Catch: Throwable -> L12
        r11.put(ViewHierarchyConstants.TAG_KEY, this.jgs);     // Catch: Throwable -> L12
        r11.put("nt", 4);     // Catch: Throwable -> L12
        r11.put("category", "umeng");     // Catch: Throwable -> L12
        r11.put("is_ad_event", "1");     // Catch: Throwable -> L12
        r11.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_REFER, "playable");     // Catch: Throwable -> L12
        r11.put("value", this.zc.opt("cid"));     // Catch: Throwable -> L12
        r11.put("log_extra", this.zc.opt("log_extra"));     // Catch: Throwable -> L12
        int r3 = this.kjw;     // Catch: Throwable -> L12
        if (r3 == (-1)) goto L80;
        if (r3 == (-2)) goto L80;
        if (this.bak == null) goto L90;
        List<JSONObject> r12 = this.ft;     // Catch: Throwable -> L12
        if (r12 == null) goto L68;
        if (r12.isEmpty() == true) goto L68;
        Iterator<JSONObject> r13 = this.ft.iterator();     // Catch: Throwable -> L12
    L61:
        if (r13.hasNext() == false) goto L66;
        JSONObject r5 = r13.next().optJSONObject("adExtraData");     // Catch: Throwable -> L12
        if (r5 == null) goto L65;
        r5.put("playable_render_type", this.kjw);     // Catch: Throwable -> L12
        r5.put("playable_url", this.hv);     // Catch: Throwable -> L12
    L65:
        this.bak.qam(r5);     // Catch: Throwable -> L12
        goto L61
    L66:
        this.ft.clear();     // Catch: Throwable -> L12
    L68:
        if (this.kjw != 0) goto L76;
        if (this.tj == qam.qam) goto L72;
    L73:
        this.bak.qam(r9);     // Catch: Throwable -> L12
        return;
    L72:
        if (oe(this.hv) == true) goto L73;
    L76:
        if (this.kjw == 0) goto L91;
        this.bak.qam(r9);     // Catch: Throwable -> L12
        return;
    L91:
        return;
    L90:
        return;
    L80:
        if (this.ft != null) goto L82;
        this.ft = new ArrayList();     // Catch: Throwable -> L12
    L82:
        this.ft.add(r11);     // Catch: Throwable -> L12
        return;
    L43:
        r4 = this.ofy;     // Catch: Throwable -> L12
        goto L44
    L27:
        if (oe(this.hv) == true) goto L29;
        yfq();     // Catch: Throwable -> L12
        goto L29
    L31:
        if (r10 == 3) goto L38;
        if (r10 == 4) goto L38;
        if (r10 != 1) goto L36;
    L37:
        r9.put("playable_url", lej(this.ofy, this.izs));     // Catch: Throwable -> L12
        goto L39
    L36:
        if (r10 != 2) goto L39;
    L38:
        r9.put("playable_url", sh(this.sox, this.yip));     // Catch: Throwable -> L12
        goto L39
    L17:
        if ("PL_sdk_html_load_finish".equals(r8) == true) goto L20;
        if ("PL_sdk_html_load_error".equals(r8) == false) goto L21;
    }

    public void qam(int r4, String r5, String r6) {
        this.qxk = -1;
        this.mve = r6;
        JSONObject r3 = new JSONObject();
        r3.put("playable_code", r4);     // Catch: Throwable -> L5
        r3.put("playable_msg", r5);     // Catch: Throwable -> L5
        r3.put("playable_fail_url", r6);     // Catch: Throwable -> L5
        r3.put("playable_has_show", il());     // Catch: Throwable -> L5
    L7:
        lej("PL_sdk_html_load_error", r3);
        if (this.ev == false) goto L13;
        this.ev = false;
        this.biz = false;
        this.sbi = false;
        this.qgq.removeCallbacks(this.xi);
        this.qgq.removeCallbacks(this.nih);
        qam(1, "ContainerLoadFail");
        return;
    L13:
        return;
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "VOAakAGObMSFQ8FYiDSyOlT8", 2706);
        no.qam("PlayablePlugin", "onWebReceivedError error", th);
        goto L7
    }

    public void qam(boolean r4, String r5, int r6) {
        if (r4 == false) goto L14;
        this.qxk = -1;
        this.mve = r5;
        JSONObject r7 = new JSONObject();
        r7.put("playable_code", r6);     // Catch: Throwable -> L6
        r7.put("playable_msg", "url load error");     // Catch: Throwable -> L6
        r7.put("playable_fail_url", r5);     // Catch: Throwable -> L6
        r7.put("playable_has_show", il());     // Catch: Throwable -> L6
    L8:
        lej("PL_sdk_html_load_error", r7);
        if (this.ev == false) goto L15;
        this.ev = false;
        this.biz = false;
        this.sbi = false;
        this.qgq.removeCallbacks(this.xi);
        this.qgq.removeCallbacks(this.nih);
        qam(1, "ContainerLoadFail");
        return;
    L15:
        return;
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "VOAakAGObMSFQ8FYiDm0PEvLP4cMrg==", 2781);
        no.qam("PlayablePlugin", "onWebReceivedHttpError error", th);
        goto L8
    }

    private qgq(Context r9, int r10, lej r11, com.bytedance.sdk.openadsdk.ev.qam r12) {
        this.wc = "playable_stuck_check_ping";
        this.no = "playable_apply_media_permission_callback";
        this.qgq = new Handler(Looper.getMainLooper());
        this.oe = new Handler(Looper.getMainLooper());
        this.rmk = true;
        this.xp = true;
        this.qz = true;
        this.qam = "PL_sdk_playable_global_viewable";
        this.nf = "PL_sdk_page_screen_blank";
        this.lej = "PL_sdk_playable_destroy_analyze_summary";
        this.sh = "PL_sdk_playable_hardware_dialog_cancel";
        this.jdl = "PL_sdk_playable_hardware_dialog_setting";
        this.bb = new HashSet(Arrays.asList(new String[]{"adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"}));
        this.vpf = null;
        this.jgs = "embeded_ad";
        this.ev = true;
        this.as = true;
        this.sks = false;
        this.gow = "";
        this.szh = 10;
        this.xb = 10;
        this.hvj = 700;
        this.xg = 0;
        this.ssv = 0;
        this.fko = -1;
        this.kk = -1;
        this.fj = -1;
        this.ouv = -1;
        this.fa = -1;
        this.il = -1;
        this.sn = -1;
        this.wr = "";
        this.gml = "";
        this.yfq = "";
        this.bko = "";
        this.ny = 0;
        this.jyv = 0;
        this.fx = false;
        this.mru = 0;
        this.ge = -1;
        this.sum = 0;
        this.vkm = 0;
        this.cnh = 0;
        this.aqc = null;
        this.hg = false;
        this.rr = 0;
        this.pg = 0;
        this.ln = 0;
        this.rmr = 0;
        this.js = 0;
        this.ssg = 0;
        this.kjw = -2;
        this.qxk = 0;
        this.ots = 0;
        this.bbf = 0;
        this.mbw = new JSONObject();
        this.ay = new HashMap();
        this.zc = new JSONObject();
        this.zr = "";
        this.cwp = 0.0f;
        this.oud = 0.0f;
        this.zi = false;
        this.wja = false;
        this.iuy = false;
        this.ft = new ArrayList();
        this.iji = true;
        this.biz = true;
        this.sbi = true;
        this.yg = new AnonymousClass1(this);
        this.ya = -1;
        this.kjw = r10;
        this.tj = qam.qam;
        qam(r9, r11, r12);
    }

    public static qgq qam(Context r7, @Nullable WebView r8, lej r9, com.bytedance.sdk.openadsdk.ev.qam r10) {
        if (r9 == null) goto L10;
        if (r10 == null) goto L12;
        if (r8 != null) goto L9;
        return new qgq(r7, 0, r9, r10);
    L9:
        return new qgq(r7, r8, r9, r10, qam.qam);
    L12:
        return null;
    L10:
        return null;
    }
}
