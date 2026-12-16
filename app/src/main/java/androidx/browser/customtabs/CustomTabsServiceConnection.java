package androidx.browser.customtabs;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.support.customtabs.ICustomTabsService;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public abstract class CustomTabsServiceConnection implements ServiceConnection {
    private Context mApplicationContext;

    public CustomTabsServiceConnection() {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    Context getApplicationContext() {
        return this.mApplicationContext;
    }

    public abstract void onCustomTabsServiceConnected(ComponentName r3, CustomTabsClient r4);

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(final ComponentName r3, IBinder r4) {
        if (this.mApplicationContext == null) goto L7;
        final ICustomTabsService r5 = ICustomTabsService.Stub.asInterface(r4);
        final Context r6 = this.mApplicationContext;
        onCustomTabsServiceConnected(r3, new AnonymousClass1(this, r5, r3, r6));
        return;
    L7:
        throw new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    void setApplicationContext(Context r3) {
        this.mApplicationContext = r3;
    }
}
