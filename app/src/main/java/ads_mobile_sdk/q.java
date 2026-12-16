package ads_mobile_sdk;

import android.app.Activity;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public interface q {
    default void onActivityCreated(Activity r3, Bundle r4) {
        Intrinsics.h(r3, "activity");
    }

    default void onActivityDestroyed(Activity r3) {
        Intrinsics.h(r3, "activity");
    }

    default void onActivityPaused(Activity r3) {
        Intrinsics.h(r3, "activity");
    }

    void onActivityResumed(Activity r3);

    default void onActivitySaveInstanceState(Activity r3, Bundle r4) {
        Intrinsics.h(r3, "activity");
        Intrinsics.h(r4, "outState");
    }

    default void onActivityStarted(Activity r3) {
        Intrinsics.h(r3, "activity");
    }

    default void onActivityStopped(Activity r3) {
        Intrinsics.h(r3, "activity");
    }
}
