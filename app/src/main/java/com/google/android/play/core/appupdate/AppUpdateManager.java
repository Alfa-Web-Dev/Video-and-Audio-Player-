package com.google.android.play.core.appupdate;

import android.app.Activity;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.install.InstallStateUpdatedListener;

/* JADX INFO: loaded from: classes4.dex */
public interface AppUpdateManager {
    Task a();

    boolean b(AppUpdateInfo r3, int r4, Activity r5, int r6);

    Task c();

    void d(InstallStateUpdatedListener r3);

    void e(InstallStateUpdatedListener r3);
}
