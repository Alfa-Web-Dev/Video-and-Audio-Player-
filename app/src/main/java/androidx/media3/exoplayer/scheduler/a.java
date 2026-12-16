package androidx.media3.exoplayer.scheduler;

import android.app.job.JobInfo;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ JobInfo.Builder a(JobInfo.Builder r3, boolean r4) {
        return r3.setRequiresStorageNotLow(r4);
    }
}
