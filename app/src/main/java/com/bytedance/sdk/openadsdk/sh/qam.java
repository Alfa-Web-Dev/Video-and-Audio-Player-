package com.bytedance.sdk.openadsdk.sh;

import android.text.TextUtils;
import androidx.mediarouter.media.MediaRouter;
import com.bytedance.sdk.openadsdk.core.model.as;
import com.bytedance.sdk.openadsdk.core.model.xg;
import com.bytedance.sdk.openadsdk.utils.xb;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.internal.NativeProtocol;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class qam implements com.bytedance.sdk.component.no.qam.sh.qam.nf {
    private static final Map<String, String> mug = null;
    private static final Set<String> oe = null;
    private String as;
    private String bb;
    private final AtomicBoolean cd;
    private int dvi;
    private com.bytedance.sdk.openadsdk.sh.nf.qam ev;
    private int gow;
    private long jdl;
    private String jgs;
    private int lej;
    protected final JSONObject nf;
    private int nih;
    private final String no;
    public final String qam;
    private int qgq;
    private JSONObject qi;
    private String qz;
    private String rmk;
    private boolean sh;
    private String sks;
    private String szh;
    private String vpf;
    private long wc;
    private List<String> xb;
    private int xi;
    private String xp;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.sh.qam$qam, reason: collision with other inner class name */
    public static final class C0136qam {
        private boolean bb;
        private com.bytedance.sdk.openadsdk.sh.nf.nf cd;
        private String dvi;
        private String jdl;
        private List<String> jgs;
        private String lej;
        private String mug;
        private String nf;
        private JSONObject nih;
        private String no;
        private final int oe;
        public int qam;
        private String qgq;
        private com.bytedance.sdk.openadsdk.sh.nf.qam qi;
        private int qz;
        private final long rmk;
        private String sh;
        private String vpf;
        private String wc;
        private String xi;
        private int xp;

        public C0136qam(long r3, as r4) {
            this.xp = -1;
            this.qz = -1;
            this.qam = -1;
            if (r4 == null) goto L5;
            this.bb = xg.nf(r4);
            this.xp = r4.rmr();
            this.qz = r4.ln();
            this.qam = r4.sbi();
        L5:
            this.rmk = r3;
            this.oe = com.bytedance.sdk.component.utils.qz.lej(com.bytedance.sdk.openadsdk.core.xp.qam());
        }

        static /* synthetic */ List cd(C0136qam r3) {
            return r3.jgs;
        }

        static /* synthetic */ int dvi(C0136qam r3) {
            return r3.oe;
        }

        static /* synthetic */ String jdl(C0136qam r3) {
            return r3.sh;
        }

        static /* synthetic */ String lej(C0136qam r3) {
            return r3.wc;
        }

        static /* synthetic */ JSONObject mug(C0136qam r3) {
            return r3.nih;
        }

        static /* synthetic */ com.bytedance.sdk.openadsdk.sh.nf.qam nf(C0136qam r3) {
            return r3.qi;
        }

        static /* synthetic */ String nih(C0136qam r3) {
            return r3.no;
        }

        static /* synthetic */ String no(C0136qam r3) {
            return r3.dvi;
        }

        static /* synthetic */ String oe(C0136qam r3) {
            return r3.mug;
        }

        static /* synthetic */ String qam(C0136qam r3) {
            return r3.nf;
        }

        static /* synthetic */ String qgq(C0136qam r3) {
            return r3.qgq;
        }

        static /* synthetic */ int qi(C0136qam r3) {
            return r3.xp;
        }

        static /* synthetic */ int rmk(C0136qam r3) {
            return r3.qz;
        }

        static /* synthetic */ String sh(C0136qam r3) {
            return r3.lej;
        }

        static /* synthetic */ String wc(C0136qam r3) {
            return r3.jdl;
        }

        static /* synthetic */ String xi(C0136qam r3) {
            return r3.xi;
        }

        static /* synthetic */ boolean xp(C0136qam r3) {
            return r3.bb;
        }

        static /* synthetic */ JSONObject qam(C0136qam r3, JSONObject r4) {
            r3.nih = r4;
            return r4;
        }

        public C0136qam jdl(String r3) {
            this.qgq = r3;
            return this;
        }

        public C0136qam lej(String r3) {
            this.sh = r3;
            return this;
        }

        public C0136qam nf(String r3) {
            this.lej = r3;
            return this;
        }

        public C0136qam no(String r3) {
            this.no = r3;
            return this;
        }

        public C0136qam qgq(String r3) {
            this.vpf = r3;
            return this;
        }

        public C0136qam sh(String r3) {
            this.jdl = r3;
            return this;
        }

        public C0136qam wc(String r3) {
            this.xi = r3;
            return this;
        }

        public C0136qam qam(String r3) {
            this.mug = r3;
            return this;
        }

        public C0136qam qam(List<String> r3) {
            this.jgs = r3;
            return this;
        }

        public C0136qam qam(JSONObject r3) {
            if (r3 != null) goto L4;
            return this;
        L4:
            this.nih = r3;
            return this;
        }

        public void qam(com.bytedance.sdk.openadsdk.sh.nf.qam r6) {
            com.bytedance.sdk.openadsdk.wc.nf.qam().qam(this.sh, this.vpf, this.no, this.lej);
            this.qi = r6;
            qam r7 = new qam(this);
            com.bytedance.sdk.openadsdk.sh.nf.nf r3 = this.cd;     // Catch: Throwable -> L6
            if (r3 == null) goto L8;
            r3.qam(r7.nf, this.rmk);     // Catch: Throwable -> L6
        L13:
        L11:
            com.bytedance.sdk.openadsdk.sh.qam.nf.qam(r7);
            return;
        L8:
            new com.bytedance.sdk.openadsdk.sh.nf.lej().qam(r7.nf, this.rmk);     // Catch: Throwable -> L6
        L6:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfYOhTvJLiR+0Ck7nIZEGrg==", "SOsjkQ==", 624);
            goto L11
        }
    }

    static {
        oe = new HashSet(Arrays.asList(new String[]{"insight_log"}));
        mug = new AnonymousClass1();
    }

    public qam(String r3, JSONObject r4, int r5) {
        this.no = "adiff";
        this.cd = new AtomicBoolean(false);
        this.qi = new JSONObject();
        this.qam = r3;
        this.nf = r4;
        this.lej = r5;
    }

    private void dvi() throws JSONException {
        this.nf.putOpt("app_log_url", this.szh);
        List<String> r3 = this.xb;
        if (r3 != null) goto L5;
    L10:
        this.nf.putOpt(ViewHierarchyConstants.TAG_KEY, this.rmk);
        this.nf.putOpt("label", this.xp);
        this.nf.putOpt("category", this.qz);
        if (TextUtils.isEmpty(this.bb) == true) goto L17;
        this.nf.putOpt("value", Long.valueOf(Long.parseLong(this.bb)));     // Catch: NumberFormatException -> L14
    L14:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "WuoptgyxZMiOetZPjRyz", 353);
        this.nf.putOpt("value", 0L);
    L17:
        if (TextUtils.isEmpty(this.jgs) == true) goto L23;
        this.nf.putOpt("ext_value", Long.valueOf(Long.parseLong(this.jgs)));     // Catch: Exception -> L20
    L20:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "WuoptgyxZMiOetZPjRyz", 361);
    L23:
        if (TextUtils.isEmpty(this.sks) == true) goto L26;
        this.nf.putOpt("log_extra", this.sks);
    L26:
        if (TextUtils.isEmpty(this.as) == false) goto L51;
    L31:
        qam(this.nf, this.xp);
    L36:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "WuoptgyxZMiOetZPjRyz", 382);
    L38:
        Iterator<String> r4 = this.qi.keys();
    L40:
        if (r4.hasNext() == false) goto L42;
        String r5 = r4.next();
        Object r6 = this.qi.opt(r5);
        this.nf.putOpt(r5, r6);
        goto L40
    L42:
        return;
    L33:
        if (this.nf.has("nt") == true) goto L38;
        this.nf.putOpt("nt", Integer.valueOf(this.gow));     // Catch: Exception -> L36
        goto L38
    L51:
        this.nf.putOpt("ua_policy", Integer.valueOf(Integer.parseInt(this.as)));     // Catch: NumberFormatException -> L29
    L29:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "WuoptgyxZMiOetZPjRyz", 373);
        goto L31
    L5:
        if (r3.isEmpty() == true) goto L10;
        JSONArray r7 = new JSONArray(this.xb);     // Catch: Throwable -> L8
        this.nf.putOpt("app_log_url_back", r7);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "WuoptgyxZMiOetZPjRyz", 343);
        com.bytedance.sdk.component.utils.vpf.lej("AdEvent", th.getMessage());
        goto L10
    }

    private boolean nf(String r5) {
        r5.getClass();
        byte r3 = -1;
        switch(r5.hashCode()) {
            case 111399750: goto L18;
            case 278118976: goto L14;
            case 278118978: goto L10;
            case 1844205361: goto L6;
            default: goto L21;
        };
    L21:
        switch(r3) {
            case 0: goto L23;
            case 1: goto L23;
            case 2: goto L23;
            case 3: goto L23;
            default: goto L22;
        };
    L22:
        return false;
    L23:
        return true;
    L6:
        if (r5.equals("app_union") == false) goto L21;
        r3 = 3;
        goto L21
    L10:
        if (r5.equals("event_v3") == false) goto L21;
        r3 = 2;
        goto L21
    L14:
        if (r5.equals("event_v1") == false) goto L21;
        r3 = 1;
        goto L21
    L18:
        if (r5.equals("umeng") == false) goto L21;
        r3 = 0;
        goto L21
    }

    private void nih() {
        JSONObject r3 = this.qi;
        if (r3 == null) goto L5;
        String r4 = r3.optString("value");
        String r5 = this.qi.optString("category");
        String r6 = this.qi.optString("log_extra");
        if (qam(this.bb, this.qz, this.sks) == false) goto L20;
        if (TextUtils.isEmpty(r4) == true) goto L15;
        if (TextUtils.equals(r4, "0") == false) goto L15;
        return;
    L15:
        if (TextUtils.isEmpty(r5) == false) goto L17;
    L42:
        this.jdl = com.bytedance.sdk.openadsdk.sh.qam.nf.lej.incrementAndGet();
        return;
    L17:
        if (nf(r5) == true) goto L42;
        return;
    L20:
        if (TextUtils.isEmpty(r4) == true) goto L24;
        if (TextUtils.equals(r4, "0") == true) goto L24;
    L29:
        if (TextUtils.isEmpty(this.qz) == true) goto L33;
        if (nf(this.qz) == false) goto L33;
    L38:
        if (TextUtils.isEmpty(this.sks) == false) goto L42;
        if (TextUtils.isEmpty(r6) == false) goto L42;
        return;
    L33:
        if (TextUtils.isEmpty(r5) == false) goto L35;
        return;
    L35:
        if (nf(r5) == true) goto L38;
        return;
    L24:
        if (TextUtils.isEmpty(this.bb) == false) goto L26;
        return;
    L26:
        if (TextUtils.equals(this.bb, "0") == false) goto L29;
        return;
    L5:
        if (qam(this.bb, this.qz, this.sks) == true) goto L42;
    }

    private boolean qam(String r3, String r4, String r5) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
    L32:
        return false;
    L5:
        if (TextUtils.equals(r3, "0") == true) goto L32;
        if (TextUtils.isEmpty(r5) == false) goto L10;
        return false;
    L10:
        r4.getClass();
        byte r6 = -1;
        switch(r4.hashCode()) {
            case 111399750: goto L26;
            case 278118976: goto L22;
            case 278118978: goto L18;
            case 1844205361: goto L14;
            default: goto L29;
        };
    L29:
        switch(r6) {
            case 0: goto L31;
            case 1: goto L31;
            case 2: goto L31;
            case 3: goto L31;
            default: goto L30;
        };
    L30:
        return false;
    L31:
        return true;
    L14:
        if (r4.equals("app_union") == false) goto L29;
        r6 = 3;
        goto L29
    L18:
        if (r4.equals("event_v3") == false) goto L29;
        r6 = 2;
        goto L29
    L22:
        if (r4.equals("event_v1") == false) goto L29;
        r6 = 1;
        goto L29
    L26:
        if (r4.equals("umeng") == false) goto L29;
        r6 = 0;
        goto L29
    }

    public JSONObject jdl() {
        JSONObject r3 = sh();
        JSONObject r4 = new JSONObject(r3.toString());     // Catch: JSONException -> L7
        JSONObject r5 = r4.optJSONObject(NativeProtocol.WEB_DIALOG_PARAMS);     // Catch: JSONException -> L7
        if (r5 == null) goto L9;
        r5.remove("app_log_url");     // Catch: JSONException -> L7
        r5.remove("app_log_url_back");     // Catch: JSONException -> L7
        return r4;
    L9:
        return r4;
    L7:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "XOs5sBW5Z9O3Q8NVowS0CUv+AZoEiXvL", 299);
        com.bytedance.sdk.component.utils.vpf.lej("AdEvent", e.getMessage());
        return r3;
    }

    public int lej() {
        return this.dvi;
    }

    public String no() {
        return this.qam;
    }

    public boolean qgq() {
        if (this.nf != null) goto L5;
        return false;
    L5:
        Set<String> r3 = com.bytedance.sdk.openadsdk.core.xp.sh().oe();
        if (r3 != null) goto L8;
        return false;
    L8:
        String r4 = this.nf.optString("label");
        if (TextUtils.isEmpty(r4) == false) goto L16;
        if (TextUtils.isEmpty(this.xp) == false) goto L14;
        return false;
    L14:
        return r3.contains(this.xp);
    L16:
        return r3.contains(r4);
    }

    public JSONObject sh() {
        if (this.cd.get() == true) goto L5;
        dvi();     // Catch: Throwable -> L14
        if (this.nf.has("ad_extra_data") == false) goto L24;
        Object r4 = this.nf.opt("ad_extra_data");     // Catch: Throwable -> L14
        if (r4 != null) goto L40;
    L34:
        this.cd.set(true);     // Catch: Throwable -> L14
    L38:
        return this.nf;
    L40:
    L16:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "XOs5sBW5Z9M=", MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_UNSELECTED);     // Catch: Throwable -> L14
        com.bytedance.sdk.component.utils.vpf.lej("AdEvent", new Object[]{"json error", e.getMessage()});     // Catch: Throwable -> L14
        goto L34
    L12:
        if ((r4 instanceof JSONObject) == false) goto L19;
        JSONObject r5 = qam((JSONObject) r4);     // Catch: Throwable -> L14 JSONException -> L16
        this.nf.put("ad_extra_data", r5.toString());     // Catch: Throwable -> L14 JSONException -> L16
    L39:
    L19:
        if ((r4 instanceof String) == false) goto L39;
        JSONObject r6 = qam(new JSONObject((String) r4));     // Catch: Throwable -> L14 JSONException -> L16
        this.nf.put("ad_extra_data", r6.toString());     // Catch: Throwable -> L14 JSONException -> L16
        goto L39
    L24:
        JSONObject r7 = new JSONObject();     // Catch: Throwable -> L14
        r7.put("adiff", this.qam);     // Catch: Throwable -> L14 JSONException -> L28
        if (this.sh == false) goto L30;
        r7.put("interaction_method", this.qgq);     // Catch: Throwable -> L14 JSONException -> L28
        r7.put("real_interaction_method", this.xi);     // Catch: Throwable -> L14 JSONException -> L28
        r7.put("image_mode", this.nih);     // Catch: Throwable -> L14 JSONException -> L28
    L30:
        this.nf.put("ad_extra_data", r7.toString());     // Catch: Throwable -> L14 JSONException -> L28
    L28:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "XOs5sBW5Z9M=", 276);     // Catch: Throwable -> L14
        com.bytedance.sdk.component.utils.vpf.lej("AdEvent", new Object[]{"json error", e.getMessage()});     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "XOs5sBW5Z9M=", 283);
        goto L38
    L5:
        return this.nf;
    }

    public String wc() {
        if (TextUtils.isEmpty(this.xp) == false) goto L11;
        JSONObject r3 = this.nf;
        if (r3 != null) goto L7;
        return "";
    L7:
        return r3.optString("label");
    L11:
        return this.xp;
    }

    public int xi() {
        return this.lej;
    }

    private void nf(JSONObject r7) {
        if (r7 == null) goto L14;
        Iterator<String> r3 = mug.keySet().iterator();
    L6:
        if (r3.hasNext() == false) goto L23;
        String r4 = r3.next();
    L12:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "SesjlA65QsKZWQ==", 228);
        goto L6
    L9:
        if (r7.has(r4) == false) goto L6;
        Object r5 = r7.opt(r4);     // Catch: Throwable -> L12
        r7.remove(r4);     // Catch: Throwable -> L12
        r7.put(mug.get(r4), r5);     // Catch: Throwable -> L12
        goto L6
    L23:
        return;
    }

    private JSONObject qam(JSONObject r7) {
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "VP45lCK4TN+UWNZ5jQWh", 206);
        if (th.getMessage() != null) goto L31;
        String r3 = "error ";
    L32:
        com.bytedance.sdk.component.utils.vpf.lej("AdEvent", r3);
        return r7;
    L31:
        r3 = th.getMessage();
        goto L32
    L4:
        if (r7.has("adiff") == true) goto L9;
        r7.put("adiff", this.qam);     // Catch: Throwable -> L6
    L9:
        if (this.sh == true) goto L11;
    L19:
        nf(r7);     // Catch: Throwable -> L6
        if (r7.has("pangle_client_unique_id") == true) goto L23;
        r7.put("pangle_client_unique_id", "pangle-" + this.qam + "-" + System.currentTimeMillis());     // Catch: Throwable -> L6
    L23:
        if (com.bytedance.sdk.openadsdk.sh.qam.qam.wc.nf() == false) goto L27;
        String r4 = r7.optString("pag_json_data");     // Catch: Throwable -> L6
        if (TextUtils.isEmpty(r4) == true) goto L27;
        this.dvi = new JSONObject(r4).optInt("_l_s_t");     // Catch: Throwable -> L6
    L27:
        return r7;
    L11:
        if (r7.has("interaction_method") == true) goto L14;
        r7.put("interaction_method", this.qgq);     // Catch: Throwable -> L6
    L14:
        if (r7.has("real_interaction_method") == true) goto L17;
        r7.put("real_interaction_method", this.xi);     // Catch: Throwable -> L6
    L17:
        if (r7.has("image_mode") == true) goto L19;
        r7.put("image_mode", this.nih);     // Catch: Throwable -> L6
        goto L19
    }

    qam(C0136qam r8) {
        this.no = "adiff";
        this.cd = new AtomicBoolean(false);
        this.qi = new JSONObject();
        if (TextUtils.isEmpty(C0136qam.qam(r8)) == false) goto L5;
        this.qam = xb.qam();
    L6:
        this.ev = C0136qam.nf(r8);
        this.sks = C0136qam.lej(r8);
        this.rmk = C0136qam.sh(r8);
        this.xp = C0136qam.jdl(r8);
        if (TextUtils.isEmpty(C0136qam.wc(r8)) == false) goto L9;
        this.qz = "app_union";
    L10:
        this.as = C0136qam.no(r8);
        this.bb = C0136qam.qgq(r8);
        this.jgs = C0136qam.xi(r8);
        this.vpf = C0136qam.nih(r8);
        this.gow = C0136qam.dvi(r8);
        this.szh = C0136qam.oe(r8);
        if (C0136qam.mug(r8) == null) goto L13;
        JSONObject r3 = C0136qam.mug(r8);
    L14:
        this.qi = C0136qam.qam(r8, r3);
        JSONObject r4 = new JSONObject();
        this.nf = r4;
        if (TextUtils.isEmpty(C0136qam.oe(r8)) == false) goto L30;
    L20:
        this.xb = C0136qam.cd(r8);
        if (C0136qam.cd(r8) != null) goto L23;
    L28:
        this.qgq = C0136qam.qi(r8);
        this.xi = C0136qam.rmk(r8);
        this.nih = r8.qam;
        this.sh = C0136qam.xp(r8);
        this.wc = System.currentTimeMillis();
        nih();
        return;
    L23:
        if (C0136qam.cd(r8).isEmpty() == true) goto L28;
        JSONArray r5 = new JSONArray(C0136qam.cd(r8));     // Catch: Throwable -> L26
        this.nf.putOpt("app_log_url_back", r5);     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "B+cjnBfi", 465);
        com.bytedance.sdk.component.utils.vpf.lej("AdEvent", th.getMessage());
        goto L28
    L30:
        r4.put("app_log_url", C0136qam.oe(r8));     // Catch: JSONException -> L18
    L18:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "B+cjnBfi", 456);
        com.bytedance.sdk.component.utils.vpf.lej("AdEvent", e.getMessage());
        goto L20
    L13:
        r3 = new JSONObject();
        goto L14
    L9:
        this.qz = C0136qam.wc(r8);
        goto L10
    L5:
        this.qam = C0136qam.qam(r8);
        goto L6
    }

    @Override // com.bytedance.sdk.component.no.qam.sh.qam.nf
    public long nf() {
        return this.jdl;
    }

    @Override // com.bytedance.sdk.component.no.qam.sh.qam.nf
    public JSONObject qam(String r3) {
        return sh();
    }

    @Override // com.bytedance.sdk.component.no.qam.sh.qam.nf
    public long qam() {
        return this.wc;
    }

    private static void qam(JSONObject r3, String r4) {
        Set<String> r5 = oe;     // Catch: Throwable -> L9
        if (r5.contains(r4) == false) goto L5;
        return;
    L5:
        if (r5.contains(r3.get("label")) == true) goto L15;
        r3.putOpt("is_ad_event", "1");     // Catch: Throwable -> L9
        return;
    L15:
        return;
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "Uv0MkQedbeKWT9lJ", 693);
        com.bytedance.sdk.component.utils.vpf.lej("AdEvent", new Object[]{th});
    }
}
