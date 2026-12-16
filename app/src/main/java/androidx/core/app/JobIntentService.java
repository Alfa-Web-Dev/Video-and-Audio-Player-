package androidx.core.app;

import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class JobIntentService extends Service {
    static final boolean DEBUG = false;
    static final String TAG = "JobIntentService";
    static final HashMap<ComponentName, WorkEnqueuer> sClassWorkEnqueuer = null;
    static final Object sLock = null;
    final ArrayList<CompatWorkItem> mCompatQueue;
    WorkEnqueuer mCompatWorkEnqueuer;
    CommandProcessor mCurProcessor;
    boolean mDestroyed;
    boolean mInterruptIfStopped;
    CompatJobEngine mJobImpl;
    boolean mStopped;

    final class CommandProcessor extends AsyncTask<Void, Void, Void> {
        final /* synthetic */ JobIntentService this$0;

        CommandProcessor(JobIntentService r3) {
            this.this$0 = r3;
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ Void doInBackground(Void[] r3) {
            return doInBackground2(r3);
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ void onCancelled(Void r3) {
            onCancelled2(r3);
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ void onPostExecute(Void r3) {
            onPostExecute2(r3);
        }

        /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
        protected Void doInBackground2(Void... r3) {
        L2:
            GenericWorkItem r4 = this.this$0.dequeueWork();
            if (r4 == null) goto L5;
            this.this$0.onHandleWork(r4.getIntent());
            r4.complete();
            goto L2
        L5:
            return null;
        }

        /* JADX INFO: renamed from: onCancelled, reason: avoid collision after fix types in other method */
        protected void onCancelled2(Void r3) {
            this.this$0.processorFinished();
        }

        /* JADX INFO: renamed from: onPostExecute, reason: avoid collision after fix types in other method */
        protected void onPostExecute2(Void r3) {
            this.this$0.processorFinished();
        }
    }

    interface CompatJobEngine {
        IBinder compatGetBinder();

        GenericWorkItem dequeueWork();
    }

    static final class CompatWorkEnqueuer extends WorkEnqueuer {
        private final Context mContext;
        private final PowerManager.WakeLock mLaunchWakeLock;
        boolean mLaunchingService;
        private final PowerManager.WakeLock mRunWakeLock;
        boolean mServiceProcessing;

        CompatWorkEnqueuer(Context r4, ComponentName r5) {
            super(r5);
            this.mContext = r4.getApplicationContext();
            PowerManager r6 = (PowerManager) r4.getSystemService("power");
            PowerManager.WakeLock r3 = r6.newWakeLock(1, r5.getClassName() + ":launch");
            this.mLaunchWakeLock = r3;
            r3.setReferenceCounted(false);
            PowerManager.WakeLock r7 = r6.newWakeLock(1, r5.getClassName() + ":run");
            this.mRunWakeLock = r7;
            r7.setReferenceCounted(false);
        }

        @Override // androidx.core.app.JobIntentService.WorkEnqueuer
        void enqueueWork(Intent r3) {
            Intent r4 = new Intent(r3);
            r4.setComponent(this.mComponentName);
            if (this.mContext.startService(r4) == null) goto L16;
            monitor-enter(this);
        L10:
            th = move-exception;
            throw th;
        L6:
            if (this.mLaunchingService == true) goto L12;
            this.mLaunchingService = true;     // Catch: Throwable -> L10
            if (this.mServiceProcessing == true) goto L12;
            this.mLaunchWakeLock.acquire(60000);     // Catch: Throwable -> L10
        L12:
            monitor-exit(this);     // Catch: Throwable -> L10
            return;
        }

        @Override // androidx.core.app.JobIntentService.WorkEnqueuer
        public void serviceProcessingFinished() {
            monitor-enter(this);
        L8:
            th = move-exception;
            throw th;
        L4:
            if (this.mServiceProcessing == true) goto L6;
        L11:
            monitor-exit(this);     // Catch: Throwable -> L8
            return;
        L6:
            if (this.mLaunchingService == false) goto L10;
            this.mLaunchWakeLock.acquire(60000);     // Catch: Throwable -> L8
        L10:
            this.mServiceProcessing = false;     // Catch: Throwable -> L8
            this.mRunWakeLock.release();     // Catch: Throwable -> L8
            goto L11
        }

        @Override // androidx.core.app.JobIntentService.WorkEnqueuer
        public void serviceProcessingStarted() {
            monitor-enter(this);
        L6:
            th = move-exception;
            throw th;
        L4:
            if (this.mServiceProcessing == true) goto L8;
            this.mServiceProcessing = true;     // Catch: Throwable -> L6
            this.mRunWakeLock.acquire(600000);     // Catch: Throwable -> L6
            this.mLaunchWakeLock.release();     // Catch: Throwable -> L6
        L8:
            monitor-exit(this);     // Catch: Throwable -> L6
        }

        @Override // androidx.core.app.JobIntentService.WorkEnqueuer
        public void serviceStartReceived() {
            monitor-enter(this);
            this.mLaunchingService = false;     // Catch: Throwable -> L7
            monitor-exit(this);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }
    }

    final class CompatWorkItem implements GenericWorkItem {
        final Intent mIntent;
        final int mStartId;
        final /* synthetic */ JobIntentService this$0;

        CompatWorkItem(JobIntentService r3, Intent r4, int r5) {
            this.this$0 = r3;
            this.mIntent = r4;
            this.mStartId = r5;
        }

        @Override // androidx.core.app.JobIntentService.GenericWorkItem
        public void complete() {
            this.this$0.stopSelf(this.mStartId);
        }

        @Override // androidx.core.app.JobIntentService.GenericWorkItem
        public Intent getIntent() {
            return this.mIntent;
        }
    }

    interface GenericWorkItem {
        void complete();

        Intent getIntent();
    }

    @RequiresApi(26)
    static final class JobServiceEngineImpl extends JobServiceEngine implements CompatJobEngine {
        static final boolean DEBUG = false;
        static final String TAG = "JobServiceEngineImpl";
        final Object mLock;
        JobParameters mParams;
        final JobIntentService mService;

        final class WrapperWorkItem implements GenericWorkItem {
            final JobWorkItem mJobWork;
            final /* synthetic */ JobServiceEngineImpl this$0;

            WrapperWorkItem(JobServiceEngineImpl r3, JobWorkItem r4) {
                this.this$0 = r3;
                this.mJobWork = r4;
            }

            @Override // androidx.core.app.JobIntentService.GenericWorkItem
            public void complete() {
                Object r3 = this.this$0.mLock;
                monitor-enter(r3);
                JobParameters r4 = this.this$0.mParams;     // Catch: Throwable -> L7
                if (r4 == null) goto L9;
                f.a(r4, this.mJobWork);     // Catch: Throwable -> L7
            L9:
                monitor-exit(r3);     // Catch: Throwable -> L7
                return;
            L7:
                th = move-exception;
                throw th;
            }

            @Override // androidx.core.app.JobIntentService.GenericWorkItem
            public Intent getIntent() {
                return e.a(this.mJobWork);
            }
        }

        JobServiceEngineImpl(JobIntentService r3) {
            super(r3);
            this.mLock = new Object();
            this.mService = r3;
        }

        @Override // androidx.core.app.JobIntentService.CompatJobEngine
        public IBinder compatGetBinder() {
            return c.a(this);
        }

        @Override // androidx.core.app.JobIntentService.CompatJobEngine
        public GenericWorkItem dequeueWork() {
            Object r3 = this.mLock;
            monitor-enter(r3);
            JobParameters r4 = this.mParams;     // Catch: Throwable -> L8
            if (r4 != null) goto L10;
            monitor-exit(r3);     // Catch: Throwable -> L8
            return null;
        L10:
            JobWorkItem r5 = d.a(r4);     // Catch: Throwable -> L8
            monitor-exit(r3);     // Catch: Throwable -> L8
            if (r5 == null) goto L15;
            e.a(r5).setExtrasClassLoader(this.mService.getClassLoader());
            return new WrapperWorkItem(this, r5);
        L15:
            return null;
        L8:
            th = move-exception;
            throw th;
        }

        public boolean onStartJob(JobParameters r3) {
            this.mParams = r3;
            this.mService.ensureProcessorRunningLocked(false);
            return true;
        }

        public boolean onStopJob(JobParameters r3) {
            boolean r4 = this.mService.doStopCurrentWork();
            Object r5 = this.mLock;
            monitor-enter(r5);
            this.mParams = null;     // Catch: Throwable -> L8
            monitor-exit(r5);     // Catch: Throwable -> L8
            return r4;
        L8:
            th = move-exception;
            throw th;
        }
    }

    @RequiresApi(26)
    static final class JobWorkEnqueuer extends WorkEnqueuer {
        private final JobInfo mJobInfo;
        private final JobScheduler mJobScheduler;

        JobWorkEnqueuer(Context r3, ComponentName r4, int r5) {
            super(r4);
            ensureJobId(r5);
            this.mJobInfo = new JobInfo.Builder(r5, this.mComponentName).setOverrideDeadline(0).build();
            this.mJobScheduler = (JobScheduler) r3.getApplicationContext().getSystemService("jobscheduler");
        }

        @Override // androidx.core.app.JobIntentService.WorkEnqueuer
        void enqueueWork(Intent r3) {
            g.a(this.mJobScheduler, this.mJobInfo, h.a(r3));
        }
    }

    static abstract class WorkEnqueuer {
        final ComponentName mComponentName;
        boolean mHasJobId;
        int mJobId;

        WorkEnqueuer(ComponentName r3) {
            this.mComponentName = r3;
        }

        abstract void enqueueWork(Intent r3);

        void ensureJobId(int r4) {
            if (this.mHasJobId == true) goto L7;
            this.mHasJobId = true;
            this.mJobId = r4;
            return;
        L7:
            if (this.mJobId != r4) goto L10;
            return;
        L10:
            throw new IllegalArgumentException("Given job ID " + r4 + " is different than previous " + this.mJobId);
        }

        public void serviceProcessingFinished() {
        }

        public void serviceProcessingStarted() {
        }

        public void serviceStartReceived() {
        }
    }

    static {
        sLock = new Object();
        sClassWorkEnqueuer = new HashMap();
    }

    public JobIntentService() {
        this.mInterruptIfStopped = false;
        this.mStopped = false;
        this.mDestroyed = false;
        if (Build.VERSION.SDK_INT < 26) goto L6;
        this.mCompatQueue = null;
        return;
    L6:
        this.mCompatQueue = new ArrayList();
    }

    public static void enqueueWork(@NonNull Context r3, @NonNull Class<?> r4, int r5, @NonNull Intent r6) {
        enqueueWork(r3, new ComponentName(r3, r4), r5, r6);
    }

    static WorkEnqueuer getWorkEnqueuer(Context r3, ComponentName r4, boolean r5, int r6) {
        HashMap<ComponentName, WorkEnqueuer> r7 = sClassWorkEnqueuer;
        WorkEnqueuer r8 = r7.get(r4);
        if (r8 == null) goto L5;
        return r8;
    L5:
        if (Build.VERSION.SDK_INT < 26) goto L10;
        if (r5 == false) goto L9;
        WorkEnqueuer r9 = new JobWorkEnqueuer(r3, r4, r6);
    L11:
        r7.put(r4, r9);
        return r9;
    L9:
        throw new IllegalArgumentException("Can't be here without a job id");
    L10:
        r9 = new CompatWorkEnqueuer(r3, r4);
        goto L11
    }

    GenericWorkItem dequeueWork() {
        CompatJobEngine r3 = this.mJobImpl;
        if (r3 != null) goto L5;
        ArrayList<CompatWorkItem> r4 = this.mCompatQueue;
        monitor-enter(r4);
    L13:
        th = move-exception;
        throw th;
    L9:
        if (this.mCompatQueue.size() <= 0) goto L16;
        CompatWorkItem r5 = this.mCompatQueue.remove(0);     // Catch: Throwable -> L13
        monitor-exit(r4);     // Catch: Throwable -> L13
        return r5;
    L16:
        monitor-exit(r4);     // Catch: Throwable -> L13
        return null;
    L5:
        return r3.dequeueWork();
    }

    boolean doStopCurrentWork() {
        CommandProcessor r3 = this.mCurProcessor;
        if (r3 == null) goto L5;
        r3.cancel(this.mInterruptIfStopped);
    L5:
        this.mStopped = true;
        return onStopCurrentWork();
    }

    void ensureProcessorRunningLocked(boolean r3) {
        if (this.mCurProcessor != null) goto L10;
        this.mCurProcessor = new CommandProcessor(this);
        WorkEnqueuer r4 = this.mCompatWorkEnqueuer;
        if (r4 == null) goto L8;
        if (r3 == false) goto L8;
        r4.serviceProcessingStarted();
    L8:
        this.mCurProcessor.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        return;
    }

    public boolean isStopped() {
        return this.mStopped;
    }

    @Override // android.app.Service
    public IBinder onBind(@NonNull Intent r3) {
        CompatJobEngine r4 = this.mJobImpl;
        if (r4 != null) goto L5;
        return null;
    L5:
        return r4.compatGetBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT < 26) goto L6;
        this.mJobImpl = new JobServiceEngineImpl(this);
        this.mCompatWorkEnqueuer = null;
        return;
    L6:
        this.mJobImpl = null;
        this.mCompatWorkEnqueuer = getWorkEnqueuer(this, new ComponentName(this, getClass()), false, 0);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ArrayList<CompatWorkItem> r3 = this.mCompatQueue;
        if (r3 == null) goto L12;
        monitor-enter(r3);
        this.mDestroyed = true;     // Catch: Throwable -> L9
        this.mCompatWorkEnqueuer.serviceProcessingFinished();     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    protected abstract void onHandleWork(@NonNull Intent r3);

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent r3, int r4, int r5) {
        if (this.mCompatQueue == null) goto L17;
        this.mCompatWorkEnqueuer.serviceStartReceived();
        ArrayList<CompatWorkItem> r6 = this.mCompatQueue;
        monitor-enter(r6);
        ArrayList<CompatWorkItem> r7 = this.mCompatQueue;     // Catch: Throwable -> L14
        if (r3 != null) goto L10;
        r3 = new Intent();     // Catch: Throwable -> L14
    L10:
        r7.add(new CompatWorkItem(this, r3, r5));     // Catch: Throwable -> L14
        ensureProcessorRunningLocked(true);     // Catch: Throwable -> L14
        monitor-exit(r6);     // Catch: Throwable -> L14
        return 3;
    L14:
        th = move-exception;
        throw th;
    L17:
        return 2;
    }

    public boolean onStopCurrentWork() {
        return true;
    }

    void processorFinished() {
        ArrayList<CompatWorkItem> r3 = this.mCompatQueue;
        if (r3 == null) goto L20;
        monitor-enter(r3);
        this.mCurProcessor = null;     // Catch: Throwable -> L11
        ArrayList<CompatWorkItem> r4 = this.mCompatQueue;     // Catch: Throwable -> L11
        if (r4 == null) goto L14;
        if (r4.size() <= 0) goto L14;
        ensureProcessorRunningLocked(false);     // Catch: Throwable -> L11
    L16:
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L14:
        if (this.mDestroyed == true) goto L16;
        this.mCompatWorkEnqueuer.serviceProcessingFinished();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public void setInterruptIfStopped(boolean r3) {
        this.mInterruptIfStopped = r3;
    }

    public static void enqueueWork(@NonNull Context r3, @NonNull ComponentName r4, int r5, @NonNull Intent r6) {
        if (r6 == null) goto L13;
        Object r7 = sLock;
        monitor-enter(r7);
        WorkEnqueuer r8 = getWorkEnqueuer(r3, r4, true, r5);     // Catch: Throwable -> L9
        r8.ensureJobId(r5);     // Catch: Throwable -> L9
        r8.enqueueWork(r6);     // Catch: Throwable -> L9
        monitor-exit(r7);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    L13:
        throw new IllegalArgumentException("work must not be null");
    }
}
