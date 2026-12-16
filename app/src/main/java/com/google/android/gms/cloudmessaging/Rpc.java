package com.google.android.gms.cloudmessaging;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.SimpleArrayMap;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.mbridge.msdk.MBridgeConstans;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes3.dex */
public class Rpc {
    private static int zza;
    private static PendingIntent zzb;
    private static final Executor zzc = null;
    private static final Pattern zzd = null;
    private final SimpleArrayMap zze;
    private final Context zzf;
    private final zzw zzg;
    private final ScheduledExecutorService zzh;
    private final Messenger zzi;
    private Messenger zzj;
    private zzd zzk;

    static {
        zzc = zzy.zza;
        zzd = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");
    }

    public Rpc(@NonNull Context r5) {
        this.zze = new SimpleArrayMap();
        this.zzf = r5;
        this.zzg = new zzw(r5);
        this.zzi = new Messenger(new zzae(this, Looper.getMainLooper()));
        ScheduledThreadPoolExecutor r6 = new ScheduledThreadPoolExecutor(1);
        r6.setKeepAliveTime(60, TimeUnit.SECONDS);
        r6.allowCoreThreadTimeOut(true);
        this.zzh = r6;
    }

    static /* synthetic */ Task zza(Bundle r3) throws Exception {
        if (zzi(r3) == false) goto L7;
        return Tasks.forResult(null);
    L7:
        return Tasks.forResult(r3);
    }

    static /* bridge */ /* synthetic */ void zzc(Rpc r7, Message r8) {
        if (r8 == null) goto L67;
        Object r3 = r8.obj;
        if ((r3 instanceof Intent) == false) goto L67;
        Intent r4 = (Intent) r3;
        r4.setExtrasClassLoader(new zzc());
        if (r4.hasExtra("google.messenger") == false) goto L13;
        Parcelable r5 = r4.getParcelableExtra("google.messenger");
        if ((r5 instanceof zzd) == false) goto L11;
        r7.zzk = (zzd) r5;
    L11:
        if ((r5 instanceof Messenger) == false) goto L13;
        r7.zzj = (Messenger) r5;
    L13:
        Intent r9 = (Intent) r8.obj;
        String r6 = r9.getAction();
        if (Objects.equals(r6, "com.google.android.c2dm.intent.REGISTRATION") == false) goto L16;
        String r10 = r9.getStringExtra("registration_id");
        if (r10 != null) goto L23;
        r10 = r9.getStringExtra("unregistered");
    L23:
        if (r10 != null) goto L57;
        String r11 = r9.getStringExtra("error");
        if (r11 != null) goto L29;
        Log.w("Rpc", "Unexpected response, no error or registration id ".concat(String.valueOf(r9.getExtras())));
        return;
    L29:
        if (Log.isLoggable("Rpc", 3) == false) goto L32;
        Log.d("Rpc", "Received InstanceID error ".concat(r11));
    L32:
        if (r11.startsWith("|") == false) goto L45;
        String[] r12 = r11.split("\\|");
        if (r12.length > 2) goto L36;
    L43:
        Log.w("Rpc", "Unexpected structured response ".concat(r11));
        return;
    L36:
        if (Objects.equals(r12[1], DataTypes.OBJ_ID) == false) goto L43;
        String r13 = r12[2];
        String r14 = r12[3];
        if (r14.startsWith(":") == false) goto L41;
        r14 = r14.substring(1);
    L41:
        r7.zzh(r13, r9.putExtra("error", r14).getExtras());
        return;
    L45:
        SimpleArrayMap r15 = r7.zze;
        monitor-enter(r15);
        int r16 = 0;
    L69:
    L51:
        th = move-exception;
        throw th;
    L49:
        if (r16 >= r7.zze.size()) goto L53;
        r7.zzh((String) r7.zze.keyAt(r16), r9.getExtras());     // Catch: Throwable -> L51
        r16 = r16 + 1;     // Catch: Throwable -> L51
        goto L69
    L53:
        monitor-exit(r15);     // Catch: Throwable -> L51
        return;
    L57:
        Matcher r17 = zzd.matcher(r10);
        if (r17.matches() == false) goto L60;
        String r18 = r17.group(1);
        String r19 = r17.group(2);
        if (r18 == null) goto L74;
        Bundle r20 = r9.getExtras();
        r20.putString("registration_id", r19);
        r7.zzh(r18, r20);
        return;
    L74:
        return;
    L60:
        if (Log.isLoggable("Rpc", 3) == false) goto L73;
        Log.d("Rpc", "Unexpected response string: ".concat(r10));
        return;
    L73:
        return;
    L16:
        if (Log.isLoggable("Rpc", 3) == false) goto L72;
        Log.d("Rpc", "Unexpected response action: ".concat(String.valueOf(r6)));
        return;
    L72:
        return;
    L67:
        Log.w("Rpc", "Dropping invalid message");
    }

    @AnyThread
    private final Task zze(Bundle r8) {
        final String r3 = zzf();
        final TaskCompletionSource r4 = new TaskCompletionSource();
        SimpleArrayMap r5 = this.zze;
        monitor-enter(r5);
        this.zze.put(r3, r4);     // Catch: Throwable -> L32
        monitor-exit(r5);     // Catch: Throwable -> L32
        Intent r6 = new Intent();
        r6.setPackage("com.google.android.gms");
        if (this.zzg.zzb() != 2) goto L9;
        r6.setAction("com.google.iid.TOKEN_REQUEST");
    L10:
        r6.putExtras(r8);
        zzg(this.zzf, r6);
        r6.putExtra("kid", "|ID|" + r3 + "|");
        if (Log.isLoggable("Rpc", 3) == false) goto L13;
        Log.d("Rpc", "Sending ".concat(String.valueOf(r6.getExtras())));
    L13:
        r6.putExtra("google.messenger", this.zzi);
        if (this.zzj == null) goto L16;
    L17:
        Message r9 = Message.obtain();
        r9.obj = r6;
        Messenger r7 = this.zzj;     // Catch: RemoteException -> L23
        if (r7 == null) goto L21;
        r7.send(r9);     // Catch: RemoteException -> L23
    L35:
    L30:
        final ScheduledFuture<?> r10 = this.zzh.schedule(new zzac(r4), 30, TimeUnit.SECONDS);
        r4.getTask().addOnCompleteListener(zzc, new zzad(this, r3, r10));
        return r4.getTask();
    L21:
        this.zzk.zzb(r9);     // Catch: RemoteException -> L23
    L24:
        if (Log.isLoggable("Rpc", 3) == false) goto L27;
        Log.d("Rpc", "Messenger failed, fallback to startService");
    L27:
        if (this.zzg.zzb() != 2) goto L29;
        this.zzf.sendBroadcast(r6);
        goto L30
    L29:
        this.zzf.startService(r6);
        goto L30
    L16:
        if (this.zzk == null) goto L27;
    L9:
        r6.setAction("com.google.android.c2dm.intent.REGISTER");
    L32:
        th = move-exception;
        throw th;
    }

    private static synchronized String zzf() {
        monitor-enter(Rpc.class);
        int r3 = zza;     // Catch: Throwable -> L7
        zza = r3 + 1;     // Catch: Throwable -> L7
        String r4 = Integer.toString(r3);     // Catch: Throwable -> L7
        monitor-exit(Rpc.class);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    private static synchronized void zzg(Context r4, Intent r5) {
        monitor-enter(Rpc.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (zzb != null) goto L9;
        Intent r3 = new Intent();     // Catch: Throwable -> L7
        r3.setPackage("com.google.example.invalidpackage");     // Catch: Throwable -> L7
        zzb = PendingIntent.getBroadcast(r4, 0, r3, com.google.android.gms.internal.cloudmessaging.zza.zza);     // Catch: Throwable -> L7
    L9:
        r5.putExtra(MBridgeConstans.DYNAMIC_VIEW_WX_APP, zzb);     // Catch: Throwable -> L7
        monitor-exit(Rpc.class);
    }

    private final void zzh(String r4, @Nullable Bundle r5) {
        SimpleArrayMap r3 = this.zze;
        monitor-enter(r3);
        TaskCompletionSource r6 = (TaskCompletionSource) this.zze.remove(r4);     // Catch: Throwable -> L9
        if (r6 != null) goto L11;
        Log.w("Rpc", "Missing callback for " + r4);     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L11:
        r6.setResult(r5);     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    private static boolean zzi(Bundle r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.containsKey("google.messenger") == false) goto L9;
        return true;
    L9:
        return false;
    }

    @NonNull
    public Task<CloudMessage> getProxiedNotificationData() {
        if (this.zzg.zza() < 241100000) goto L7;
        return zzv.zzb(this.zzf).zzd(5, Bundle.EMPTY).continueWith(zzc, zzab.zza);
    L7:
        return Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
    }

    @NonNull
    public Task<Void> messageHandled(@NonNull CloudMessage r4) {
        if (this.zzg.zza() < 233700000) goto L10;
        Bundle r3 = new Bundle();
        r3.putString("google.message_id", r4.getMessageId());
        Integer r5 = r4.zza();
        if (r5 == null) goto L8;
        r3.putInt("google.product_id", r5.intValue());
    L8:
        return zzv.zzb(this.zzf).zzc(3, r3);
    L10:
        return Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
    }

    @NonNull
    public Task<Bundle> send(@NonNull final Bundle r4) {
        if (this.zzg.zza() >= 12000000) goto L11;
        if (this.zzg.zzb() == 0) goto L9;
        return zze(r4).continueWithTask(zzc, new zzz(this, r4));
    L9:
        return Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
    L11:
        return zzv.zzb(this.zzf).zzd(1, r4).continueWith(zzc, zzaa.zza);
    }

    @NonNull
    public Task<Void> setRetainProxiedNotifications(boolean r3) {
        if (this.zzg.zza() < 241100000) goto L7;
        Bundle r4 = new Bundle();
        r4.putBoolean("proxy_retention", r3);
        return zzv.zzb(this.zzf).zzc(4, r4);
    L7:
        return Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
    }

    final /* synthetic */ Task zzb(Bundle r3, Task r4) throws Exception {
        if (r4.isSuccessful() == true) goto L6;
    L9:
        return r4;
    L6:
        if (zzi((Bundle) r4.getResult()) == false) goto L9;
        return zze(r3).onSuccessTask(zzc, zzx.zza);
    }

    final /* synthetic */ void zzd(String r3, ScheduledFuture r4, Task r5) {
        SimpleArrayMap r6 = this.zze;
        monitor-enter(r6);
        this.zze.remove(r3);     // Catch: Throwable -> L8
        monitor-exit(r6);     // Catch: Throwable -> L8
        r4.cancel(false);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
