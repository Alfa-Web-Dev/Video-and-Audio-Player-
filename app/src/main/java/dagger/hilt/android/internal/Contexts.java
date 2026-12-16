package dagger.hilt.android.internal;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: loaded from: classes6.dex */
public final class Contexts {
    public static Application a(Context r3) {
        if ((r3 instanceof Application) == true) goto L5;
        Context r4 = r3;
    L8:
        if ((r4 instanceof ContextWrapper) == false) goto L14;
        r4 = ((ContextWrapper) r4).getBaseContext();
        if ((r4 instanceof Application) == false) goto L8;
        return (Application) r4;
    L14:
        throw new IllegalStateException("Could not find an Application in the given context: " + r3);
    L5:
        return (Application) r3;
    }
}
