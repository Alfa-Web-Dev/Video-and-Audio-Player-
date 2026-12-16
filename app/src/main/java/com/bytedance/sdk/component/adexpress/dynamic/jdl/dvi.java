package com.bytedance.sdk.component.adexpress.dynamic.jdl;

import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.nf.mug;
import com.bytedance.sdk.component.utils.ev;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.vungle.ads.internal.protos.Sdk;
import cz.msebera.android.httpclient.message.TokenParser;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class dvi {
    private static String nf;
    private static final Set<String> qam = null;

    static {
        qam = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"dislike", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "close-fill", "webview-close"})));
    }

    public static double nf(String r4) {
        return Double.parseDouble(new JSONObject(r4).optString("fontSize"));
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "d+80mhaoXMmJXuRUlhSVPFLiPg==", "XOs5oQakffSJUNJ/lSK0MVfr", 376);
        return 0.0d;
    }

    public static nf.lej qam(String r20, String r21, String r22, boolean r23, boolean r24, int r25, com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r26, double r27, int r29, double r30, String r32, mug r33) {
        String r3 = r20;
        String r5 = r33.sh();
        int r6 = r33.no();
        if (com.bytedance.sdk.component.adexpress.sh.nf() == false) goto L15;
        if (r29 == 4) goto L15;
        if (TextUtils.equals(r21, "text_star") == true) goto L14;
        if (TextUtils.equals(r21, "score-count") == true) goto L14;
        if (TextUtils.equals(r21, "score-count-type-1") == true) goto L14;
        if (TextUtils.equals(r21, "score-count-type-2") == false) goto L15;
    L14:
        return new nf.lej(0.0f, 0.0f);
    L15:
        nf.lej r7 = new nf.lej();
        if (r3.startsWith("<svg") == true) goto L294;
        if (qam.contains(r21) == true) goto L294;
        String r14 = "";
        if ("logo".equals(r21) == false) goto L57;
        if (com.bytedance.sdk.component.adexpress.sh.nf() == true) goto L37;
        if (TextUtils.isEmpty(r3) == true) goto L29;
        if (r3.contains("adx:") == false) goto L29;
    L31:
        if (nf() == false) goto L35;
        return qam(r7, r3, r22, nf);
    L35:
        return qam(r7, r3, r22, "");
    L29:
        if (nf() == true) goto L31;
    L37:
        if ("union".equals(r3) == false) goto L39;
        float r4 = 14.0f;
    L40:
        r7.qam = r4;
        r7.nf = 10.0f;
        if (com.bytedance.sdk.component.adexpress.sh.nf() == false) goto L252;
        String r8 = r33.xb();
        if ("union".equals(r3) == true) goto L45;
    L47:
        String r9 = r21 + r3;
        float r10 = (float) nf(r22);
        if (r9.contains("logoad") == false) goto L54;
        String r11 = r33.hvj();
        if (TextUtils.isEmpty(r11) == false) goto L53;
        r7.qam = 0.0f;
        goto L54
    L53:
        return qam(r11, r22);
    L54:
        r7.nf = r10;
        return r7;
    L45:
        if (TextUtils.isEmpty(r8) == false) goto L47;
        r7.qam = 0.0f;
    L252:
        return r7;
    L39:
        r4 = 20.0f;
        goto L40
    L57:
        if ("development-name".equals(r21) == false) goto L61;
        r3 = ev.qam(com.bytedance.sdk.component.adexpress.sh.qam(), "tt_text_privacy_development") + r3;
    L61:
        if ("app-version".equals(r21) == false) goto L64;
        r3 = ev.qam(com.bytedance.sdk.component.adexpress.sh.qam(), "tt_text_privacy_app_version") + r3;
    L64:
        if ("score-count".equals(r21) == false) goto L77;
        int r15 = Integer.parseInt(r3);     // Catch: NumberFormatException -> L67
    L70:
        if (com.bytedance.sdk.component.adexpress.sh.nf() == false) goto L75;
        if (r15 >= 0) goto L75;
        return new nf.lej(0.0f, 0.0f);
    L75:
        return qam("(" + String.format(ev.qam(com.bytedance.sdk.component.adexpress.sh.qam(), "tt_comment_num"), new Object[]{Integer.valueOf(r15)}) + ")", r22);
    L67:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "d+80mhaoXMmJXuRUlhSVPFLiPg==", "XOs5uQKlZtKUf9lUmCKpMl4=", Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE);
        r15 = 0;
        goto L70
    L77:
        if ("score-count-type-2".equals(r21) == false) goto L90;
        int r16 = Integer.parseInt(r3);     // Catch: NumberFormatException -> L80
    L83:
        if (com.bytedance.sdk.component.adexpress.sh.nf() == false) goto L88;
        if (r16 >= 0) goto L88;
        return new nf.lej(0.0f, 0.0f);
    L88:
        return qam("(" + String.format(new DecimalFormat("###,###,###").format(r16), new Object[]{Integer.valueOf(r16)}) + ")", r22);
    L80:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "d+80mhaoXMmJXuRUlhSVPFLiPg==", "XOs5uQKlZtKUf9lUmCKpMl4=", 132);
        r16 = 0;
        goto L83
    L90:
        if ("feedback-dislike".equals(r21) == false) goto L96;
        if (com.bytedance.sdk.component.adexpress.sh.nf() == false) goto L96;
        nf.lej r12 = new nf.lej();
        float r13 = (float) nf(r22);
        r12.qam = r13;
        r12.nf = r13;
        return r12;
    L96:
        if ("skip-with-time-countdown".equals(r21) == true) goto L256;
        if (TextUtils.equals("skip-with-countdowns-video-countdown", r21) == true) goto L256;
        if (TextUtils.equals("skip-with-countdowns-skip-btn", r21) == false) goto L105;
        return qam("| " + ev.qam(com.bytedance.sdk.component.adexpress.sh.qam(), "tt_reward_screen_skip_tx"), r22);
    L105:
        if (TextUtils.equals("skip-with-countdowns-skip-countdown", r21) == false) goto L109;
        return qam("| ".concat(String.format(ev.qam(com.bytedance.sdk.component.adexpress.sh.qam(), "tt_reward_full_skip_count_down"), new Object[]{"00"})), r22);
    L109:
        if ("skip-with-time-skip-btn".equals(r21) == false) goto L119;
        nf.lej r17 = qam("| " + ev.qam(com.bytedance.sdk.component.adexpress.sh.qam(), "tt_reward_screen_skip_tx"), r22);
        if (com.bytedance.sdk.component.adexpress.sh.nf() == true) goto L298;
    L117:
        return r17;
    L298:
        r17.nf = (float) ((((double) r17.nf) * new JSONObject(r22).optDouble("lineHeight")) / 1.2d);     // Catch: Throwable -> L114
    L116:
        r17.qam = r17.nf;
    L114:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "d+80mhaoXMmJXuRUlhSVPFLiPg==", "XOs5uQKlZtKUf9lUmCKpMl4=", FacebookRequestErrorClassification.EC_INVALID_TOKEN);
        goto L116
    L119:
        if ("skip".equals(r21) == false) goto L123;
        return qam(ev.qam(com.bytedance.sdk.component.adexpress.sh.qam(), "tt_reward_screen_skip_tx"), r22);
    L123:
        if ("timedown".equals(r21) == false) goto L127;
        return qam("0.0", r22);
    L127:
        if ("text_star".equals(r21) == false) goto L139;
        if (com.bytedance.sdk.component.adexpress.sh.nf() == false) goto L137;
        if (r30 < 0.0d) goto L135;
        if (r30 <= 5.0d) goto L137;
    L135:
        return new nf.lej(0.0f, 0.0f);
    L137:
        return qam("0.0", r22);
    L139:
        if (TextUtils.equals("privacy-detail", r21) == false) goto L143;
        return qam("Permission list | Privacy policy", r22);
    L143:
        if ("arrowButton".equals(r21) == false) goto L147;
        return qam("Download", r22);
    L147:
        if ("text".equals(r21) == false) goto L159;
        if (com.bytedance.sdk.component.adexpress.sh.nf() == false) goto L159;
        if (TextUtils.isEmpty(r3) == false) goto L159;
        com.bytedance.sdk.component.adexpress.dynamic.sh.wc r18 = r26.nih().jdl();
        if (r18 == null) goto L159;
        if (r18.kjw() == null) goto L157;
        r14 = r26.nih().jdl().kjw().optString(com.bytedance.sdk.component.adexpress.sh.no.lej(com.bytedance.sdk.component.adexpress.sh.qam()));
    L157:
        r3 = r14;
    L159:
        if ("fillButton".equals(r21) == true) goto L254;
        if ("text".equals(r21) == true) goto L254;
        if ("button".equals(r21) == true) goto L254;
        if ("downloadWithIcon".equals(r21) == true) goto L254;
        if ("downloadButton".equals(r21) == true) goto L254;
        if ("laceButton".equals(r21) == true) goto L254;
        if ("cardButton".equals(r21) == true) goto L254;
        if ("colourMixtureButton".equals(r21) == true) goto L254;
        if ("arrowButton".equals(r21) == true) goto L254;
        if ("source".equals(r21) == false) goto L183;
        if (com.bytedance.sdk.component.adexpress.sh.nf() == false) goto L254;
        if ("open_ad".equals(r5) == false) goto L254;
    L183:
        if (TextUtils.equals("app-version", r21) == true) goto L254;
        if (TextUtils.equals("development-name", r21) == true) goto L254;
        JSONObject r19 = new JSONObject(r22);     // Catch: JSONException -> L249
        int r28 = r3.length();     // Catch: JSONException -> L249
        float r31 = (float) r19.optDouble("fontSize");     // Catch: JSONException -> L249
        float r34 = (float) r19.optDouble("letterSpacing");
        String r110 = "XOs5uQKlZtKUf9lUmCKpMl4=";
        float r35 = (float) r19.optDouble("lineHeight");     // Catch: JSONException -> L193
        float r36 = (float) r19.optDouble("maxWidth");     // Catch: JSONException -> L193
        float r37 = (r28 * (r31 + r34)) - r34;     // Catch: JSONException -> L193
        if ("muted".equals(r21) == false) goto L196;
        r7.qam = r31;     // Catch: JSONException -> L193
        r7.nf = r31;     // Catch: JSONException -> L193
        return r7;
    L196:
        if ("star".equals(r21) == false) goto L210;
        if (com.bytedance.sdk.component.adexpress.sh.nf() == true) goto L200;
    L207:
        nf.lej r38 = qam("str", r22);     // Catch: JSONException -> L193
        r38.qam = r31 * 5.0f;     // Catch: JSONException -> L193
        return r38;
    L200:
        if (r30 < 0.0d) goto L206;
        if (r30 > 5.0d) goto L206;
        if (r29 == 4) goto L207;
    L206:
        return new nf.lej(0.0f, 0.0f);
    L210:
        if ("icon".equals(r21) == false) goto L213;
        r7.qam = r31;     // Catch: JSONException -> L193
        r7.nf = r31;     // Catch: JSONException -> L193
        return r7;
    L213:
        if (r23 == false) goto L220;
        int r39 = ((int) (r37 / r36)) + 1;     // Catch: JSONException -> L193
        int r111 = r25;
        if (r24 == false) goto L218;
        if (r39 < r111) goto L218;
        r39 = r111;
    L218:
        float r40 = (float) (((double) ((r35 * r31) * r39)) * 1.2d);     // Catch: JSONException -> L193
    L219:
        float r41 = r36;
    L225:
        if ("title".equals(r21) == true) goto L301;
        if (com.bytedance.sdk.component.adexpress.sh.nf() == true) goto L229;
    L247:
        r7.qam = r41;     // Catch: JSONException -> L193
        r7.nf = r40;     // Catch: JSONException -> L193
        goto L252
    L229:
        if ("open_ad".equals(r5) == false) goto L247;
        if ("source".equals(r21) == false) goto L247;
    L301:
        nf.lej r42 = qam(r3.replace('\n', TokenParser.SP), r22, false);     // Catch: Exception -> L242
        if (r23 == false) goto L244;
        int r43 = ((int) (r37 / r36)) + 1;     // Catch: Exception -> L242
        if (r24 == false) goto L239;
        if (r43 < r111) goto L239;
    L240:
        r42.nf *= r111;     // Catch: Exception -> L242
        return r42;
    L239:
        r111 = r43;
        goto L240
    L244:
        return r42;
    L242:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "d+80mhaoXMmJXuRUlhSVPFLiPg==", r110, 305);     // Catch: JSONException -> L193
        goto L247
    L220:
        r111 = r25;
        r40 = (float) (((double) (r35 * r31)) * 1.2d);     // Catch: JSONException -> L193
        if (r37 > r36) goto L219;
        r41 = r37;
    L193:
        e = e;
    L251:
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "d+80mhaoXMmJXuRUlhSVPFLiPg==", r110, 312);
    L249:
        e = e;
        r110 = "XOs5uQKlZtKUf9lUmCKpMl4=";
    L254:
        return qam(r3, r22);
    L256:
        if (r33.qam() == false) goto L274;
        if (com.bytedance.sdk.component.adexpress.sh.wc.nf(r5) == false) goto L274;
        if ((((int) (r27 + 0.5d)) - r6) >= 10) goto L268;
        if (com.bytedance.sdk.component.adexpress.sh.nf() == false) goto L266;
        return qam("0s", r22);
    L266:
        return qam(String.format(ev.qam(com.bytedance.sdk.component.adexpress.sh.qam(), "tt_reward_full_skip"), new Object[]{"0"}), r22);
    L268:
        if (com.bytedance.sdk.component.adexpress.sh.nf() == false) goto L272;
        return qam("00s", r22);
    L272:
        return qam(String.format(ev.qam(com.bytedance.sdk.component.adexpress.sh.qam(), "tt_reward_full_skip"), new Object[]{"00"}), r22);
    L274:
        if (r27 >= 10.0d) goto L278;
        return qam("0S", r22);
    L278:
        return qam("00S", r22);
    L294:
    L286:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "d+80mhaoXMmJXuRUlhSVPFLiPg==", "XOs5uQKlZtKUf9lUmCKpMl4=", 65);
    L292:
        r7.qam = 10.0f;
        r7.nf = 10.0f;
        return r7;
    L280:
        if (CampaignEx.JSON_NATIVE_VIDEO_CLOSE.equals(r21) == false) goto L282;
    L289:
        float r44 = (float) new JSONObject(r22).optDouble("fontSize");     // Catch: Exception -> L286
        r7.qam = r44;     // Catch: Exception -> L286
        r7.nf = r44;     // Catch: Exception -> L286
        return r7;
    L282:
        if (com.bytedance.sdk.component.adexpress.sh.nf() == false) goto L292;
        if ("close-fill".equals(r21) == false) goto L292;
        goto L289
    }

    public static int[] nf(String r3, float r4, boolean r5) {
        TextView r6 = new TextView(com.bytedance.sdk.component.adexpress.sh.qam());     // Catch: Exception -> L6
        r6.setTextSize(r4);     // Catch: Exception -> L6
        r6.setText(r3);     // Catch: Exception -> L6
        r6.setIncludeFontPadding(false);     // Catch: Exception -> L6
        if (r5 == false) goto L8;
        r6.setSingleLine();     // Catch: Exception -> L6
    L8:
        r6.measure(-2, -2);     // Catch: Exception -> L6
        return new int[]{r6.getMeasuredWidth() + 2, r6.getMeasuredHeight() + 2};
    L6:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "d+80mhaoXMmJXuRUlhSVPFLiPg==", "XOs5oQakffeYed5HiQ==", 398);
        return new int[]{0, 0};
    }

    public static boolean nf() {
        if (TextUtils.isEmpty(nf) == false) goto L6;
        return false;
    L6:
        return true;
    }

    public static String qam(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return "";
    L5:
        String[] r4 = r3.split("adx:");
        if (r4 != null) goto L8;
    L12:
        return "";
    L8:
        if (r4.length < 2) goto L12;
        return r4[1];
    }

    private static nf.lej qam(nf.lej r3, String r4, String r5, String r6) {
        if (r4.contains("union") == false) goto L7;
        r3.qam = 0.0f;
        r3.nf = 0.0f;
        return r3;
    L7:
        if (TextUtils.isEmpty(r6) == false) goto L10;
        r6 = qam(r4);
    L10:
        if (TextUtils.isEmpty(r6) == false) goto L14;
        r3.qam = 0.0f;
        r3.nf = 0.0f;
        return r3;
    L14:
        return qam(r6, r5);
    }

    public static nf.lej qam(String r3, String r4) {
        return qam(r3, r4, false);
    }

    public static nf.lej qam(String r4, String r5, boolean r6) {
        nf.lej r3 = new nf.lej();
        JSONObject r7 = new JSONObject(r5);     // Catch: Exception -> L7
        int[] r8 = qam(r4, (float) nf(r5), r6);     // Catch: Exception -> L7
        r3.qam = r8[0];     // Catch: Exception -> L7
        r3.nf = r8[1];     // Catch: Exception -> L7
        if (r7.optDouble("lineHeight", 1.0d) != 0.0d) goto L9;
        r3.nf = 0.0f;     // Catch: Exception -> L7
        return r3;
    L9:
        return r3;
    L7:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "d+80mhaoXMmJXuRUlhSVPFLiPg==", "XOs5oQakffSJUNJ/lSK0MVfr", 367);
        return r3;
    }

    public static int[] qam(String r3, float r4, boolean r5) {
        int[] r6 = nf(r3, r4, r5);
        return new int[]{com.bytedance.sdk.component.adexpress.sh.no.nf(com.bytedance.sdk.component.adexpress.sh.qam(), r6[0]), com.bytedance.sdk.component.adexpress.sh.no.nf(com.bytedance.sdk.component.adexpress.sh.qam(), r6[1])};
    }

    public static String qam() {
        return nf;
    }
}
