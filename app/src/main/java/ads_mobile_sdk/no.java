package ads_mobile_sdk;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class no implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public mo f11092c;

    public no() {
    }

    public void a(boolean r3) {
    }

    public boolean b() {
        return false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity r3, Bundle r4) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity r3) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity r3) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity r3) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity r3, Bundle r4) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity r3) {
        if (this.f11091b == true) goto L10;
        this.f11091b = true;
        if (this.f11090a == false) goto L11;
        a(true);
        mo r4 = this.f11092c;
        if (r4 == null) goto L12;
        r4.a(true);
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity r3) {
        boolean r4 = a();
        if (this.f11091b == r4) goto L10;
        this.f11091b = r4;
        if (this.f11090a == false) goto L11;
        a(r4);
        mo r5 = this.f11092c;
        if (r5 == null) goto L12;
        r5.a(r4);
        return;
    L12:
        return;
    L11:
        return;
    }

    public final void a(Context r3) {
        if ((r3 instanceof Application) == false) goto L6;
        ((Application) r3).registerActivityLifecycleCallbacks(this);
        return;
    }

    public final boolean a() {
        ActivityManager.RunningAppProcessInfo r3 = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(r3);
        if (r3.importance != 100) goto L6;
        return true;
    L6:
        if (b() == false) goto L9;
        return true;
    L9:
        return false;
    }
}
