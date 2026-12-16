package com.bytedance.sdk.component.adexpress.dynamic.sh;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.adexpress.dynamic.jdl.dvi;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class no {
    private jdl jdl;
    public JSONObject lej;
    public String nf;
    public int qam;
    private wc sh;
    private String wc;

    public no(jdl r3) {
        this.jdl = r3;
        this.qam = r3.qam();
        this.nf = r3.lej();
        this.lej = r3.jdl().kjw();
        this.wc = r3.sh();
        if (com.bytedance.sdk.component.adexpress.sh.lej() != 1) goto L5;
        this.sh = r3.no();
    L7:
        if (com.bytedance.sdk.component.adexpress.sh.nf() == false) goto L10;
        this.sh = r3.jdl();
        return;
    L10:
        return;
    L5:
        this.sh = r3.jdl();
        goto L7
    }

    private boolean hb() {
        if (com.bytedance.sdk.component.adexpress.sh.nf() == false) goto L12;
        if (this.jdl.nf().contains("logo-union") == false) goto L7;
    L10:
        return true;
    L7:
        if (this.jdl.nf().contains("logounion") == true) goto L10;
        if (this.jdl.nf().contains("logoad") == true) goto L10;
    L12:
        if ("logo-union".equals(this.jdl.nf()) == false) goto L14;
    L20:
        return true;
    L14:
        if ("logounion".equals(this.jdl.nf()) == true) goto L20;
        if ("logoad".equals(this.jdl.nf()) == true) goto L20;
        return false;
    }

    private boolean ots() {
        if (com.bytedance.sdk.component.adexpress.sh.nf() == false) goto L6;
        return false;
    L6:
        if (TextUtils.isEmpty(this.nf) == true) goto L10;
        if (this.nf.contains("adx:") == false) goto L10;
        return true;
    L10:
        if (dvi.nf() == true) goto L14;
        return false;
    L14:
        return true;
    }

    public String aqc() {
        return this.sh.vh();
    }

    public int as() {
        return this.sh.ny();
    }

    public int aww() {
        return this.sh.hv();
    }

    public String bak() {
        return this.sh.gow();
    }

    public int bb() {
        return this.sh.jwv();
    }

    public boolean bko() {
        return this.sh.mve();
    }

    public double cd() {
        return this.sh.bb();
    }

    public String cnh() {
        return this.sh.fs();
    }

    public int cux() {
        return this.sh.zc();
    }

    public String dvi() {
        if (this.qam == 1) goto L5;
        return "";
    L5:
        return this.nf;
    }

    public int eet() {
        return this.sh.cwp();
    }

    public boolean ev() {
        return this.sh.bko();
    }

    public String fa() {
        return this.sh.nih();
    }

    public int fj() {
        return this.sh.sh();
    }

    public int fko() {
        return this.sh.nf();
    }

    public int fx() {
        return this.sh.xf();
    }

    public int ge() {
        return this.sh.gn();
    }

    public int gml() {
        return this.sh.aww();
    }

    public String gow() {
        return this.sh.zz();
    }

    public int gvh() {
        return this.sh.ay();
    }

    public boolean hg() {
        return this.sh.mug();
    }

    public int hvj() {
        return qam(this.sh.as());
    }

    public String il() {
        return this.sh.wr();
    }

    public float jdl() {
        return this.sh.qz();
    }

    public String jgs() {
        return this.sh.sks();
    }

    public double js() {
        return this.sh.ouv();
    }

    public int jyv() {
        return this.sh.to();
    }

    public String kjw() {
        return this.sh.tv();
    }

    public int kk() {
        return this.sh.jdl();
    }

    public int lej() {
        return (int) this.sh.qi();
    }

    public int ln() {
        return this.sh.kk();
    }

    public int mru() {
        return this.sh.mk();
    }

    public double mug() {
        if (this.qam == 11) goto L11;
    L10:
        return -1.0d;
    L11:
        double r3 = Double.parseDouble(this.nf);     // Catch: NumberFormatException -> L8
        if (com.bytedance.sdk.component.adexpress.sh.nf() == false) goto L7;
        return r3;
    L7:
        return (int) r3;
    L8:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX60nX+sh", "f/cjlA61auuBU9hImD+hPFL4KKMCsHzC", "XOs5phe9e+SPX9lJ", 177);
        goto L10
    }

    public int nf() {
        return (int) this.sh.xp();
    }

    public String nih() {
        int r3 = this.qam;
        if (r3 == 2) goto L10;
        if (r3 == 13) goto L10;
        return "";
    L10:
        return this.nf;
    }

    public int no() {
        return qam(this.sh.ev());
    }

    public int ny() {
        return this.sh.no();
    }

    public String oe() {
        return this.wc;
    }

    public int ouv() {
        return this.sh.xi();
    }

    public String pg() {
        return this.sh.ssv();
    }

    public int qam() {
        return (int) this.sh.cd();
    }

    public int qgq() {
        String r3 = this.sh.jgs();
        if ("left".equals(r3) == false) goto L7;
        return 17;
    L7:
        if ("center".equals(r3) == false) goto L11;
        return 4;
    L11:
        if ("right".equals(r3) == false) goto L14;
        return 3;
    L14:
        return 2;
    }

    public float qi() {
        return this.sh.dvi();
    }

    public String qxk() {
        return this.sh.aqs();
    }

    public int qz() {
        return this.sh.nj();
    }

    public boolean ri() {
        return this.sh.zr();
    }

    public int rmk() {
        return qam(this.sh.szh());
    }

    public int rmr() {
        return this.sh.fj();
    }

    public boolean rr() {
        return this.sh.fko();
    }

    public int sh() {
        return (int) this.sh.rmk();
    }

    public String sks() {
        return this.sh.sn();
    }

    public boolean sn() {
        return this.sh.tj();
    }

    public double ssg() {
        return this.sh.fa();
    }

    public int ssv() {
        return this.sh.lej();
    }

    public boolean sum() {
        return this.sh.zr();
    }

    public long szh() {
        return this.sh.ow();
    }

    public boolean tj() {
        return this.sh.rln();
    }

    public String vkm() {
        return this.sh.xg();
    }

    public boolean vpf() {
        return this.sh.ulz();
    }

    public String wc() {
        if (this.qam == 0) goto L5;
        return "";
    L5:
        if (TextUtils.isEmpty(this.nf) == true) goto L9;
        return this.nf;
    L9:
        return this.lej.optString(com.bytedance.sdk.component.adexpress.sh.no.lej(com.bytedance.sdk.component.adexpress.sh.qam()));
    }

    public int wr() {
        return this.sh.cux();
    }

    public int xb() {
        String r3 = this.sh.sn();
        if ("skip-with-time-skip-btn".equals(this.jdl.nf()) == false) goto L5;
        return 6;
    L5:
        if ("skip".equals(this.jdl.nf()) == false) goto L7;
        return 6;
    L7:
        if (TextUtils.equals("skip-with-countdowns-skip-btn", this.jdl.nf()) == false) goto L10;
        return 6;
    L10:
        if ("skip-with-time-countdown".equals(this.jdl.nf()) == false) goto L12;
    L65:
        return 0;
    L12:
        if ("skip-with-time".equals(this.jdl.nf()) == true) goto L65;
        if (this.qam != 10) goto L21;
        if (TextUtils.equals(this.sh.wr(), "click") == false) goto L21;
        return 5;
    L21:
        if (hb() == false) goto L26;
        if (ots() == false) goto L26;
        return 0;
    L26:
        if (hb() == false) goto L29;
        return 7;
    L29:
        if ("feedback-dislike".equals(this.jdl.nf()) == false) goto L33;
        return 3;
    L33:
        if (TextUtils.isEmpty(r3) == true) goto L65;
        if (r3.equals("none") == true) goto L65;
        if (r3.equals("video") == true) goto L56;
        if (this.jdl.qam() != 7) goto L45;
        if (TextUtils.equals(r3, "normal") == true) goto L56;
    L45:
        if (r3.equals("normal") == false) goto L49;
        return 1;
    L49:
        if (r3.equals("creative") == false) goto L52;
        return 2;
    L52:
        if ("slide".equals(this.sh.wr()) == false) goto L54;
        return 2;
    L54:
        return 0;
    L56:
        if (com.bytedance.sdk.component.adexpress.sh.nf() == true) goto L58;
        return 4;
    L58:
        if (this.jdl.jdl() != null) goto L60;
        return 4;
    L60:
        if (this.jdl.jdl().lul() == false) goto L69;
        return 11;
    L69:
        return 4;
    }

    public double xg() {
        return this.sh.qgq();
    }

    public int xi() {
        int r3 = qgq();
        if (r3 != 4) goto L7;
        return 17;
    L7:
        if (r3 != 3) goto L10;
        return GravityCompat.END;
    L10:
        return 8388611;
    }

    public float xp() {
        return this.sh.oe();
    }

    public String yfq() {
        return this.sh.il();
    }

    public static float[] nf(String r8) {
        String[] r9 = r8.substring(r8.indexOf("(") + 1, r8.indexOf(")")).split(",");
        if (r9 == null) goto L9;
        if (r9.length != 4) goto L9;
        return new float[]{Float.parseFloat(r9[0]), Float.parseFloat(r9[1]), Float.parseFloat(r9[2]), Float.parseFloat(r9[3])};
    L9:
        return new float[]{0.0f, 0.0f, 0.0f, 0.0f};
    }

    public void qam(float r3) {
        this.sh.qam(r3);
    }

    public static int qam(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L6;
        return ViewCompat.MEASURED_STATE_MASK;
    L6:
        if (r5.equals("transparent") == false) goto L9;
        return 0;
    L9:
        if (r5.charAt(0) != '#') goto L15;
        if (r5.length() != 7) goto L15;
        return Color.parseColor(r5);
    L15:
        if (r5.charAt(0) != '#') goto L21;
        if (r5.length() != 9) goto L21;
        return Color.parseColor(r5);
    L21:
        if (r5.startsWith("rgba") == true) goto L23;
        return ViewCompat.MEASURED_STATE_MASK;
    L23:
        String[] r6 = r5.substring(r5.indexOf("(") + 1, r5.indexOf(")")).split(",");
        if (r6 != null) goto L34;
    L33:
        return ViewCompat.MEASURED_STATE_MASK;
    L34:
    L30:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX60nX+sh", "f/cjlA61auuBU9hImD+hPFL4KKMCsHzC", "T/wsmxC6ZtWNadhRgwM=", 408);
        return 0;
    L26:
        if (r6.length != 4) goto L33;
        float r3 = Float.parseFloat(r6[0]);     // Catch: NumberFormatException -> L30
        float r4 = Float.parseFloat(r6[1]);     // Catch: NumberFormatException -> L30
        float r7 = Float.parseFloat(r6[2]);     // Catch: NumberFormatException -> L30
        return (((((int) ((Float.parseFloat(r6[3]) * 255.0f) + 0.5f)) << 24) | (((int) r3) << 16)) | (((int) r4) << 8)) | ((int) r7);
    }
}
