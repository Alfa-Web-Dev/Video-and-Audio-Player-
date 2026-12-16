package androidx.test.core.app;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.Instrumentation;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.media3.common.C;
import androidx.media3.common.util.r;
import androidx.test.internal.platform.app.ActivityInvoker;
import androidx.test.internal.platform.app.ActivityLifecycleTimeout;
import androidx.test.internal.util.Checks;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.runner.lifecycle.ActivityLifecycleMonitorRegistry;
import androidx.test.runner.lifecycle.Stage;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
class InstrumentationActivityInvoker implements ActivityInvoker {
    private static final String BOOTSTRAP_ACTIVITY_RESULT_CODE_KEY = "androidx.test.core.app.InstrumentationActivityInvoker.BOOTSTRAP_ACTIVITY_RESULT_CODE_KEY";
    private static final String BOOTSTRAP_ACTIVITY_RESULT_DATA_KEY = "androidx.test.core.app.InstrumentationActivityInvoker.BOOTSTRAP_ACTIVITY_RESULT_DATA_KEY";
    private static final String BOOTSTRAP_ACTIVITY_RESULT_RECEIVED = "androidx.test.core.app.InstrumentationActivityInvoker.BOOTSTRAP_ACTIVITY_RESULT_RECEIVED";
    private static final String CANCEL_ACTIVITY_RESULT_WAITER = "androidx.test.core.app.InstrumentationActivityInvoker.CANCEL_ACTIVITY_RESULT_WAITER";
    private static final String EMPTY_ACTIVITY_RESUMED = "androidx.test.core.app.InstrumentationActivityInvoker.EMPTY_ACTIVITY_RESUMED";
    private static final String EMPTY_FLOATING_ACTIVITY_RESUMED = "androidx.test.core.app.InstrumentationActivityInvoker.EMPTY_FLOATING_ACTIVITY_RESUMED";
    private static final String FINISH_BOOTSTRAP_ACTIVITY = "androidx.test.core.app.InstrumentationActivityInvoker.FINISH_BOOTSTRAP_ACTIVITY";
    private static final String FINISH_EMPTY_ACTIVITIES = "androidx.test.core.app.InstrumentationActivityInvoker.FINISH_EMPTY_ACTIVITIES";
    private static final String TARGET_ACTIVITY_INTENT_KEY = "androidx.test.core.app.InstrumentationActivityInvoker.START_TARGET_ACTIVITY_INTENT_KEY";
    private static final String TARGET_ACTIVITY_OPTIONS_BUNDLE_KEY = "androidx.test.core.app.InstrumentationActivityInvoker.TARGET_ACTIVITY_OPTIONS_BUNDLE_KEY";

    @Nullable
    private ActivityResultWaiter activityResultWaiter;

    private static class ActivityResultWaiter {
        private static final String TAG = "androidx.test.core.app.InstrumentationActivityInvoker$ActivityResultWaiter";

        @Nullable
        private Instrumentation.ActivityResult activityResult;
        private final CountDownLatch latch;

        static {
        }

        public ActivityResultWaiter(Context r4) {
            this.latch = new CountDownLatch(1);
            BroadcastReceiver r3 = new AnonymousClass1(this);
            IntentFilter r5 = new IntentFilter(InstrumentationActivityInvoker.BOOTSTRAP_ACTIVITY_RESULT_RECEIVED);
            r5.addAction(InstrumentationActivityInvoker.CANCEL_ACTIVITY_RESULT_WAITER);
            InstrumentationActivityInvoker.access$000(r4, r3, r5);
        }

        static /* synthetic */ Instrumentation.ActivityResult access$202(ActivityResultWaiter r3, Instrumentation.ActivityResult r4) {
            r3.activityResult = r4;
            return r4;
        }

        static /* synthetic */ CountDownLatch access$300(ActivityResultWaiter r3) {
            return r3.latch;
        }

        public Instrumentation.ActivityResult getActivityResult() {
            this.latch.await(ActivityLifecycleTimeout.getMillis(), TimeUnit.MILLISECONDS);     // Catch: InterruptedException -> L4
        L6:
            Checks.checkNotNull(this.activityResult, "onActivityResult never be called after %d milliseconds", new Object[]{Long.valueOf(ActivityLifecycleTimeout.getMillis())});
            return this.activityResult;
        L4:
            e = move-exception;
            Log.i(TAG, "Waiting activity result was interrupted", e);
            goto L6
        }
    }

    public static class BootstrapActivity extends Activity {
        private static final String IS_TARGET_ACTIVITY_STARTED_KEY = "IS_TARGET_ACTIVITY_STARTED_KEY";
        private static final String TAG = "androidx.test.core.app.InstrumentationActivityInvoker$BootstrapActivity";
        private boolean isTargetActivityStarted;
        private final BroadcastReceiver receiver;

        static {
        }

        public BootstrapActivity() {
            this.receiver = new AnonymousClass1(this);
        }

        @Override // android.app.Activity
        public void finish() {
            super.finish();
            overridePendingTransition(0, 0);
        }

        @Override // android.app.Activity
        protected void onActivityResult(int r3, int r4, @Nullable Intent r5) {
            if (r3 != 0) goto L8;
            Intent r6 = new Intent(InstrumentationActivityInvoker.BOOTSTRAP_ACTIVITY_RESULT_RECEIVED);
            r6.putExtra(InstrumentationActivityInvoker.BOOTSTRAP_ACTIVITY_RESULT_CODE_KEY, r4);
            if (r5 == null) goto L6;
            r6.putExtra(InstrumentationActivityInvoker.BOOTSTRAP_ACTIVITY_RESULT_DATA_KEY, r5);
        L6:
            sendBroadcast(r6);
            finish();
            return;
        }

        @Override // android.app.Activity
        protected void onCreate(@Nullable Bundle r4) {
            super.onCreate(r4);
            InstrumentationActivityInvoker.access$000(this, this.receiver, new IntentFilter(InstrumentationActivityInvoker.FINISH_BOOTSTRAP_ACTIVITY));
            if (r4 != null) goto L5;
        L7:
            boolean r5 = false;
        L8:
            this.isTargetActivityStarted = r5;
            overridePendingTransition(0, 0);
            return;
        L5:
            if (r4.getBoolean(IS_TARGET_ACTIVITY_STARTED_KEY, false) == false) goto L7;
            r5 = true;
            goto L8
        }

        @Override // android.app.Activity
        protected void onDestroy() {
            super.onDestroy();
            unregisterReceiver(this.receiver);
        }

        @Override // android.app.Activity
        protected void onResume() {
            super.onResume();
            if (this.isTargetActivityStarted == true) goto L14;
            this.isTargetActivityStarted = true;
            PendingIntent r3 = (PendingIntent) Checks.checkNotNull((PendingIntent) getIntent().getParcelableExtra(InstrumentationActivityInvoker.TARGET_ACTIVITY_INTENT_KEY));
            Bundle r9 = InstrumentationActivityInvoker.access$100(getIntent().getBundleExtra(InstrumentationActivityInvoker.TARGET_ACTIVITY_OPTIONS_BUNDLE_KEY));
            if (r9 != null) goto L10;
            startIntentSenderForResult(r3.getIntentSender(), 0, null, 268435456, 0, 0);     // Catch: IntentSender.SendIntentException -> L8
            return;
        L10:
            startIntentSenderForResult(r3.getIntentSender(), 0, null, 268435456, 0, 0, r9);     // Catch: IntentSender.SendIntentException -> L8
            return;
        L8:
            e = move-exception;
            Log.e(TAG, "Failed to start target activity.", e);
            throw new RuntimeException(e);
        }

        @Override // android.app.Activity
        protected void onSaveInstanceState(Bundle r3) {
            super.onSaveInstanceState(r3);
            r3.putBoolean(IS_TARGET_ACTIVITY_STARTED_KEY, this.isTargetActivityStarted);
        }
    }

    public static class EmptyActivity extends Activity {
        private final BroadcastReceiver receiver;

        public EmptyActivity() {
            this.receiver = new AnonymousClass1(this);
        }

        @Override // android.app.Activity
        public void finish() {
            super.finish();
            overridePendingTransition(0, 0);
        }

        @Override // android.app.Activity
        protected void onCreate(@Nullable Bundle r3) {
            super.onCreate(r3);
            InstrumentationActivityInvoker.access$000(this, this.receiver, new IntentFilter(InstrumentationActivityInvoker.FINISH_EMPTY_ACTIVITIES));
            overridePendingTransition(0, 0);
        }

        @Override // android.app.Activity
        protected void onDestroy() {
            super.onDestroy();
            unregisterReceiver(this.receiver);
        }

        @Override // android.app.Activity
        protected void onResume() {
            super.onResume();
            sendBroadcast(new Intent(InstrumentationActivityInvoker.EMPTY_ACTIVITY_RESUMED));
        }
    }

    public static class EmptyFloatingActivity extends Activity {
        private final BroadcastReceiver receiver;

        public EmptyFloatingActivity() {
            this.receiver = new AnonymousClass1(this);
        }

        @Override // android.app.Activity
        public void finish() {
            super.finish();
            overridePendingTransition(0, 0);
        }

        @Override // android.app.Activity
        protected void onCreate(@Nullable Bundle r3) {
            super.onCreate(r3);
            InstrumentationActivityInvoker.access$000(this, this.receiver, new IntentFilter(InstrumentationActivityInvoker.FINISH_EMPTY_ACTIVITIES));
            overridePendingTransition(0, 0);
        }

        @Override // android.app.Activity
        protected void onDestroy() {
            super.onDestroy();
            unregisterReceiver(this.receiver);
        }

        @Override // android.app.Activity
        protected void onResume() {
            super.onResume();
            sendBroadcast(new Intent(InstrumentationActivityInvoker.EMPTY_FLOATING_ACTIVITY_RESUMED));
        }
    }

    InstrumentationActivityInvoker() {
    }

    public static /* synthetic */ void a(Activity r3, Set r4) {
        Stage r5 = ActivityLifecycleMonitorRegistry.getInstance().getLifecycleStageOf(r3);
        Checks.checkState(r4.contains(r5), "Activity's stage must be %s but was %s", new Object[]{r4, r5});
    }

    static /* synthetic */ void access$000(Context r3, BroadcastReceiver r4, IntentFilter r5) {
        registerBroadcastReceiver(r3, r4, r5);
    }

    static /* synthetic */ Bundle access$100(Bundle r3) {
        return optInToGrantBalPrivileges(r3);
    }

    private static void checkActivityStageIsIn(Activity r3, Stage... r4) {
        checkActivityStageIsIn(r3, new HashSet(Arrays.asList(r4)));
    }

    private static Bundle optInToGrantBalPrivileges(Bundle r3) {
        if (Build.VERSION.SDK_INT >= 34) goto L5;
        return r3;
    L5:
        Bundle r4 = e.a(ActivityOptions.makeBasic(), 1).toBundle();
        if (r3 == null) goto L8;
        r4.putAll(r3);
    L8:
        return r4;
    }

    private static void registerBroadcastReceiver(Context r3, BroadcastReceiver r4, IntentFilter r5) {
        if (Build.VERSION.SDK_INT >= 33) goto L6;
        r3.registerReceiver(r4, r5);
        return;
    L6:
        r.a(r3, r4, r5, 2);
    }

    private void startEmptyActivitySync() {
        final CountDownLatch r3 = new CountDownLatch(1);
        BroadcastReceiver r4 = new AnonymousClass2(this, r3);
        registerBroadcastReceiver(ApplicationProvider.getApplicationContext(), r4, new IntentFilter(EMPTY_ACTIVITY_RESUMED));
        ApplicationProvider.getApplicationContext().startActivity(getIntentForActivity(EmptyActivity.class).setFlags(268435456));
        r3.await(ActivityLifecycleTimeout.getMillis(), TimeUnit.MILLISECONDS);     // Catch: Throwable -> L6 InterruptedException -> L8
        ApplicationProvider.getApplicationContext().unregisterReceiver(r4);
        return;
    L8:
        e = move-exception;
        throw new RuntimeException("Failed to stop activity", e);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        ApplicationProvider.getApplicationContext().unregisterReceiver(r4);
        throw th;
    }

    private void startFloatingEmptyActivitySync() {
        final CountDownLatch r3 = new CountDownLatch(1);
        BroadcastReceiver r4 = new AnonymousClass1(this, r3);
        registerBroadcastReceiver(ApplicationProvider.getApplicationContext(), r4, new IntentFilter(EMPTY_FLOATING_ACTIVITY_RESUMED));
        ApplicationProvider.getApplicationContext().startActivity(getIntentForActivity(EmptyFloatingActivity.class).setFlags(268435456));
        r3.await(ActivityLifecycleTimeout.getMillis(), TimeUnit.MILLISECONDS);     // Catch: Throwable -> L6 InterruptedException -> L8
        ApplicationProvider.getApplicationContext().unregisterReceiver(r4);
        return;
    L8:
        e = move-exception;
        throw new RuntimeException("Failed to pause activity", e);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        ApplicationProvider.getApplicationContext().unregisterReceiver(r4);
        throw th;
    }

    @Override // androidx.test.internal.platform.app.ActivityInvoker
    public void finishActivity(final Activity r4) {
        startEmptyActivitySync();
        Instrumentation r3 = InstrumentationRegistry.getInstrumentation();
        Objects.requireNonNull(r4);
        r3.runOnMainSync(new i(r4));
        if (this.activityResultWaiter == null) goto L5;
        ApplicationProvider.getApplicationContext().sendBroadcast(new Intent(FINISH_BOOTSTRAP_ACTIVITY));
        startEmptyActivitySync();
        InstrumentationRegistry.getInstrumentation().runOnMainSync(new i(r4));
    L5:
        ApplicationProvider.getApplicationContext().sendBroadcast(new Intent(FINISH_EMPTY_ACTIVITIES));
        if (this.activityResultWaiter == null) goto L9;
        ApplicationProvider.getApplicationContext().sendBroadcast(new Intent(CANCEL_ACTIVITY_RESULT_WAITER));
        return;
    }

    @Override // androidx.test.internal.platform.app.ActivityInvoker
    public Instrumentation.ActivityResult getActivityResult() {
        ActivityResultWaiter r3 = this.activityResultWaiter;
        if (r3 == null) goto L7;
        return r3.getActivityResult();
    L7:
        throw new IllegalStateException("You must start Activity first. Make sure you are using launchActivityForResult() to launch an Activity.");
    }

    @Override // androidx.test.internal.platform.app.ActivityInvoker
    public void pauseActivity(Activity r3) {
        checkActivityStageIsIn(r3, new Stage[]{Stage.RESUMED, Stage.PAUSED});
        startFloatingEmptyActivitySync();
    }

    @Override // androidx.test.internal.platform.app.ActivityInvoker
    public void recreateActivity(final Activity r4) {
        checkActivityStageIsIn(r4, new Stage[]{Stage.RESUMED, Stage.PAUSED, Stage.STOPPED});
        Instrumentation r3 = InstrumentationRegistry.getInstrumentation();
        Objects.requireNonNull(r4);
        r3.runOnMainSync(new h(r4));
    }

    @Override // androidx.test.internal.platform.app.ActivityInvoker
    public void resumeActivity(Activity r4) {
        checkActivityStageIsIn(r4, new Stage[]{Stage.RESUMED, Stage.PAUSED, Stage.STOPPED});
        ApplicationProvider.getApplicationContext().sendBroadcast(new Intent(FINISH_EMPTY_ACTIVITIES));
    }

    @Override // androidx.test.internal.platform.app.ActivityInvoker
    public void startActivity(Intent r4, @Nullable Bundle r5) {
        if (r4.resolveActivityInfo(ApplicationProvider.getApplicationContext().getPackageManager(), 0) == null) goto L14;
        ApplicationProvider.getApplicationContext().sendBroadcast(new Intent(FINISH_BOOTSTRAP_ACTIVITY));
        ApplicationProvider.getApplicationContext().sendBroadcast(new Intent(FINISH_EMPTY_ACTIVITIES));
        r4.addFlags(268468224);
        if (Build.VERSION.SDK_INT >= 28) goto L11;
        if (r5 != null) goto L10;
        InstrumentationRegistry.getInstrumentation().startActivitySync(r4);
        return;
    L10:
        throw new IllegalStateException("Starting an activity with activityOptions is not supported on APIs below 28.");
    L11:
        f.a(InstrumentationRegistry.getInstrumentation(), r4, r5);
        return;
    L14:
        throw new RuntimeException("Unable to resolve activity for: " + r4);
    }

    @Override // androidx.test.internal.platform.app.ActivityInvoker
    public void startActivityForResult(Intent r6, @Nullable Bundle r7) {
        if (r6.resolveActivityInfo(ApplicationProvider.getApplicationContext().getPackageManager(), 0) == null) goto L13;
        ApplicationProvider.getApplicationContext().sendBroadcast(new Intent(FINISH_BOOTSTRAP_ACTIVITY));
        ApplicationProvider.getApplicationContext().sendBroadcast(new Intent(FINISH_EMPTY_ACTIVITIES));
        this.activityResultWaiter = new ActivityResultWaiter(ApplicationProvider.getApplicationContext());
        Bundle r8 = optInToGrantBalPrivileges(r7);
        if (r6.getPackage() == null) goto L7;
    L9:
        int r3 = 33554432;
    L10:
        ApplicationProvider.getApplicationContext().startActivity(getIntentForActivity(BootstrapActivity.class).setFlags(268468224).putExtra(TARGET_ACTIVITY_INTENT_KEY, PendingIntent.getActivity(ApplicationProvider.getApplicationContext(), 0, r6, r3 | C.BUFFER_FLAG_FIRST_SAMPLE)).putExtra(TARGET_ACTIVITY_OPTIONS_BUNDLE_KEY, r8), r8);
        return;
    L7:
        if (r6.getComponent() != null) goto L9;
        r3 = 67108864;
        goto L10
    L13:
        throw new IllegalStateException("Unable to resolve activity for: " + r6);
    }

    @Override // androidx.test.internal.platform.app.ActivityInvoker
    public void stopActivity(Activity r4) {
        checkActivityStageIsIn(r4, new Stage[]{Stage.RESUMED, Stage.PAUSED, Stage.STOPPED});
        startEmptyActivitySync();
    }

    private static void checkActivityStageIsIn(final Activity r3, final Set<Stage> r4) {
        InstrumentationRegistry.getInstrumentation().runOnMainSync(new g(r3, r4));
    }

    @Override // androidx.test.internal.platform.app.ActivityInvoker
    public void startActivity(Intent r3) {
        startActivity(r3, null);
    }

    @Override // androidx.test.internal.platform.app.ActivityInvoker
    public void startActivityForResult(Intent r3) {
        startActivityForResult(r3, null);
    }
}
