package com.inmobi.media;

import com.facebook.internal.AnalyticsEvents;
import com.inmobi.unification.sdk.model.initialization.TimeoutConfigurations;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.mc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC3086mc {
    public static C3111nc a(TimeoutConfigurations.MediationConfig r9, String r10, String r11, String r12) {
        Intrinsics.h(r9, "mediationConfig");
        Intrinsics.h(r10, "placementType");
        Intrinsics.h(r11, "adTypes");
        if (r10.equals("AB") == false) goto L29;
        TimeoutConfigurations.ABConfig r13 = r9.getABConfig();
        int r14 = r11.hashCode();
        if (r14 == (-1396342996)) goto L23;
        if (r14 == (-1052618729)) goto L19;
        if (r14 == 104431) goto L15;
        if (r14 == 93166550) goto L11;
    L24:
        TimeoutConfigurations.AdABConfig r15 = r13.getBanner();
    L27:
        return new C3111nc(a(r12, r15.getRetryInterval()), a(r12, r15.getMaxRetries()), a(r12, r15.getLoadTimeout()), null, 24);
    L11:
        if (r11.equals("audio") == false) goto L24;
        r15 = r13.getAudio();
        goto L27
    L15:
        if (r11.equals("int") == false) goto L24;
        r15 = r13.getInterstitial();
        goto L27
    L19:
        if (r11.equals(AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE) == false) goto L24;
        r15 = r13.getNative();
        goto L27
    L23:
        if (r11.equals("banner") == false) goto L24;
        r15 = r13.getBanner();
        goto L27
    L29:
        if (r10.equals("Preload") == false) goto L54;
        TimeoutConfigurations.PreloadConfig r16 = r9.getPreloadConfig();
        int r17 = r11.hashCode();
        if (r17 == (-1396342996)) goto L49;
        if (r17 == (-1052618729)) goto L45;
        if (r17 == 104431) goto L41;
        if (r17 == 93166550) goto L37;
    L50:
        TimeoutConfigurations.AdPreloadConfig r18 = r16.getBanner();
    L53:
        return new C3111nc(a(r12, r18.getRetryInterval()), a(r12, r18.getMaxRetries()), a(r12, r18.getLoadTimeout()), Integer.valueOf(a(r12, r18.getMuttTimeout())), Integer.valueOf(a(r12, r18.getPreloadTimeout())));
    L37:
        if (r11.equals("audio") == false) goto L50;
        r18 = r16.getAudio();
        goto L53
    L41:
        if (r11.equals("int") == false) goto L50;
        r18 = r16.getInterstitial();
        goto L53
    L45:
        if (r11.equals(AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE) == false) goto L50;
        r18 = r16.getNative();
        goto L53
    L49:
        if (r11.equals("banner") == false) goto L50;
        r18 = r16.getBanner();
        goto L53
    L54:
        TimeoutConfigurations.NonABConfig r19 = r9.getNonABConfig();
        int r110 = r11.hashCode();
        if (r110 == (-1396342996)) goto L73;
        if (r110 == (-1052618729)) goto L69;
        if (r110 == 104431) goto L65;
        if (r110 == 93166550) goto L61;
    L74:
        TimeoutConfigurations.AdNonABConfig r20 = r19.getBanner();
    L77:
        return new C3111nc(a(r12, r20.getRetryInterval()), a(r12, r20.getMaxRetries()), a(r12, r20.getLoadTimeout()), Integer.valueOf(a(r12, r20.getMuttTimeout())), 16);
    L61:
        if (r11.equals("audio") == false) goto L74;
        r20 = r19.getAudio();
        goto L77
    L65:
        if (r11.equals("int") == false) goto L74;
        r20 = r19.getInterstitial();
        goto L77
    L69:
        if (r11.equals(AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE) == false) goto L74;
        r20 = r19.getNative();
        goto L77
    L73:
        if (r11.equals("banner") == false) goto L74;
        r20 = r19.getBanner();
        goto L77
    }

    public static int a(String r3, JSONObject r4) {
        if (r3 == null) goto L8;
        if (r4.has(r3) == false) goto L8;
        return r4.getInt(r3);
    L8:
        return r4.optInt("default", 0);
    }
}
