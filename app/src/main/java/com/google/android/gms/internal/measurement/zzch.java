package com.google.android.gms.internal.measurement;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.os.UserHandle;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.common.base.Preconditions;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
@TargetApi(24)
public final class zzch {

    @Nullable
    private static final Method zza = null;

    @Nullable
    private static final Method zzb = null;

    static {
        Method r3 = null;
        Method r4 = JobScheduler.class.getDeclaredMethod("scheduleAsPackage", new Class[]{JobInfo.class, String.class, Integer.TYPE, String.class});     // Catch: NoSuchMethodException -> L5
    L9:
        zza = r4;
        r3 = UserHandle.class.getDeclaredMethod("myUserId", null);     // Catch: NoSuchMethodException -> L12
    L15:
        zzb = r3;
        return;
    L13:
        if (Log.isLoggable("JobSchedulerCompat", 6) == false) goto L15;
        Log.e("JobSchedulerCompat", "No myUserId method available");
    L6:
        if (Log.isLoggable("JobSchedulerCompat", 6) == false) goto L8;
        Log.e("JobSchedulerCompat", "No scheduleAsPackage method available, falling back to schedule");
    L8:
        r4 = null;
        goto L9
    }

    public static int zza(Context r3, JobInfo r4, String r5, String r6) {
        JobScheduler r7 = (JobScheduler) Preconditions.t((JobScheduler) r3.getSystemService("jobscheduler"));
        if (zza == null) goto L34;
        if (r3.checkSelfPermission("android.permission.UPDATE_DEVICE_STATS") != 0) goto L34;
        Method r8 = zzb;
        if (r8 != null) goto L37;
    L17:
        int r9 = 0;
    L21:
        Method r10 = zza;
        if (r10 == null) goto L32;
        Integer r11 = (Integer) r10.invoke(r7, new Object[]{r4, "com.google.android.gms", Integer.valueOf(r9), "UploadAlarm"});     // Catch: InvocationTargetException -> L27 Throwable -> L29
        if (r11 == null) goto L39;
        return r11.intValue();
    L39:
        return 0;
    L29:
        e = move-exception;
        Log.e("UploadAlarm", "error calling scheduleAsPackage", e);
    L32:
        return r7.schedule(r4);
    L37:
        Integer r12 = (Integer) r8.invoke(UserHandle.class, null);     // Catch: Throwable -> L13 IllegalAccessException -> L15
        if (r12 == null) goto L17;
        r9 = r12.intValue();     // Catch: Throwable -> L13 IllegalAccessException -> L15
    L13:
        e = move-exception;
        if (Log.isLoggable("JobSchedulerCompat", 6) == false) goto L17;
        Log.e("JobSchedulerCompat", "myUserId invocation illegal", e);
    L34:
        return r7.schedule(r4);
    }
}
