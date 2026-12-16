package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.net.NetworkRequest;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ JobInfo.Builder a(JobInfo.Builder r3, NetworkRequest r4) {
        return r3.setRequiredNetwork(r4);
    }
}
