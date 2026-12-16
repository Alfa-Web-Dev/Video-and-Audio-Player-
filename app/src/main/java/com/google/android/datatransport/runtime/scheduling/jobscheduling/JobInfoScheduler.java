package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import androidx.annotation.RequiresApi;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.logging.Logging;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.util.PriorityMapping;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.zip.Adler32;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(api = 21)
public class JobInfoScheduler implements WorkScheduler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f33231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EventStore f33232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SchedulerConfig f33233c;

    public JobInfoScheduler(Context r3, EventStore r4, SchedulerConfig r5) {
        this.f33231a = r3;
        this.f33232b = r4;
        this.f33233c = r5;
    }

    private boolean d(JobScheduler r5, int r6, int r7) {
        Iterator<JobInfo> r8 = r5.getAllPendingJobs().iterator();
    L4:
        if (r8.hasNext() == false) goto L10;
        JobInfo r3 = r8.next();
        int r4 = r3.getExtras().getInt("attemptNumber");
        if (r3.getId() != r6) goto L4;
        if (r4 < r7) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler
    public void a(TransportContext r11, int r12, boolean r13) {
        ComponentName r3 = new ComponentName(this.f33231a, JobInfoSchedulerService.class);
        JobScheduler r4 = (JobScheduler) this.f33231a.getSystemService("jobscheduler");
        int r5 = c(r11);
        if (r13 == false) goto L5;
    L8:
        long r7 = this.f33232b.x0(r11);
        JobInfo.Builder r14 = this.f33233c.c(new JobInfo.Builder(r5, r3), r11.d(), r7, r12);
        PersistableBundle r15 = new PersistableBundle();
        r15.putInt("attemptNumber", r12);
        r15.putString("backendName", r11.b());
        r15.putInt(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, PriorityMapping.a(r11.d()));
        if (r11.c() == null) goto L11;
        r15.putString("extras", Base64.encodeToString(r11.c(), 0));
    L11:
        r14.setExtras(r15);
        Logging.c("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", new Object[]{r11, Integer.valueOf(r5), Long.valueOf(this.f33233c.g(r11.d(), r7, r12)), Long.valueOf(r7), Integer.valueOf(r12)});
        r4.schedule(r14.build());
        return;
    L5:
        if (d(r4, r5, r12) == false) goto L8;
        Logging.b("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", r11);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler
    public void b(TransportContext r3, int r4) {
        a(r3, r4, false);
    }

    int c(TransportContext r5) {
        Adler32 r3 = new Adler32();
        r3.update(this.f33231a.getPackageName().getBytes(Charset.forName("UTF-8")));
        r3.update(r5.b().getBytes(Charset.forName("UTF-8")));
        r3.update(ByteBuffer.allocate(4).putInt(PriorityMapping.a(r5.d())).array());
        if (r5.c() == null) goto L6;
        r3.update(r5.c());
    L6:
        return (int) r3.getValue();
    }
}
