package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
final class ActivityRecreator {
    private static final String LOG_TAG = "ActivityRecreator";
    protected static final Class<?> activityThreadClass = null;
    private static final Handler mainHandler = null;
    protected static final Field mainThreadField = null;
    protected static final Method performStopActivity2ParamsMethod = null;
    protected static final Method performStopActivity3ParamsMethod = null;
    protected static final Method requestRelaunchActivityMethod = null;
    protected static final Field tokenField = null;

    private static final class LifecycleCheckCallbacks implements Application.ActivityLifecycleCallbacks {
        Object currentlyRecreatingToken;
        private Activity mActivity;
        private boolean mDestroyed;
        private final int mRecreatingHashCode;
        private boolean mStarted;
        private boolean mStopQueued;

        LifecycleCheckCallbacks(@NonNull Activity r3) {
            this.mStarted = false;
            this.mDestroyed = false;
            this.mStopQueued = false;
            this.mActivity = r3;
            this.mRecreatingHashCode = r3.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity r3, Bundle r4) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity r3) {
            if (this.mActivity != r3) goto L6;
            this.mActivity = null;
            this.mDestroyed = true;
            return;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity r3) {
            if (this.mDestroyed == true) goto L5;
            return;
        L5:
            if (this.mStopQueued == false) goto L7;
            return;
        L7:
            if (this.mStarted == false) goto L9;
            return;
        L9:
            if (ActivityRecreator.queueOnStopIfNecessary(this.currentlyRecreatingToken, this.mRecreatingHashCode, r3) == false) goto L15;
            this.mStopQueued = true;
            this.currentlyRecreatingToken = null;
            return;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity r3) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity r3, Bundle r4) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity r3) {
            if (this.mActivity != r3) goto L6;
            this.mStarted = true;
            return;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity r3) {
        }
    }

    static {
        mainHandler = new Handler(Looper.getMainLooper());
        Class<?> r3 = getActivityThreadClass();
        activityThreadClass = r3;
        mainThreadField = getMainThreadField();
        tokenField = getTokenField();
        performStopActivity3ParamsMethod = getPerformStopActivity3Params(r3);
        performStopActivity2ParamsMethod = getPerformStopActivity2Params(r3);
        requestRelaunchActivityMethod = getRequestRelaunchActivityMethod(r3);
    }

    private ActivityRecreator() {
    }

    private static Class<?> getActivityThreadClass() {
        return Class.forName("android.app.ActivityThread");
    L4:
        return null;
    }

    private static Field getMainThreadField() {
        Field r3 = Activity.class.getDeclaredField("mMainThread");     // Catch: Throwable -> L4
        r3.setAccessible(true);     // Catch: Throwable -> L4
        return r3;
    L4:
        return null;
    }

    private static Method getPerformStopActivity2Params(Class<?> r4) {
        if (r4 != null) goto L8;
        return null;
    L8:
        Method r5 = r4.getDeclaredMethod("performStopActivity", new Class[]{IBinder.class, Boolean.TYPE});     // Catch: Throwable -> L7
        r5.setAccessible(true);     // Catch: Throwable -> L7
        return r5;
    L7:
        return null;
    }

    private static Method getPerformStopActivity3Params(Class<?> r5) {
        if (r5 != null) goto L8;
        return null;
    L8:
        Method r6 = r5.getDeclaredMethod("performStopActivity", new Class[]{IBinder.class, Boolean.TYPE, String.class});     // Catch: Throwable -> L7
        r6.setAccessible(true);     // Catch: Throwable -> L7
        return r6;
    L7:
        return null;
    }

    private static Method getRequestRelaunchActivityMethod(Class<?> r11) {
        if (needsRelaunchCall() == false) goto L8;
        if (r11 == null) goto L8;
        Class r5 = Integer.TYPE;     // Catch: Throwable -> L9
        Class r6 = Boolean.TYPE;     // Catch: Throwable -> L9
        Method r12 = r11.getDeclaredMethod("requestRelaunchActivity", new Class[]{IBinder.class, List.class, List.class, r5, r6, Configuration.class, Configuration.class, r6, r6});     // Catch: Throwable -> L9
        r12.setAccessible(true);     // Catch: Throwable -> L9
        return r12;
    L8:
        return null;
    }

    private static Field getTokenField() {
        Field r3 = Activity.class.getDeclaredField("mToken");     // Catch: Throwable -> L4
        r3.setAccessible(true);     // Catch: Throwable -> L4
        return r3;
    L4:
        return null;
    }

    private static boolean needsRelaunchCall() {
        int r3 = Build.VERSION.SDK_INT;
        if (r3 != 26) goto L5;
        return true;
    L5:
        if (r3 == 27) goto L11;
        return false;
    L11:
        return true;
    }

    protected static boolean queueOnStopIfNecessary(Object r3, int r4, Activity r5) {
        final Object r6 = tokenField.get(r5);     // Catch: Throwable -> L11
        if (r6 == r3) goto L6;
    L13:
        return false;
    L6:
        if (r5.hashCode() != r4) goto L13;
        final Object r7 = mainThreadField.get(r5);     // Catch: Throwable -> L11
        mainHandler.postAtFrontOfQueue(new AnonymousClass3(r7, r6));     // Catch: Throwable -> L11
        return true;
    L11:
        th = move-exception;
        Log.e(LOG_TAG, "Exception while fetching field values", th);
        return false;
    }

    static boolean recreate(@NonNull Activity r15) {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        r15.recreate();
        return true;
    L7:
        if (needsRelaunchCall() == false) goto L12;
        if (requestRelaunchActivityMethod != null) goto L12;
        return false;
    L12:
        if (performStopActivity2ParamsMethod == null) goto L14;
    L35:
        final Object r3 = tokenField.get(r15);     // Catch: Throwable -> L33
        if (r3 != null) goto L19;
        return false;
    L19:
        Object r4 = mainThreadField.get(r15);     // Catch: Throwable -> L33
        if (r4 != null) goto L22;
        return false;
    L22:
        final Application r12 = r15.getApplication();     // Catch: Throwable -> L33
        final LifecycleCheckCallbacks r13 = new LifecycleCheckCallbacks(r15);     // Catch: Throwable -> L33
        r12.registerActivityLifecycleCallbacks(r13);     // Catch: Throwable -> L33
        Handler r14 = mainHandler;     // Catch: Throwable -> L33
        r14.post(new AnonymousClass1(r13, r3));     // Catch: Throwable -> L33
    L26:
        th = move-exception;
        mainHandler.post(new AnonymousClass2(r12, r13));     // Catch: Throwable -> L33
        throw th;     // Catch: Throwable -> L33
    L24:
        if (needsRelaunchCall() == false) goto L28;
        Method r16 = requestRelaunchActivityMethod;     // Catch: Throwable -> L26
        Boolean r7 = Boolean.FALSE;     // Catch: Throwable -> L26
        r16.invoke(r4, new Object[]{r3, null, null, 0, r7, null, null, r7, r7});     // Catch: Throwable -> L26
    L29:
        r14.post(new AnonymousClass2(r12, r13));     // Catch: Throwable -> L33
        return true;
    L28:
        r15.recreate();     // Catch: Throwable -> L26
    L33:
        return false;
    L14:
        if (performStopActivity3ParamsMethod != null) goto L35;
        return false;
    }
}
