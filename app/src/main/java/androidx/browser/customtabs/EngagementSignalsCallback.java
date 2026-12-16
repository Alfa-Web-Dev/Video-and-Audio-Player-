package androidx.browser.customtabs;

import android.os.Bundle;
import androidx.annotation.IntRange;

/* JADX INFO: loaded from: classes.dex */
public interface EngagementSignalsCallback {
    default void onGreatestScrollPercentageIncreased(@IntRange(from = 1, to = 100) int r3, Bundle r4) {
    }

    default void onSessionEnded(boolean r3, Bundle r4) {
    }

    default void onVerticalScrollEvent(boolean r3, Bundle r4) {
    }
}
