package com.bytedance.sdk.openadsdk.utils;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.Pair;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class dvi {
    private static Integer nf;
    private static final Map<String, Pair<? extends Drawable, Integer>> qam = null;

    static {
        qam = new HashMap();
        nf = null;
    }

    public static Drawable qam(Context r3, String r4) {
        return qam(r3, r4, true);
    }

    public static Drawable qam(Context r3, String r4, boolean r5) {
        nf = Integer.valueOf(com.bytedance.sdk.openadsdk.core.xp.sh().dvi());
        "drawable name is: ".concat(String.valueOf(r4));
        Map<String, Pair<? extends Drawable, Integer>> r6 = qam;
        r6.size();
        if (r6.containsKey(r4) == false) goto L8;
        Pair<? extends Drawable, Integer> r7 = r6.get(r4);
        if (r7 == null) goto L8;
        Drawable r8 = (Drawable) r7.first;
        r6.put(r4, new Pair(r8, Integer.valueOf(((Integer) r7.second).intValue() + 1)));
        return r8;
    L8:
        qam();
        return qam(r4, r3, r5);
    }

    private static Drawable qam(String r26, Context r27, boolean r28) {
        r26.getClass();
        switch(r26.hashCode()) {
            case -2137782317: goto L258;
            case -2023672829: goto L254;
            case -2010340681: goto L250;
            case -1888785259: goto L246;
            case -1883903877: goto L242;
            case -1881901373: goto L238;
            case -1818605128: goto L234;
            case -1724866088: goto L230;
            case -1698792361: goto L226;
            case -1500492368: goto L222;
            case -1308443384: goto L218;
            case -1222892514: goto L214;
            case -1163545839: goto L210;
            case -1150582740: goto L206;
            case -1147412691: goto L202;
            case -1107858393: goto L198;
            case -1086629490: goto L194;
            case -876774215: goto L190;
            case -875200849: goto L186;
            case -847552402: goto L182;
            case -561153052: goto L178;
            case -508263579: goto L174;
            case -473198695: goto L170;
            case -404284879: goto L166;
            case -292612462: goto L162;
            case -226695937: goto L158;
            case -154809169: goto L154;
            case -97103333: goto L150;
            case 16094728: goto L146;
            case 27541452: goto L142;
            case 57270120: goto L138;
            case 106179457: goto L134;
            case 242455215: goto L130;
            case 247520514: goto L126;
            case 310787585: goto L122;
            case 314734139: goto L118;
            case 410262782: goto L114;
            case 484030064: goto L110;
            case 494589792: goto L106;
            case 504597563: goto L102;
            case 507305701: goto L98;
            case 708409173: goto L94;
            case 991946046: goto L90;
            case 1054661938: goto L86;
            case 1094767909: goto L82;
            case 1115144587: goto L78;
            case 1193160467: goto L74;
            case 1234814491: goto L70;
            case 1241312517: goto L66;
            case 1360033453: goto L62;
            case 1391934389: goto L58;
            case 1459143575: goto L54;
            case 1473061455: goto L50;
            case 1562327088: goto L46;
            case 1635801742: goto L42;
            case 1733712735: goto L38;
            case 1859118378: goto L34;
            case 1908435428: goto L30;
            case 1967077738: goto L26;
            case 1986221289: goto L22;
            case 1987199879: goto L18;
            case 1995246663: goto L14;
            case 2051103617: goto L10;
            case 2091139328: goto L6;
            default: goto L4;
        };
    L4:
        byte r3 = -1;
    L262:
        switch(r3) {
            case 0: goto L328;
            case 1: goto L327;
            case 2: goto L326;
            case 3: goto L325;
            case 4: goto L324;
            case 5: goto L323;
            case 6: goto L322;
            case 7: goto L321;
            case 8: goto L320;
            case 9: goto L319;
            case 10: goto L318;
            case 11: goto L317;
            case 12: goto L316;
            case 13: goto L315;
            case 14: goto L314;
            case 15: goto L313;
            case 16: goto L312;
            case 17: goto L311;
            case 18: goto L310;
            case 19: goto L309;
            case 20: goto L308;
            case 21: goto L307;
            case 22: goto L306;
            case 23: goto L305;
            case 24: goto L304;
            case 25: goto L303;
            case 26: goto L302;
            case 27: goto L301;
            case 28: goto L300;
            case 29: goto L299;
            case 30: goto L298;
            case 31: goto L297;
            case 32: goto L296;
            case 33: goto L295;
            case 34: goto L294;
            case 35: goto L293;
            case 36: goto L292;
            case 37: goto L291;
            case 38: goto L290;
            case 39: goto L289;
            case 40: goto L288;
            case 41: goto L287;
            case 42: goto L286;
            case 43: goto L285;
            case 44: goto L284;
            case 45: goto L283;
            case 46: goto L282;
            case 47: goto L281;
            case 48: goto L280;
            case 49: goto L279;
            case 50: goto L278;
            case 51: goto L277;
            case 52: goto L276;
            case 53: goto L275;
            case 54: goto L274;
            case 55: goto L273;
            case 56: goto L272;
            case 57: goto L271;
            case 58: goto L270;
            case 59: goto L269;
            case 60: goto L267;
            case 61: goto L266;
            case 62: goto L265;
            case 63: goto L264;
            default: goto L263;
        };
    L263:
        Drawable r4 = null;
    L329:
        if (r28 == false) goto L331;
        qam.put(r26, new Pair(r4, 1));
    L331:
        return r4;
    L264:
        r4 = com.bytedance.sdk.component.utils.ev.lej(r27, "tt_titlebar_close_drawable");
        goto L329
    L265:
        r4 = qam(0, -1, new int[]{yfq.nf(r27, 14.5f)}, null, null, null);
        goto L329
    L266:
        r4 = qam(0, Integer.valueOf(Color.parseColor("#66161823")), new int[]{yfq.nf(r27, 14.0f)}, null, null, null);
        goto L329
    L267:
        RotateDrawable r5 = new RotateDrawable();
        r5.setDrawable(com.bytedance.sdk.component.utils.ev.lej(r27, "tt_normalscreen_loading"));
        r5.setFromDegrees(0.0f);
        r5.setToDegrees(360.0f);
        r5.setPivotX(0.5f);
        r5.setPivotY(0.5f);
        Drawable r6 = r5;
    L268:
        r4 = r6;
        goto L329
    L269:
        r4 = qam(qam(0, Integer.valueOf(Color.parseColor("#FDE6E6E6")), new int[]{yfq.nf(r27, 5.0f), yfq.nf(r27, 5.0f), 0, 0}, null, null, null), qam(0, Integer.valueOf(Color.parseColor("#fdffffff")), new int[]{yfq.nf(r27, 5.0f), yfq.nf(r27, 5.0f), 0, 0}, null, null, null));
        goto L329
    L270:
        Drawable r7 = com.bytedance.sdk.component.utils.ev.lej(r27, "tt_shadow_lefterback_titlebar_press");
        StateListDrawable r8 = qam(r7, com.bytedance.sdk.component.utils.ev.lej(r27, "tt_shadow_lefterback_titlebar"));
        r8.addState(new int[]{-16842910}, r7);
        r4 = r8;
        goto L329
    L271:
        r4 = qam(0, Integer.valueOf(Color.parseColor("#33FFFFFF")), new int[]{yfq.nf(r27, 15.0f)}, null, null, null);
        goto L329
    L272:
        r4 = qam(0, Integer.valueOf(Color.parseColor("#ff007aff")), new int[]{yfq.nf(r27, 18.0f)}, null, null, null);
        goto L329
    L273:
        Drawable r9 = com.bytedance.sdk.component.utils.ev.lej(r27, "tt_lefterbackicon_titlebar_press");
        StateListDrawable r10 = new StateListDrawable();
        r10.addState(new int[0], r9);
        r10.setAutoMirrored(true);
        r6 = r10;
        goto L268
    L274:
        r4 = qam(1, Integer.valueOf(Color.parseColor("#30333333")), null, new int[]{yfq.nf(r27, 28.0f), yfq.nf(r27, 28.0f)}, null, null);
        goto L329
    L275:
        r4 = qam(0, null, new int[]{yfq.nf(r27, 6.0f), 0, 0, yfq.nf(r27, 6.0f)}, null, Integer.valueOf(yfq.nf(r27, 1.5f)), Integer.valueOf(Color.parseColor("#ABACB0")));
        goto L329
    L276:
        r4 = qam(qam(0, Integer.valueOf(Color.parseColor("#0D000000")), new int[]{yfq.nf(r27, 2.0f)}, null, Integer.valueOf(yfq.nf(r27, 1.0f)), Integer.valueOf(Color.parseColor("#1F000000"))), qam(0, -1, new int[]{yfq.nf(r27, 2.0f)}, null, Integer.valueOf(yfq.nf(r27, 1.0f)), Integer.valueOf(Color.parseColor("#1618231F"))));
        goto L329
    L277:
        r4 = qam(0, Integer.valueOf(Color.parseColor("#4A90E2")), new int[]{yfq.nf(r27, 4.0f)}, null, null, null);
        goto L329
    L278:
        r4 = new LayerDrawable(new Drawable[]{qam(0, -1, new int[]{0}, null, null, null), new ClipDrawable(qam(0, Integer.valueOf(Color.parseColor("#1A73E8")), new int[]{0}, null, null, null), 3, 1)});
        goto L329
    L279:
        r4 = qam(1, Integer.valueOf(Color.parseColor("#e0e0e0")), null, null, null, null);
        goto L329
    L280:
        Drawable r11 = com.bytedance.sdk.component.utils.ev.lej(r27, "tt_shadow_lefterback_titlebar_press_withoutnight");
        StateListDrawable r12 = qam(r11, com.bytedance.sdk.component.utils.ev.lej(r27, "tt_shadow_lefterback_titlebar_withoutnight"));
        r12.addState(new int[]{-16842910}, r11);
        r4 = r12;
        goto L329
    L281:
        r4 = qam(0, Integer.valueOf(Color.parseColor("#141A73E8")), new int[]{yfq.nf(r27, 5.0f)}, null, null, null);
        goto L329
    L282:
        r4 = qam(0, null, new int[]{0, yfq.nf(r27, 6.0f), yfq.nf(r27, 6.0f), 0}, null, Integer.valueOf(yfq.nf(r27, 1.5f)), Integer.valueOf(Color.parseColor("#ABACB0")));
        goto L329
    L283:
        r4 = qam(com.bytedance.sdk.component.utils.ev.lej(r27, "tt_titlebar_close_press_for_dark"), com.bytedance.sdk.component.utils.ev.lej(r27, "tt_titlebar_close_for_dark"));
        goto L329
    L284:
        Drawable r13 = com.bytedance.sdk.component.utils.ev.lej(r27, "tt_unmute");
        StateListDrawable r14 = new StateListDrawable();
        r14.addState(new int[0], r13);
        r14.setAutoMirrored(true);
        r6 = r14;
        goto L268
    L285:
        r4 = qam(1, -1, null, new int[]{yfq.nf(r27, 22.0f), yfq.nf(r27, 22.0f)}, Integer.valueOf(yfq.nf(r27, 1.0f)), 0);
        goto L329
    L286:
        GradientDrawable r15 = new GradientDrawable();
        r15.setShape(0);
        r15.setSize(yfq.nf(r27, 258.0f), yfq.nf(r27, 43.0f));
        r15.setCornerRadius(yfq.nf(r27, 22.0f));
        r15.setColors(new int[]{Color.parseColor("#73CBFC"), Color.parseColor("#3F9CF7")});
        r15.setGradientType(0);
        r6 = r15;
        goto L268
    L287:
        r4 = new LayerDrawable(new Drawable[]{qam(0, Integer.valueOf(Color.parseColor("#33007AFF")), null, null, null, null), new ClipDrawable(qam(0, Integer.valueOf(Color.parseColor("#007AFF")), null, null, null, null), 8388611, 1)});
        goto L329
    L288:
        GradientDrawable r16 = new GradientDrawable();
        r16.setShape(0);
        r16.setSize(yfq.nf(r27, 280.0f), yfq.nf(r27, 38.0f));
        r16.setCornerRadius(yfq.nf(r27, 19.0f));
        r16.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        r16.setColors(new int[]{Color.parseColor("#fff02d42"), Color.parseColor("#fffc4b3c")});
        r16.setGradientType(0);
        r16.setUseLevel(true);
        r6 = r16;
        goto L268
    L289:
        r4 = qam(0, null, new int[]{0, yfq.nf(r27, 6.0f), yfq.nf(r27, 6.0f), 0}, null, Integer.valueOf(yfq.nf(r27, 1.5f)), -1);
        goto L329
    L290:
        r4 = qam(qam(0, Integer.valueOf(Color.parseColor("#2582c3")), null, null, null, null), qam(0, Integer.valueOf(Color.parseColor("#2a90d7")), null, null, null, null));
        goto L329
    L291:
        r4 = qam(1, -1, null, new int[]{yfq.nf(r27, 18.0f), yfq.nf(r27, 18.0f)}, Integer.valueOf(yfq.nf(r27, 1.0f)), 0);
        goto L329
    L292:
        r4 = qam(0, Integer.valueOf(Color.parseColor("#ff2f87f8")), new int[]{yfq.nf(r27, 2.0f)}, new int[]{yfq.nf(r27, 98.0f), yfq.nf(r27, 25.0f)}, null, null);
        goto L329
    L293:
        r4 = qam(0, Integer.valueOf(Color.parseColor("#26000000")), new int[]{yfq.nf(r27, 4.0f)}, null, null, null);
        goto L329
    L294:
        GradientDrawable r17 = qam(0, Integer.valueOf(Color.parseColor("#EAEAEA")), new int[]{yfq.nf(r27, 50.0f)}, null, null, null);
        GradientDrawable r18 = new GradientDrawable();
        r18.setShape(0);
        r18.setCornerRadius(yfq.nf(r27, 15.0f));
        r18.setColors(new int[]{Color.parseColor("#1A73E8"), Color.parseColor("#569FFF")});
        r18.setGradientType(0);
        r18.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        r4 = new LayerDrawable(new Drawable[]{r17, new ScaleDrawable(r18, 8388611, 1.0f, -1.0f)});
        goto L329
    L295:
        r4 = qam(0, Integer.valueOf(Color.parseColor("#ff0088ff")), new int[]{yfq.nf(r27, 6.0f)}, null, null, null);
        goto L329
    L296:
        r4 = qam(0, Integer.valueOf(Color.parseColor("#ccffffff")), new int[]{yfq.nf(r27, 18.0f)}, null, null, null);
        goto L329
    L297:
        r4 = qam(0, -1, new int[]{yfq.nf(r27, 4.0f)}, null, Integer.valueOf(yfq.nf(r27, 1.0f)), Integer.valueOf(Color.parseColor("#0F161823")));
        goto L329
    L298:
        r4 = qam(0, Integer.valueOf(Color.parseColor("#fdffffff")), new int[]{yfq.nf(r27, 5.0f), yfq.nf(r27, 5.0f), 0, 0}, null, null, null);
        goto L329
    L299:
        Drawable r19 = com.bytedance.sdk.component.utils.ev.lej(r27, "tt_mute");
        StateListDrawable r20 = new StateListDrawable();
        r20.addState(new int[0], r19);
        r20.setAutoMirrored(true);
        r6 = r20;
        goto L268
    L300:
        r4 = qam(0, null, new int[]{yfq.nf(r27, 6.0f), 0, 0, yfq.nf(r27, 6.0f)}, null, Integer.valueOf(yfq.nf(r27, 1.5f)), -1);
        goto L329
    L301:
        GradientDrawable r21 = new GradientDrawable();
        r21.setShape(0);
        r21.setGradientType(0);
        r21.setColors(new int[]{Color.parseColor("#FF1A1A1A"), Color.parseColor("#00000000")});
        r21.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        r4 = r21;
        goto L329
    L302:
        r4 = qam(1, Integer.valueOf(Color.parseColor("#99333333")), null, new int[]{yfq.nf(r27, 28.0f), yfq.nf(r27, 28.0f)}, null, null);
        goto L329
    L303:
        r4 = qam(0, null, null, null, Integer.valueOf(yfq.nf(r27, 1.5f)), Integer.valueOf(Color.parseColor("#ABACB0")));
        goto L329
    L304:
        r4 = qam(qam(1, -1, null, new int[]{yfq.nf(r27, 18.0f), yfq.nf(r27, 18.0f)}, Integer.valueOf(yfq.nf(r27, 1.0f)), 0), qam(1, -1, null, new int[]{yfq.nf(r27, 18.0f), yfq.nf(r27, 18.0f)}, Integer.valueOf(yfq.nf(r27, 1.0f)), 0));
        goto L329
    L305:
        r6 = new LayerDrawable(new Drawable[]{qam(0, Integer.valueOf(Color.parseColor("#4DFC625C")), new int[]{yfq.nf(r27, 3.0f)}, null, null, null), new ClipDrawable(qam(0, Integer.valueOf(Color.parseColor("#FC625C")), new int[]{yfq.nf(r27, 3.0f)}, null, null, null), 8388611, 1)});
        goto L268
    L306:
        r4 = qam(com.bytedance.sdk.component.utils.ev.lej(r27, "tt_refreshing_video_textpage_pressed"), com.bytedance.sdk.component.utils.ev.lej(r27, "tt_refreshing_video_textpage_normal"));
        goto L329
    L307:
        r4 = qam(com.bytedance.sdk.component.utils.ev.lej(r27, "tt_new_play_video"), com.bytedance.sdk.component.utils.ev.lej(r27, "tt_new_play_video"));
        goto L329
    L308:
        r4 = qam(1, Integer.valueOf(Color.parseColor("#99333333")), null, new int[]{yfq.nf(r27, 28.0f), yfq.nf(r27, 28.0f)}, null, null);
        goto L329
    L309:
        r4 = qam(qam(1, -1, null, new int[]{yfq.nf(r27, 22.0f), yfq.nf(r27, 22.0f)}, Integer.valueOf(yfq.nf(r27, 1.0f)), 0), qam(1, -1, null, new int[]{yfq.nf(r27, 15.0f), yfq.nf(r27, 15.0f)}, Integer.valueOf(yfq.nf(r27, 1.0f)), 0));
        goto L329
    L310:
        r4 = qam(1, Integer.valueOf(Color.parseColor("#99333333")), null, new int[]{yfq.nf(r27, 28.0f), yfq.nf(r27, 28.0f)}, null, null);
        goto L329
    L311:
        r4 = qam(com.bytedance.sdk.component.utils.ev.lej(r27, "tt_close_move_details_pressed"), com.bytedance.sdk.component.utils.ev.lej(r27, "tt_close_move_details_normal"));
        goto L329
    L312:
        r4 = qam(0, -1, new int[]{yfq.nf(r27, 16.0f)}, null, Integer.valueOf(yfq.nf(r27, 0.8f)), -1);
        goto L329
    L313:
        r4 = qam(0, null, null, null, Integer.valueOf(yfq.nf(r27, 1.5f)), -1);
        goto L329
    L314:
        r4 = qam(0, -1, new int[]{yfq.nf(r27, 6.0f)}, null, Integer.valueOf(yfq.nf(r27, 0.8f)), -1);
        goto L329
    L315:
        r4 = qam(1, -1, null, new int[]{yfq.nf(r27, 18.0f), yfq.nf(r27, 18.0f)}, null, null);
        goto L329
    L316:
        r4 = qam(qam(0, Integer.valueOf(Color.parseColor("#FDE6E6E6")), new int[]{0, 0, yfq.nf(r27, 5.0f), yfq.nf(r27, 5.0f)}, null, null, null), qam(0, Integer.valueOf(Color.parseColor("#fdffffff")), new int[]{0, 0, yfq.nf(r27, 5.0f), yfq.nf(r27, 5.0f)}, null, null, null));
        goto L329
    L317:
        r4 = qam(0, Integer.valueOf(Color.parseColor("#00000000")), new int[]{yfq.nf(r27, 30.0f)}, null, Integer.valueOf(yfq.nf(r27, 1.0f)), -1);
        goto L329
    L318:
        r4 = qam(0, -1, new int[]{yfq.nf(r27, 12.0f), yfq.nf(r27, 12.0f), 0, 0}, null, null, null);
        goto L329
    L319:
        r4 = qam(qam(0, Integer.valueOf(Color.parseColor("#33f32830")), new int[]{yfq.nf(r27, 4.0f)}, null, null, null), qam(0, Integer.valueOf(Color.parseColor("#f32830")), new int[]{yfq.nf(r27, 4.0f)}, null, null, null));
        goto L329
    L320:
        r4 = qam(com.bytedance.sdk.component.utils.ev.lej(r27, "tt_new_pause_video_press"), com.bytedance.sdk.component.utils.ev.lej(r27, "tt_new_pause_video"));
        goto L329
    L321:
        r4 = qam(1, -1, null, new int[]{yfq.nf(r27, 15.0f), yfq.nf(r27, 15.0f)}, Integer.valueOf(yfq.nf(r27, 1.0f)), 0);
        goto L329
    L322:
        r4 = com.bytedance.sdk.component.utils.ev.lej(r27, "tt_lefterbackicon_titlebar");
        goto L329
    L323:
        r4 = qam(qam(0, Integer.valueOf(Color.parseColor("#2a90d7")), new int[]{yfq.nf(r27, 6.0f)}, null, Integer.valueOf(yfq.nf(r27, 1.0f)), Integer.valueOf(Color.parseColor("#7f2a90d7"))), qam(0, Integer.valueOf(Color.parseColor("#2a90d7")), new int[]{yfq.nf(r27, 6.0f)}, null, Integer.valueOf(yfq.nf(r27, 1.0f)), Integer.valueOf(Color.parseColor("#2a90d7"))));
        goto L329
    L324:
        r4 = qam(qam(0, Integer.valueOf(Color.parseColor("#FDE6E6E6")), null, null, null, null), qam(0, Integer.valueOf(Color.parseColor("#fdffffff")), null, null, null, null));
        goto L329
    L325:
        r6 = new LayerDrawable(new Drawable[]{qam(0, Integer.valueOf(Color.parseColor("#A5FFFFFF")), new int[]{yfq.nf(r27, 1.5f)}, new int[]{-1, yfq.nf(r27, 1.0f)}, null, null), new ClipDrawable(qam(0, -1, new int[]{yfq.nf(r27, 1.5f)}, new int[]{-1, yfq.nf(r27, 1.0f)}, null, null), 8388611, 1), new ClipDrawable(qam(0, Integer.valueOf(Color.parseColor("#fff85959")), new int[]{yfq.nf(r27, 1.5f)}, new int[]{-1, yfq.nf(r27, 1.0f)}, null, null), 8388611, 1)});
        goto L268
    L326:
        r4 = qam(com.bytedance.sdk.component.utils.ev.lej(r27, "tt_white_lefterbackicon_titlebar_press"), com.bytedance.sdk.component.utils.ev.lej(r27, "tt_white_lefterbackicon_titlebar"));
        goto L329
    L327:
        r4 = qam(0, -1, new int[]{yfq.nf(r27, 8.0f)}, null, null, null);
        goto L329
    L328:
        r4 = qam(com.bytedance.sdk.component.utils.ev.lej(r27, "tt_lefterbackicon_titlebar_press_for_dark"), com.bytedance.sdk.component.utils.ev.lej(r27, "tt_lefterbackicon_titlebar_for_dark"));
        goto L329
    L6:
        if (r26.equals("tt_titlebar_close_seletor") == false) goto L332;
        r3 = 63;
        goto L262
    L332:
        r3 = -1;
        goto L262
    L10:
        if (r26.equals("tt_privacy_webview_bg") == false) goto L333;
        r3 = 62;
        goto L262
    L333:
        r3 = -1;
        goto L262
    L14:
        if (r26.equals("tt_ad_skip_btn_bg2") == false) goto L334;
        r3 = 61;
        goto L262
    L334:
        r3 = -1;
        goto L262
    L18:
        if (r26.equals("tt_video_loading_progress_bar") == false) goto L335;
        r3 = 60;
        goto L262
    L335:
        r3 = -1;
        goto L262
    L22:
        if (r26.equals("tt_dislike_top_seletor") == false) goto L336;
        r3 = 59;
        goto L262
    L336:
        r3 = -1;
        goto L262
    L26:
        if (r26.equals("tt_shadow_btn_back") == false) goto L337;
        r3 = 58;
        goto L262
    L337:
        r3 = -1;
        goto L262
    L30:
        if (r26.equals("tt_ad_loading_rect") == false) goto L338;
        r3 = 57;
        goto L262
    L338:
        r3 = -1;
        goto L262
    L34:
        if (r26.equals("tt_reward_video_download_btn_bg") == false) goto L339;
        r3 = 56;
        goto L262
    L339:
        r3 = -1;
        goto L262
    L38:
        if (r26.equals("tt_lefterbackicon_titlebar_press_wrapper") == false) goto L340;
        r3 = 55;
        goto L262
    L340:
        r3 = -1;
        goto L262
    L42:
        if (r26.equals("tt_pangle_ad_close_btn_bg") == false) goto L341;
        r3 = 54;
        goto L262
    L341:
        r3 = -1;
        goto L262
    L46:
        if (r26.equals("tt_ad_landing_loading_three_left") == false) goto L342;
        r3 = 53;
        goto L262
    L342:
        r3 = -1;
        goto L262
    L50:
        if (r26.equals("tt_ad_report_info_button_bg") == false) goto L343;
        r3 = 52;
        goto L262
    L343:
        r3 = -1;
        goto L262
    L54:
        if (r26.equals("tt_download_corner_bg") == false) goto L344;
        r3 = 51;
        goto L262
    L344:
        r3 = -1;
        goto L262
    L58:
        if (r26.equals("tt_browser_progress_style") == false) goto L345;
        r3 = 50;
        goto L262
    L345:
        r3 = -1;
        goto L262
    L62:
        if (r26.equals("tt_circle_solid_mian") == false) goto L346;
        r3 = 49;
        goto L262
    L346:
        r3 = -1;
        goto L262
    L66:
        if (r26.equals("tt_shadow_btn_back_withoutnight") == false) goto L347;
        r3 = 48;
        goto L262
    L347:
        r3 = -1;
        goto L262
    L70:
        if (r26.equals("tt_landingpage_loading_text_rect") == false) goto L348;
        r3 = 47;
        goto L262
    L348:
        r3 = -1;
        goto L262
    L74:
        if (r26.equals("tt_ad_landing_loading_three_right") == false) goto L349;
        r3 = 46;
        goto L262
    L349:
        r3 = -1;
        goto L262
    L78:
        if (r26.equals("tt_titlebar_close_seletor_for_dark") == false) goto L350;
        r3 = 45;
        goto L262
    L350:
        r3 = -1;
        goto L262
    L82:
        if (r26.equals("tt_unmute_wrapper") == false) goto L351;
        r3 = 44;
        goto L262
    L351:
        r3 = -1;
        goto L262
    L86:
        if (r26.equals("tt_seek_thumb_press") == false) goto L352;
        r3 = 43;
        goto L262
    L352:
        r3 = -1;
        goto L262
    L90:
        if (r26.equals("tt_privacy_btn_bg") == false) goto L353;
        r3 = 42;
        goto L262
    L353:
        r3 = -1;
        goto L262
    L94:
        if (r26.equals("tt_privacy_progress_style") == false) goto L354;
        r3 = 41;
        goto L262
    L354:
        r3 = -1;
        goto L262
    L98:
        if (r26.equals("tt_pangle_btn_bg") == false) goto L355;
        r3 = 40;
        goto L262
    L355:
        r3 = -1;
        goto L262
    L102:
        if (r26.equals("tt_ad_loading_three_right") == false) goto L356;
        r3 = 39;
        goto L262
    L356:
        r3 = -1;
        goto L262
    L106:
        if (r26.equals("tt_browser_download_selector") == false) goto L357;
        r3 = 38;
        goto L262
    L357:
        r3 = -1;
        goto L262
    L110:
        if (r26.equals("tt_seek_thumb_fullscreen_press") == false) goto L358;
        r3 = 37;
        goto L262
    L358:
        r3 = -1;
        goto L262
    L114:
        if (r26.equals("tt_pangle_banner_btn_bg") == false) goto L359;
        r3 = 36;
        goto L262
    L359:
        r3 = -1;
        goto L262
    L118:
        if (r26.equals("tt_detail_video_btn_bg") == false) goto L360;
        r3 = 35;
        goto L262
    L360:
        r3 = -1;
        goto L262
    L122:
        if (r26.equals("tt_full_reward_loading_progress_style") == false) goto L361;
        r3 = 34;
        goto L262
    L361:
        r3 = -1;
        goto L262
    L126:
        if (r26.equals("tt_reward_full_video_backup_btn_bg") == false) goto L362;
        r3 = 33;
        goto L262
    L362:
        r3 = -1;
        goto L262
    L130:
        if (r26.equals("tt_reward_full_new_bar_bg") == false) goto L363;
        r3 = 32;
        goto L262
    L363:
        r3 = -1;
        goto L262
    L134:
        if (r26.equals("tt_comment_tv") == false) goto L364;
        r3 = 31;
        goto L262
    L364:
        r3 = -1;
        goto L262
    L138:
        if (r26.equals("tt_dislike_top_bg") == false) goto L365;
        r3 = 30;
        goto L262
    L365:
        r3 = -1;
        goto L262
    L142:
        if (r26.equals("tt_mute_wrapper") == false) goto L366;
        r3 = 29;
        goto L262
    L366:
        r3 = -1;
        goto L262
    L146:
        if (r26.equals("tt_ad_loading_three_left") == false) goto L367;
        r3 = 28;
        goto L262
    L367:
        r3 = -1;
        goto L262
    L150:
        if (r26.equals("tt_video_black_desc_gradient") == false) goto L368;
        r3 = 27;
        goto L262
    L368:
        r3 = -1;
        goto L262
    L154:
        if (r26.equals("tt_pangle_ad_mute_btn_bg") == false) goto L369;
        r3 = 26;
        goto L262
    L369:
        r3 = -1;
        goto L262
    L158:
        if (r26.equals("tt_ad_landing_loading_three_mid") == false) goto L370;
        r3 = 25;
        goto L262
    L370:
        r3 = -1;
        goto L262
    L162:
        if (r26.equals("tt_seek_thumb_fullscreen_selector") == false) goto L371;
        r3 = 24;
        goto L262
    L371:
        r3 = -1;
        goto L262
    L166:
        if (r26.equals("tt_playable_progress_style") == false) goto L372;
        r3 = 23;
        goto L262
    L372:
        r3 = -1;
        goto L262
    L170:
        if (r26.equals("tt_refreshing_video_textpage") == false) goto L373;
        r3 = 22;
        goto L262
    L373:
        r3 = -1;
        goto L262
    L174:
        if (r26.equals("tt_play_movebar_textpage") == false) goto L374;
        r3 = 21;
        goto L262
    L374:
        r3 = -1;
        goto L262
    L178:
        if (r26.equals("tt_reward_countdown_bg") == false) goto L375;
        r3 = 20;
        goto L262
    L375:
        r3 = -1;
        goto L262
    L182:
        if (r26.equals("tt_seek_thumb") == false) goto L376;
        r3 = 19;
        goto L262
    L376:
        r3 = -1;
        goto L262
    L186:
        if (r26.equals("tt_mute_btn_bg") == false) goto L377;
        r3 = 18;
        goto L262
    L377:
        r3 = -1;
        goto L262
    L190:
        if (r26.equals("tt_close_move_detail") == false) goto L378;
        r3 = 17;
        goto L262
    L378:
        r3 = -1;
        goto L262
    L194:
        if (r26.equals("tt_custom_dialog_bg_new") == false) goto L379;
        r3 = 16;
        goto L262
    L379:
        r3 = -1;
        goto L262
    L198:
        if (r26.equals("tt_ad_loading_three_mid") == false) goto L380;
        r3 = 15;
        goto L262
    L380:
        r3 = -1;
        goto L262
    L202:
        if (r26.equals("tt_custom_dialog_bg") == false) goto L381;
        r3 = 14;
        goto L262
    L381:
        r3 = -1;
        goto L262
    L206:
        if (r26.equals("tt_seek_thumb_fullscreen") == false) goto L382;
        r3 = 13;
        goto L262
    L382:
        r3 = -1;
        goto L262
    L210:
        if (r26.equals("tt_dislike_bottom_seletor") == false) goto L383;
        r3 = 12;
        goto L262
    L383:
        r3 = -1;
        goto L262
    L214:
        if (r26.equals("tt_playable_btn_bk") == false) goto L384;
        r3 = 11;
        goto L262
    L384:
        r3 = -1;
        goto L262
    L218:
        if (r26.equals("tt_ad_report_info_bg") == false) goto L385;
        r3 = 10;
        goto L262
    L385:
        r3 = -1;
        goto L262
    L222:
        if (r26.equals("tt_backup_btn_1") == false) goto L386;
        r3 = 9;
        goto L262
    L386:
        r3 = -1;
        goto L262
    L226:
        if (r26.equals("tt_stop_movebar_textpage") == false) goto L387;
        r3 = 8;
        goto L262
    L387:
        r3 = -1;
        goto L262
    L230:
        if (r26.equals("tt_seek_thumb_normal") == false) goto L388;
        r3 = 7;
        goto L262
    L388:
        r3 = -1;
        goto L262
    L234:
        if (r26.equals("tt_leftbackicon_selector") == false) goto L389;
        r3 = 6;
        goto L262
    L389:
        r3 = -1;
        goto L262
    L238:
        if (r26.equals("tt_ad_cover_btn_begin_bg") == false) goto L390;
        r3 = 5;
        goto L262
    L390:
        r3 = -1;
        goto L262
    L242:
        if (r26.equals("tt_dislike_middle_seletor") == false) goto L391;
        r3 = 4;
        goto L262
    L391:
        r3 = -1;
        goto L262
    L246:
        if (r26.equals("tt_seek_progress") == false) goto L392;
        r3 = 3;
        goto L262
    L392:
        r3 = -1;
        goto L262
    L250:
        if (r26.equals("tt_leftbackbutton_titlebar_photo_preview") == false) goto L393;
        r3 = 2;
        goto L262
    L393:
        r3 = -1;
        goto L262
    L254:
        if (r26.equals("tt_dislike_dialog_bg") == false) goto L394;
        r3 = 1;
        goto L262
    L394:
        r3 = -1;
        goto L262
    L258:
        if (r26.equals("tt_leftbackicon_selector_for_dark") == false) goto L395;
        r3 = 0;
        goto L262
    L395:
        r3 = -1;
        goto L262
    }

    private static void qam() {
        Map<String, Pair<? extends Drawable, Integer>> r3 = qam;
        if (r3.size() >= nf.intValue()) goto L5;
        return;
    L5:
        Iterator<Map.Entry<String, Pair<? extends Drawable, Integer>>> r4 = r3.entrySet().iterator();
        String r5 = null;
        int r6 = Integer.MAX_VALUE;
    L7:
        if (r4.hasNext() == false) goto L13;
        Map.Entry<String, Pair<? extends Drawable, Integer>> r7 = r4.next();
        if (((Integer) r7.getValue().second).intValue() >= r6) goto L7;
        r5 = r7.getKey();
        r6 = ((Integer) r7.getValue().second).intValue();
        if (r6 != 1) goto L7;
    L13:
        qam.remove(r5);
    }

    private static GradientDrawable qam(int r16, Integer r17, int[] r18, int[] r19, Integer r20, Integer r21) {
        GradientDrawable r3 = new GradientDrawable();
        r3.setShape(r16);
        if (r17 == null) goto L6;
        r3.setColor(r17.intValue());
    L6:
        if (r18 == null) goto L8;
        int r4 = r18.length;
    L10:
        if (r4 != 1) goto L13;
        r3.setCornerRadius(r18[0]);
    L15:
        if (r19 != null) goto L17;
    L19:
        if (r20 == null) goto L22;
        if (r21 == null) goto L22;
        r3.setStroke(r20.intValue(), r21.intValue());
    L22:
        return r3;
    L17:
        if (r19.length != 2) goto L19;
        r3.setSize(r19[0], r19[1]);
        goto L19
    L13:
        if (r4 != 4) goto L15;
        int r5 = r18[0];
        int r9 = r18[1];
        int r11 = r18[2];
        int r6 = r18[3];
        r3.setCornerRadii(new float[]{r5, r5, r9, r9, r11, r11, r6, r6});
        goto L15
    L8:
        r4 = 0;
        goto L10
    }

    private static StateListDrawable qam(Drawable r3, Drawable r4) {
        StateListDrawable r5 = new StateListDrawable();
        if (r3 == null) goto L5;
        r5.addState(new int[]{R.attr.state_pressed}, r3);
    L5:
        if (r4 == null) goto L7;
        r5.addState(new int[0], r4);
    L7:
        return r5;
    }

    public static Drawable qam(Context r3, int r4) {
        return qam(r3, Color.parseColor("#1A73E8"), r4);
    }

    public static Drawable qam(Context r3, int r4, int r5) {
        GradientDrawable r6 = new GradientDrawable();
        r6.setColor(r4);
        r6.setCornerRadius(yfq.nf(r3, r5));
        return r6;
    }
}
