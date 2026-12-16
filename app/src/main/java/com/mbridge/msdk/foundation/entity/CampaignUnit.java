package com.mbridge.msdk.foundation.entity;

import android.content.Context;
import android.os.Build;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.system.NoProGuard;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class CampaignUnit extends b implements Serializable, NoProGuard {
    private static final String TAG = "CampaignUnit";

    public CampaignUnit() {
    }

    @Override // com.mbridge.msdk.foundation.entity.b
    public String assembCParams() {
        StringBuffer r3 = this.cParams;
        if (r3 != null) goto L5;
    L22:
        String r4 = com.mbridge.msdk.foundation.tools.g.d();     // Catch: Throwable -> L12
        Context r5 = com.mbridge.msdk.foundation.controller.c.n().d();     // Catch: Throwable -> L12
        String r6 = m0.r(r5);     // Catch: Throwable -> L12
        String r7 = m0.q(r5);     // Catch: Throwable -> L12
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == false) goto L14;
        String r8 = String.valueOf(m0.s(r5));     // Catch: Throwable -> L12
        String r9 = m0.n(r5) + "x" + m0.m(r5);     // Catch: Throwable -> L12
    L15:
        StringBuffer r10 = this.cParams;     // Catch: Throwable -> L12
        r10.append(getAdType());     // Catch: Throwable -> L12
        r10.append("|");     // Catch: Throwable -> L12
        r10.append(nullToEmpty("1"));     // Catch: Throwable -> L12
        r10.append("|");     // Catch: Throwable -> L12
        r10.append(nullToEmpty(Build.VERSION.RELEASE));     // Catch: Throwable -> L12
        r10.append("|");     // Catch: Throwable -> L12
        r10.append(nullToEmpty(MBConfiguration.SDK_VERSION));     // Catch: Throwable -> L12
        r10.append("|");     // Catch: Throwable -> L12
        r10.append(nullToEmpty(m0.o()));     // Catch: Throwable -> L12
        r10.append("|");     // Catch: Throwable -> L12
        r10.append(nullToEmpty(r9));     // Catch: Throwable -> L12
        r10.append("|");     // Catch: Throwable -> L12
        r10.append(nullToEmpty(Integer.valueOf(m0.G(com.mbridge.msdk.foundation.controller.c.n().d()))));     // Catch: Throwable -> L12
        r10.append("|");     // Catch: Throwable -> L12
        r10.append(nullToEmpty(m0.p(com.mbridge.msdk.foundation.controller.c.n().d())));     // Catch: Throwable -> L12
        r10.append("|");     // Catch: Throwable -> L12
        r10.append(nullToEmpty(r8));     // Catch: Throwable -> L12
        r10.append("|");     // Catch: Throwable -> L12
        r10.append(nullToEmpty(r7));     // Catch: Throwable -> L12
        r10.append(nullToEmpty(r6));     // Catch: Throwable -> L12
        r10.append("|");     // Catch: Throwable -> L12
        r10.append("|");     // Catch: Throwable -> L12
        r10.append("|");     // Catch: Throwable -> L12
        r10.append("|");     // Catch: Throwable -> L12
        r10.append(nullToEmpty(r4));     // Catch: Throwable -> L12
        r10.append("|");     // Catch: Throwable -> L12
        r10.append(nullToEmpty(""));     // Catch: Throwable -> L12
        r10.append("|");     // Catch: Throwable -> L12
        r10.append(nullToEmpty(m0.t()));     // Catch: Throwable -> L12
        r10.append("|");     // Catch: Throwable -> L12
        r10.append(nullToEmpty(""));     // Catch: Throwable -> L12
        r10.append("|");     // Catch: Throwable -> L12
        r10.append("");     // Catch: Throwable -> L12
        r10.append("|");     // Catch: Throwable -> L12
        r10.append(nullToEmpty(""));     // Catch: Throwable -> L12
        r10.append("|");     // Catch: Throwable -> L12
        r10.append(nullToEmpty(com.mbridge.msdk.foundation.same.a.V + "," + com.mbridge.msdk.foundation.same.a.f53763g));     // Catch: Throwable -> L12
        r10.append("|");     // Catch: Throwable -> L12
        r10.append(m0.j());     // Catch: Throwable -> L12
        r10.append("|");     // Catch: Throwable -> L12
        this.cParams = r10;     // Catch: Throwable -> L12
    L21:
        return this.cParams.toString();
    L14:
        r9 = "";
        r8 = r9;
    L12:
        th = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L21;
        q0.b(TAG, th.getMessage(), th);
        goto L21
    L5:
        if (r3.length() <= 0) goto L22;
        return this.cParams.toString();
    }
}
