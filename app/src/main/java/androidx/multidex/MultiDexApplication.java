package androidx.multidex;

import android.app.Application;
import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class MultiDexApplication extends Application {
    public MultiDexApplication() {
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context r3) {
        super.attachBaseContext(r3);
        MultiDex.install(this);
    }
}
