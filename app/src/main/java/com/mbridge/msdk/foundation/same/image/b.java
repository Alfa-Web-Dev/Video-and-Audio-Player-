package com.mbridge.msdk.foundation.same.image;

import android.content.Context;
import android.graphics.Bitmap;
import com.mbridge.msdk.foundation.tools.v0;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f53827a;

    protected b(Context r3) {
    }

    public void a() {
    }

    public void b() {
    }

    public boolean c(String r3) {
        if (v0.k(r3) == false) goto L7;
        return false;
    L7:
        return d.a().d(r3);
    }

    public void a(String r3) {
    }

    public Bitmap b(String r3) {
        if (v0.k(r3) == false) goto L7;
        return null;
    L7:
        return d.a().c(r3);
    }

    public static b a(Context r3) {
        if (f53827a != null) goto L6;
        f53827a = new b(r3);
    L6:
        return f53827a;
    }

    public void a(String r3, c r4) {
        d.a().b(r3, null, r4);
    }
}
