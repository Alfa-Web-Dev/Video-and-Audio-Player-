package androidx.core.app;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public class ActivityOptionsCompat {
    public static final String EXTRA_USAGE_TIME_REPORT = "android.activity.usage_time";
    public static final String EXTRA_USAGE_TIME_REPORT_PACKAGES = "android.usage_time_packages";

    private static class ActivityOptionsCompatImpl extends ActivityOptionsCompat {
        private final ActivityOptions mActivityOptions;

        ActivityOptionsCompatImpl(ActivityOptions r3) {
            this.mActivityOptions = r3;
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        public Rect getLaunchBounds() {
            return Api24Impl.getLaunchBounds(this.mActivityOptions);
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        public void requestUsageTimeReport(@NonNull PendingIntent r3) {
            Api23Impl.requestUsageTimeReport(this.mActivityOptions, r3);
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        @NonNull
        public ActivityOptionsCompat setLaunchBounds(@Nullable Rect r3) {
            return new ActivityOptionsCompatImpl(Api24Impl.setLaunchBounds(this.mActivityOptions, r3));
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        @NonNull
        public ActivityOptionsCompat setPendingIntentBackgroundActivityStartMode(int r3) {
            int r4 = Build.VERSION.SDK_INT;
            if (r4 < 34) goto L7;
            Api34Impl.setPendingIntentBackgroundActivityStartMode(this.mActivityOptions, r3);
            return this;
        L7:
            if (r4 >= 33) goto L9;
        L13:
            return this;
        L9:
            if (r3 == 2) goto L11;
            boolean r5 = true;
        L12:
            Api33Impl.setPendingIntentBackgroundActivityLaunchAllowed(this.mActivityOptions, r5);
            goto L13
        L11:
            r5 = false;
            goto L12
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        @NonNull
        public ActivityOptionsCompat setShareIdentityEnabled(boolean r3) {
            if (Build.VERSION.SDK_INT >= 34) goto L6;
            return this;
        L6:
            return new ActivityOptionsCompatImpl(Api34Impl.setShareIdentityEnabled(this.mActivityOptions, r3));
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        public Bundle toBundle() {
            return this.mActivityOptions.toBundle();
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        public void update(@NonNull ActivityOptionsCompat r3) {
            if ((r3 instanceof ActivityOptionsCompatImpl) == false) goto L6;
            this.mActivityOptions.update(((ActivityOptionsCompatImpl) r3).mActivityOptions);
            return;
        }
    }

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        static ActivityOptions makeSceneTransitionAnimation(Activity r3, View r4, String r5) {
            return ActivityOptions.makeSceneTransitionAnimation(r3, r4, r5);
        }

        static ActivityOptions makeTaskLaunchBehind() {
            return ActivityOptions.makeTaskLaunchBehind();
        }

        @SafeVarargs
        static ActivityOptions makeSceneTransitionAnimation(Activity r3, Pair<View, String>... r4) {
            return ActivityOptions.makeSceneTransitionAnimation(r3, r4);
        }
    }

    @RequiresApi(23)
    static class Api23Impl {
        private Api23Impl() {
        }

        static ActivityOptions makeBasic() {
            return ActivityOptions.makeBasic();
        }

        static ActivityOptions makeClipRevealAnimation(View r3, int r4, int r5, int r6, int r7) {
            return ActivityOptions.makeClipRevealAnimation(r3, r4, r5, r6, r7);
        }

        static void requestUsageTimeReport(ActivityOptions r3, PendingIntent r4) {
            r3.requestUsageTimeReport(r4);
        }
    }

    @RequiresApi(24)
    static class Api24Impl {
        private Api24Impl() {
        }

        static Rect getLaunchBounds(ActivityOptions r3) {
            return r3.getLaunchBounds();
        }

        static ActivityOptions setLaunchBounds(ActivityOptions r3, Rect r4) {
            return r3.setLaunchBounds(r4);
        }
    }

    @RequiresApi(33)
    static class Api33Impl {
        private Api33Impl() {
        }

        static void setPendingIntentBackgroundActivityLaunchAllowed(ActivityOptions r3, boolean r4) {
            r3.setPendingIntentBackgroundActivityLaunchAllowed(r4);
        }
    }

    @RequiresApi(34)
    static class Api34Impl {
        private Api34Impl() {
        }

        static ActivityOptions setPendingIntentBackgroundActivityStartMode(ActivityOptions r3, int r4) {
            return r3.setPendingIntentBackgroundActivityStartMode(r4);
        }

        static ActivityOptions setShareIdentityEnabled(ActivityOptions r3, boolean r4) {
            return r3.setShareIdentityEnabled(r4);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface BackgroundActivityStartMode {
    }

    protected ActivityOptionsCompat() {
    }

    @NonNull
    public static ActivityOptionsCompat makeBasic() {
        return new ActivityOptionsCompatImpl(Api23Impl.makeBasic());
    }

    @NonNull
    public static ActivityOptionsCompat makeClipRevealAnimation(@NonNull View r3, int r4, int r5, int r6, int r7) {
        return new ActivityOptionsCompatImpl(Api23Impl.makeClipRevealAnimation(r3, r4, r5, r6, r7));
    }

    @NonNull
    public static ActivityOptionsCompat makeCustomAnimation(@NonNull Context r3, int r4, int r5) {
        return new ActivityOptionsCompatImpl(ActivityOptions.makeCustomAnimation(r3, r4, r5));
    }

    @NonNull
    public static ActivityOptionsCompat makeScaleUpAnimation(@NonNull View r3, int r4, int r5, int r6, int r7) {
        return new ActivityOptionsCompatImpl(ActivityOptions.makeScaleUpAnimation(r3, r4, r5, r6, r7));
    }

    @NonNull
    public static ActivityOptionsCompat makeSceneTransitionAnimation(@NonNull Activity r3, @NonNull View r4, @NonNull String r5) {
        return new ActivityOptionsCompatImpl(Api21Impl.makeSceneTransitionAnimation(r3, r4, r5));
    }

    @NonNull
    public static ActivityOptionsCompat makeTaskLaunchBehind() {
        return new ActivityOptionsCompatImpl(Api21Impl.makeTaskLaunchBehind());
    }

    @NonNull
    public static ActivityOptionsCompat makeThumbnailScaleUpAnimation(@NonNull View r3, @NonNull Bitmap r4, int r5, int r6) {
        return new ActivityOptionsCompatImpl(ActivityOptions.makeThumbnailScaleUpAnimation(r3, r4, r5, r6));
    }

    @Nullable
    public Rect getLaunchBounds() {
        return null;
    }

    public void requestUsageTimeReport(@NonNull PendingIntent r3) {
    }

    @NonNull
    public ActivityOptionsCompat setLaunchBounds(@Nullable Rect r3) {
        return this;
    }

    @NonNull
    public ActivityOptionsCompat setPendingIntentBackgroundActivityStartMode(int r3) {
        return this;
    }

    @NonNull
    public ActivityOptionsCompat setShareIdentityEnabled(boolean r3) {
        return this;
    }

    @Nullable
    public Bundle toBundle() {
        return null;
    }

    public void update(@NonNull ActivityOptionsCompat r3) {
    }

    @NonNull
    public static ActivityOptionsCompat makeSceneTransitionAnimation(@NonNull Activity r4, @Nullable androidx.core.util.Pair<View, String>... r5) {
        if (r5 == null) goto L7;
        Pair[] r3 = new Pair[r5.length];
        int r6 = 0;
    L5:
        if (r6 >= r5.length) goto L9;
        androidx.core.util.Pair<View, String> r7 = r5[r6];
        r3[r6] = Pair.create(r7.first, r7.second);
        r6 = r6 + 1;
    L9:
        return new ActivityOptionsCompatImpl(Api21Impl.makeSceneTransitionAnimation(r4, r3));
    L7:
        r3 = null;
        goto L9
    }
}
