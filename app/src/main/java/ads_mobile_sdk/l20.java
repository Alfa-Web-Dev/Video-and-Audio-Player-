package ads_mobile_sdk;

import com.google.ads.mediation.inmobi.InMobiNetworkKeys;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class l20 extends ys {
    public l20(bz0 r3) {
        Intrinsics.h(r3, "flagValueProvider");
        super(r3);
    }

    public static JsonObject b(String r3, f50 r4) {
        JsonObject r5 = new JsonObject();
        r5.addProperty("bk", r3);
        r5.addProperty("sk", r3);
        r5.addProperty("type", Integer.valueOf(r4.f4342a));
        return r5;
    }

    public final String d1() {
        JsonArray r3 = new JsonArray();
        f50 r4 = f50.f4338b;
        JsonObject r5 = new JsonObject();
        r5.addProperty("consent_key", "gad_has_consent_for_cookies");
        r5.addProperty("consent_value_match", "0");
        r5.addProperty("consent_value_type", 1);
        r3.add(r5);
        JsonObject r6 = new JsonObject();
        r6.addProperty("consent_key", "IABTCF_gdprApplies");
        r6.addProperty("consent_value_match", "1");
        r6.addProperty("consent_value_type", 1);
        r3.add(r6);
        Unit r7 = Unit.f86163a;
        String r8 = r3.toString();
        Intrinsics.g(r8, "toString(...)");
        Intrinsics.h("gads:full_consent_check_map", "key");
        Intrinsics.h(r8, "defaultValue");
        return (String) a("gads:full_consent_check_map", r8, ys.f19318o);
    }

    public final String e1() {
        JsonArray r3 = new JsonArray();
        f50 r4 = f50.f4338b;
        r3.add(b("IABTCF_AddtlConsent", r4));
        r3.add(b("IABConsent_CMPPresent", f50.f4340d));
        f50 r5 = f50.f4339c;
        r3.add(b("IABTCF_CmpSdkID", r5));
        r3.add(b("IABConsent_ConsentString", r4));
        r3.add(b("IABTCF_gdprApplies", r5));
        r3.add(b("IABGPP_HDR_GppString", r4));
        r3.add(b("IABGPP_GppSID", r4));
        r3.add(b("gad_has_consent_for_cookies", r5));
        r3.add(b("IABConsent_ParsedPurposeConsents", r4));
        r3.add(b("personalized_ad_status", r4));
        r3.add(b("IABTCF_PolicyVersion", r5));
        r3.add(b(InMobiNetworkKeys.IAB_US_PRIVACY_STRING, r4));
        r3.add(b("IABTCF_PurposeConsents", r4));
        r3.add(b("gad_rdp", r5));
        r3.add(b("IABConsent_SubjectToGDPR", r4));
        r3.add(b(AndroidTcfDataSource.TCF_TCSTRING_KEY, r4));
        r3.add(b("IABConsent_ParsedVendorConsents", r4));
        r3.add(b("UMP_cmss", r5));
        r3.add(b("UMP_eids", r4));
        Unit r6 = Unit.f86163a;
        String r7 = r3.toString();
        Intrinsics.g(r7, "toString(...)");
        Intrinsics.h("gads:sp:json_string", "key");
        Intrinsics.h(r7, "defaultValue");
        return (String) a("gads:sp:json_string", r7, ys.f19318o);
    }
}
