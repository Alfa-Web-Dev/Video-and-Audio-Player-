package com.google.android.gms.cast;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Display;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.browser.trusted.f;
import androidx.core.app.NotificationCompat;
import androidx.media3.common.C;
import androidx.media3.common.util.n;
import androidx.mediarouter.media.MediaRouteSelector;
import androidx.mediarouter.media.MediaRouter;
import com.example.common_player.backgroundservice.d;
import com.google.android.gms.cast.internal.Logger;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.internal.cast.zzdw;
import com.google.android.gms.internal.cast.zzdx;
import com.google.android.gms.internal.cast.zzdy;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
@TargetApi(19)
@Deprecated
public abstract class CastRemoteDisplayLocalService extends Service {
    private static final Logger zza = null;
    private static final int zzb = 0;
    private static final Object zzc = null;
    private static final AtomicBoolean zzd = null;

    @Nullable
    @SuppressLint({"StaticFieldLeak"})
    private static CastRemoteDisplayLocalService zze;

    @Nullable
    private String zzf;
    private WeakReference zzg;
    private zzar zzh;
    private NotificationSettings zzi;

    @Nullable
    private Notification zzj;
    private boolean zzk;
    private PendingIntent zzl;
    private CastDevice zzm;

    @Nullable
    private Display zzn;

    @Nullable
    private Context zzo;

    @Nullable
    private ServiceConnection zzp;
    private Handler zzq;
    private MediaRouter zzr;
    private boolean zzs;
    private CastRemoteDisplayClient zzt;
    private final MediaRouter.Callback zzu;
    private final IBinder zzv;

    public interface Callbacks {
        void onRemoteDisplayMuteStateChanged(boolean r3);

        void onRemoteDisplaySessionEnded(@NonNull CastRemoteDisplayLocalService r3);

        void onRemoteDisplaySessionError(@NonNull Status r3);

        void onRemoteDisplaySessionStarted(@NonNull CastRemoteDisplayLocalService r3);

        void onServiceCreated(@NonNull CastRemoteDisplayLocalService r3);
    }

    public static final class NotificationSettings {
        private Notification zza;
        private PendingIntent zzb;
        private String zzc;
        private String zzd;

        public static final class Builder {
            private final NotificationSettings zza;

            public Builder() {
                this.zza = new NotificationSettings(null);
            }

            @NonNull
            public NotificationSettings build() {
                if (NotificationSettings.zza(this.zza) == null) goto L18;
                if (TextUtils.isEmpty(NotificationSettings.zzd(this.zza)) == false) goto L16;
                if (TextUtils.isEmpty(NotificationSettings.zzc(this.zza)) == false) goto L14;
                if (NotificationSettings.zzb(this.zza) == null) goto L27;
                throw new IllegalArgumentException("notificationPendingIntent requires using the default notification");
            L27:
                return this.zza;
            L14:
                throw new IllegalArgumentException("notificationText requires using the default notification");
            L16:
                throw new IllegalArgumentException("notificationTitle requires using the default notification");
            L18:
                if (TextUtils.isEmpty(NotificationSettings.zzd(this.zza)) == false) goto L27;
                if (TextUtils.isEmpty(NotificationSettings.zzc(this.zza)) == false) goto L27;
                if (NotificationSettings.zzb(this.zza) != null) goto L27;
                throw new IllegalArgumentException("At least an argument must be provided");
            }

            @NonNull
            public Builder setNotification(@NonNull Notification r3) {
                NotificationSettings.zze(this.zza, r3);
                return this;
            }

            @NonNull
            public Builder setNotificationPendingIntent(@NonNull PendingIntent r3) {
                NotificationSettings.zzf(this.zza, r3);
                return this;
            }

            @NonNull
            public Builder setNotificationText(@NonNull String r3) {
                NotificationSettings.zzg(this.zza, r3);
                return this;
            }

            @NonNull
            public Builder setNotificationTitle(@NonNull String r3) {
                NotificationSettings.zzh(this.zza, r3);
                return this;
            }
        }

        private NotificationSettings() {
        }

        static /* bridge */ /* synthetic */ Notification zza(NotificationSettings r3) {
            return r3.zza;
        }

        static /* bridge */ /* synthetic */ PendingIntent zzb(NotificationSettings r3) {
            return r3.zzb;
        }

        static /* bridge */ /* synthetic */ String zzc(NotificationSettings r3) {
            return r3.zzd;
        }

        static /* bridge */ /* synthetic */ String zzd(NotificationSettings r3) {
            return r3.zzc;
        }

        static /* bridge */ /* synthetic */ void zze(NotificationSettings r3, Notification r4) {
            r3.zza = r4;
        }

        static /* bridge */ /* synthetic */ void zzf(NotificationSettings r3, PendingIntent r4) {
            r3.zzb = r4;
        }

        static /* bridge */ /* synthetic */ void zzg(NotificationSettings r3, String r4) {
            r3.zzd = r4;
        }

        static /* bridge */ /* synthetic */ void zzh(NotificationSettings r3, String r4) {
            r3.zzc = r4;
        }

        /* synthetic */ NotificationSettings(zzap r3) {
        }

        /* synthetic */ NotificationSettings(NotificationSettings r3, zzap r4) {
            this.zza = r3.zza;
            this.zzb = r3.zzb;
            this.zzc = r3.zzc;
            this.zzd = r3.zzd;
        }
    }

    public static class Options {

        @CastRemoteDisplay.Configuration
        int zza;

        public Options() {
            this.zza = 2;
        }

        @CastRemoteDisplay.Configuration
        public int getConfigPreset() {
            return this.zza;
        }

        public void setConfigPreset(@CastRemoteDisplay.Configuration int r3) {
            this.zza = r3;
        }
    }

    static {
        zza = new Logger("CastRDLocalService");
        zzb = R.id.cast_notification_id;
        zzc = new Object();
        zzd = new AtomicBoolean(false);
    }

    public CastRemoteDisplayLocalService() {
        this.zzs = false;
        this.zzu = new zzag(this);
        this.zzv = new zzao(this);
    }

    @Nullable
    public static CastRemoteDisplayLocalService getInstance() {
        Object r3 = zzc;
        monitor-enter(r3);
        CastRemoteDisplayLocalService r4 = zze;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    protected static void setDebugEnabled() {
        zza.zzb(true);
    }

    public static void startService(@NonNull Context r7, @NonNull Class<? extends CastRemoteDisplayLocalService> r8, @NonNull String r9, @NonNull CastDevice r10, @NonNull NotificationSettings r11, @NonNull Callbacks r12) {
        startServiceWithOptions(r7, r8, r9, r10, new Options(), r11, r12);
    }

    public static void startServiceWithOptions(@NonNull Context r8, @NonNull Class<? extends CastRemoteDisplayLocalService> r9, @NonNull String r10, @NonNull CastDevice r11, @NonNull Options r12, @NonNull NotificationSettings r13, @NonNull Callbacks r14) {
        Logger r3 = zza;
        r3.d("Starting Service", new Object[0]);
        Object r4 = zzc;
        monitor-enter(r4);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (zze == null) goto L9;
        r3.w("An existing service had not been stopped before starting one", new Object[0]);     // Catch: Throwable -> L7
        zzw(true);     // Catch: Throwable -> L7
    L9:
        monitor-exit(r4);     // Catch: Throwable -> L7
        ComponentName r5 = new ComponentName(r8, r9);     // Catch: PackageManager.NameNotFoundException -> L30
        ServiceInfo r6 = r8.getPackageManager().getServiceInfo(r5, 128);     // Catch: PackageManager.NameNotFoundException -> L30
        if (r6 != null) goto L13;
    L17:
        Preconditions.checkNotNull(r8, "activityContext is required.");
        Preconditions.checkNotNull(r9, "serviceClass is required.");
        Preconditions.checkNotNull(r10, "applicationId is required.");
        Preconditions.checkNotNull(r11, "device is required.");
        Preconditions.checkNotNull(r12, "options is required.");
        Preconditions.checkNotNull(r13, "notificationSettings is required.");
        Preconditions.checkNotNull(r14, "callbacks is required.");
        if (NotificationSettings.zza(r13) != null) goto L25;
        if (NotificationSettings.zzb(r13) != null) goto L25;
        throw new IllegalArgumentException("notificationSettings: Either the notification or the notificationPendingIntent must be provided");
    L25:
        if (zzd.getAndSet(true) == false) goto L28;
        r3.e("Service is already being started, startService has been called twice", new Object[0]);
        return;
    L28:
        Intent r7 = new Intent(r8, r9);
        r8.startService(r7);
        ConnectionTracker.getInstance().bindService(r8, r7, new zzai(r10, r11, r12, r13, r8, r14), 64);
        return;
    L13:
        if (r6.exported == false) goto L17;
        throw new IllegalStateException("The service must not be exported, verify the manifest configuration");     // Catch: PackageManager.NameNotFoundException -> L30
    L30:
        e = move-exception;
        throw new IllegalStateException("Service not found, did you forget to configure it in the manifest?", e);
    }

    public static void stopService() {
        zzw(false);
    }

    static /* bridge */ /* synthetic */ Context zza(CastRemoteDisplayLocalService r3) {
        return r3.zzo;
    }

    static /* bridge */ /* synthetic */ ServiceConnection zzb(CastRemoteDisplayLocalService r3) {
        return r3.zzp;
    }

    static /* bridge */ /* synthetic */ CastDevice zzc(CastRemoteDisplayLocalService r3) {
        return r3.zzm;
    }

    static /* bridge */ /* synthetic */ CastRemoteDisplayLocalService zzd() {
        return zze;
    }

    static /* bridge */ /* synthetic */ Logger zze() {
        return zza;
    }

    static /* bridge */ /* synthetic */ Object zzf() {
        return zzc;
    }

    static /* bridge */ /* synthetic */ WeakReference zzg(CastRemoteDisplayLocalService r3) {
        return r3.zzg;
    }

    static /* bridge */ /* synthetic */ AtomicBoolean zzh() {
        return zzd;
    }

    static /* bridge */ /* synthetic */ void zzi(CastRemoteDisplayLocalService r3, Context r4) {
        r3.zzo = null;
    }

    static /* bridge */ /* synthetic */ void zzj(CastRemoteDisplayLocalService r3, Display r4) {
        r3.zzn = null;
    }

    static /* bridge */ /* synthetic */ void zzk(CastRemoteDisplayLocalService r3, ServiceConnection r4) {
        r3.zzp = null;
    }

    static /* bridge */ /* synthetic */ void zzl(CastRemoteDisplayLocalService r3, Display r4) {
        if (r4 != null) goto L5;
        zza.e("Cast Remote Display session created without display", new Object[0]);
        return;
    L5:
        r3.zzn = r4;
        if (r3.zzk == false) goto L8;
        Notification r5 = r3.zzu(true);
        r3.zzj = r5;
        r3.startForeground(zzb, r5);
    L8:
        Callbacks r6 = (Callbacks) r3.zzg.get();
        if (r6 == null) goto L11;
        r6.onRemoteDisplaySessionStarted(r3);
    L11:
        Preconditions.checkNotNull(r3.zzn, "display is required.");
        r3.onCreatePresentation(r3.zzn);
    }

    static /* bridge */ /* synthetic */ void zzm(CastRemoteDisplayLocalService r3, String r4) {
        r3.zzv(r4);
    }

    static /* bridge */ /* synthetic */ void zzn(CastRemoteDisplayLocalService r3, String r4) {
        zza.e("[Instance: %s] %s", new Object[]{r3, "The local service has not been been started, stopping it"});
    }

    static /* bridge */ /* synthetic */ void zzo(CastRemoteDisplayLocalService r3) {
        Callbacks r4 = (Callbacks) r3.zzg.get();
        if (r4 == null) goto L5;
        r4.onRemoteDisplaySessionError(new Status(CastStatusCodes.ERROR_SERVICE_CREATION_FAILED));
    L5:
        stopService();
    }

    static /* bridge */ /* synthetic */ void zzp(CastRemoteDisplayLocalService r3, boolean r4) {
        r3.zzx(r4);
    }

    static /* bridge */ /* synthetic */ void zzq(CastRemoteDisplayLocalService r3, NotificationSettings r4) {
        Preconditions.checkMainThread("updateNotificationSettingsInternal must be called on the main thread");
        if (r3.zzi == null) goto L24;
        if (r3.zzk == true) goto L7;
        Preconditions.checkNotNull(NotificationSettings.zza(r4), "notification is required.");
        Notification r5 = NotificationSettings.zza(r4);
        r3.zzj = r5;
        NotificationSettings.zze(r3.zzi, r5);
    L21:
        r3.startForeground(zzb, r3.zzj);
        return;
    L7:
        if (NotificationSettings.zza(r4) != null) goto L19;
        if (NotificationSettings.zzb(r4) == null) goto L12;
        NotificationSettings.zzf(r3.zzi, NotificationSettings.zzb(r4));
    L12:
        if (TextUtils.isEmpty(NotificationSettings.zzd(r4)) == true) goto L15;
        NotificationSettings.zzh(r3.zzi, NotificationSettings.zzd(r4));
    L15:
        if (TextUtils.isEmpty(NotificationSettings.zzc(r4)) == true) goto L17;
        NotificationSettings.zzg(r3.zzi, NotificationSettings.zzc(r4));
    L17:
        r3.zzj = r3.zzu(true);
        goto L21
    L19:
        throw new IllegalStateException("Current mode is default notification, notification attribute must not be provided");
    L24:
        throw new IllegalStateException("No current notification settings to update");
    }

    static /* bridge */ /* synthetic */ void zzr(boolean r3) {
        zzw(false);
    }

    static /* bridge */ /* synthetic */ boolean zzs(CastRemoteDisplayLocalService r3) {
        return r3.zzs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* bridge */ /* synthetic */ boolean zzt(CastRemoteDisplayLocalService r9, String r10, CastDevice r11, Options r12, NotificationSettings r13, Context r14, ServiceConnection r15, Callbacks r16) {
        r9.zzv("startRemoteDisplaySession");
        Preconditions.checkMainThread("Starting the Cast Remote Display must be done on the main thread");
        Object r3 = zzc;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (zze == null) goto L11;
        zza.w("An existing service had not been stopped before starting one", new Object[0]);     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return false;
    L11:
        zze = r9;     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        r9.zzg = new WeakReference(r16);
        r9.zzf = r10;
        r9.zzm = r11;
        r9.zzo = r14;
        r9.zzp = r15;
        if (r9.zzr != null) goto L16;
        r9.zzr = MediaRouter.getInstance(r9.getApplicationContext());
    L16:
        Preconditions.checkNotNull(r9.zzf, "applicationId is required.");
        MediaRouteSelector r17 = new MediaRouteSelector.Builder().addControlCategory(CastMediaControlIntent.categoryForCast(r9.zzf)).build();
        r9.zzv("addMediaRouterCallback");
        r9.zzr.addCallback(r17, r9.zzu, 4);
        r9.zzj = NotificationSettings.zza(r13);
        Object[] r18 = 0;
        r9.zzh = new zzar(null);
        IntentFilter r19 = new IntentFilter();
        r19.addAction("com.google.android.gms.cast.remote_display.ACTION_NOTIFICATION_DISCONNECT");
        r19.addAction("com.google.android.gms.cast.remote_display.ACTION_SESSION_ENDED");
        if (PlatformVersion.isAtLeastT() == false) goto L19;
        a.a(r9, r9.zzh, r19, 4);
    L20:
        NotificationSettings r110 = new NotificationSettings(r13, r18 == true ? 1 : 0);
        r9.zzi = r110;
        if (NotificationSettings.zza(r110) != null) goto L23;
        r9.zzk = true;
        r9.zzj = r9.zzu(false);
    L24:
        r9.startForeground(zzb, r9.zzj);
        r9.zzv("startRemoteDisplay");
        Intent r111 = new Intent("com.google.android.gms.cast.remote_display.ACTION_SESSION_ENDED");
        Preconditions.checkNotNull(r9.zzo, "activityContext is required.");
        r111.setPackage(r9.zzo.getPackageName());
        PendingIntent r7 = PendingIntent.getBroadcast(r9, 0, r111, zzdx.zza);
        zzal r8 = new zzal(r9);
        Preconditions.checkNotNull(r9.zzf, "applicationId is required.");
        r9.zzt.zze(r11, r9.zzf, r12.getConfigPreset(), r7, r8).addOnCompleteListener(new zzam(r9));
        Callbacks r112 = (Callbacks) r9.zzg.get();
        if (r112 != null) goto L27;
        return true;
    L27:
        r112.onServiceCreated(r9);
        return true;
    L23:
        r9.zzk = false;
        r9.zzj = NotificationSettings.zza(r9.zzi);
        goto L24
    L19:
        zzdw.zza(r9, r9.zzh, r19);
        goto L20
    }

    private final Notification zzu(boolean r5) {
        zzv("createDefaultNotification");
        String r3 = NotificationSettings.zzd(this.zzi);
        String r4 = NotificationSettings.zzc(this.zzi);
        if (r5 == false) goto L5;
        int r6 = R.string.cast_notification_connected_message;
        int r7 = R.drawable.cast_ic_notification_on;
    L7:
        if (TextUtils.isEmpty(r3) == false) goto L10;
        r3 = (String) getPackageManager().getApplicationLabel(getApplicationInfo());
    L10:
        if (TextUtils.isEmpty(r4) == false) goto L12;
        r4 = getString(r6, new Object[]{this.zzm.getFriendlyName()});
    L12:
        NotificationCompat.Builder r8 = new NotificationCompat.Builder(this, "cast_remote_display_local_service").setContentTitle(r3).setContentText(r4).setContentIntent(NotificationSettings.zzb(this.zzi)).setSmallIcon(r7).setOngoing(true);
        String r9 = getString(R.string.cast_notification_disconnect);
        if (this.zzl != null) goto L16;
        Preconditions.checkNotNull(this.zzo, "activityContext is required.");
        Intent r10 = new Intent("com.google.android.gms.cast.remote_display.ACTION_NOTIFICATION_DISCONNECT");
        r10.setPackage(this.zzo.getPackageName());
        this.zzl = PendingIntent.getBroadcast(this, 0, r10, zzdx.zza | C.BUFFER_FLAG_FIRST_SAMPLE);
    L16:
        return r8.addAction(android.R.drawable.ic_menu_close_clear_cancel, r9, this.zzl).build();
    L5:
        r6 = R.string.cast_notification_connecting_message;
        r7 = R.drawable.cast_ic_notification_connecting;
        goto L7
    }

    private final void zzv(String r3) {
        zza.d("[Instance: %s] %s", new Object[]{this, r3});
    }

    private static void zzw(boolean r4) {
        Logger r3 = zza;
        r3.d("Stopping Service", new Object[0]);
        zzd.set(false);
        Object r5 = zzc;
        monitor-enter(r5);
        CastRemoteDisplayLocalService r6 = zze;     // Catch: Throwable -> L16
        if (r6 == null) goto L18;
        zze = null;     // Catch: Throwable -> L16
        monitor-exit(r5);     // Catch: Throwable -> L16
        if (r6.zzq != null) goto L11;
        return;
    L11:
        if (Looper.myLooper() == Looper.getMainLooper()) goto L14;
        r6.zzq.post(new zzaj(r6, r4));
        return;
    L14:
        r6.zzx(r4);
        return;
    L18:
        r3.e("Service is already being stopped", new Object[0]);     // Catch: Throwable -> L16
        monitor-exit(r5);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    private final void zzx(boolean r3) {
        zzv("Stopping Service");
        Preconditions.checkMainThread("stopServiceInstanceInternal must be called on the main thread");
        if (r3 == true) goto L8;
        if (this.zzr == null) goto L8;
        zzv("Setting default route");
        MediaRouter r4 = this.zzr;
        r4.selectRoute(r4.getDefaultRoute());
    L8:
        if (this.zzh == null) goto L10;
        zzv("Unregistering notification receiver");
        unregisterReceiver(this.zzh);
    L10:
        zzv("stopRemoteDisplaySession");
        zzv("stopRemoteDisplay");
        this.zzt.stopRemoteDisplay().addOnCompleteListener(new zzan(this));
        Callbacks r5 = (Callbacks) this.zzg.get();
        if (r5 == null) goto L13;
        r5.onRemoteDisplaySessionEnded(this);
    L13:
        onDismissPresentation();
        zzv("Stopping the remote display Service");
        stopForeground(true);
        stopSelf();
        if (this.zzr == null) goto L16;
        Preconditions.checkMainThread("CastRemoteDisplayLocalService calls must be done on the main thread");
        zzv("removeMediaRouterCallback");
        this.zzr.removeCallback(this.zzu);
    L16:
        Context r6 = this.zzo;
        ServiceConnection r7 = this.zzp;
        if (r6 == null) goto L22;
        if (r7 == null) goto L22;
        ConnectionTracker.getInstance().unbindService(r6, r7);     // Catch: IllegalArgumentException -> L21
    L21:
        zzv("No need to unbind service, already unbound");
    L22:
        this.zzp = null;
        this.zzo = null;
        this.zzf = null;
        this.zzj = null;
        this.zzn = null;
    }

    @Nullable
    protected Display getCastRemoteDisplay() {
        return this.zzn;
    }

    @Override // android.app.Service
    @NonNull
    public IBinder onBind(@NonNull Intent r3) {
        zzv("onBind");
        return this.zzv;
    }

    @Override // android.app.Service
    public void onCreate() {
        zzv("onCreate");
        super.onCreate();
        zzdy r3 = new zzdy(getMainLooper());
        this.zzq = r3;
        r3.postDelayed(new zzah(this), 100);
        if (this.zzt != null) goto L6;
        this.zzt = CastRemoteDisplay.getClient(this);
    L6:
        if (PlatformVersion.isAtLeastO() == true) goto L8;
        return;
    L8:
        NotificationManager r4 = (NotificationManager) getSystemService(NotificationManager.class);
        n.a();
        NotificationChannel r5 = f.a("cast_remote_display_local_service", getString(R.string.cast_notification_default_channel_name), 2);
        d.a(r5, false);
        androidx.browser.trusted.d.a(r4, r5);
    }

    public abstract void onCreatePresentation(@NonNull Display r3);

    public abstract void onDismissPresentation();

    @Override // android.app.Service
    public int onStartCommand(@NonNull Intent r3, int r4, int r5) {
        zzv("onStartCommand");
        this.zzs = true;
        return 2;
    }

    @Deprecated
    public void updateNotificationSettings(@NonNull NotificationSettings r3) {
        if (PlatformVersion.isAtLeastS() == false) goto L5;
        return;
    L5:
        Preconditions.checkNotNull(r3, "notificationSettings is required.");
        Preconditions.checkNotNull(this.zzq, "Service is not ready yet.");
        this.zzq.post(new zzak(this, r3));
    }
}
