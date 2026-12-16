package org.chromium.base;

import android.util.Printer;
import androidx.annotation.VisibleForTesting;
import com.vungle.ads.internal.protos.Sdk;
import internal.J.N;

/* JADX INFO: loaded from: classes7.dex */
@VisibleForTesting
class zzx implements Printer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f97688a;

    zzx() {
    }

    void a(String r9) {
        Object r3 = EarlyTraceEvent.f97592a;
        if (TraceEvent.l() == true) goto L6;
        return;
    L6:
        if (TraceEvent.m() == false) goto L8;
        String r10 = "Looper.dispatch: EVENT_NAME_FILTERED";
    L27:
        this.f97688a = r10;
        if (TraceEvent.l() == false) goto L31;
        N.M_y76mct(this.f97688a);
        return;
    L31:
        return;
    L8:
        int r4 = r9.indexOf(40, 18);
        if (r4 != (-1)) goto L11;
        int r5 = -1;
    L12:
        String r6 = "";
        if (r5 == (-1)) goto L15;
        String r7 = r9.substring(r4 + 1, r5);
    L16:
        int r8 = r9.indexOf(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 18);
        if (r8 != (-1)) goto L19;
        int r11 = -1;
    L20:
        if (r11 != (-1)) goto L22;
        r11 = r9.length();
    L22:
        if (r8 != (-1)) goto L24;
    L26:
        r10 = "Looper.dispatch: " + r7 + '(' + r6 + ')';
        goto L27
    L24:
        if ((r11 - r8) < 2) goto L26;
        r6 = r9.substring(r8 + 2, r11);
        goto L26
    L19:
        r11 = r9.indexOf(58, r8);
        goto L20
    L15:
        r7 = "";
        goto L16
    L11:
        r5 = r9.indexOf(41, r4);
        goto L12
    }

    void b(String r3) {
        Object r4 = EarlyTraceEvent.f97592a;
        if (TraceEvent.l() == true) goto L6;
    L10:
        this.f97688a = null;
        return;
    L6:
        if (this.f97688a == null) goto L10;
        if (TraceEvent.l() == false) goto L10;
        N.MLJecZJ9();
        goto L10
    }

    @Override // android.util.Printer
    public final void println(String r3) {
        if (r3.startsWith(">") == false) goto L6;
        a(r3);
        return;
    L6:
        b(r3);
    }
}
