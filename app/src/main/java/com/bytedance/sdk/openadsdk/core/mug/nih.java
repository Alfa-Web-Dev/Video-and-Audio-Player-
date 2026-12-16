package com.bytedance.sdk.openadsdk.core.mug;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.vungle.ads.internal.protos.Sdk;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashSet;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class nih {
    private final String lej;
    private final URL nf;
    private final String qam;
    private final String sh;

    private nih(String r3, String r4, String r5, String r6) throws MalformedURLException {
        this.qam = r4;
        this.nf = new URL(r3);
        this.lej = r5;
        this.sh = r6;
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof nih) == true) goto L8;
        return false;
    L8:
        nih r5 = (nih) r4;
        if (qam(this.qam, r5.qam) == true) goto L12;
        return false;
    L12:
        if (qam(this.nf, r5.nf) == true) goto L15;
        return false;
    L15:
        if (qam(this.lej, r5.lej) == true) goto L18;
        return false;
    L18:
        return qam(this.sh, r5.sh);
    }

    public int hashCode() {
        String r3 = this.qam;
        int r4 = 0;
        if (r3 == null) goto L5;
        int r5 = r3.hashCode();
    L6:
        int r6 = ((r5 * 31) + this.nf.hashCode()) * 31;
        String r7 = this.lej;
        if (r7 == null) goto L9;
        int r8 = r7.hashCode();
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.sh;
        if (r10 == null) goto L14;
        r4 = r10.hashCode();
    L14:
        return r9 + r4;
    L9:
        r8 = 0;
        goto L10
    L5:
        r5 = 0;
        goto L6
    }

    public URL lej() {
        return this.nf;
    }

    public String nf() {
        return this.lej;
    }

    public String qam() {
        return this.qam;
    }

    private boolean qam(Object r3, Object r4) {
        return Objects.equals(r3, r4);
    }

    public static nih qam(String r3, String r4, String r5, String r6) {
        if (TextUtils.isEmpty(r3) == false) goto L10;
        return null;
    L10:
        return new nih(r3, r4, r5, r6);
    L7:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGFw==", "becoggK+YMuJXs5riR+kJ0k=", "WPwolBe5X8KOTthP", Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
        return null;
    }

    public static nih qam(JSONObject r5) {
        String r3 = r5.optString("apiFramework");     // Catch: Throwable -> L10
        String r4 = r5.optString("javascriptResourceUrl");     // Catch: Throwable -> L10
        if (CampaignEx.KEY_OMID.equalsIgnoreCase(r3) == true) goto L6;
    L12:
        return null;
    L6:
        if (TextUtils.isEmpty(r4) == true) goto L12;
        return new nih(r4, r5.optString("vendorKey"), r5.optString("verificationParameters"), r5.optString("verificationNotExecuted"));
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGFw==", "becoggK+YMuJXs5riR+kJ0k=", "WPwolBe5X8KOTthPqgOvJXH9Ips=", 135);
        return null;
    }

    public static HashSet<nih> qam(JSONArray r5) {
        HashSet<nih> r3 = new HashSet();
        if (r5 == null) goto L12;
        int r4 = 0;
    L15:
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGFw==", "becoggK+YMuJXs5riR+kJ0k=", "WPwolBe5X8KOTthPvxS0DknhIL8Qs2c=", 149);
        return r3;
    L7:
        if (r4 >= r5.length()) goto L12;
        r3.add(qam(r5.getJSONObject(r4)));     // Catch: Throwable -> L10
        r4 = r4 + 1;
    L12:
        return r3;
    }
}
