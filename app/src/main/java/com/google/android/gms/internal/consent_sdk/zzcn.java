package com.google.android.gms.internal.consent_sdk;

import android.util.JsonReader;
import androidx.annotation.Nullable;
import com.facebook.internal.AnalyticsEvents;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcn {

    @Nullable
    public String zza;

    @Nullable
    public String zzb;

    @Nullable
    public String zzc;
    public List zzd;
    public List zze;

    @Nullable
    public String zzf;
    public int zzg;
    public int zzh;

    public zzcn() {
        this.zzg = 1;
        List r3 = Collections.EMPTY_LIST;
        this.zzd = r3;
        this.zze = r3;
        this.zzh = 1;
    }

    public static zzcn zza(JsonReader r8) throws IOException {
        zzcn r3 = new zzcn();
        r8.beginObject();
    L4:
        if (r8.hasNext() == false) goto L118;
        String r4 = r8.nextName();
        int r5 = 3;
        switch(r4.hashCode()) {
            case -2001388947: goto L86;
            case -1938755376: goto L83;
            case -1851537225: goto L80;
            case -1734348803: goto L77;
            case -1324537865: goto L58;
            case -1161803523: goto L19;
            case -986806987: goto L12;
            case -790907624: goto L9;
            default: goto L117;
        };
    L12:
        if (r4.equals("request_info_keys") == false) goto L117;
        r3.zzd = new ArrayList();
        r8.beginArray();
    L15:
        if (r8.hasNext() == false) goto L17;
        r3.zzd.add(r8.nextString());
        goto L15
    L17:
        r8.endArray();
        goto L4
    L19:
        if (r4.equals("actions") == false) goto L117;
        r3.zze = new ArrayList();
        r8.beginArray();
    L22:
        if (r8.hasNext() == false) goto L56;
        zzcm r6 = new zzcm();
        r8.beginObject();
    L25:
        if (r8.hasNext() == false) goto L55;
        String r7 = r8.nextName();
        int r9 = r7.hashCode();
        if (r9 != (-2105551094)) goto L29;
        if (r7.equals("args_json") == false) goto L54;
        r6.zza = r8.nextString();
    L54:
        r8.skipValue();
        goto L25
    L29:
        if (r9 != 1583758243) goto L54;
        if (r7.equals("action_type") == false) goto L54;
        String r10 = r8.nextString();
        int r11 = r10.hashCode();
        if (r11 == 64208429) goto L46;
        if (r11 == 82862015) goto L43;
        if (r11 != 1856333582) goto L50;
        if (r10.equals("UNKNOWN_ACTION_TYPE") == false) goto L50;
        int r12 = 1;
    L48:
        r6.zzb = r12;
    L50:
        throw new IOException("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.Action.ActionTypefrom: ".concat(r10));
    L43:
        if (r10.equals("WRITE") == false) goto L50;
        r12 = 2;
        goto L48
    L46:
        if (r10.equals("CLEAR") == false) goto L50;
        r12 = 3;
        goto L48
    L55:
        r8.endObject();
        r3.zze.add(r6);
        goto L22
    L56:
        r8.endArray();
        goto L4
    L58:
        if (r4.equals("privacy_options_required") == false) goto L117;
        String r13 = r8.nextString();
        int r14 = r13.hashCode();
        if (r14 == (-1888946261)) goto L72;
        if (r14 == 389487519) goto L69;
        if (r14 != 433141802) goto L75;
        if (r13.equals("UNKNOWN") == false) goto L75;
        r5 = 1;
    L73:
        r3.zzh = r5;
    L75:
        throw new IOException("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.PrivacyOptionsRequirementStatusfrom: ".concat(r13));
    L69:
        if (r13.equals("REQUIRED") == false) goto L75;
        r5 = 2;
        goto L73
    L72:
        if (r13.equals("NOT_REQUIRED") == false) goto L75;
    L77:
        if (r4.equals("client_side_pingback_url") == false) goto L117;
        r3.zzf = r8.nextString();
        goto L4
    L80:
        if (r4.equals("consent_form_base_url") == false) goto L117;
        r3.zzb = r8.nextString();
        goto L4
    L83:
        if (r4.equals(AnalyticsEvents.PARAMETER_SHARE_ERROR_MESSAGE) == false) goto L117;
        r3.zzc = r8.nextString();
        goto L4
    L86:
        if (r4.equals("consent_signal") == false) goto L117;
        String r15 = r8.nextString();
        switch(r15.hashCode()) {
            case -2058725357: goto L112;
            case -1969035850: goto L109;
            case -1263695752: goto L106;
            case -954325659: goto L103;
            case -918677260: goto L100;
            case 429411856: goto L97;
            case 467888915: goto L94;
            case 1725474845: goto L91;
            default: goto L116;
        };
    L91:
        if (r15.equals("CONSENT_SIGNAL_NOT_REQUIRED") == false) goto L116;
        r5 = 6;
    L114:
        r3.zzg = r5;
        goto L4
    L94:
        if (r15.equals("CONSENT_SIGNAL_PERSONALIZED_ADS") == false) goto L116;
        r5 = 2;
        goto L114
    L97:
        if (r15.equals("CONSENT_SIGNAL_SUFFICIENT") == false) goto L116;
        r5 = 4;
        goto L114
    L100:
        if (r15.equals("CONSENT_SIGNAL_PUBLISHER_MISCONFIGURATION") == false) goto L116;
        r5 = 8;
        goto L114
    L103:
        if (r15.equals("CONSENT_SIGNAL_NON_PERSONALIZED_ADS") == false) goto L116;
    L106:
        if (r15.equals("CONSENT_SIGNAL_UNKNOWN") == false) goto L116;
        r5 = 1;
        goto L114
    L109:
        if (r15.equals("CONSENT_SIGNAL_ERROR") == false) goto L116;
        r5 = 7;
        goto L114
    L112:
        if (r15.equals("CONSENT_SIGNAL_COLLECT_CONSENT") == false) goto L116;
        r5 = 5;
    L116:
        throw new IOException("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.ConsentSignalfrom: ".concat(r15));
    L117:
        r8.skipValue();
        goto L4
    L9:
        if (r4.equals("consent_form_payload") == false) goto L117;
        r3.zza = r8.nextString();
        goto L4
    L118:
        r8.endObject();
        return r3;
    }
}
