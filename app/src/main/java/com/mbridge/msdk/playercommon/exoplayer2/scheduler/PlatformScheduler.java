package com.mbridge.msdk.playercommon.exoplayer2.scheduler;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PersistableBundle;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(21)
public final class PlatformScheduler implements Scheduler {
    private static final String KEY_REQUIREMENTS = "requirements";
    private static final String KEY_SERVICE_ACTION = "service_action";
    private static final String KEY_SERVICE_PACKAGE = "service_package";
    private static final String TAG = "PlatformScheduler";
    private final int jobId;
    private final JobScheduler jobScheduler;
    private final ComponentName jobServiceComponentName;

    public static final class PlatformSchedulerService extends JobService {
        public PlatformSchedulerService() {
        }

        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters r5) {
            PlatformScheduler.access$000("PlatformSchedulerService started");
            PersistableBundle r3 = r5.getExtras();
            if (new Requirements(r3.getInt("requirements")).checkRequirements(this) == false) goto L5;
            PlatformScheduler.access$000("Requirements are met");
            String r6 = r3.getString(PlatformScheduler.KEY_SERVICE_ACTION);
            String r4 = r3.getString(PlatformScheduler.KEY_SERVICE_PACKAGE);
            Intent r7 = new Intent(r6).setPackage(r4);
            PlatformScheduler.access$000("Starting service action: " + r6 + " package: " + r4);
            Util.startForegroundService(this, r7);
            return false;
        L5:
            PlatformScheduler.access$000("Requirements are not met");
            jobFinished(r5, true);
            return false;
        }

        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters r3) {
            return false;
        }
    }

    public PlatformScheduler(Context r3, int r4) {
        this.jobId = r4;
        this.jobServiceComponentName = new ComponentName(r3, PlatformSchedulerService.class);
        this.jobScheduler = (JobScheduler) r3.getSystemService("jobscheduler");
    }

    static /* synthetic */ void access$000(String r3) {
        logd(r3);
    }

    private static JobInfo buildJobInfo(int r3, ComponentName r4, Requirements r5, String r6, String r7) {
        JobInfo.Builder r8 = new JobInfo.Builder(r3, r4);
        int r9 = r5.getRequiredNetworkType();
        if (r9 == 0) goto L24;
        if (r9 == 1) goto L23;
        int r10 = 2;
        if (r9 == 2) goto L25;
        r10 = 3;
        if (r9 == 3) goto L19;
        r10 = 4;
        if (r9 != 4) goto L17;
        if (Util.SDK_INT >= 26) goto L25;
        throw new UnsupportedOperationException();
    L17:
        throw new UnsupportedOperationException();
    L19:
        if (Util.SDK_INT >= 24) goto L25;
        throw new UnsupportedOperationException();
    L25:
        r8.setRequiredNetworkType(r10);
        r8.setRequiresDeviceIdle(r5.isIdleRequired());
        r8.setRequiresCharging(r5.isChargingRequired());
        r8.setPersisted(true);
        PersistableBundle r11 = new PersistableBundle();
        r11.putString(KEY_SERVICE_ACTION, r6);
        r11.putString(KEY_SERVICE_PACKAGE, r7);
        r11.putInt("requirements", r5.getRequirementsData());
        r8.setExtras(r11);
        return r8.build();
    L23:
        r10 = 1;
        goto L25
    L24:
        r10 = 0;
        goto L25
    }

    private static void logd(String r3) {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.scheduler.Scheduler
    public boolean cancel() {
        logd("Canceling job: " + this.jobId);
        this.jobScheduler.cancel(this.jobId);
        return true;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.scheduler.Scheduler
    public boolean schedule(Requirements r3, String r4, String r5) {
        int r6 = this.jobScheduler.schedule(buildJobInfo(this.jobId, this.jobServiceComponentName, r3, r5, r4));
        logd("Scheduling job: " + this.jobId + " result: " + r6);
        if (r6 != 1) goto L5;
        return true;
    L5:
        return false;
    }
}
