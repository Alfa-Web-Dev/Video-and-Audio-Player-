package com.bytedance.sdk.openadsdk.xp;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.media3.extractor.ts.TsExtractor;
import com.bytedance.sdk.component.utils.vpf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class qam implements Comparable<qam> {
    private long cd;
    private int dvi;
    private int jdl;
    private int lej;
    private int mug;
    private final String nf;
    private int nih;
    private int no;
    private final HashMap<String, nf> oe;
    private final ArrayList<Long> qam;
    private final ArrayList<Long> qgq;
    private final ArrayList<String> qi;
    private final ArrayList<Long> sh;
    private final ArrayList<Long> wc;
    private final HashMap<String, nf> xi;

    public qam(String r3) {
        this.qam = new ArrayList();
        this.sh = new ArrayList();
        this.wc = new ArrayList();
        this.qgq = new ArrayList();
        this.xi = new HashMap();
        this.nih = 0;
        this.dvi = 0;
        this.oe = new HashMap();
        this.mug = 0;
        this.qi = new ArrayList();
        this.nf = r3;
    }

    private void nf(@NonNull JSONObject r27, JSONObject r28) throws JSONException {
        long r3 = SystemClock.elapsedRealtime();
        HashSet r5 = new HashSet();
        HashSet r6 = new HashSet();
        int[] r7 = com.bytedance.sdk.openadsdk.wc.qam.qam().oe();
        if (r7 == null) goto L25;
        int r13 = 0;
    L6:
        if (r13 >= r7.length) goto L25;
        int r14 = r7[r13];
        long r15 = 60000;
        long r8 = r3 - (((long) r14) * 60000);
        Iterator<String> r10 = this.oe.keySet().iterator();
        long r11 = 0;
    L9:
        if (r10.hasNext() == false) goto L19;
        long r20 = r15;
        String r16 = r10.next();
        Iterator<String> r17 = r10;
        nf r12 = this.oe.get(r16);
        if (r12 == null) goto L17;
        long r22 = r12.qam(r8, r3);
        r11 = r11 + r22;
        if (r22 > 0) goto L17;
        if (r13 != (r7.length - 1)) goto L17;
        r5.add(r16);
    L17:
        r10 = r17;
        r15 = r20;
        goto L9
    L19:
        if (r11 == 0) goto L23;
        r27.put("lp_stay_t_".concat(String.valueOf(r14)), r11);
        int[] r18 = r7;
        long r9 = ((long) r28.optInt("lp_stay_t_".concat(String.valueOf(r14)))) + r11;
        if (r9 == 0) goto L24;
        r28.put("lp_stay_t_".concat(String.valueOf(r14)), r9);
    L24:
        r13 = r13 + 1;
        r7 = r18;
        goto L6
    L23:
        r18 = r7;
    L25:
        int[] r19 = com.bytedance.sdk.openadsdk.wc.qam.qam().mug();
        if (r19 == null) goto L54;
        int r21 = 0;
    L29:
        if (r21 >= r19.length) goto L54;
        int r23 = r19[r21];
        long r110 = r3 - (((long) r23) * 60000);
        Iterator<String> r111 = this.xi.keySet().iterator();
        long r112 = 0;
        int r113 = 0;
    L32:
        if (r111.hasNext() == false) goto L44;
        HashSet r114 = r5;
        String r24 = r111.next();
        int r115 = r23;
        nf r25 = this.xi.get(r24);
        if (r25 == null) goto L43;
        long r26 = r25.qam(r110, r3);
        r112 = r112 + r26;
        if (r26 <= 20000) goto L39;
        r113 = r113 + 1;
    L39:
        if (r26 > 0) goto L43;
        if (r21 != (r19.length - 1)) goto L43;
        r6.add(r24);
    L43:
        r23 = r115;
        r5 = r114;
        goto L32
    L44:
        HashSet r116 = r5;
        int r117 = r23;
        if (r112 == 0) goto L49;
        r27.put("v_stay_t_".concat(String.valueOf(r117)), r112);
        long r118 = ((long) r28.optInt("v_stay_t_".concat(String.valueOf(r117)))) + r112;
        if (r118 == 0) goto L49;
        r28.put("v_stay_t_".concat(String.valueOf(r117)), r118);
    L49:
        if (r113 == 0) goto L53;
        r27.put("v_20s_play_c_".concat(String.valueOf(r117)), r113);
        int r29 = r28.optInt("v_20s_play_c_".concat(String.valueOf(r117))) + r113;
        if (r29 == 0) goto L53;
        r28.put("v_20s_play_c_".concat(String.valueOf(r117)), r29);
    L53:
        r21 = r21 + 1;
        r5 = r116;
    L54:
        HashSet r119 = r5;
        if (r119.isEmpty() == true) goto L61;
        Iterator r4 = r119.iterator();
    L58:
        if (r4.hasNext() == false) goto L61;
        this.oe.remove((String) r4.next());
    L61:
        if (r6.isEmpty() == true) goto L67;
        Iterator r30 = r6.iterator();
    L64:
        if (r30.hasNext() == false) goto L67;
        this.xi.remove((String) r30.next());
    L67:
        if (com.bytedance.sdk.openadsdk.wc.qam.qam().qi() == false) goto L74;
        int r31 = this.nih;
        if (r31 == 0) goto L74;
        r27.put("v_stay_t_s", r31);
        int r32 = r28.optInt("v_stay_t_s") + this.nih;
        if (r32 == 0) goto L74;
        r28.put("v_stay_t_s", r32);
    L74:
        if (com.bytedance.sdk.openadsdk.wc.qam.qam().cd() == false) goto L81;
        int r33 = this.mug;
        if (r33 == 0) goto L81;
        r27.put("lp_stay_t_s", r33);
        int r34 = r28.optInt("lp_stay_t_s") + this.mug;
        if (r34 == 0) goto L81;
        r28.put("lp_stay_t_s", r34);
    L81:
        if (com.bytedance.sdk.openadsdk.wc.qam.qam().xp() == false) goto L108;
        int r35 = this.dvi;
        if (r35 == 0) goto L109;
        r27.put("v_30p_play_c_s", r35);
        int r36 = r28.optInt("v_30p_play_c_s") + this.dvi;
        if (r36 == 0) goto L110;
        r28.put("v_30p_play_c_s", r36);
        return;
    L110:
        return;
    L109:
        return;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(qam r3) {
        return qam(r3);
    }

    public void qam(@NonNull String r7, @Nullable String r8) {
        r7.getClass();
        byte r3 = -1;
        switch(r7.hashCode()) {
            case -1908685858: goto L62;
            case -1769688545: goto L58;
            case -1766371189: goto L54;
            case -1643912491: goto L50;
            case -1643892427: goto L46;
            case 3529469: goto L42;
            case 94750088: goto L38;
            case 533457448: goto L34;
            case 566194974: goto L30;
            case 578633749: goto L26;
            case 695109002: goto L22;
            case 702698279: goto L18;
            case 1338624943: goto L14;
            case 1671642405: goto L10;
            case 1912965437: goto L6;
            default: goto L65;
        };
    L65:
        switch(r3) {
            case 0: goto L141;
            case 1: goto L135;
            case 2: goto L129;
            case 3: goto L119;
            case 4: goto L109;
            case 5: goto L105;
            case 6: goto L96;
            case 7: goto L90;
            case 8: goto L119;
            case 9: goto L84;
            case 10: goto L74;
            case 11: goto L70;
            case 12: goto L119;
            case 13: goto L67;
            case 14: goto L119;
            default: goto L169;
        };
    L67:
        this.qgq.add(Long.valueOf(SystemClock.elapsedRealtime()));
        return;
    L105:
        this.qam.add(Long.valueOf(SystemClock.elapsedRealtime()));
        if (com.bytedance.sdk.openadsdk.wc.qam.qam().wc() == false) goto L156;
        this.lej++;
        return;
    L156:
        return;
    L109:
        this.wc.add(Long.valueOf(SystemClock.elapsedRealtime()));
        if (com.bytedance.sdk.openadsdk.wc.qam.qam().qgq() == false) goto L113;
        this.no++;
    L113:
        if (TextUtils.isEmpty(r8) == false) goto L115;
        return;
    L115:
        if (this.xi.get(r8) != null) goto L158;
        nf r9 = new nf();
        this.xi.put(r8, r9);
        r9.qam(SystemClock.elapsedRealtime());
        return;
    L158:
        return;
    L169:
        return;
    L70:
        if (com.bytedance.sdk.openadsdk.wc.qam.qam().xp() == false) goto L146;
        this.dvi++;
        return;
    L146:
        return;
    L74:
        if (TextUtils.isEmpty(r8) == true) goto L147;
        nf r10 = this.oe.get(r8);
        if (r10 != null) goto L78;
        return;
    L78:
        if (r10.qam() == nf.jdl) goto L149;
        r10.nf(SystemClock.elapsedRealtime());
        if (com.bytedance.sdk.openadsdk.wc.qam.qam().cd() == false) goto L150;
        this.mug = (int) (((long) this.mug) + r10.qam(this.cd, SystemClock.elapsedRealtime()));
        return;
    L150:
        return;
    L149:
        return;
    L147:
        return;
    L84:
        if (TextUtils.isEmpty(r8) == true) goto L151;
        nf r11 = this.xi.get(r8);
        if (r11 == null) goto L152;
        r11.lej(SystemClock.elapsedRealtime());
        return;
    L152:
        return;
    L151:
        return;
    L90:
        if (TextUtils.isEmpty(r8) == true) goto L153;
        nf r12 = this.xi.get(r8);
        if (r12 == null) goto L154;
        r12.sh(SystemClock.elapsedRealtime());
        return;
    L154:
        return;
    L153:
        return;
    L96:
        if (this.qi.contains(r8) == false) goto L99;
        return;
    L99:
        if (this.qi.size() <= 50) goto L101;
        this.qi.subList(0, 25).clear();
    L101:
        this.qi.add(r8);
        this.sh.add(Long.valueOf(SystemClock.elapsedRealtime()));
        if (com.bytedance.sdk.openadsdk.wc.qam.qam().no() == false) goto L155;
        this.jdl++;
        return;
    L155:
        return;
    L119:
        if (TextUtils.isEmpty(r8) == true) goto L159;
        nf r13 = this.xi.get(r8);
        if (r13 != null) goto L123;
        return;
    L123:
        if (r13.qam() == nf.jdl) goto L161;
        r13.nf(SystemClock.elapsedRealtime());
        if (com.bytedance.sdk.openadsdk.wc.qam.qam().qi() == false) goto L162;
        this.nih = (int) (((long) this.nih) + r13.qam(this.cd, SystemClock.elapsedRealtime()));
        return;
    L162:
        return;
    L161:
        return;
    L159:
        return;
    L129:
        if (TextUtils.isEmpty(r8) == false) goto L131;
        return;
    L131:
        if (this.oe.get(r8) != null) goto L164;
        nf r14 = new nf();
        this.oe.put(r8, r14);
        r14.qam(SystemClock.elapsedRealtime());
        return;
    L164:
        return;
    L135:
        if (TextUtils.isEmpty(r8) == true) goto L165;
        nf r15 = this.oe.get(r8);
        if (r15 == null) goto L166;
        r15.lej(SystemClock.elapsedRealtime());
        return;
    L166:
        return;
    L165:
        return;
    L141:
        if (TextUtils.isEmpty(r8) == true) goto L167;
        nf r16 = this.oe.get(r8);
        if (r16 == null) goto L168;
        r16.sh(SystemClock.elapsedRealtime());
        return;
    L168:
        return;
    L167:
        return;
    L6:
        if (r7.equals("play_error") == false) goto L65;
        r3 = 14;
        goto L65
    L10:
        if (r7.equals("dislike") == false) goto L65;
        r3 = 13;
        goto L65
    L14:
        if (r7.equals("videoForceBreak") == false) goto L65;
        r3 = 12;
        goto L65
    L18:
        if (r7.equals("videoPercent30") == false) goto L65;
        r3 = 11;
        goto L65
    L22:
        if (r7.equals("landingFinish") == false) goto L65;
        r3 = 10;
        goto L65
    L26:
        if (r7.equals("feed_pause") == false) goto L65;
        r3 = 9;
        goto L65
    L30:
        if (r7.equals("feed_break") == false) goto L65;
        r3 = 8;
        goto L65
    L34:
        if (r7.equals("feed_continue") == false) goto L65;
        r3 = 7;
        goto L65
    L38:
        if (r7.equals("click") == false) goto L65;
        r3 = 6;
        goto L65
    L42:
        if (r7.equals("show") == false) goto L65;
        r3 = 5;
        goto L65
    L46:
        if (r7.equals("feed_play") == false) goto L65;
        r3 = 4;
        goto L65
    L50:
        if (r7.equals("feed_over") == false) goto L65;
        r3 = 3;
        goto L65
    L54:
        if (r7.equals("landingStart") == false) goto L65;
        r3 = 2;
        goto L65
    L58:
        if (r7.equals("landingPause") == false) goto L65;
        r3 = 1;
        goto L65
    L62:
        if (r7.equals("landingContinue") == false) goto L65;
        r3 = 0;
        goto L65
    }

    public String nf() {
        return this.nf;
    }

    public JSONObject qam(JSONObject r6) {
        JSONObject r3 = new JSONObject();
        qam(r3, r6);     // Catch: Throwable -> L5
        nf(r3, r6);     // Catch: Throwable -> L5
        return r3;
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EepC1X", "fessgRaubOSPRttYjwWpJ1XDIpEGsA==", "WO8hlhawaNOF", TsExtractor.TS_PACKET_SIZE);
        vpf.lej(th.getMessage(), new Object[0]);
        return r3;
    }

    private void qam(String r14, JSONObject r15, ArrayList<Long> r16, int[] r17, long r18, JSONObject r20) throws JSONException {
        int r3 = r16.size() - 1;
        int r4 = r17.length;
        int r6 = 0;
        int r7 = 0;
    L3:
        if (r6 >= r4) goto L14;
        int r8 = r17[r6];
        long r9 = r18 - (((long) r8) * 60000);
    L5:
        if (r3 < 0) goto L9;
        if (r16.get(r3).longValue() < r9) goto L9;
        r7 = r7 + 1;
        r3 = r3 - 1;
    L9:
        if (r7 == 0) goto L13;
        r15.put(r14 + r8, r7);
        int r10 = r20.optInt(r14 + r8) + r7;
        if (r10 == 0) goto L13;
        r20.put(r14 + r8, r10);
    L13:
        r6 = r6 + 1;
    L14:
        if (r3 < 0) goto L16;
        r16.remove(0);
        r3 = r3 - 1;
        goto L14
    }

    private void qam(@NonNull JSONObject r9, JSONObject r10) throws JSONException {
        long r5 = SystemClock.elapsedRealtime();
        qam("show_c_", r9, this.qam, com.bytedance.sdk.openadsdk.wc.qam.qam().xi(), r5, r10);
        qam("click_c_", r9, this.sh, com.bytedance.sdk.openadsdk.wc.qam.qam().nih(), r5, r10);
        qam("v_play_c_", r9, this.wc, com.bytedance.sdk.openadsdk.wc.qam.qam().dvi(), r5, r10);
        qam("dislike_c_", r9, this.qgq, com.bytedance.sdk.openadsdk.wc.qam.qam().rmk(), r5, r10);
        if (com.bytedance.sdk.openadsdk.wc.qam.qam().wc() == false) goto L10;
        int r11 = this.lej;
        if (r11 == 0) goto L10;
        r9.put("show_c_s", r11);
        int r12 = r10.optInt("show_c_s") + this.lej;
        if (r12 == 0) goto L10;
        r10.put("show_c_s", r12);
    L10:
        if (com.bytedance.sdk.openadsdk.wc.qam.qam().no() == false) goto L17;
        int r13 = this.jdl;
        if (r13 == 0) goto L17;
        r9.put("click_c_s", r13);
        int r14 = r10.optInt("click_c_s") + this.jdl;
        if (r14 == 0) goto L17;
        r10.put("click_c_s", r14);
    L17:
        if (com.bytedance.sdk.openadsdk.wc.qam.qam().qgq() == false) goto L24;
        int r15 = this.no;
        if (r15 == 0) goto L25;
        r9.put("v_play_c_s", r15);
        int r16 = r10.optInt("v_play_c_s") + this.no;
        if (r16 == 0) goto L26;
        r10.put("v_play_c_s", r16);
        return;
    L26:
        return;
    L25:
        return;
    }

    public void qam() {
        this.cd = SystemClock.elapsedRealtime();
        this.dvi = 0;
        this.jdl = 0;
        this.lej = 0;
        this.mug = 0;
        this.nih = 0;
        this.no = 0;
    }

    public int qam(qam r3) {
        return r3.lej - this.lej;
    }
}
