package com.mbridge.msdk.config.dynamic.binddata.wrapper;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class d implements b<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f52724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f52725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f52726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f52727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AtomicBoolean f52728e;

    public d(String r3, String r4, View r5, int r6) {
        this.f52728e = new AtomicBoolean(false);
        this.f52726c = r5;
        this.f52724a = r3;
        this.f52725b = r4;
        this.f52727d = r6;
    }

    private boolean b(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return false;
    L6:
        if (r3.startsWith("mbridge_") == false) goto L12;
        return false;
    L12:
        com.mbridge.msdk.config.dynamic.utils.c.valueOf(r3);     // Catch: IllegalArgumentException -> L11
        return true;
    L11:
        return false;
    }

    public View a() {
        return this.f52726c;
    }

    @Override // com.mbridge.msdk.config.dynamic.binddata.wrapper.b
    public void a(String r3, Object r4) {
        if (b(this.f52724a) == false) goto L6;
        a(String.valueOf(r4));
        return;
    L6:
        b(r3, r4);
    }

    private void b(String r3, Object r4) {
        KeyEvent.Callback r5 = this.f52726c;
        if ((r5 instanceof com.mbridge.msdk.config.dynamic.baseview.inter.a) == false) goto L6;
        ((com.mbridge.msdk.config.dynamic.baseview.inter.a) r5).updateBindData(r3, r4);
        return;
    }

    private void a(String r4) {
        if (this.f52728e.get() == true) goto L14;
        View r3 = this.f52726c;
        if (r3 == null) goto L15;
        com.mbridge.msdk.config.dynamic.utils.a.a(r3, this.f52724a, this.f52725b, r4);     // Catch: Exception -> L9
        return;
    L9:
        e = move-exception;
        q0.b("ViewObserverImpl", e.getMessage());
        return;
    L15:
        return;
    }
}
