package androidx.core.app;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.app.job.JobWorkItem;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class g {
    public static /* bridge */ /* synthetic */ int a(JobScheduler r3, JobInfo r4, JobWorkItem r5) {
        return r3.enqueue(r4, r5);
    }
}
