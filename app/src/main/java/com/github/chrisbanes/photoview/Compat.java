package com.github.chrisbanes.photoview;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
class Compat {
    public static void a(View r3, Runnable r4) {
        b(r3, r4);
    }

    private static void b(View r3, Runnable r4) {
        r3.postOnAnimation(r4);
    }
}
