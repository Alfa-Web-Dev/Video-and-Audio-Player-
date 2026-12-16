package androidx.core.app;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class d {
    public static /* bridge */ /* synthetic */ JobWorkItem a(JobParameters r3) {
        return r3.dequeueWork();
    }
}
