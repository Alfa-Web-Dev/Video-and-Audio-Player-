package androidx.browser.customtabs;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Dimension;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public class CustomTabsCallback {
    public static final int ACTIVITY_LAYOUT_STATE_BOTTOM_SHEET = 1;
    public static final int ACTIVITY_LAYOUT_STATE_BOTTOM_SHEET_MAXIMIZED = 2;
    public static final int ACTIVITY_LAYOUT_STATE_FULL_SCREEN = 5;
    public static final int ACTIVITY_LAYOUT_STATE_SIDE_SHEET = 3;
    public static final int ACTIVITY_LAYOUT_STATE_SIDE_SHEET_MAXIMIZED = 4;
    public static final int ACTIVITY_LAYOUT_STATE_UNKNOWN = 0;
    public static final int NAVIGATION_ABORTED = 4;
    public static final int NAVIGATION_FAILED = 3;
    public static final int NAVIGATION_FINISHED = 2;
    public static final int NAVIGATION_STARTED = 1;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ONLINE_EXTRAS_KEY = "online";
    public static final int TAB_HIDDEN = 6;
    public static final int TAB_SHOWN = 5;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface ActivityLayoutState {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface NavigationEvent {
    }

    public CustomTabsCallback() {
    }

    public void extraCallback(String r3, Bundle r4) {
    }

    public Bundle extraCallbackWithResult(String r3, Bundle r4) {
        return null;
    }

    public void onActivityLayout(@Dimension(unit = 1) int r3, @Dimension(unit = 1) int r4, @Dimension(unit = 1) int r5, @Dimension(unit = 1) int r6, int r7, Bundle r8) {
    }

    public void onActivityResized(@Dimension(unit = 1) int r3, @Dimension(unit = 1) int r4, Bundle r5) {
    }

    public void onMessageChannelReady(Bundle r3) {
    }

    public void onMinimized(Bundle r3) {
    }

    public void onNavigationEvent(int r3, Bundle r4) {
    }

    public void onPostMessage(String r3, Bundle r4) {
    }

    public void onRelationshipValidationResult(int r3, Uri r4, boolean r5, Bundle r6) {
    }

    public void onUnminimized(Bundle r3) {
    }

    public void onWarmupCompleted(Bundle r3) {
    }
}
