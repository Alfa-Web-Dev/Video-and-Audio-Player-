package com.inmobi.media;

import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoWcdma;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class N2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f47093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f47094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47095c;

    public N2() {
    }

    public static String a(String r3, int r4, int r5, int r6) {
        Intrinsics.h(r3, "mcc");
        return r3 + "#" + r4 + "#" + r5 + "#" + r6;
    }

    public N2(CellInfo r9, String r10, String r11, int r12) {
        Intrinsics.h(r10, "mcc");
        Intrinsics.h(r11, "mnc");
        if ((r9 instanceof CellInfoGsm) == false) goto L7;
        this.f47095c = r12;
        CellInfoGsm r13 = (CellInfoGsm) r9;
        this.f47094b = r13.getCellSignalStrength().getDbm();
        CellIdentityGsm r14 = r13.getCellIdentity();
        Intrinsics.g(r14, "getCellIdentity(...)");
        this.f47093a = a(r10, r11, r14.getLac(), r14.getCid(), -1, Integer.MAX_VALUE);
        return;
    L7:
        if ((r9 instanceof CellInfoCdma) == false) goto L11;
        this.f47095c = r12;
        CellInfoCdma r15 = (CellInfoCdma) r9;
        this.f47094b = r15.getCellSignalStrength().getDbm();
        CellIdentityCdma r16 = r15.getCellIdentity();
        Intrinsics.g(r16, "getCellIdentity(...)");
        this.f47093a = a(r10, r16.getSystemId(), r16.getNetworkId(), r16.getBasestationId());
        return;
    L11:
        if ((r9 instanceof CellInfoWcdma) == false) goto L14;
        this.f47095c = r12;
        CellInfoWcdma r17 = (CellInfoWcdma) r9;
        this.f47094b = r17.getCellSignalStrength().getDbm();
        CellIdentityWcdma r18 = r17.getCellIdentity();
        Intrinsics.g(r18, "getCellIdentity(...)");
        this.f47093a = a(r10, r11, r18.getLac(), r18.getCid(), r18.getPsc(), Integer.MAX_VALUE);
        return;
    }

    public static String a(String r3, String r4, int r5, int r6, int r7, int r8) {
        Intrinsics.h(r3, "mcc");
        Intrinsics.h(r4, "mnc");
        Object r9 = "";
        if (r7 != (-1)) goto L5;
        Object r10 = "";
    L7:
        if (r8 == Integer.MAX_VALUE) goto L11;
        r9 = Integer.valueOf(r8);
    L11:
        return r3 + "#" + r4 + "#" + r5 + "#" + r6 + "#" + r10 + "#" + r9;
    L5:
        r10 = Integer.valueOf(r7);
        goto L7
    }

    public final JSONObject a() {
        JSONObject r3 = new JSONObject();
        r3.put("id", this.f47093a);     // Catch: JSONException -> L8
        int r4 = this.f47094b;     // Catch: JSONException -> L8
        if (r4 == Integer.MAX_VALUE) goto L6;
        r3.put("ss", r4);     // Catch: JSONException -> L8
    L6:
        r3.put("nt", this.f47095c);     // Catch: JSONException -> L8
    L7:
        return r3;
    }
}
