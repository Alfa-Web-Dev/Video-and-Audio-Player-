package com.apm.insight.j;

import android.os.Handler;
import android.text.TextUtils;
import com.apm.insight.e;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends a {
    c(Handler r3) {
        super(r3, 15000);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (e.c().b() == false) goto L5;
        return;
    L5:
        String r3 = e.a().d();
        if (TextUtils.isEmpty(r3) == false) goto L8;
    L12:
        a(b());
        com.apm.insight.a.a("[DeviceIdTask] did is null, continue check.");
        return;
    L8:
        if ("0".equals(r3) == true) goto L12;
        e.c().a(r3);
        com.apm.insight.a.a("[DeviceIdTask] did is ready.");
    }
}
