package com.rocks.music.jobschedular;

import android.app.job.JobParameters;
import android.app.job.JobService;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes6.dex */
@RequiresApi(api = 21)
public class FetchLastAddedDataService extends JobService {
    public FetchLastAddedDataService() {
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters r3) {
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters r3) {
        return false;
    }
}
