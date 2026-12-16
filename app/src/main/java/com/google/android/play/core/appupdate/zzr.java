package com.google.android.play.core.appupdate;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.internal.AnalyticsEvents;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.install.InstallException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzr {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.android.play.core.appupdate.internal.zzm f34285e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Intent f34286f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.google.android.play.core.appupdate.internal.zzx f34287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f34288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f34289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final zzt f34290d;

    static {
        f34285e = new com.google.android.play.core.appupdate.internal.zzm("AppUpdateService");
        f34286f = new Intent("com.google.android.play.core.install.BIND_UPDATE_SERVICE").setPackage("com.android.vending");
    }

    zzr(Context r8, zzt r9) {
        this.f34288b = r8.getPackageName();
        this.f34289c = r8;
        this.f34290d = r9;
        if (com.google.android.play.core.appupdate.internal.zzab.a(r8) == false) goto L6;
        this.f34287a = new com.google.android.play.core.appupdate.internal.zzx(com.google.android.play.core.appupdate.internal.zzz.a(r8), f34285e, "AppUpdateService", f34286f, zzl.f34273a, null);
        return;
    }

    static /* bridge */ /* synthetic */ int a(Bundle r3) {
        return r3.getInt("error.code", -2);
    }

    static /* bridge */ /* synthetic */ Bundle b(zzr r3, String r4) {
        Bundle r5 = new Bundle();
        r5.putAll(i());
        r5.putString("package.name", r4);
        String r6 = r3.f34289c.getPackageName();     // Catch: PackageManager.NameNotFoundException -> L5
        Integer r7 = Integer.valueOf(r3.f34289c.getPackageManager().getPackageInfo(r6, 0).versionCode);     // Catch: PackageManager.NameNotFoundException -> L5
    L6:
        if (r7 == null) goto L8;
        r5.putInt("app.version.code", r7.intValue());
    L8:
        return r5;
    L5:
        f34285e.b("The current version of the app could not be retrieved", new Object[0]);
        r7 = null;
        goto L6
    }

    static /* bridge */ /* synthetic */ Bundle c() {
        return i();
    }

    static /* bridge */ /* synthetic */ AppUpdateInfo f(zzr r24, Bundle r25, String r26) {
        int r4 = r25.getInt("version.code", -1);
        int r5 = r25.getInt("update.availability");
        int r6 = r25.getInt("install.status", 0);
        if (r25.getInt("client.version.staleness", -1) != (-1)) goto L6;
        Integer r3 = null;
    L5:
        Integer r7 = r3;
        int r8 = r25.getInt("in.app.update.priority", 0);
        long r9 = r25.getLong("bytes.downloaded");
        long r11 = r25.getLong("total.bytes.to.download");
        long r13 = r25.getLong("additional.size.required");
        long r15 = r24.f34290d.a();
        PendingIntent r17 = (PendingIntent) r25.getParcelable("blocking.intent");
        PendingIntent r18 = (PendingIntent) r25.getParcelable("nonblocking.intent");
        PendingIntent r19 = (PendingIntent) r25.getParcelable("blocking.destructive.intent");
        PendingIntent r21 = (PendingIntent) r25.getParcelable("nonblocking.destructive.intent");
        HashMap r10 = new HashMap();
        r10.put("blocking.destructive.intent", k(r25.getIntegerArrayList("update.precondition.failures:blocking.destructive.intent")));
        r10.put("nonblocking.destructive.intent", k(r25.getIntegerArrayList("update.precondition.failures:nonblocking.destructive.intent")));
        r10.put("blocking.intent", k(r25.getIntegerArrayList("update.precondition.failures:blocking.intent")));
        r10.put("nonblocking.intent", k(r25.getIntegerArrayList("update.precondition.failures:nonblocking.intent")));
        return AppUpdateInfo.f(r26, r4, r5, r6, r7, r8, r9, r11, r13, r15, r17, r18, r19, r21, r10);
    L6:
        r3 = Integer.valueOf(r25.getInt("client.version.staleness"));
        goto L5
    }

    static /* bridge */ /* synthetic */ com.google.android.play.core.appupdate.internal.zzm g() {
        return f34285e;
    }

    static /* bridge */ /* synthetic */ String h(zzr r3) {
        return r3.f34288b;
    }

    private static Bundle i() {
        Bundle r3 = new Bundle();
        Bundle r4 = new Bundle();
        Map r5 = com.google.android.play.core.appupdate.internal.zzi.a("app_update");
        r4.putInt("playcore_version_code", ((Integer) r5.get("java")).intValue());
        if (r5.containsKey(AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE) == false) goto L6;
        r4.putInt("playcore_native_version", ((Integer) r5.get(AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE)).intValue());
    L6:
        if (r5.containsKey("unity") == false) goto L8;
        r4.putInt("playcore_unity_version", ((Integer) r5.get("unity")).intValue());
    L8:
        r3.putAll(r4);
        r3.putInt("playcore.version.code", 11004);
        return r3;
    }

    private static Task j() {
        f34285e.b("onError(%d)", new Object[]{-9});
        return Tasks.forException(new InstallException(-9));
    }

    private static HashSet k(ArrayList r3) {
        HashSet r4 = new HashSet();
        if (r3 == null) goto L5;
        r4.addAll(r3);
    L5:
        return r4;
    }

    public final Task d(String r4) {
        if (this.f34287a == null) goto L5;
        f34285e.d("completeUpdate(%s)", new Object[]{r4});
        TaskCompletionSource r3 = new TaskCompletionSource();
        this.f34287a.s(new zzn(this, r3, r3, r4), r3);
        return r3.getTask();
    L5:
        return j();
    }

    public final Task e(String r4) {
        if (this.f34287a == null) goto L5;
        f34285e.d("requestUpdateInfo(%s)", new Object[]{r4});
        TaskCompletionSource r3 = new TaskCompletionSource();
        this.f34287a.s(new zzm(this, r3, r4, r3), r3);
        return r3.getTask();
    L5:
        return j();
    }
}
