package com.bytedance.sdk.openadsdk.core.xi.nf;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.vpf;
import com.bytedance.sdk.openadsdk.component.reward.lej.qgq;
import com.bytedance.sdk.openadsdk.core.fj;
import com.bytedance.sdk.openadsdk.core.model.as;
import com.bytedance.sdk.openadsdk.core.model.bb;
import com.bytedance.sdk.openadsdk.core.model.kk;
import com.bytedance.sdk.openadsdk.core.model.qz;
import com.bytedance.sdk.openadsdk.core.nih;
import com.bytedance.sdk.openadsdk.core.oe;
import com.bytedance.sdk.openadsdk.core.xp;
import com.facebook.internal.NativeProtocol;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
public class lej {
    private static String nf = "";
    public static String qam = "https://pag_open_icon_id/appicon.png";

    static {
    }

    public static boolean lej() {
        return true;
    }

    public static JSONObject nf() {
        JSONObject r3 = new JSONObject();
        JSONObject r4 = new JSONObject();
        r4.put(IjkMediaMeta.IJKM_KEY_LANGUAGE, oe.nf());     // Catch: Exception -> L5
        r3.put("xSetting", r4);     // Catch: Exception -> L5
        JSONObject r5 = new JSONObject();     // Catch: Exception -> L5
        fj.lej(r5);     // Catch: Exception -> L5
        r5.put("platform", "android");     // Catch: Exception -> L5
        r3.put("xAppInfo", r5);     // Catch: Exception -> L5
        return r3;
    L5:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAu49T+chhg==", "b+sghQ+9fcK1Xt5Rnw==", "XOs5pQK7bOOBXtY=", 270);
        vpf.lej("TemplateUtils", e.getMessage());
        return r3;
    }

    public static String qam() {
        return nf;
    }

    private static JSONObject lej(as r5) {
        JSONObject r3 = new JSONObject();
        fj.qam(r3, r5);     // Catch: Exception -> L5
        return r3;
    L5:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAu49T+chhg==", "b+sghQ+9fcK1Xt5Rnw==", "XOs5tAeVZ8GP", 365);
        return r3;
    }

    public static JSONObject qam(float r5, float r6, boolean r7, @NonNull as r8) {
        JSONObject r3 = new JSONObject();
        r3.put("platform", "android");     // Catch: Exception -> L8
        JSONObject r4 = new JSONObject();     // Catch: Exception -> L8
        r4.put("width", r5);     // Catch: Exception -> L8
        r4.put("height", r6);     // Catch: Exception -> L8
        if (r7 == false) goto L6;
        r4.put("isLandscape", true);     // Catch: Exception -> L8
    L6:
        r3.put("AdSize", r4);     // Catch: Exception -> L8
        r3.put("creative", qam(false, r8));     // Catch: Exception -> L8
        r3.put("template_Plugin", nf(r8.mve()));     // Catch: Exception -> L8
        r3.put("diff_template_Plugin", qam(r8.mve()));     // Catch: Exception -> L8
        return r3;
    L8:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAu49T+chhg==", "b+sghQ+9fcK1Xt5Rnw==", "XOs5oQaxecuBXtJ0ghev", 76);
        return null;
    }

    private static String nf(as.qam r3) {
        if (r3 == null) goto L10;
        String r4 = r3.no();
        if (TextUtils.isEmpty(r4) == false) goto L9;
        com.bytedance.sdk.component.adexpress.qam.lej.nf r5 = com.bytedance.sdk.component.adexpress.qam.nf.nf.lej(r3.sh());
        if (r5 == null) goto L9;
        return r5.jdl();
    L9:
        return r4;
    L10:
        return "";
    }

    public static JSONObject qam(as r3) {
        return qam(r3, false, null);
    }

    public static JSONObject qam(as r3, boolean r4, JSONObject r5) {
        JSONObject r6 = null;
        if (r3 != null) goto L21;
        return null;
    L21:
        r6 = qam(r3, false, r4);     // Catch: Throwable -> L9
        if (r6 != null) goto L11;
        r6 = new JSONObject();     // Catch: Throwable -> L9
    L11:
        JSONObject r7 = new JSONObject();     // Catch: Throwable -> L9
        fj.lej(r7);     // Catch: Throwable -> L9
        r7.put("platform", "android");     // Catch: Throwable -> L9
        r6.put("xAppInfo", r7);     // Catch: Throwable -> L9
        if (r5 == null) goto L17;
        Iterator<String> r8 = r5.keys();     // Catch: Throwable -> L9
    L15:
        if (r8.hasNext() == false) goto L17;
        String r9 = r8.next();     // Catch: Throwable -> L9
        r6.put(r9, r5.get(r9));     // Catch: Throwable -> L9
    L17:
        JSONObject r10 = fj.nf(r3);     // Catch: Throwable -> L9
        r10.put(IjkMediaMeta.IJKM_KEY_LANGUAGE, oe.nf());     // Catch: Throwable -> L9
        r6.put("xSetting", r10);     // Catch: Throwable -> L9
        return r6;
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAu49T+chhg==", "b+sghQ+9fcK1Xt5Rnw==", "XOs5sQKoaO6OZcNViQOTK17gKA==", Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE);
        th.getMessage();
        return r6;
    }

    public static Map<String, String> nf(as r4) {
        HashMap r3 = null;
        if (r4 != null) goto L5;
        return null;
    L5:
        List<qz> r5 = r4.eqf();
        if (r5 != null) goto L8;
    L19:
        return r3;
    L8:
        if (r5.size() <= 0) goto L19;
        r3 = new HashMap();
        Iterator<qz> r6 = r5.iterator();
    L12:
        if (r6.hasNext() == false) goto L16;
        qz r7 = r6.next();
        if (r7 == null) goto L12;
        r3.put(r7.qam(), r7.no());
        goto L12
    L16:
        qz r8 = r4.xf();
        if (r8 == null) goto L19;
        r3.put(r8.qam(), r8.no());
        goto L19
    }

    private static JSONObject qam(as r4, boolean r5, boolean r6) {
        JSONObject r3 = null;
        if (r4 != null) goto L32;
    L29:
        return r3;
    L32:
        String r7 = r4.bf();     // Catch: Throwable -> L12
        if (r7 == null) goto L29;
        JSONObject r8 = new JSONObject(r7);     // Catch: Throwable -> L12
        JSONArray r9 = r8.optJSONArray("creatives");     // Catch: Throwable -> L12
        if (r5 == true) goto L14;
        if (r6 == true) goto L14;
        r3 = new JSONObject();     // Catch: Throwable -> L12
    L24:
        if (r9 != null) goto L26;
    L28:
        r8.remove("creatives");     // Catch: Throwable -> L12
        r3.put("xRestResponse", r8);     // Catch: Throwable -> L12
        goto L29
    L26:
        if (r9.length() <= 1) goto L28;
        r9.remove(0);     // Catch: Throwable -> L12
        r3.put("xRestCreatives", r9);     // Catch: Throwable -> L12
    L14:
        if (r9 != null) goto L16;
    L20:
        JSONObject r10 = null;
    L21:
        if (r10 != null) goto L23;
        return null;
    L23:
        r3 = r10;
        goto L24
    L16:
        if (r9.length() <= r4.lej()) goto L20;
        JSONObject r11 = r9.optJSONObject(r4.lej());     // Catch: Throwable -> L12
        if (r11 == null) goto L20;
        r10 = new JSONObject(r11.toString());     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAu49T+chhg==", "b+sghQ+9fcK1Xt5Rnw==", "S/s5sxawZeqFXtZ0ggWvAkjhIw==", 151);
        vpf.qam("TemplateUtils", "filterTemplateInfo", th);
        return r3;
    }

    public static JSONObject qam(float r5, float r6, boolean r7, as r8, String r9, com.bytedance.sdk.openadsdk.core.oe.no.lej r10) {
        nf = "";
        if (r8 != null) goto L35;
        return null;
    L35:
        JSONObject r3 = qam(r5, r6, r7, r8, r9);     // Catch: Exception -> L10
        if (r10 == null) goto L12;
        r10.qam("adv3");     // Catch: Exception -> L10
    L12:
        kk r11 = r8.cwp();     // Catch: Exception -> L10
        if (r11 == null) goto L30;
        String r12 = r11.sh();     // Catch: Exception -> L10
        if (TextUtils.isEmpty(r12) == true) goto L21;
        r3.put("xTemplate", new JSONObject(r12));     // Catch: Exception -> L10
        nf = "getTemplate success by local data";     // Catch: Exception -> L10
        if (r10 == null) goto L30;
        r10.nf("local");     // Catch: Exception -> L10
        return r3;
    L21:
        String r13 = com.bytedance.sdk.openadsdk.core.oe.qam.nf.qam().qam("adv3", r11.qam(), r11.nf());     // Catch: Exception -> L10
        if (TextUtils.isEmpty(r13) == true) goto L27;
        r3.put("xTemplate", new JSONObject(r13));     // Catch: Exception -> L10
        nf = "getTemplate success by db data";     // Catch: Exception -> L10
        if (r10 == null) goto L30;
        r10.nf("local");     // Catch: Exception -> L10
        return r3;
    L27:
        String r14 = "local db data is null id is " + r11.qam() + " md5 is " + r11.nf();     // Catch: Exception -> L10
        nf = r14;     // Catch: Exception -> L10
        if (r10 == null) goto L30;
        r10.qam(3, r14, "net");     // Catch: Exception -> L10
    L30:
        return r3;
    L10:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAu49T+chhg==", "b+sghQ+9fcK1Xt5Rnw==", "XOs5oQaxecuBXtJ0ghevHgg=", 203);
        String r15 = "load template exception " + e.getMessage();
        nf = r15;
        if (r10 == null) goto L34;
        r10.qam(3, r15, "net");
    L34:
        return null;
    }

    public static JSONObject qam(float r5, float r6, boolean r7, as r8, String r9) {
        JSONObject r3 = null;
        if (r8 != null) goto L24;
        return null;
    L24:
        JSONObject r4 = qam(r8, true, true);     // Catch: Throwable -> L19
        if (r4 != null) goto L22;
        return null;
    L22:
    L12:
        th = th;
        r3 = r4;
    L20:
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAu49T+chhg==", "b+sghQ+9fcK1Xt5Rnw==", "XOs5oAS5Z+OBXtY=", 250);
        return r3;
    L10:
        if (qgq.qam(r8) == true) goto L14;
        qam(r4, r8, r9);     // Catch: Throwable -> L12
    L14:
        JSONObject r10 = fj.nf(r8);     // Catch: Throwable -> L12
        r10.put(IjkMediaMeta.IJKM_KEY_LANGUAGE, oe.nf());     // Catch: Throwable -> L12
        r4.put("xSetting", r10);     // Catch: Throwable -> L12
        r4.put("xAdInfo", qam(r9, lej(r8), r8));     // Catch: Throwable -> L12
        JSONObject r11 = new JSONObject();     // Catch: Throwable -> L12
        fj.lej(r11);     // Catch: Throwable -> L12
        r11.put("platform", "android");     // Catch: Throwable -> L12
        r4.put("xAppInfo", r11);     // Catch: Throwable -> L12
        JSONObject r12 = new JSONObject();     // Catch: Throwable -> L12
        r12.put("width", r5);     // Catch: Throwable -> L12
        r12.put("height", r6);     // Catch: Throwable -> L12
        if (r7 == false) goto L17;
        r12.put("isLandscape", true);     // Catch: Throwable -> L12
    L17:
        r4.put("xSize", r12);     // Catch: Throwable -> L12
        return r4;
    L19:
        th = th;
        goto L20
    }

    private static void qam(JSONObject r7, as r8, String r9) {
        if (r8 == null) goto L22;
        if (r7 == null) goto L24;
    L18:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAu49T+chhg==", "b+sghQ+9fcK1Xt5Rnw==", "WOYsmwS5RMaUT8VUjR2EKU/v", 294);
        e.getMessage();
        return;
    L7:
        if (r7.has("h265_video") == false) goto L9;
        r7.remove("h265_video");     // Catch: Exception -> L18
    L9:
        com.bykv.vk.openvk.qam.qam.qam.lej.nf r3 = r8.qw();     // Catch: Exception -> L18
        if (r3 == null) goto L15;
        JSONObject r10 = r3.C();     // Catch: Exception -> L18
        r10.put("video_duration", r3.I() * ((double) r3.d()));     // Catch: Exception -> L18
        r7.put("video", r10);     // Catch: Exception -> L18
        return;
    L15:
        if ("open_ad".equals(r9) == false) goto L23;
        JSONObject r11 = new JSONObject();     // Catch: Exception -> L18
        r11.put("video_duration", xp.sh().sks(String.valueOf(r8.htm())));     // Catch: Exception -> L18
        r7.put("video", r11);     // Catch: Exception -> L18
        return;
    L23:
        return;
    L24:
        return;
    }

    private static JSONObject qam(String r3, JSONObject r4, as r5) {
        if (r5 != null) goto L26;
    L23:
        return r4;
    L26:
    L17:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAu49T+chhg==", "b+sghQ+9fcK1Xt5Rnw==", "XechmSKsee6OTNg=", Sdk.SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE);
        return r4;
    L5:
        if ("open_ad".equals(r3) == false) goto L23;
        JSONObject r6 = new JSONObject();     // Catch: Exception -> L17
        r6.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, nih.nf().qgq());     // Catch: Exception -> L17
        int r7 = nih.nf().xi();     // Catch: Exception -> L17
        if (r7 == 0) goto L22;
        int r8 = r5.ri();     // Catch: Exception -> L17
        if (9 == r8) goto L20;
        if (11 == r8) goto L20;
        if (10 != r8) goto L22;
        r6.put("app_icon", "@".concat(String.valueOf(r7)));     // Catch: Exception -> L17
    L20:
        if (nih.nf().nih() == false) goto L22;
        r6.put("app_icon", qam);     // Catch: Exception -> L17
    L22:
        r4.put("open_app_info", r6);     // Catch: Exception -> L17
        goto L23
    }

    public static JSONObject qam(JSONObject r12, JSONObject r13) {
        if (r13 != null) goto L5;
        return r12;
    L5:
        JSONObject r8 = new JSONObject();
        if (r12 != null) goto L27;
        return r8;
    L27:
        JSONArray r14 = r13.optJSONArray("keys");     // Catch: Exception -> L19
        if (r14 != null) goto L11;
    L24:
        return r12;
    L11:
        if (r14.length() <= 0) goto L24;
        int r9 = 0;
    L15:
        if (r9 >= r14.length()) goto L22;
        String r10 = r14.optString(r9);     // Catch: Exception -> L19
        if (r12.has(r10) == false) goto L21;
        r8.put(r10, r12.opt(r10));     // Catch: Exception -> L19
    L21:
        r9 = r9 + 1;     // Catch: Exception -> L19
        goto L15
    L22:
        r8.put("xSetting", r12.opt("xSetting"));     // Catch: Exception -> L19
        r8.put("xAdInfo", r12.opt("xAdInfo"));     // Catch: Exception -> L19
        r8.put("xAppInfo", r12.opt("xAppInfo"));     // Catch: Exception -> L19
        r8.put("xSize", r12.opt("xSize"));     // Catch: Exception -> L19
        r8.put("dynamic_configs", r12.opt("dynamic_configs"));     // Catch: Exception -> L19
        r8.put("xTemplate", r12.opt("xTemplate"));     // Catch: Exception -> L19
        r8.put("xRestCreatives", r12.opt("xRestCreatives"));     // Catch: Exception -> L19
        r8.put("xRestResponse", r12.opt("xRestResponse"));     // Catch: Exception -> L19
        return r8;
    L19:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAu49T+chhg==", "b+sghQ+9fcK1Xt5Rnw==", "XechgQauXcKNWttcmBSJJl3h", 353);
        return r12;
    }

    private static String qam(as.qam r3) {
        if (r3 != null) goto L4;
        return "";
    L4:
        return r3.qgq();
    }

    public static JSONObject qam(boolean r7, @NonNull as r8) {
        JSONObject r9 = new JSONObject();
        r9.put("button_text", r8.ofy());     // Catch: Exception -> L31
        if (r8.xf() != null) goto L7;
    L12:
        JSONArray r3 = new JSONArray();     // Catch: Exception -> L31
        if (r8.eqf() == null) goto L18;
        int r4 = 0;
    L16:
        if (r4 >= r8.eqf().size()) goto L18;
        qz r5 = r8.eqf().get(r4);     // Catch: Exception -> L31
        JSONObject r6 = new JSONObject();     // Catch: Exception -> L31
        r6.put("height", r5.lej());     // Catch: Exception -> L31
        r6.put("width", r5.nf());     // Catch: Exception -> L31
        r6.put("url", r5.qam());     // Catch: Exception -> L31
        r3.put(r6);     // Catch: Exception -> L31
        r4 = r4 + 1;     // Catch: Exception -> L31
    L18:
        r9.put("image", r3);     // Catch: Exception -> L31
        r9.put("image_mode", r8.sbi());     // Catch: Exception -> L31
        r9.put("interaction_type", r8.ulz());     // Catch: Exception -> L31
        r9.put("interaction_method", r8.rmr());     // Catch: Exception -> L31
        r9.put("is_compliance_template", lej());     // Catch: Exception -> L31
        r9.put("title", r8.ow());     // Catch: Exception -> L31
        r9.put("description", r8.wja());     // Catch: Exception -> L31
        r9.put("source", r8.to());     // Catch: Exception -> L31
        JSONObject r10 = new JSONObject();     // Catch: Exception -> L31
        bb r11 = r8.xb();     // Catch: Exception -> L31
        if (r11 != null) goto L21;
        r11 = new bb();     // Catch: Exception -> L31
    L21:
        r10.put("ceiling_time", r11.sh());     // Catch: Exception -> L31
        r10.put("ceiling_ratio", r11.jdl());     // Catch: Exception -> L31
        r10.put("expand_ratio", r11.wc());     // Catch: Exception -> L31
        r9.put("interaction_params", r10);     // Catch: Exception -> L31
        if (r8.ft() == null) goto L24;
        r9.put("comment_num", r8.ft().jdl());     // Catch: Exception -> L31
        r9.put("score", r8.ft().sh());     // Catch: Exception -> L31
        r9.put(CampaignEx.JSON_KEY_APP_SIZE, r8.ft().wc());     // Catch: Exception -> L31
        r9.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, r8.ft().qgq());     // Catch: Exception -> L31
    L24:
        com.bykv.vk.openvk.qam.qam.qam.lej.nf r12 = r8.qw();     // Catch: Exception -> L31
        if (r12 == null) goto L28;
        JSONObject r13 = r12.C();     // Catch: Exception -> L31
        r13.put("video_duration", r12.I() * ((double) r12.d()));     // Catch: Exception -> L31
        r9.put("video", r13);     // Catch: Exception -> L31
    L28:
        if (r8.mve() == null) goto L30;
        r9.put("dynamic_creative", r8.mve().xi());     // Catch: Exception -> L31
    L30:
        return r9;
    L7:
        if (r8.xf() != null) goto L9;
    L11:
        r9.put("icon", "");     // Catch: Exception -> L31
        goto L12
    L9:
        if (TextUtils.isEmpty(r8.xf().qam()) == true) goto L11;
        r9.put("icon", r8.xf().qam());     // Catch: Exception -> L31
    L31:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAu49T+chhg==", "b+sghQ+9fcK1Xt5Rnw==", "XOs5thG5aNOJXNJ3nx6u", 461);
        return null;
    }

    public static String qam(as r3, String r4) {
        if (r3 != null) goto L5;
        return null;
    L5:
        List<qz> r5 = r3.eqf();
        if (r5 != null) goto L8;
    L19:
        return null;
    L8:
        if (r5.size() <= 0) goto L19;
        Iterator<qz> r6 = r5.iterator();
    L12:
        if (r6.hasNext() == false) goto L19;
        qz r7 = r6.next();
        if (r7 == null) goto L12;
        if (TextUtils.equals(r4, r7.qam()) == false) goto L12;
        return r7.no();
    }
}
