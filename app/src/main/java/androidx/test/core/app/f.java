package androidx.test.core.app;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class f {
    public static /* bridge */ /* synthetic */ Activity a(Instrumentation r3, Intent r4, Bundle r5) {
        return r3.startActivitySync(r4, r5);
    }
}
