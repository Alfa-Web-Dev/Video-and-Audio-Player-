package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class b {
    public static /* bridge */ /* synthetic */ JobInfo.Builder a(JobInfo.Builder r3, boolean r4) {
        return r3.setImportantWhileForeground(r4);
    }
}
