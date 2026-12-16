package com.google.android.gms.cloudmessaging;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import java.lang.ref.SoftReference;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public abstract class CloudMessagingReceiver extends BroadcastReceiver {

    @Nullable
    private static SoftReference zza;

    @Nullable
    private static SoftReference zzb;

    public static final class IntentActionKeys {

        @NonNull
        public static final String NOTIFICATION_DISMISS = "com.google.firebase.messaging.NOTIFICATION_DISMISS";

        @NonNull
        public static final String NOTIFICATION_OPEN = "com.google.firebase.messaging.NOTIFICATION_OPEN";

        private IntentActionKeys() {
        }
    }

    public static final class IntentKeys {

        @NonNull
        public static final String PENDING_INTENT = "pending_intent";

        @NonNull
        public static final String WRAPPED_INTENT = "wrapped_intent";

        private IntentKeys() {
        }
    }

    public CloudMessagingReceiver() {
    }

    @WorkerThread
    private final int zzb(@NonNull Context r4, @NonNull Intent r5) {
        PendingIntent r3 = (PendingIntent) r5.getParcelableExtra(IntentKeys.PENDING_INTENT);
        if (r3 != null) goto L17;
    L7:
        Bundle r6 = r5.getExtras();
        if (r6 == null) goto L10;
        r6.remove(IntentKeys.PENDING_INTENT);
    L12:
        if (Objects.equals(r5.getAction(), IntentActionKeys.NOTIFICATION_DISMISS) == false) goto L15;
        onNotificationDismissed(r4, r6);
        return -1;
    L15:
        Log.e("CloudMessagingReceiver", "Unknown notification action");
        return 500;
    L10:
        r6 = new Bundle();
        goto L12
    L17:
        r3.send();     // Catch: PendingIntent.CanceledException -> L6
    L6:
        Log.e("CloudMessagingReceiver", "Notification pending intent canceled");
        goto L7
    }

    @NonNull
    protected Executor getBroadcastExecutor() {
        monitor-enter(CloudMessagingReceiver.class);
        SoftReference r3 = zza;     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        ExecutorService r4 = (ExecutorService) r3.get();     // Catch: Throwable -> L7
    L10:
        if (r4 != null) goto L12;
        com.google.android.gms.internal.cloudmessaging.zze.zza();     // Catch: Throwable -> L7
        r4 = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool(new NamedThreadFactory("firebase-iid-executor")));     // Catch: Throwable -> L7
        zza = new SoftReference(r4);     // Catch: Throwable -> L7
    L12:
        monitor-exit(CloudMessagingReceiver.class);     // Catch: Throwable -> L7
        return r4;
    L9:
        r4 = null;
    L7:
        th = move-exception;
        throw th;
    }

    @WorkerThread
    protected abstract int onMessageReceive(@NonNull Context r3, @NonNull CloudMessage r4);

    @WorkerThread
    protected void onNotificationDismissed(@NonNull Context r3, @NonNull Bundle r4) {
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(@NonNull final Context r8, @NonNull final Intent r9) {
        if (r9 != null) goto L4;
        return;
    L4:
        final boolean r4 = isOrderedBroadcast();
        final BroadcastReceiver.PendingResult r5 = goAsync();
        getBroadcastExecutor().execute(new zzh(this, r9, r8, r4, r5));
    }

    final /* synthetic */ void zza(Intent r17, final Context r18, boolean r19, BroadcastReceiver.PendingResult r20) {
        Parcelable r4 = r17.getParcelableExtra(IntentKeys.WRAPPED_INTENT);     // Catch: Throwable -> L6
        Executor r6 = null;
        if ((r4 instanceof Intent) == false) goto L8;
        Intent r5 = (Intent) r4;     // Catch: Throwable -> L6
    L9:
        if (r5 == null) goto L12;
        int r3 = zzb(r18, r5);     // Catch: Throwable -> L6
    L32:
        if (r19 == false) goto L35;
        if (r20 == null) goto L35;
        r20.setResultCode(r3);     // Catch: Throwable -> L6
    L35:
        if (r20 == null) goto L48;
        r20.finish();
        return;
    L48:
        return;
    L12:
        if (r17.getExtras() != null) goto L14;
        r3 = 500;
        goto L32
    L14:
        final CloudMessage r7 = new CloudMessage(r17);     // Catch: Throwable -> L6
        final CountDownLatch r8 = new CountDownLatch(1);     // Catch: Throwable -> L6
        monitor-enter(CloudMessagingReceiver.class);     // Catch: Throwable -> L6
        SoftReference r9 = zzb;     // Catch: Throwable -> L19
        if (r9 == null) goto L21;
        r6 = (Executor) r9.get();     // Catch: Throwable -> L19
    L21:
        if (r6 != null) goto L23;
        com.google.android.gms.internal.cloudmessaging.zze.zza();     // Catch: Throwable -> L19
        ThreadPoolExecutor r10 = new ThreadPoolExecutor(1, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("pscm-ack-executor"));     // Catch: Throwable -> L19
        r10.allowCoreThreadTimeOut(true);     // Catch: Throwable -> L19
        r6 = Executors.unconfigurableExecutorService(r10);     // Catch: Throwable -> L19
        zzb = new SoftReference(r6);     // Catch: Throwable -> L19
    L23:
        monitor-exit(CloudMessagingReceiver.class);     // Catch: Throwable -> L19
        r6.execute(new zzg(r18, r7, r8));     // Catch: Throwable -> L6
        int r11 = onMessageReceive(r18, r7);     // Catch: Throwable -> L6
    L29:
        e = move-exception;
        Log.w("CloudMessagingReceiver", "Message ack failed: ".concat(e.toString()));     // Catch: Throwable -> L6
    L31:
        r3 = r11;
        goto L32
    L26:
        if (r8.await(TimeUnit.SECONDS.toMillis(1), TimeUnit.MILLISECONDS) == true) goto L31;
        Log.w("CloudMessagingReceiver", "Message ack timed out");     // Catch: Throwable -> L6 InterruptedException -> L29
    L19:
        th = move-exception;
        throw th;     // Catch: Throwable -> L6
    L8:
        r5 = null;
    L6:
        th = move-exception;
        if (r20 == null) goto L42;
        r20.finish();
    L42:
        throw th;
    }
}
