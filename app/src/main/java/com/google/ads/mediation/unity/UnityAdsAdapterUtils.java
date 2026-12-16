package com.google.ads.mediation.unity;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.rtb.RtbSignalData;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.metadata.MetaData;
import com.unity3d.services.banners.BannerErrorCode;
import com.unity3d.services.banners.BannerErrorInfo;
import com.unity3d.services.banners.UnityBannerSize;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class UnityAdsAdapterUtils {

    /* JADX INFO: renamed from: com.google.ads.mediation.unity.UnityAdsAdapterUtils$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f32687a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f32688b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f32689c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final /* synthetic */ int[] f32690d = null;

        static {
            int[] r3 = new int[UnityAds.UnityAdsShowError.values().length];
            f32690d = r3;
            r3[UnityAds.UnityAdsShowError.NOT_INITIALIZED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L31
        L73:
            f32690d[UnityAds.UnityAdsShowError.NOT_READY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L32
        L57:
            f32690d[UnityAds.UnityAdsShowError.VIDEO_PLAYER_ERROR.ordinal()] = 3;     // Catch: NoSuchFieldError -> L33
        L71:
            f32690d[UnityAds.UnityAdsShowError.INVALID_ARGUMENT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L34
        L77:
            f32690d[UnityAds.UnityAdsShowError.NO_CONNECTION.ordinal()] = 5;     // Catch: NoSuchFieldError -> L35
        L59:
            f32690d[UnityAds.UnityAdsShowError.ALREADY_SHOWING.ordinal()] = 6;     // Catch: NoSuchFieldError -> L36
        L65:
            f32690d[UnityAds.UnityAdsShowError.INTERNAL_ERROR.ordinal()] = 7;     // Catch: NoSuchFieldError -> L37
        L87:
            f32690d[UnityAds.UnityAdsShowError.TIMEOUT.ordinal()] = 8;     // Catch: NoSuchFieldError -> L38
        L15:
            int[] r5 = new int[UnityAds.UnityAdsLoadError.values().length];
            f32689c = r5;
            r5[UnityAds.UnityAdsLoadError.INITIALIZE_FAILED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L39
        L83:
            f32689c[UnityAds.UnityAdsLoadError.INTERNAL_ERROR.ordinal()] = 2;     // Catch: NoSuchFieldError -> L40
        L85:
            f32689c[UnityAds.UnityAdsLoadError.INVALID_ARGUMENT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L41
        L55:
            f32689c[UnityAds.UnityAdsLoadError.NO_FILL.ordinal()] = 4;     // Catch: NoSuchFieldError -> L42
        L81:
            f32689c[UnityAds.UnityAdsLoadError.TIMEOUT.ordinal()] = 5;     // Catch: NoSuchFieldError -> L43
        L21:
            int[] r4 = new int[UnityAds.UnityAdsInitializationError.values().length];
            f32688b = r4;
            r4[UnityAds.UnityAdsInitializationError.INTERNAL_ERROR.ordinal()] = 1;     // Catch: NoSuchFieldError -> L44
        L63:
            f32688b[UnityAds.UnityAdsInitializationError.INVALID_ARGUMENT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L45
        L75:
            f32688b[UnityAds.UnityAdsInitializationError.AD_BLOCKER_DETECTED.ordinal()] = 3;     // Catch: NoSuchFieldError -> L46
        L25:
            int[] r6 = new int[BannerErrorCode.values().length];
            f32687a = r6;
            r6[BannerErrorCode.UNKNOWN.ordinal()] = 1;     // Catch: NoSuchFieldError -> L47
        L79:
            f32687a[BannerErrorCode.NATIVE_ERROR.ordinal()] = 2;     // Catch: NoSuchFieldError -> L48
        L89:
            f32687a[BannerErrorCode.WEBVIEW_ERROR.ordinal()] = 3;     // Catch: NoSuchFieldError -> L49
        L51:
            f32687a[BannerErrorCode.NO_FILL.ordinal()] = 4;     // Catch: NoSuchFieldError -> L50
            return;
        }
    }

    public static final enum AdEvent extends Enum<AdEvent> {
        public static final AdEvent CLICKED = null;
        public static final AdEvent CLOSED = null;
        public static final AdEvent IMPRESSION = null;
        public static final AdEvent LEFT_APPLICATION = null;
        public static final AdEvent LOADED = null;
        public static final AdEvent OPENED = null;
        public static final AdEvent REWARD = null;
        public static final AdEvent VIDEO_COMPLETE = null;
        public static final AdEvent VIDEO_START = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final /* synthetic */ AdEvent[] f32691a = null;

        static {
            LOADED = new AdEvent("LOADED", 0);
            OPENED = new AdEvent("OPENED", 1);
            CLICKED = new AdEvent("CLICKED", 2);
            CLOSED = new AdEvent("CLOSED", 3);
            LEFT_APPLICATION = new AdEvent("LEFT_APPLICATION", 4);
            IMPRESSION = new AdEvent("IMPRESSION", 5);
            VIDEO_START = new AdEvent("VIDEO_START", 6);
            REWARD = new AdEvent("REWARD", 7);
            VIDEO_COMPLETE = new AdEvent("VIDEO_COMPLETE", 8);
            f32691a = d();
        }

        private AdEvent(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ AdEvent[] d() {
            return new AdEvent[]{LOADED, OPENED, CLICKED, CLOSED, LEFT_APPLICATION, IMPRESSION, VIDEO_START, REWARD, VIDEO_COMPLETE};
        }

        public static AdEvent valueOf(String r3) {
            return (AdEvent) Enum.valueOf(AdEvent.class, r3);
        }

        public static AdEvent[] values() {
            return (AdEvent[]) f32691a.clone();
        }
    }

    public static final enum ConsentResult extends Enum<ConsentResult> {
        public static final ConsentResult FALSE = null;
        public static final ConsentResult TRUE = null;
        public static final ConsentResult UNKNOWN = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final /* synthetic */ ConsentResult[] f32692a = null;

        static {
            UNKNOWN = new ConsentResult("UNKNOWN", 0);
            TRUE = new ConsentResult("TRUE", 1);
            FALSE = new ConsentResult("FALSE", 2);
            f32692a = d();
        }

        private ConsentResult(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ ConsentResult[] d() {
            return new ConsentResult[]{UNKNOWN, TRUE, FALSE};
        }

        public static ConsentResult valueOf(String r3) {
            return (ConsentResult) Enum.valueOf(ConsentResult.class, r3);
        }

        public static ConsentResult[] values() {
            return (ConsentResult[]) f32692a.clone();
        }
    }

    static AdError a(int r3, String r4) {
        return new AdError(r3, r4, "com.unity3d.ads");
    }

    public static boolean areValidIds(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L10;
        return true;
    L10:
        return false;
    }

    static AdError b(UnityAds.UnityAdsInitializationError r3, String r4) {
        return a(f(r3), r4);
    }

    static AdError c(UnityAds.UnityAdsLoadError r3, String r4) {
        return a(g(r3), r4);
    }

    static AdError d(UnityAds.UnityAdsShowError r3, String r4) {
        return a(h(r3), r4);
    }

    static AdFormat e(RtbSignalData r3) {
        Iterator<MediationConfiguration> r4 = r3.getConfigurations().iterator();
        if (r4.hasNext() == true) goto L5;
        return null;
    L5:
        return r4.next().getFormat();
    }

    static int f(UnityAds.UnityAdsInitializationError r3) {
        int r4 = AnonymousClass1.f32688b[r3.ordinal()];
        if (r4 != 1) goto L5;
        return 301;
    L5:
        if (r4 != 2) goto L7;
        return 302;
    L7:
        if (r4 == 3) goto L10;
        return 300;
    L10:
        return 303;
    }

    static int g(UnityAds.UnityAdsLoadError r3) {
        int r4 = AnonymousClass1.f32689c[r3.ordinal()];
        if (r4 != 1) goto L5;
        return 401;
    L5:
        if (r4 != 2) goto L7;
        return 402;
    L7:
        if (r4 != 3) goto L9;
        return 403;
    L9:
        if (r4 != 4) goto L11;
        return 404;
    L11:
        if (r4 == 5) goto L14;
        return 400;
    L14:
        return 405;
    }

    @Nullable
    public static UnityBannerSize getUnityBannerSize(@NonNull Context r3, @NonNull AdSize r4, boolean r5, MediationUtilsWrapper r6) {
        ArrayList r7 = new ArrayList();
        r7.add(AdSize.BANNER);
        r7.add(AdSize.LEADERBOARD);
        AdSize r8 = r6.findClosestSize(r3, r4, r7);
        if (r8 != null) goto L5;
        if (r5 == true) goto L8;
        return null;
    L8:
        return new UnityBannerSize(r4.getWidth(), r4.getHeight());
    L5:
        return new UnityBannerSize(r8.getWidth(), r8.getHeight());
    }

    static int h(UnityAds.UnityAdsShowError r3) {
        switch(AnonymousClass1.f32690d[r3.ordinal()]) {
            case 1: goto L20;
            case 2: goto L18;
            case 3: goto L16;
            case 4: goto L14;
            case 5: goto L12;
            case 6: goto L10;
            case 7: goto L8;
            case 8: goto L6;
            default: goto L4;
        };
    L4:
        return 500;
    L6:
        return TypedValues.PositionType.TYPE_CURVE_FIT;
    L8:
        return 507;
    L10:
        return 506;
    L12:
        return 505;
    L14:
        return 504;
    L16:
        return 503;
    L18:
        return 502;
    L20:
        return 501;
    }

    static int i(BannerErrorInfo r3) {
        int r4 = AnonymousClass1.f32687a[r3.errorCode.ordinal()];
        if (r4 != 1) goto L5;
        return 201;
    L5:
        if (r4 != 2) goto L7;
        return 202;
    L7:
        if (r4 != 3) goto L9;
        return 203;
    L9:
        if (r4 == 4) goto L12;
        return 200;
    L12:
        return 204;
    }

    static ConsentResult j(Context r7, int r8) {
        String r3 = "";
        SharedPreferences r9 = PreferenceManager.getDefaultSharedPreferences(r7);
        int r4 = -1;
        r4 = r9.getInt("IABTCF_gdprApplies", -1);     // Catch: ClassCastException -> L5
    L8:
        if (r4 != 1) goto L10;
        r3 = r9.getString("IABTCF_AddtlConsent", "");     // Catch: ClassCastException -> L13
    L16:
        if (TextUtils.isEmpty(r3) == true) goto L18;
        String r10 = String.valueOf(r8);
        String[] r11 = r3.split("~");
        int r5 = Integer.parseInt(r11[0]);     // Catch: Exception -> L58
        if (r5 != 1) goto L37;
        String r6 = UnityMediationAdapter.TAG;
        Log.w(r6, "The IABTCF_AddtlConsent string uses version 1 of Google’s Additional Consent spec. Version 1 does not report vendors to whom the user denied consent. To detect vendors that the user denied consent, upgrade to a CMP that supports version 2 of Google's Additional Consent technical specification.");
        if (r11.length != 1) goto L28;
        return ConsentResult.UNKNOWN;
    L28:
        if (r11.length == 2) goto L30;
        Log.w(r6, String.format("Could not parse the IABTCF_AddtlConsent string: \"%s\". String had more parts than expected. Did your CMP write IABTCF_AddtlConsent correctly?", new Object[]{r3}));
        return ConsentResult.UNKNOWN;
    L30:
        if (Arrays.asList(r11[1].split("\\.")).contains(r10) == false) goto L34;
        return ConsentResult.TRUE;
    L34:
        return ConsentResult.UNKNOWN;
    L37:
        if (r5 >= 2) goto L39;
        String r12 = String.format("Could not parse the IABTCF_AddtlConsent string: \"%s\". Spec version was unexpected. Did your CMP write IABTCF_AddtlConsent correctly?", new Object[]{r3});
        Log.w(UnityMediationAdapter.TAG, r12);
        return ConsentResult.UNKNOWN;
    L39:
        if (r11.length >= 3) goto L42;
        String r13 = String.format("Could not parse the IABTCF_AddtlConsent string: \"%s\". String had less parts than expected. Did your CMP write IABTCF_AddtlConsent correctly?", new Object[]{r3});
        Log.w(UnityMediationAdapter.TAG, r13);
        return ConsentResult.UNKNOWN;
    L42:
        String[] r14 = r11[2].split("\\.");
        if (r14[0].equals("dv") == true) goto L47;
        String r15 = String.format("Could not parse the IABTCF_AddtlConsent string: \"%s\". Expected disclosed vendors part to have the string \"dv.\". Did your CMP write IABTCF_AddtlConsent correctly?", new Object[]{r3});
        Log.w(UnityMediationAdapter.TAG, r15);
        return ConsentResult.UNKNOWN;
    L47:
        if (Arrays.asList(r11[1].split("\\.")).contains(r10) == false) goto L51;
        return ConsentResult.TRUE;
    L51:
        if (Arrays.asList(r14).contains(r10) == false) goto L55;
        return ConsentResult.FALSE;
    L55:
        return ConsentResult.UNKNOWN;
    L58:
        e = move-exception;
        Log.w(UnityMediationAdapter.TAG, "Could not parse the IABTCF_AddtlConsent spec version. Did your CMP write it correctly?", e);
        return ConsentResult.UNKNOWN;
    L18:
        return ConsentResult.UNKNOWN;
    L13:
        e = move-exception;
        Log.w(UnityMediationAdapter.TAG, "Could not parse IABTCF_AddtlConsent as a string. Did your CMP write it correctly?", e);
        goto L16
    L10:
        return ConsentResult.UNKNOWN;
    L5:
        e = move-exception;
        Log.w(UnityMediationAdapter.TAG, "Could not parse IABTCF_gdprApplies as an integer. Did your CMP write it correctly?", e);
        goto L8
    }

    private static boolean k(RequestConfiguration r3) {
        int r4 = r3.getTagForChildDirectedTreatment();
        int r5 = r3.getTagForUnderAgeOfConsent();
        if (r4 == 1) goto L8;
        if (r5 == 1) goto L10;
        if (r4 == 0) goto L7;
        if (r5 == 0) goto L7;
        return false;
    L7:
        return true;
    L10:
        return false;
    L8:
        return false;
    }

    public static void setUnityAdsPrivacy(RequestConfiguration r3, MetaData r4) {
        if (k(r3) == false) goto L5;
        r4.set("user.nonbehavioral", Boolean.FALSE);
    L6:
        r4.commit();
        return;
    L5:
        r4.set("user.nonbehavioral", Boolean.TRUE);
        goto L6
    }
}
