package androidx.test.runner.lifecycle;

import android.app.Activity;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public interface ActivityLifecycleMonitor {
    void addLifecycleCallback(ActivityLifecycleCallback r3);

    Collection<Activity> getActivitiesInStage(Stage r3);

    Stage getLifecycleStageOf(Activity r3);

    void removeLifecycleCallback(ActivityLifecycleCallback r3);
}
