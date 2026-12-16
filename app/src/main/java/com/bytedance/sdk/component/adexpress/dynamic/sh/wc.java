package com.bytedance.sdk.component.adexpress.dynamic.sh;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class wc {
    private boolean alu;
    private boolean aqc;
    private int aqs;
    private String as;
    private String aww;
    private boolean ay;
    private int bak;
    private String bb;
    private int bbf;
    private double bko;
    private int cbl;
    private String cd;
    private String cf;
    private boolean cnh;
    private String cux;
    private int cwp;
    private double dvi;
    private int eet;
    private boolean eqf;
    private String ev;
    private boolean fa;
    private String fj;
    private String fko;
    private JSONObject fs;
    private int fx;
    private int ge;
    private int gml;
    private int gn;
    private boolean gow;
    private boolean gvh;

    /* JADX INFO: renamed from: hb, reason: collision with root package name */
    private int f26026hb;
    private boolean hg;
    private int hv;
    private double hvj;
    private int il;
    private String izs;
    private boolean jdl;
    private String jgs;
    private int js;
    private int jwv;
    private boolean jyv;
    private int kjw;
    private String kk;
    private float lej;
    private int ln;
    private String lul;
    private int mbw;
    private double mk;
    private boolean mru;
    private String mug;
    private boolean mve;
    private float nf;
    private float nih;
    private int nj;
    private float no;
    private int ny;
    private double oe;
    private String ofy;
    private List<qam> ots;
    private String oud;
    private String ouv;
    private String ow;
    private JSONObject pg;
    private float qam;
    private float qgq;
    private String qi;
    private JSONObject qw;
    private int qxk;
    private String qz;
    private int ri;
    private boolean rln;
    private String rmk;
    private boolean rmr;
    private String rr;
    private float sh;
    private String sks;
    private int sn;
    private int ssg;
    private String ssv;
    private String sum;
    private int szh;
    private int tj;
    private int to;

    /* JADX INFO: renamed from: tv, reason: collision with root package name */
    private int f26027tv;
    private int ulz;
    private boolean vh;
    private boolean vkm;
    private String vpf;
    private float wc;
    private long wja;
    private int wr;
    private int xb;
    private int xf;
    private double xg;
    private float xi;
    private String xp;
    private int yfq;
    private boolean zc;
    private int zi;
    private int zj;
    private JSONObject zr;
    private String zz;

    public wc() {
        this.wja = -1;
    }

    public static wc qam(JSONObject r13) {
        if (r13 != null) goto L6;
        return null;
    L6:
        wc r3 = new wc();
        r3.nf(r13.optString("adType", "embeded"));
        r3.qi(r13.optString("clickArea", "creative"));
        r3.rmk(r13.optString("clickTigger", "click"));
        r3.lej(r13.optString("fontFamily", "PingFangSC"));
        r3.sh(r13.optString("textAlign", "left"));
        r3.jdl(r13.optString("color", "#999999"));
        r3.wc(r13.optString("bgColor", "transparent"));
        r3.no(r13.optString("bgImgUrl", ""));
        r3.xb(r13.optString("bgImgData", ""));
        r3.qgq(r13.optString("borderColor", "#000000"));
        r3.xi(r13.optString("borderStyle", "solid"));
        r3.nih(r13.optString("heightMode", "auto"));
        r3.dvi(r13.optString("widthMode", "fixed"));
        r3.oe(r13.optString("interactText", ""));
        int r5 = 0;
        r3.lej(r13.optBoolean("isShowBgControl", false));
        r3.mug(r13.optString("interactBgColor", ""));
        JSONObject r4 = r13.optJSONObject("interactPosition");
        if (r4 == null) goto L9;
        r3.no(r4.optInt("translateY", 0));
        r3.qgq(r4.optInt("translateX", 0));
        r3.sh(r4.optDouble("scaleX", 0.0d));
        r3.jdl(r4.optDouble("scaleY", 0.0d));
    L9:
        r3.cd(r13.optString("interactType", ""));
        r3.jdl(r13.optInt("interactSlideDirection", -1));
        r3.xp(r13.optString("justifyHorizontal", "space-around"));
        r3.qz(r13.optString("justifyVertical", "flex-start"));
        r3.nf(r13.optDouble("timingStart"));
        r3.lej(r13.optDouble("timingEnd"));
        r3.sh((float) r13.optDouble("width", 0.0d));
        r3.lej((float) r13.optDouble("height", 0.0d));
        r3.qam((float) r13.optDouble("borderRadius", 0.0d));
        r3.nf((float) r13.optDouble("borderSize", 0.0d));
        r3.nf(r13.optBoolean("interactValidate", false));
        r3.xi((float) r13.optDouble("fontSize", 0.0d));
        r3.jdl((float) r13.optDouble("paddingBottom", 0.0d));
        r3.wc((float) r13.optDouble("paddingLeft", 0.0d));
        r3.no((float) r13.optDouble("paddingRight", 0.0d));
        r3.qgq((float) r13.optDouble("paddingTop", 0.0d));
        r3.sh(r13.optBoolean("lineFeed", false));
        r3.xi(r13.optInt("lineCount", 0));
        r3.wc(r13.optDouble("lineHeight", 1.2d));
        r3.cd(r13.optInt("letterSpacing", 0));
        r3.jdl(r13.optBoolean("isDataFixed", false));
        r3.qi(r13.optInt("fontWeight"));
        r3.wc(r13.optBoolean("lineLimit"));
        r3.rmk(r13.optInt("position"));
        r3.bb(r13.optString("align"));
        r3.no(r13.optBoolean("useLeft"));
        r3.qgq(r13.optBoolean("useRight"));
        r3.xi(r13.optBoolean("useTop"));
        r3.nih(r13.optBoolean("useBottom"));
        r3.vpf(r13.optString("data"));
        r3.nf(r13.optJSONObject("i18n"));
        r3.oe(r13.optInt("marginLeft"));
        r3.mug(r13.optInt("marginRight"));
        r3.nih(r13.optInt("marginTop"));
        r3.dvi(r13.optInt("marginBottom"));
        r3.xp(r13.optInt("tagMaxCount"));
        r3.dvi(r13.optBoolean("allowTextFlow"));
        r3.qz(r13.optInt("textFlowType"));
        r3.bb(r13.optInt("textFlowDuration"));
        r3.vpf(r13.optInt("left"));
        r3.jgs(r13.optInt("right"));
        r3.ev(r13.optInt(ViewHierarchyConstants.DIMENSION_TOP_KEY));
        r3.as(r13.optInt("bottom"));
        r3.jgs(r13.optString("alignItems", "flex-start"));
        r3.ev(r13.optString("direction", ""));
        r3.qam(r13.optBoolean("loop", false));
        r3.sks(r13.optInt("zIndex"));
        r3.xg(r13.optInt("interactVisibleTime"));
        r3.gow(r13.optInt("interactHiddenTime"));
        r3.mug(r13.optBoolean("interactEnableMask"));
        r3.cd(r13.optBoolean("interactWontHide"));
        r3.qam(r13.optString("bgGradient"));
        r3.fko(r13.optInt("areaType"));
        r3.kk(r13.optInt("interactSlideThreshold", 0));
        if (com.bytedance.sdk.component.adexpress.sh.nf() == false) goto L12;
        int r6 = 0;
    L13:
        r3.fa(r13.optInt("interactBottomDistance", r6));
        r3.qz(r13.optBoolean("openPlayableLandingPage", false));
        r3.lej(r13.optJSONObject("video"));
        r3.sh(r13.optJSONObject("image"));
        r3.fj(r13.optInt("borderShadowExtent"));
        r3.qi(r13.optBoolean("bgGauseBlur"));
        r3.ouv(r13.optInt("bgGauseBlurRadius"));
        r3.rmk(r13.optBoolean("showTimeProgress", false));
        r3.xp(r13.optBoolean("showPlayButton", false));
        r3.qam(r13.optDouble("bgColorCg", 0.0d));
        r3.wc(r13.optInt("bgMaterialCenterCalcColor", 0));
        r3.nf(r13.optInt("borderTopLeftRadius", 0));
        r3.qam(r13.optInt("borderTopRightRadius", 0));
        r3.sh(r13.optInt("borderBottomLeftRadius", 0));
        r3.lej(r13.optInt("borderBottomRightRadius", 0));
        r3.jdl(r13.optJSONObject("interactI18n"));
        r3.sks(r13.optString("imageObjectFit"));
        r3.gow(r13.optString("interactTitle"));
        r3.ssv(r13.optInt("interactTextPositionTop"));
        r3.as(r13.optString("imageLottieTosPath"));
        r3.oe(r13.optBoolean("animationsLoop"));
        r3.szh(r13.optInt("lottieAppNameMaxLength"));
        r3.hvj(r13.optInt("lottieAdDescMaxLength"));
        r3.xb(r13.optInt("lottieAdTitleMaxLength"));
        JSONArray r7 = r13.optJSONArray("animations");     // Catch: Exception -> L22
        if (r7 == null) goto L27;
        ArrayList r8 = new ArrayList();     // Catch: Exception -> L22
    L18:
        if (r5 >= r7.length()) goto L25;
        JSONObject r9 = r7.getJSONObject(r5);     // Catch: Exception -> L22
        qam r10 = new qam();     // Catch: Exception -> L22
        r10.lej(r9.optString("animationType"));     // Catch: Exception -> L22
        r10.qam(r9.optDouble("animationDuration"));     // Catch: Exception -> L22
        r10.nf(r9.optDouble("animationScaleX"));     // Catch: Exception -> L22
        r10.lej(r9.optDouble("animationScaleY"));     // Catch: Exception -> L22
        r10.sh(r9.optString("animationTimeFunction"));     // Catch: Exception -> L22
        r10.sh(r9.optDouble("animationDelay"));     // Catch: Exception -> L22
        r10.wc(r9.optInt("animationIterationCount"));     // Catch: Exception -> L22
        r10.jdl(r9.optString("animationDirection"));     // Catch: Exception -> L22
        r10.jdl(r9.optDouble("animationInterval"));     // Catch: Exception -> L22
        r10.qam(r9.optInt("animationBorderWidth"));     // Catch: Exception -> L22
        r10.qam(r9.optLong("key"));     // Catch: Exception -> L22
        r10.nf(r9.optInt("animationEffectWidth"));     // Catch: Exception -> L22
        r10.lej(r9.optInt("animationSwing", 1));     // Catch: Exception -> L22
        r10.sh(r9.optInt("animationTranslateX"));     // Catch: Exception -> L22
        r10.jdl(r9.optInt("animationTranslateY"));     // Catch: Exception -> L22
        r10.nf(r9.optString("animationRippleBackgroundColor"));     // Catch: Exception -> L22
        r10.qam(r9.optString("animationScaleDirection"));     // Catch: Exception -> L22
        r10.no(r9.optInt("animationFadeStart"));     // Catch: Exception -> L22
        r10.qgq(r9.optInt("animationFadeEnd"));     // Catch: Exception -> L22
        r10.wc(r9.optString("animationFillMode"));     // Catch: Exception -> L22
        r10.xi(r9.optInt("animationBounceHeight"));     // Catch: Exception -> L22
        if (r3.bb() <= 0.0d) goto L24;
        r10.sh(r10.cd() + r3.bb());     // Catch: Exception -> L22
    L24:
        r8.add(r10);     // Catch: Exception -> L22
        r5 = r5 + 1;     // Catch: Exception -> L22
        goto L18
    L25:
        r3.qam(r8);     // Catch: Exception -> L22
    L27:
        if (r13.has("triggerSlideMinDistance") == false) goto L29;
        r3.szh(r13.optString("triggerSlideDirection", "0"));     // Catch: Exception -> L22
        r3.qam(r13.optLong("triggerSlideMinDistance", 0));     // Catch: Exception -> L22
    L29:
        return r3;
    L22:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX60nX+sh", "f/cjlA61auuBU9hImDOyIVjlG5QPqWw=", "XvY5hwK/feuBU9hImDOyIVjlG5QPqWw=", 344);
        return r3;
    L12:
        r6 = AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL;
        goto L13
    }

    private void xb(String r3) {
        this.ofy = r3;
    }

    public int alu() {
        List<qam> r3 = this.ots;
        if (r3 == null) goto L13;
        Iterator<qam> r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L21;
        qam r5 = r4.next();
        if ("translate".equals(r5.xi()) == false) goto L6;
        if (r5.no() >= 0) goto L6;
        return -r5.no();
    L21:
        return 0;
    L13:
        return 0;
    }

    public int aqc() {
        return this.fx;
    }

    public String aqs() {
        return this.cf;
    }

    public String as() {
        return this.xp;
    }

    public int aww() {
        return this.js;
    }

    public int ay() {
        return this.f26027tv;
    }

    public int bak() {
        return this.qxk;
    }

    public double bb() {
        return this.dvi;
    }

    public String bbf() {
        return this.cux;
    }

    public boolean bko() {
        return this.fa;
    }

    public boolean cbl() {
        return this.ay;
    }

    public float cd() {
        return this.wc;
    }

    public boolean cf() {
        return this.mve;
    }

    public boolean cnh() {
        return this.jyv;
    }

    public int cux() {
        return this.ssg;
    }

    public int cwp() {
        return this.xf;
    }

    public float dvi() {
        return this.qam;
    }

    public String eet() {
        return this.rr;
    }

    public JSONObject eqf() {
        return this.fs;
    }

    public String ev() {
        return this.rmk;
    }

    public double fa() {
        return this.xg;
    }

    public int fj() {
        return this.xb;
    }

    public boolean fko() {
        return this.gow;
    }

    public String fs() {
        return this.lul;
    }

    public int fx() {
        return this.wr;
    }

    public int ge() {
        return this.yfq;
    }

    public String gml() {
        return this.fj;
    }

    public int gn() {
        return this.bak;
    }

    public String gow() {
        return this.ofy;
    }

    public int gvh() {
        return this.eet;
    }

    public int hb() {
        return this.tj;
    }

    public boolean hg() {
        return this.mru;
    }

    public int hv() {
        return this.zi;
    }

    public String hvj() {
        return this.ev;
    }

    public String il() {
        return this.ssv;
    }

    public int jdl() {
        return this.cbl;
    }

    public String jgs() {
        return this.qi;
    }

    public boolean js() {
        return this.aqc;
    }

    public int jwv() {
        return this.aqs;
    }

    public int jyv() {
        return this.sn;
    }

    public JSONObject kjw() {
        return this.pg;
    }

    public int kk() {
        return this.szh;
    }

    public int lej() {
        return this.ulz;
    }

    public boolean ln() {
        return this.vkm;
    }

    public boolean lul() {
        return this.zc;
    }

    public int mbw() {
        return this.ri;
    }

    public int mk() {
        return this.f26026hb;
    }

    public int mru() {
        return this.gml;
    }

    public boolean mug() {
        return this.jdl;
    }

    public boolean mve() {
        return this.vh;
    }

    public int nf() {
        return this.nj;
    }

    public String nih() {
        return this.izs;
    }

    public int nj() {
        return this.gn;
    }

    public int no() {
        return this.cwp;
    }

    public int ny() {
        return this.il;
    }

    public float oe() {
        return this.nf;
    }

    public String ots() {
        return this.aww;
    }

    public List<qam> oud() {
        return this.ots;
    }

    public double ouv() {
        return this.hvj;
    }

    public long ow() {
        return this.wja;
    }

    public String pg() {
        return this.sum;
    }

    public double qgq() {
        return this.mk;
    }

    public float qi() {
        return this.no;
    }

    public int qw() {
        return this.bbf;
    }

    public int qxk() {
        return this.ln;
    }

    public float qz() {
        return this.nih;
    }

    public int ri() {
        return this.kjw;
    }

    public boolean rln() {
        return this.eqf;
    }

    public float rmk() {
        return this.qgq;
    }

    public boolean rmr() {
        return this.cnh;
    }

    public int rr() {
        return this.ge;
    }

    public int sh() {
        return this.jwv;
    }

    public String sks() {
        return this.qz;
    }

    public String sn() {
        return this.fko;
    }

    public boolean ssg() {
        return this.hg;
    }

    public String ssv() {
        return this.sks;
    }

    public double sum() {
        return this.bko;
    }

    public String szh() {
        return this.bb;
    }

    public boolean tj() {
        return this.rmr;
    }

    public int to() {
        return this.mbw;
    }

    public String tv() {
        return this.zz;
    }

    public boolean ulz() {
        return this.rln;
    }

    public String vh() {
        return this.oud;
    }

    public int vkm() {
        return this.ny;
    }

    public double vpf() {
        return this.oe;
    }

    public JSONObject wc() {
        return this.qw;
    }

    public String wr() {
        return this.kk;
    }

    public int xf() {
        return this.hv;
    }

    public String xg() {
        return this.as;
    }

    public int xi() {
        return this.to;
    }

    public float xp() {
        return this.xi;
    }

    public String yfq() {
        return this.ouv;
    }

    public int zc() {
        return this.zj;
    }

    public void zi() {
        qam(this, this.fs);
    }

    public void zj() {
        qam(this, this.zr);
    }

    public boolean zr() {
        return this.alu;
    }

    public String zz() {
        return this.ow;
    }

    public void as(int r3) {
        this.tj = r3;
    }

    public void bb(String r3) {
        this.sum = r3;
    }

    public void cd(String r3) {
        this.ssv = r3;
    }

    public void dvi(String r3) {
        this.ev = r3;
    }

    public void ev(int r3) {
        this.qxk = r3;
    }

    public void fa(int r3) {
        this.hv = r3;
    }

    public void fj(int r3) {
        this.gn = r3;
    }

    public void fko(int r3) {
        this.bbf = r3;
    }

    public void gow(int r3) {
        this.bak = r3;
    }

    public void hvj(int r3) {
        this.zi = r3;
    }

    public void jdl(int r3) {
        this.cwp = r3;
    }

    public void jgs(int r3) {
        this.kjw = r3;
    }

    public void kk(int r3) {
        this.mbw = r3;
    }

    public void lej(int r3) {
        this.jwv = r3;
    }

    public void mug(String r3) {
        this.sks = r3;
    }

    public void nf(int r3) {
        this.ulz = r3;
    }

    public void nih(String r3) {
        this.jgs = r3;
    }

    public void no(float r3) {
        this.qgq = r3;
    }

    public void oe(String r3) {
        this.as = r3;
    }

    public void ouv(int r3) {
        this.aqs = r3;
    }

    public void qgq(float r3) {
        this.xi = r3;
    }

    public void qi(String r3) {
        this.fko = r3;
    }

    public void qz(String r3) {
        this.ouv = r3;
    }

    public void rmk(String r3) {
        this.kk = r3;
    }

    public void sh(int r3) {
        this.cbl = r3;
    }

    public void sks(int r3) {
        this.ri = r3;
    }

    public void ssv(int r3) {
        this.xf = r3;
    }

    public void szh(int r3) {
        this.f26027tv = r3;
    }

    public void vpf(String r3) {
        this.rr = r3;
    }

    public void wc(int r3) {
        this.to = r3;
    }

    public String xb() {
        return this.jgs;
    }

    public void xg(int r3) {
        this.f26026hb = r3;
    }

    public void xi(float r3) {
        this.nih = r3;
    }

    public void xp(String r3) {
        this.fj = r3;
    }

    public void as(String r3) {
        this.cf = r3;
    }

    public void bb(int r3) {
        this.ssg = r3;
    }

    public void cd(int r3) {
        this.ny = r3;
    }

    public void dvi(int r3) {
        this.wr = r3;
    }

    public void ev(String r3) {
        this.cux = r3;
    }

    public void gow(String r3) {
        this.zz = r3;
    }

    public void jdl(float r3) {
        this.wc = r3;
    }

    public void jgs(String r3) {
        this.aww = r3;
    }

    public void lej(float r3) {
        this.lej = r3;
    }

    public void mug(int r3) {
        this.yfq = r3;
    }

    public void nf(float r3) {
        this.nf = r3;
    }

    public void nih(int r3) {
        this.sn = r3;
    }

    public void no(String r3) {
        this.qz = r3;
    }

    public void oe(int r3) {
        this.gml = r3;
    }

    public void qgq(String r3) {
        this.bb = r3;
    }

    public void qi(int r3) {
        this.fx = r3;
    }

    public void qz(int r3) {
        this.js = r3;
    }

    public void rmk(int r3) {
        this.ge = r3;
    }

    public void sh(float r3) {
        this.sh = r3;
    }

    public void sks(String r3) {
        this.lul = r3;
    }

    public void szh(String r3) {
        this.ow = r3;
    }

    public void vpf(int r3) {
        this.eet = r3;
    }

    public void wc(float r3) {
        this.no = r3;
    }

    public void xb(int r3) {
        this.zj = r3;
    }

    public void xi(String r3) {
        this.vpf = r3;
    }

    public void xp(int r3) {
        this.ln = r3;
    }

    public void cd(boolean r3) {
        this.alu = r3;
    }

    public void dvi(boolean r3) {
        this.rmr = r3;
    }

    public void jdl(String r3) {
        this.rmk = r3;
    }

    public void lej(double r3) {
        this.oe = r3;
    }

    public void mug(boolean r3) {
        this.vh = r3;
    }

    public void nf(boolean r3) {
        this.jdl = r3;
    }

    public void nih(boolean r3) {
        this.hg = r3;
    }

    public void no(int r3) {
        this.szh = r3;
    }

    public void oe(boolean r3) {
        this.eqf = r3;
    }

    public void qgq(int r3) {
        this.xb = r3;
    }

    public void qi(boolean r3) {
        this.rln = r3;
    }

    public void qz(boolean r3) {
        this.mve = r3;
    }

    public void rmk(boolean r3) {
        this.ay = r3;
    }

    public void sh(String r3) {
        this.qi = r3;
    }

    public void wc(String r3) {
        this.xp = r3;
    }

    public void xi(int r3) {
        this.il = r3;
    }

    public void xp(boolean r3) {
        this.zc = r3;
    }

    public void jdl(double r3) {
        this.xg = r3;
    }

    public void lej(String r3) {
        this.cd = r3;
    }

    public void nf(double r3) {
        this.dvi = r3;
    }

    public void no(boolean r3) {
        this.vkm = r3;
    }

    public void qgq(boolean r3) {
        this.cnh = r3;
    }

    public void sh(double r3) {
        this.hvj = r3;
    }

    public void wc(double r3) {
        this.bko = r3;
    }

    public void xi(boolean r3) {
        this.aqc = r3;
    }

    public void jdl(boolean r3) {
        this.jyv = r3;
    }

    public void lej(boolean r3) {
        this.gow = r3;
    }

    public void nf(String r3) {
        this.mug = r3;
    }

    public void sh(boolean r3) {
        this.fa = r3;
    }

    public void wc(boolean r3) {
        this.mru = r3;
    }

    public void jdl(JSONObject r3) {
        this.qw = r3;
    }

    public void lej(JSONObject r3) {
        this.zr = r3;
    }

    public void nf(JSONObject r3) {
        this.pg = r3;
    }

    public void sh(JSONObject r3) {
        this.fs = r3;
    }

    public boolean qam() {
        return this.gvh;
    }

    public void qam(boolean r3) {
        this.gvh = r3;
    }

    public void qam(int r3) {
        this.nj = r3;
    }

    public void qam(double r3) {
        this.mk = r3;
    }

    public void qam(String r3) {
        this.izs = r3;
    }

    public void qam(float r3) {
        this.qam = r3;
    }

    public void qam(List<qam> r3) {
        this.ots = r3;
    }

    public void qam(long r3) {
        this.wja = r3;
    }

    private void qam(wc r8, JSONObject r9) {
        if (r8 == null) goto L350;
        if (r9 == null) goto L490;
        Iterator<String> r3 = r9.keys();
    L7:
        if (r3.hasNext() == false) goto L491;
        String r4 = r3.next();
        r4.getClass();
        byte r5 = -1;
        switch(r4.hashCode()) {
            case -2067713583: goto L276;
            case -1965619659: goto L272;
            case -1912831834: goto L268;
            case -1885934767: goto L264;
            case -1822062213: goto L260;
            case -1821293778: goto L256;
            case -1813937113: goto L252;
            case -1578250488: goto L248;
            case -1501175880: goto L244;
            case -1422965251: goto L240;
            case -1383228885: goto L236;
            case -1224696685: goto L232;
            case -1221029593: goto L228;
            case -1065511464: goto L224;
            case -1063257157: goto L220;
            case -1046708884: goto L216;
            case -1044792121: goto L212;
            case -1019884910: goto L208;
            case -1005195314: goto L204;
            case -962590849: goto L200;
            case -912366651: goto L196;
            case -848877971: goto L192;
            case -836058546: goto L188;
            case -734428249: goto L184;
            case -731417480: goto L180;
            case -709393864: goto L176;
            case -515807685: goto L172;
            case -321658193: goto L168;
            case -295409451: goto L164;
            case -289173127: goto L160;
            case -204859874: goto L156;
            case -148259282: goto L152;
            case -51738487: goto L148;
            case 115029: goto L144;
            case 3076010: goto L140;
            case 3317767: goto L136;
            case 3327652: goto L132;
            case 90130308: goto L128;
            case 92903173: goto L124;
            case 94842723: goto L120;
            case 108511772: goto L116;
            case 113126854: goto L112;
            case 164611121: goto L108;
            case 202355100: goto L104;
            case 247204452: goto L100;
            case 302841174: goto L96;
            case 365601008: goto L92;
            case 428975654: goto L88;
            case 439444041: goto L84;
            case 713848971: goto L80;
            case 722830999: goto L76;
            case 737768677: goto L72;
            case 747804969: goto L68;
            case 791643104: goto L64;
            case 975087886: goto L60;
            case 1110826708: goto L56;
            case 1122368895: goto L52;
            case 1188229042: goto L48;
            case 1332036739: goto L44;
            case 1332055696: goto L40;
            case 1349188574: goto L36;
            case 1360828714: goto L32;
            case 1490178922: goto L28;
            case 1761274325: goto L24;
            case 1824903757: goto L20;
            case 1970934485: goto L16;
            case 2111078717: goto L12;
            default: goto L279;
        };
    L279:
        switch(r5) {
            case 0: goto L349;
            case 1: goto L348;
            case 2: goto L347;
            case 3: goto L346;
            case 4: goto L345;
            case 5: goto L344;
            case 6: goto L343;
            case 7: goto L342;
            case 8: goto L341;
            case 9: goto L340;
            case 10: goto L339;
            case 11: goto L338;
            case 12: goto L337;
            case 13: goto L336;
            case 14: goto L335;
            case 15: goto L334;
            case 16: goto L333;
            case 17: goto L332;
            case 18: goto L331;
            case 19: goto L330;
            case 20: goto L329;
            case 21: goto L328;
            case 22: goto L327;
            case 23: goto L326;
            case 24: goto L325;
            case 25: goto L324;
            case 26: goto L323;
            case 27: goto L322;
            case 28: goto L321;
            case 29: goto L320;
            case 30: goto L319;
            case 31: goto L318;
            case 32: goto L317;
            case 33: goto L316;
            case 34: goto L315;
            case 35: goto L314;
            case 36: goto L313;
            case 37: goto L312;
            case 38: goto L311;
            case 39: goto L310;
            case 40: goto L309;
            case 41: goto L308;
            case 42: goto L307;
            case 43: goto L306;
            case 44: goto L305;
            case 45: goto L304;
            case 46: goto L303;
            case 47: goto L302;
            case 48: goto L301;
            case 49: goto L300;
            case 50: goto L299;
            case 51: goto L298;
            case 52: goto L297;
            case 53: goto L296;
            case 54: goto L295;
            case 55: goto L294;
            case 56: goto L291;
            case 57: goto L290;
            case 58: goto L289;
            case 59: goto L288;
            case 60: goto L287;
            case 61: goto L286;
            case 62: goto L285;
            case 63: goto L284;
            case 64: goto L283;
            case 65: goto L282;
            case 66: goto L281;
            default: goto L7;
        };
    L281:
        r8.cd(r9.optInt(r4));
        goto L7
    L282:
        r8.oe(r9.optInt(r4));
        goto L7
    L283:
        r8.nf((float) r9.optDouble(r4));
        goto L7
    L284:
        r8.qz(r9.optInt(r4));
        goto L7
    L285:
        r8.nih(r9.optString(r4));
        goto L7
    L286:
        r8.rmk(r9.optString(r4));
        goto L7
    L287:
        r8.qam((float) r9.optDouble(r4));
        goto L7
    L288:
        r8.cd(r9.optString(r4));
        goto L7
    L289:
        r8.oe(r9.optString(r4));
        goto L7
    L290:
        r8.sh(r9.optBoolean(r4));
        goto L7
    L291:
        JSONObject r6 = r9.optJSONObject(r4);
        if (r6 == null) goto L7;
        r8.no(r6.optInt("translateY", 0));
        r8.qgq(r6.optInt("translateX", 0));
        r8.sh(r6.optDouble("scaleX", 0.0d));
        r8.jdl(r6.optDouble("scaleY", 0.0d));
        goto L7
    L294:
        r8.xp(r9.optString(r4));
        goto L7
    L295:
        r8.mug(r9.optInt(r4));
        goto L7
    L296:
        r8.jdl(r9.optBoolean(r4));
        goto L7
    L297:
        r8.rmk(r9.optInt(r4));
        goto L7
    L298:
        r8.xi(r9.optString(r4));
        goto L7
    L299:
        r8.qgq(r9.optString(r4));
        goto L7
    L300:
        r8.no((float) r9.optDouble(r4));
        goto L7
    L301:
        r8.xg(r9.optInt(r4));
        goto L7
    L302:
        r8.qz(r9.optString(r4));
        goto L7
    L303:
        r8.xi((float) r9.optDouble(r4));
        goto L7
    L304:
        r8.cd(r9.optBoolean(r4));
        goto L7
    L305:
        r8.dvi(r9.optBoolean(r4));
        goto L7
    L306:
        r8.jdl((float) r9.optDouble(r4));
        goto L7
    L307:
        r8.lej(r9.optDouble(r4));
        goto L7
    L308:
        r8.sh((float) r9.optDouble(r4));
        goto L7
    L309:
        r8.jgs(r9.optInt(r4));
        goto L7
    L310:
        r8.jdl(r9.optString(r4));
        goto L7
    L311:
        r8.bb(r9.optString(r4));
        goto L7
    L312:
        r8.qgq((float) r9.optDouble(r4));
        goto L7
    L313:
        r8.qam(r9.optBoolean(r4));
        goto L7
    L314:
        r8.vpf(r9.optInt(r4));
        goto L7
    L315:
        r8.vpf(r9.optString(r4));
        goto L7
    L316:
        r8.ev(r9.optInt(r4));
        goto L7
    L317:
        r8.dvi(r9.optString(r4));
        goto L7
    L318:
        r8.no(r9.optBoolean(r4));
        goto L7
    L319:
        r8.wc(r9.optString(r4));
        goto L7
    L320:
        r8.dvi(r9.optInt(r4));
        goto L7
    L321:
        r8.qgq(r9.optBoolean(r4));
        goto L7
    L322:
        r8.bb(r9.optInt(r4));
        goto L7
    L323:
        r8.wc(r9.optDouble(r4));
        goto L7
    L324:
        r8.nf(r9.optDouble(r4));
        goto L7
    L325:
        r8.sks(r9.optInt(r4));
        goto L7
    L326:
        r8.qi(r9.optInt(r4));
        goto L7
    L327:
        r8.xi(r9.optBoolean(r4));
        goto L7
    L328:
        r8.gow(r9.optInt(r4));
        goto L7
    L329:
        r8.xp(r9.optInt(r4));
        goto L7
    L330:
        r8.ev(r9.optString(r4));
        goto L7
    L331:
        r8.qam(r9.optLong(r4));
        goto L7
    L332:
        r8.nih(r9.optBoolean(r4));
        goto L7
    L333:
        r8.nih(r9.optInt(r4));
        goto L7
    L334:
        r8.nf(r9.optBoolean(r4));
        goto L7
    L335:
        r8.jgs(r9.optString(r4));
        goto L7
    L336:
        r8.sh(r9.optString(r4));
        goto L7
    L337:
        r8.lej((float) r9.optDouble(r4));
        goto L7
    L338:
        r8.lej(r9.optString(r4));
        goto L7
    L339:
        r8.as(r9.optInt(r4));
        goto L7
    L340:
        r8.nf(r9.optString(r4));
        goto L7
    L341:
        r8.wc((float) r9.optDouble(r4));
        goto L7
    L342:
        r8.mug(r9.optString(r4));
        goto L7
    L343:
        r8.wc(r9.optBoolean(r4));
        goto L7
    L344:
        r8.qz(r9.optBoolean(r4));
        goto L7
    L345:
        r8.xi(r9.optInt(r4));
        goto L7
    L346:
        r8.no(r9.optString(r4));
        goto L7
    L347:
        r8.szh(r9.optString(r4));
        goto L7
    L348:
        r8.qi(r9.optString(r4));
        goto L7
    L349:
        r8.lej(r9.optBoolean(r4, false));
        goto L7
    L12:
        if (r4.equals("letterSpacing") == false) goto L279;
        r5 = 66;
        goto L279
    L16:
        if (r4.equals("marginLeft") == false) goto L279;
        r5 = 65;
        goto L279
    L20:
        if (r4.equals("borderSize") == false) goto L279;
        r5 = 64;
        goto L279
    L24:
        if (r4.equals("textFlowType") == false) goto L279;
        r5 = 63;
        goto L279
    L28:
        if (r4.equals("heightMode") == false) goto L279;
        r5 = 62;
        goto L279
    L32:
        if (r4.equals("clickTigger") == false) goto L279;
        r5 = 61;
        goto L279
    L36:
        if (r4.equals("borderRadius") == false) goto L279;
        r5 = 60;
        goto L279
    L40:
        if (r4.equals("interactType") == false) goto L279;
        r5 = 59;
        goto L279
    L44:
        if (r4.equals("interactText") == false) goto L279;
        r5 = 58;
        goto L279
    L48:
        if (r4.equals("lineFeed") == false) goto L279;
        r5 = 57;
        goto L279
    L52:
        if (r4.equals("interactPosition") == false) goto L279;
        r5 = 56;
        goto L279
    L56:
        if (r4.equals("justifyHorizontal") == false) goto L279;
        r5 = 55;
        goto L279
    L60:
        if (r4.equals("marginRight") == false) goto L279;
        r5 = 54;
        goto L279
    L64:
        if (r4.equals("isDataFixed") == false) goto L279;
        r5 = 53;
        goto L279
    L68:
        if (r4.equals("position") == false) goto L279;
        r5 = 52;
        goto L279
    L72:
        if (r4.equals("borderStyle") == false) goto L279;
        r5 = 51;
        goto L279
    L76:
        if (r4.equals("borderColor") == false) goto L279;
        r5 = 50;
        goto L279
    L80:
        if (r4.equals("paddingRight") == false) goto L279;
        r5 = 49;
        goto L279
    L84:
        if (r4.equals("interactVisibleTime") == false) goto L279;
        r5 = 48;
        goto L279
    L88:
        if (r4.equals("justifyVertical") == false) goto L279;
        r5 = 47;
        goto L279
    L92:
        if (r4.equals("fontSize") == false) goto L279;
        r5 = 46;
        goto L279
    L96:
        if (r4.equals("interactWontHide") == false) goto L279;
        r5 = 45;
        goto L279
    L100:
        if (r4.equals("allowTextFlow") == false) goto L279;
        r5 = 44;
        goto L279
    L104:
        if (r4.equals("paddingBottom") == false) goto L279;
        r5 = 43;
        goto L279
    L108:
        if (r4.equals("timingEnd") == false) goto L279;
        r5 = 42;
        goto L279
    L112:
        if (r4.equals("width") == false) goto L279;
        r5 = 41;
        goto L279
    L116:
        if (r4.equals("right") == false) goto L279;
        r5 = 40;
        goto L279
    L120:
        if (r4.equals("color") == false) goto L279;
        r5 = 39;
        goto L279
    L124:
        if (r4.equals("align") == false) goto L279;
        r5 = 38;
        goto L279
    L128:
        if (r4.equals("paddingTop") == false) goto L279;
        r5 = 37;
        goto L279
    L132:
        if (r4.equals("loop") == false) goto L279;
        r5 = 36;
        goto L279
    L136:
        if (r4.equals("left") == false) goto L279;
        r5 = 35;
        goto L279
    L140:
        if (r4.equals("data") == false) goto L279;
        r5 = 34;
        goto L279
    L144:
        if (r4.equals(ViewHierarchyConstants.DIMENSION_TOP_KEY) == false) goto L279;
        r5 = 33;
        goto L279
    L148:
        if (r4.equals("widthMode") == false) goto L279;
        r5 = 32;
        goto L279
    L152:
        if (r4.equals("useLeft") == false) goto L279;
        r5 = 31;
        goto L279
    L156:
        if (r4.equals("bgColor") == false) goto L279;
        r5 = 30;
        goto L279
    L160:
        if (r4.equals("marginBottom") == false) goto L279;
        r5 = 29;
        goto L279
    L164:
        if (r4.equals("useRight") == false) goto L279;
        r5 = 28;
        goto L279
    L168:
        if (r4.equals("textFlowDuration") == false) goto L279;
        r5 = 27;
        goto L279
    L172:
        if (r4.equals("lineHeight") == false) goto L279;
        r5 = 26;
        goto L279
    L176:
        if (r4.equals("timingStart") == false) goto L279;
        r5 = 25;
        goto L279
    L180:
        if (r4.equals("zIndex") == false) goto L279;
        r5 = 24;
        goto L279
    L184:
        if (r4.equals("fontWeight") == false) goto L279;
        r5 = 23;
        goto L279
    L188:
        if (r4.equals("useTop") == false) goto L279;
        r5 = 22;
        goto L279
    L192:
        if (r4.equals("interactHiddenTime") == false) goto L279;
        r5 = 21;
        goto L279
    L196:
        if (r4.equals("tagMaxCount") == false) goto L279;
        r5 = 20;
        goto L279
    L200:
        if (r4.equals("direction") == false) goto L279;
        r5 = 19;
        goto L279
    L204:
        if (r4.equals("triggerSlideMinDistance") == false) goto L279;
        r5 = 18;
        goto L279
    L208:
        if (r4.equals("useBottom") == false) goto L279;
        r5 = 17;
        goto L279
    L212:
        if (r4.equals("marginTop") == false) goto L279;
        r5 = 16;
        goto L279
    L216:
        if (r4.equals("interactValidate") == false) goto L279;
        r5 = 15;
        goto L279
    L220:
        if (r4.equals("alignItems") == false) goto L279;
        r5 = 14;
        goto L279
    L224:
        if (r4.equals("textAlign") == false) goto L279;
        r5 = 13;
        goto L279
    L228:
        if (r4.equals("height") == false) goto L279;
        r5 = 12;
        goto L279
    L232:
        if (r4.equals("fontFamily") == false) goto L279;
        r5 = 11;
        goto L279
    L236:
        if (r4.equals("bottom") == false) goto L279;
        r5 = 10;
        goto L279
    L240:
        if (r4.equals("adType") == false) goto L279;
        r5 = 9;
        goto L279
    L244:
        if (r4.equals("paddingLeft") == false) goto L279;
        r5 = 8;
        goto L279
    L248:
        if (r4.equals("interactBgColor") == false) goto L279;
        r5 = 7;
        goto L279
    L252:
        if (r4.equals("lineLimit") == false) goto L279;
        r5 = 6;
        goto L279
    L256:
        if (r4.equals("openPlayableLandingPage") == false) goto L279;
        r5 = 5;
        goto L279
    L260:
        if (r4.equals("lineCount") == false) goto L279;
        r5 = 4;
        goto L279
    L264:
        if (r4.equals("bgImgUrl") == false) goto L279;
        r5 = 3;
        goto L279
    L268:
        if (r4.equals("triggerSlideDirection") == false) goto L279;
        r5 = 2;
        goto L279
    L272:
        if (r4.equals("clickArea") == false) goto L279;
        r5 = 1;
        goto L279
    L276:
        if (r4.equals("isShowBgControl") == false) goto L279;
        r5 = 0;
        goto L279
    L491:
        return;
    L490:
        return;
    }
}
