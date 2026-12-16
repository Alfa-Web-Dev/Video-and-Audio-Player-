package com.mbridge.msdk.config.dynamic;

import android.view.View;
import android.view.ViewGroup;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public a() {
    }

    private View a() {
        return null;
    }

    public View a(String r3, ViewGroup r4, com.mbridge.msdk.config.dynamic.binddata.wrapper.a r5) {
        if (new File(r3).exists() == false) goto L9;
        View r6 = c.a().a(r3, r4, r5);
        if (r6 == null) goto L8;
        return r6;
    L8:
        return a();
    L9:
        return null;
    }
}
