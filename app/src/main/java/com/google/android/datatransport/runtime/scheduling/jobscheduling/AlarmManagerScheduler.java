package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.logging.Logging;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.android.datatransport.runtime.util.PriorityMapping;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: loaded from: classes3.dex */
public class AlarmManagerScheduler implements WorkScheduler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f33218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EventStore f33219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AlarmManager f33220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SchedulerConfig f33221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Clock f33222e;

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler
    public void a(TransportContext r8, int r9, boolean r10) {
        Uri.Builder r3 = new Uri.Builder();
        r3.appendQueryParameter("backendName", r8.b());
        r3.appendQueryParameter(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, String.valueOf(PriorityMapping.a(r8.d())));
        if (r8.c() == null) goto L5;
        r3.appendQueryParameter("extras", Base64.encodeToString(r8.c(), 0));
    L5:
        Intent r4 = new Intent(this.f33218a, AlarmManagerSchedulerBroadcastReceiver.class);
        r4.setData(r3.build());
        r4.putExtra("attemptNumber", r9);
        if (r10 == false) goto L8;
    L11:
        long r5 = this.f33219b.x0(r8);
        long r6 = this.f33221d.g(r8.d(), r5, r9);
        Logging.c("AlarmManagerScheduler", "Scheduling upload for context %s in %dms(Backend next call timestamp %d). Attempt %d", new Object[]{r8, Long.valueOf(r6), Long.valueOf(r5), Integer.valueOf(r9)});
        PendingIntent r11 = PendingIntent.getBroadcast(this.f33218a, 0, r4, 67108864);
        this.f33220c.set(3, this.f33222e.a() + r6, r11);
        return;
    L8:
        if (c(r4) == false) goto L11;
        Logging.b("AlarmManagerScheduler", "Upload for context %s is already scheduled. Returning...", r8);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler
    public void b(TransportContext r3, int r4) {
        a(r3, r4, false);
    }

    boolean c(Intent r4) {
        if (PendingIntent.getBroadcast(this.f33218a, 0, r4, 603979776) == null) goto L6;
        return true;
    L6:
        return false;
    }
}
