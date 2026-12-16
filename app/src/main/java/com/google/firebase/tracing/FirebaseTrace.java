package com.google.firebase.tracing;

import android.os.Trace;

/* JADX INFO: loaded from: classes4.dex */
public final class FirebaseTrace {
    public static void a() {
        Trace.endSection();
    }

    public static void b(String r3) {
        Trace.beginSection(r3);
    }
}
