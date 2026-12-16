package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.android.datatransport.runtime.util.PriorityMapping;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: loaded from: classes3.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    public AlarmManagerSchedulerBroadcastReceiver() {
    }

    public static /* synthetic */ void a() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r5, Intent r6) {
        String r3 = r6.getData().getQueryParameter("backendName");
        String r4 = r6.getData().getQueryParameter("extras");
        int r7 = Integer.valueOf(r6.getData().getQueryParameter(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY)).intValue();
        int r8 = r6.getExtras().getInt("attemptNumber");
        TransportRuntime.f(r5);
        TransportContext.Builder r9 = TransportContext.a().b(r3).d(PriorityMapping.b(r7));
        if (r4 == null) goto L5;
        r9.c(Base64.decode(r4, 0));
    L5:
        TransportRuntime.c().e().m(r9.a(), r8, new a());
    }
}
