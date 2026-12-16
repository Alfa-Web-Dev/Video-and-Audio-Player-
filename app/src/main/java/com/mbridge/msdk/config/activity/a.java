package com.mbridge.msdk.config.activity;

import android.content.Intent;
import android.view.ViewGroup;
import com.mbridge.msdk.config.component.common.util.c;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f51797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.config.activity.lifecycle.a f51798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ViewGroup f51799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f51800d;

    public a(MBRewardVideoActivity r3, ViewGroup r4) {
        this.f51797a = "ActivityPresenter";
        this.f51799c = r4;
        a(r3);
        if (r3 != null) goto L5;
    L7:
        a("onCreate");
        return;
    L5:
        if (r3.getIntent() == null) goto L7;
        this.f51798b = (com.mbridge.msdk.config.activity.lifecycle.a) r3.getIntent().getSerializableExtra("lifecycleCallbackByActivity");
        int r5 = r3.getIntent().getIntExtra("156", 1);
        this.f51800d = r5;
        r3.setRequestedOrientation(r5);
        goto L7
    }

    public void a(String r3) {
        if (this.f51798b != null) goto L5;
        return;
    L5:
        r3.getClass();
        byte r4 = -1;
        switch(r3.hashCode()) {
            case -1401315045: goto L33;
            case -1340212393: goto L29;
            case -1336895037: goto L25;
            case -1111243300: goto L21;
            case -1012956543: goto L17;
            case 1046116283: goto L13;
            case 1463983852: goto L9;
            default: goto L36;
        };
    L36:
        switch(r4) {
            case 0: goto L44;
            case 1: goto L43;
            case 2: goto L42;
            case 3: goto L41;
            case 4: goto L40;
            case 5: goto L39;
            case 6: goto L38;
            default: goto L45;
        };
    L38:
        this.f51798b.b();
        goto L45
    L39:
        this.f51798b.a(this.f51799c);
        goto L45
    L40:
        this.f51798b.a();
        goto L45
    L41:
        this.f51798b.c();
        goto L45
    L42:
        this.f51798b.onStart();
        goto L45
    L43:
        this.f51798b.e();
        goto L45
    L44:
        this.f51798b.f();
    L45:
        q0.b("ActivityPresenter", "life " + r3);
        return;
    L9:
        if (r3.equals("onResume") == false) goto L36;
        r4 = 6;
        goto L36
    L13:
        if (r3.equals("onCreate") == false) goto L36;
        r4 = 5;
        goto L36
    L17:
        if (r3.equals("onStop") == false) goto L36;
        r4 = 4;
        goto L36
    L21:
        if (r3.equals("onBackPressed") == false) goto L36;
        r4 = 3;
        goto L36
    L25:
        if (r3.equals("onStart") == false) goto L36;
        r4 = 2;
        goto L36
    L29:
        if (r3.equals("onPause") == false) goto L36;
        r4 = 1;
        goto L36
    L33:
        if (r3.equals("onDestroy") == false) goto L36;
        r4 = 0;
        goto L36
    }

    private void a(MBRewardVideoActivity r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (r8.isFinishing() == false) goto L6;
        return;
    L6:
        if (r8.getIntent() == null) goto L34;
        Intent r3 = r8.getIntent();
        if (r3.getIntExtra("154", 0) != 1) goto L35;
        int r4 = r8.getIntent().getIntExtra("157", 0);     // Catch: Exception -> L16
        int r5 = r8.getIntent().getIntExtra("158", 0);     // Catch: Exception -> L16
        int r6 = v0.g(r8);     // Catch: Exception -> L16
        int r7 = v0.f(r8);     // Catch: Exception -> L16
        if (r3.getIntExtra("155", 0) != 0) goto L18;
        int r9 = c.a(r8);     // Catch: Exception -> L16
        if (r9 <= 0) goto L18;
        r7 = r7 - r9;     // Catch: Exception -> L16
    L18:
        if (r4 <= 0) goto L21;
        if (r5 <= 0) goto L21;
        int r10 = v0.a(r8, r4);     // Catch: Exception -> L16
        int r11 = v0.a(r8, r5);     // Catch: Exception -> L16
    L22:
        int r12 = Math.min(r10, r6);     // Catch: Exception -> L16
        int r13 = Math.min(r11, r7);     // Catch: Exception -> L16
        ViewGroup.LayoutParams r14 = this.f51799c.getLayoutParams();     // Catch: Exception -> L16
        if (r14 != null) goto L25;
        r14 = new ViewGroup.LayoutParams(r12, r13);     // Catch: Exception -> L16
    L26:
        this.f51799c.setLayoutParams(r14);     // Catch: Exception -> L16
        this.f51799c.setX((r6 - r12) / 2.0f);     // Catch: Exception -> L16
        this.f51799c.setY((r7 - r13) / 2.0f);     // Catch: Exception -> L16
        return;
    L25:
        r14.width = r12;     // Catch: Exception -> L16
        r14.height = r13;     // Catch: Exception -> L16
    L21:
        r10 = r6;
        r11 = r7;
    L16:
        e = move-exception;
        q0.b("ActivityPresenter", e.getMessage());
        return;
    L35:
        return;
    }
}
