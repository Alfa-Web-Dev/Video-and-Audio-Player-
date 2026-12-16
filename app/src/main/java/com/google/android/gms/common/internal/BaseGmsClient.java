package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.AttributionSource;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.wrappers.AttributionSourceWrapper;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public abstract class BaseGmsClient<T extends IInterface> {

    @KeepForSdk
    public static final int CONNECT_STATE_CONNECTED = 4;

    @KeepForSdk
    public static final int CONNECT_STATE_DISCONNECTED = 1;

    @KeepForSdk
    public static final int CONNECT_STATE_DISCONNECTING = 5;

    @NonNull
    @KeepForSdk
    public static final String DEFAULT_ACCOUNT = "<<default account>>";

    @NonNull
    @KeepForSdk
    public static final String[] GOOGLE_PLUS_REQUIRED_FEATURES = null;

    @NonNull
    @KeepForSdk
    public static final String KEY_PENDING_INTENT = "pendingIntent";
    private static final Feature[] zze = null;

    @Nullable
    private volatile String zzA;

    @Nullable
    private volatile AttributionSourceWrapper zzB;

    @Nullable
    private ConnectionResult zzC;
    private boolean zzD;

    @Nullable
    private volatile zzj zzE;

    @VisibleForTesting
    zzs zza;
    final Handler zzb;

    @NonNull
    @VisibleForTesting
    protected ConnectionProgressReportCallbacks zzc;

    @NonNull
    @VisibleForTesting
    protected AtomicInteger zzd;
    private int zzf;
    private long zzg;
    private long zzh;
    private int zzi;
    private long zzj;

    @Nullable
    private volatile String zzk;
    private final Context zzl;
    private final Looper zzm;
    private final GmsClientSupervisor zzn;
    private final GoogleApiAvailabilityLight zzo;
    private final Object zzp;
    private final Object zzq;

    @Nullable
    private IGmsServiceBroker zzr;

    @Nullable
    private IInterface zzs;
    private final ArrayList zzt;

    @Nullable
    private zze zzu;
    private int zzv;

    @Nullable
    private final BaseConnectionCallbacks zzw;

    @Nullable
    private final BaseOnConnectionFailedListener zzx;
    private final int zzy;

    @Nullable
    private final String zzz;

    @KeepForSdk
    public interface BaseConnectionCallbacks {

        @KeepForSdk
        public static final int CAUSE_DEAD_OBJECT_EXCEPTION = 3;

        @KeepForSdk
        public static final int CAUSE_SERVICE_DISCONNECTED = 1;

        @KeepForSdk
        void onConnected(@Nullable Bundle r3);

        @KeepForSdk
        void onConnectionSuspended(int r3);
    }

    @KeepForSdk
    public interface BaseOnConnectionFailedListener {
        @KeepForSdk
        void onConnectionFailed(@NonNull ConnectionResult r3);
    }

    @KeepForSdk
    public interface ConnectionProgressReportCallbacks {
        @KeepForSdk
        void onReportServiceBinding(@NonNull ConnectionResult r3);
    }

    protected class LegacyClientCallbackAdapter implements ConnectionProgressReportCallbacks {
        final /* synthetic */ BaseGmsClient zza;

        @KeepForSdk
        public LegacyClientCallbackAdapter(BaseGmsClient r3) {
            java.util.Objects.requireNonNull(r3);
            this.zza = r3;
        }

        @Override // com.google.android.gms.common.internal.BaseGmsClient.ConnectionProgressReportCallbacks
        public final void onReportServiceBinding(@NonNull ConnectionResult r3) {
            if (r3.isSuccess() == false) goto L6;
            BaseGmsClient r4 = this.zza;
            r4.getRemoteService(null, r4.getScopes());
            return;
        L6:
            BaseGmsClient r5 = this.zza;
            if (r5.zzl() == null) goto L10;
            r5.zzl().onConnectionFailed(r3);
            return;
        }
    }

    @KeepForSdk
    public interface SignOutCallbacks {
        @KeepForSdk
        void onSignOutComplete();
    }

    static {
        zze = new Feature[0];
        GOOGLE_PLUS_REQUIRED_FEATURES = new String[]{"service_esmobile", "service_googleme"};
    }

    @KeepForSdk
    @VisibleForTesting
    protected BaseGmsClient(@NonNull Context r4, @NonNull Handler r5, @NonNull GmsClientSupervisor r6, @NonNull GoogleApiAvailabilityLight r7, int r8, @Nullable BaseConnectionCallbacks r9, @Nullable BaseOnConnectionFailedListener r10) {
        this.zzk = null;
        this.zzp = new Object();
        this.zzq = new Object();
        this.zzt = new ArrayList();
        this.zzv = 1;
        this.zzC = null;
        this.zzD = false;
        this.zzE = null;
        this.zzd = new AtomicInteger(0);
        Preconditions.checkNotNull(r4, "Context must not be null");
        this.zzl = r4;
        Preconditions.checkNotNull(r5, "Handler must not be null");
        this.zzb = r5;
        this.zzm = r5.getLooper();
        Preconditions.checkNotNull(r6, "Supervisor must not be null");
        this.zzn = r6;
        Preconditions.checkNotNull(r7, "API availability must not be null");
        this.zzo = r7;
        this.zzy = r8;
        this.zzw = r9;
        this.zzx = r10;
        this.zzz = null;
    }

    private final void zzp(int r13, @Nullable IInterface r14) {
        boolean r3 = false;
        if (r13 == 4) goto L5;
        boolean r4 = false;
    L6:
        if (r14 != null) goto L8;
        boolean r5 = false;
    L9:
        if (r4 != r5) goto L11;
        r3 = true;
    L11:
        Preconditions.checkArgument(r3);
        Object r6 = this.zzp;
        monitor-enter(r6);
        this.zzv = r13;     // Catch: Throwable -> L21
        this.zzs = r14;     // Catch: Throwable -> L21
        Bundle r7 = null;
        if (r13 != 1) goto L16;
        zze r8 = this.zzu;     // Catch: Throwable -> L21
        if (r8 == null) goto L54;
        GmsClientSupervisor r9 = this.zzn;     // Catch: Throwable -> L21
        String r10 = this.zza.zza();     // Catch: Throwable -> L21
        Preconditions.checkNotNull(r10);     // Catch: Throwable -> L21
        r9.zzb(r10, this.zza.zzb(), 4225, r8, zza(), this.zza.zzc());     // Catch: Throwable -> L21
        this.zzu = null;     // Catch: Throwable -> L21
    L54:
        monitor-exit(r6);     // Catch: Throwable -> L21
        return;
    L16:
        if (r13 == 2) goto L23;
        if (r13 == 3) goto L23;
        if (r13 != 4) goto L54;
        Preconditions.checkNotNull(r14);     // Catch: Throwable -> L21
        onConnectedLocked(r14);     // Catch: Throwable -> L21
    L23:
        zze r11 = this.zzu;     // Catch: Throwable -> L21
        if (r11 == null) goto L28;
        zzs r12 = this.zza;     // Catch: Throwable -> L21
        if (r12 == null) goto L28;
        String r15 = r12.zza();     // Catch: Throwable -> L21
        String r16 = r12.zzb();     // Catch: Throwable -> L21
        StringBuilder r17 = new StringBuilder((String.valueOf(r15).length() + 70) + String.valueOf(r16).length());     // Catch: Throwable -> L21
        r17.append("Calling connect() while still connected, missing disconnect() for ");     // Catch: Throwable -> L21
        r17.append(r15);     // Catch: Throwable -> L21
        r17.append(" on ");     // Catch: Throwable -> L21
        r17.append(r16);     // Catch: Throwable -> L21
        Log.e("GmsClient", r17.toString());     // Catch: Throwable -> L21
        GmsClientSupervisor r18 = this.zzn;     // Catch: Throwable -> L21
        String r19 = this.zza.zza();     // Catch: Throwable -> L21
        Preconditions.checkNotNull(r19);     // Catch: Throwable -> L21
        r18.zzb(r19, this.zza.zzb(), 4225, r11, zza(), this.zza.zzc());     // Catch: Throwable -> L21
        this.zzd.incrementAndGet();     // Catch: Throwable -> L21
    L28:
        zze r110 = new zze(this, this.zzd.get());     // Catch: Throwable -> L21
        this.zzu = r110;     // Catch: Throwable -> L21
        if (this.zzv == 3) goto L31;
    L33:
        zzs r20 = new zzs(getStartServicePackage(), getStartServiceAction(), false, 4225, getUseDynamicLookup());     // Catch: Throwable -> L21
    L34:
        this.zza = r20;     // Catch: Throwable -> L21
        if (r20.zzc() == true) goto L37;
    L41:
        GmsClientSupervisor r21 = this.zzn;     // Catch: Throwable -> L21
        String r22 = this.zza.zza();     // Catch: Throwable -> L21
        Preconditions.checkNotNull(r22);     // Catch: Throwable -> L21
        String r23 = this.zza.zzb();     // Catch: Throwable -> L21
        String r24 = zza();     // Catch: Throwable -> L21
        boolean r25 = this.zza.zzc();     // Catch: Throwable -> L21
        ConnectionResult r111 = r21.zza(new zzn(r22, r23, 4225, r25), r110, r24, getBindServiceExecutor());     // Catch: Throwable -> L21
        if (r111.isSuccess() == true) goto L54;
        String r26 = this.zza.zza();     // Catch: Throwable -> L21
        String r27 = this.zza.zzb();     // Catch: Throwable -> L21
        StringBuilder r28 = new StringBuilder((String.valueOf(r26).length() + 34) + String.valueOf(r27).length());     // Catch: Throwable -> L21
        r28.append("unable to connect to service: ");     // Catch: Throwable -> L21
        r28.append(r26);     // Catch: Throwable -> L21
        r28.append(" on ");     // Catch: Throwable -> L21
        r28.append(r27);     // Catch: Throwable -> L21
        Log.w("GmsClient", r28.toString());     // Catch: Throwable -> L21
        if (r111.getErrorCode() != (-1)) goto L46;
        int r112 = 16;
    L48:
        if (r111.getResolution() == null) goto L50;
        r7 = new Bundle();     // Catch: Throwable -> L21
        r7.putParcelable(KEY_PENDING_INTENT, r111.getResolution());     // Catch: Throwable -> L21
    L50:
        zzb(r112, r7, this.zzd.get());     // Catch: Throwable -> L21
        goto L54
    L46:
        r112 = r111.getErrorCode();     // Catch: Throwable -> L21
        goto L48
    L37:
        if (getMinApkVersion() >= 17895000) goto L41;
        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.zza.zza())));     // Catch: Throwable -> L21
    L31:
        if (getLocalStartServiceAction() == null) goto L33;
        r20 = new zzs(getContext().getPackageName(), getLocalStartServiceAction(), true, 4225, false);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    L8:
        r5 = true;
        goto L9
    L5:
        r4 = true;
        goto L6
    }

    @KeepForSdk
    public void checkAvailabilityAndConnect() {
        int r3 = this.zzo.isGooglePlayServicesAvailable(this.zzl, getMinApkVersion());
        if (r3 == 0) goto L6;
        zzp(1, null);
        triggerNotAvailable(new LegacyClientCallbackAdapter(this), r3, null);
        return;
    L6:
        connect(new LegacyClientCallbackAdapter(this));
    }

    @KeepForSdk
    protected final void checkConnected() {
        if (isConnected() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
    }

    @KeepForSdk
    public void connect(@NonNull ConnectionProgressReportCallbacks r3) {
        Preconditions.checkNotNull(r3, "Connection progress callbacks cannot be null.");
        this.zzc = r3;
        zzp(2, null);
    }

    @Nullable
    @KeepForSdk
    protected abstract T createServiceInterface(@NonNull IBinder r3);

    @KeepForSdk
    public void disconnect() {
        this.zzd.incrementAndGet();
        ArrayList r3 = this.zzt;
        monitor-enter(r3);
        int r4 = r3.size();     // Catch: Throwable -> L7
        int r5 = 0;
    L5:
        if (r5 >= r4) goto L9;
        ((zzc) r3.get(r5)).zzf();     // Catch: Throwable -> L7
        r5 = r5 + 1;     // Catch: Throwable -> L7
        goto L5
    L9:
        r3.clear();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        Object r6 = this.zzq;
        monitor-enter(r6);
        this.zzr = null;     // Catch: Throwable -> L18
        monitor-exit(r6);     // Catch: Throwable -> L18
        zzp(1, null);
        return;
    L18:
        th = move-exception;
        throw th;
    L7:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    public void dump(@NonNull String r19, @NonNull FileDescriptor r20, @NonNull PrintWriter r21, @NonNull String[] r22) {
        Object r3 = this.zzp;
        monitor-enter(r3);
        int r4 = this.zzv;     // Catch: Throwable -> L54
        IInterface r5 = this.zzs;     // Catch: Throwable -> L54
        monitor-exit(r3);     // Catch: Throwable -> L54
        Object r6 = this.zzq;
        monitor-enter(r6);
        IGmsServiceBroker r7 = this.zzr;     // Catch: Throwable -> L51
        monitor-exit(r6);     // Catch: Throwable -> L51
        r21.append(r19).append("mConnectState=");
        if (r4 == 1) goto L23;
        if (r4 == 2) goto L22;
        if (r4 != 3) goto L15;
        r21.print("LOCAL_CONNECTING");
    L24:
        r21.append(" mService=");
        if (r5 != null) goto L27;
        r21.append("null");
    L28:
        r21.append(" mServiceBroker=");
        if (r7 != null) goto L31;
        r21.println("null");
    L32:
        SimpleDateFormat r8 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.zzh <= 0) goto L37;
        PrintWriter r9 = r21.append(r19).append("lastConnectedTime=");
        long r11 = this.zzh;
        String r13 = r8.format(new Date(r11));
        StringBuilder r10 = new StringBuilder((String.valueOf(r11).length() + 1) + String.valueOf(r13).length());
        r10.append(r11);
        r10.append(" ");
        r10.append(r13);
        r9.println(r10.toString());
    L37:
        if (this.zzg <= r9) goto L48;
        r21.append(r19).append("lastSuspendedCause=");
        int r12 = this.zzf;
        if (r12 == 1) goto L45;
        if (r12 == 2) goto L44;
        if (r12 == 3) goto L43;
        r21.append(String.valueOf(r12));
    L46:
        PrintWriter r14 = r21.append(" lastSuspendedTime=");
        long r15 = this.zzg;
        String r16 = r8.format(new Date(r15));
        StringBuilder r17 = new StringBuilder((String.valueOf(r15).length() + 1) + String.valueOf(r16).length());
        r17.append(r15);
        r17.append(" ");
        r17.append(r16);
        r14.println(r17.toString());
        goto L48
    L43:
        r21.append("CAUSE_DEAD_OBJECT_EXCEPTION");
        goto L46
    L44:
        r21.append("CAUSE_NETWORK_LOST");
        goto L46
    L45:
        r21.append("CAUSE_SERVICE_DISCONNECTED");
    L48:
        if (this.zzj <= 0) goto L61;
        r21.append(r19).append("lastFailedStatus=").append(CommonStatusCodes.getStatusCodeString(this.zzi));
        PrintWriter r18 = r21.append(" lastFailedTime=");
        long r23 = this.zzj;
        String r24 = r8.format(new Date(r23));
        StringBuilder r25 = new StringBuilder((String.valueOf(r23).length() + 1) + String.valueOf(r24).length());
        r25.append(r23);
        r25.append(" ");
        r25.append(r24);
        r18.println(r25.toString());
        return;
    L61:
        return;
    L31:
        r21.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(r7.asBinder())));
        goto L32
    L27:
        r21.append(getServiceDescriptor()).append("@").append(Integer.toHexString(System.identityHashCode(r5.asBinder())));
        goto L28
    L15:
        if (r4 != 4) goto L17;
        r21.print("CONNECTED");
        goto L24
    L17:
        if (r4 == 5) goto L19;
        r21.print("UNKNOWN");
        goto L24
    L19:
        r21.print("DISCONNECTING");
        goto L24
    L22:
        r21.print("REMOTE_CONNECTING");
        goto L24
    L23:
        r21.print("DISCONNECTED");
    L51:
        th = move-exception;
        throw th;
    L54:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    protected boolean enableLocalFallback() {
        return false;
    }

    @Nullable
    @KeepForSdk
    public Account getAccount() {
        return null;
    }

    @NonNull
    @KeepForSdk
    public Feature[] getApiFeatures() {
        return zze;
    }

    @Nullable
    @KeepForSdk
    public AttributionSourceWrapper getAttributionSourceWrapper() {
        return this.zzB;
    }

    @Nullable
    @KeepForSdk
    public final Feature[] getAvailableFeatures() {
        zzj r3 = this.zzE;
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.zzb;
    }

    @Nullable
    @KeepForSdk
    protected Executor getBindServiceExecutor() {
        return null;
    }

    @Nullable
    @KeepForSdk
    public Bundle getConnectionHint() {
        return null;
    }

    @NonNull
    @KeepForSdk
    public final Context getContext() {
        return this.zzl;
    }

    @NonNull
    @KeepForSdk
    public String getEndpointPackageName() {
        if (isConnected() == false) goto L9;
        zzs r3 = this.zza;
        if (r3 == null) goto L9;
        return r3.zzb();
    L9:
        throw new RuntimeException("Failed to connect when checking package");
    }

    @KeepForSdk
    public int getGCoreServiceId() {
        return this.zzy;
    }

    @NonNull
    @KeepForSdk
    protected Bundle getGetServiceRequestExtraArgs() {
        return new Bundle();
    }

    @Nullable
    @KeepForSdk
    public String getLastDisconnectMessage() {
        return this.zzk;
    }

    @Nullable
    @KeepForSdk
    protected String getLocalStartServiceAction() {
        return null;
    }

    @NonNull
    @KeepForSdk
    public final Looper getLooper() {
        return this.zzm;
    }

    @KeepForSdk
    public int getMinApkVersion() {
        return GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
    }

    @KeepForSdk
    @WorkerThread
    public void getRemoteService(@Nullable IAccountAccessor r19, @NonNull Set<Scope> r20) {
        Bundle r3 = getGetServiceRequestExtraArgs();
        if (Build.VERSION.SDK_INT >= 31) goto L7;
        String r4 = this.zzA;
    L5:
        String r17 = r4;
        int r5 = this.zzy;
        int r6 = GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
        Scope[] r9 = GetServiceRequest.zza;
        Bundle r10 = new Bundle();
        Feature[] r12 = GetServiceRequest.zzb;
        GetServiceRequest r7 = new GetServiceRequest(6, r5, r6, null, null, r9, r10, null, r12, r12, true, 0, false, r17);
        r7.zzf = this.zzl.getPackageName();
        r7.zzi = r3;
        if (r20 == null) goto L20;
        r7.zzh = (Scope[]) r20.toArray(new Scope[0]);
    L20:
        if (requiresSignIn() == false) goto L28;
        Account r8 = getAccount();
        if (r8 != null) goto L24;
        r8 = new Account("<<default account>>", "com.google");
    L24:
        r7.zzj = r8;
        if (r19 == null) goto L30;
        r7.zzg = r19.asBinder();
    L30:
        r7.zzk = zze;
        r7.zzl = getApiFeatures();
        if (usesClientTelemetry() == false) goto L60;
        r7.zzo = true;
    L60:
        Object r11 = this.zzq;     // Catch: RuntimeException -> L45 RemoteException -> L47 SecurityException -> L49 DeadObjectException -> L51
        monitor-enter(r11);     // Catch: RuntimeException -> L45 RemoteException -> L47 SecurityException -> L49 DeadObjectException -> L51
        IGmsServiceBroker r13 = this.zzr;     // Catch: Throwable -> L38
        if (r13 == null) goto L40;
        r13.getService(new zzd(this, this.zzd.get()), r7);     // Catch: Throwable -> L38
    L41:
        monitor-exit(r11);     // Catch: Throwable -> L38
        return;
    L40:
        Log.w("GmsClient", "mServiceBroker is null, client disconnected");     // Catch: Throwable -> L38
    L38:
        th = move-exception;
        throw th;     // Catch: RuntimeException -> L45 RemoteException -> L47 SecurityException -> L49 DeadObjectException -> L51
    L51:
        e = move-exception;
        Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
        triggerConnectionSuspended(3);
        return;
    L47:
        e = e;
    L53:
        Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
        onPostInitHandler(8, null, null, this.zzd.get());
        return;
    L49:
        e = move-exception;
        throw e;
    L45:
        e = e;
        goto L53
    L28:
        if (requiresAccount() == false) goto L30;
        r7.zzj = getAccount();
        goto L30
    L7:
        if (this.zzB != null) goto L9;
        r4 = this.zzA;
        goto L5
    L9:
        AttributionSource r14 = this.zzB.getAttributionSource();
        if (r14 != null) goto L13;
        r4 = this.zzA;
        goto L5
    L13:
        if (a.a(r14) != null) goto L15;
        r4 = this.zzA;
        goto L5
    L15:
        r4 = a.a(r14);
        goto L5
    }

    @NonNull
    @KeepForSdk
    protected Set<Scope> getScopes() {
        return Collections.EMPTY_SET;
    }

    @NonNull
    @KeepForSdk
    public final T getService() throws DeadObjectException {
        Object r3 = this.zzp;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.zzv == 5) goto L12;
        checkConnected();     // Catch: Throwable -> L9
        IInterface r4 = this.zzs;     // Catch: Throwable -> L9
        Preconditions.checkNotNull(r4, "Client is connected but service is null");     // Catch: Throwable -> L9
        T r5 = (T) r4;     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return r5;
    L12:
        throw new DeadObjectException();     // Catch: Throwable -> L9
    }

    @Nullable
    @KeepForSdk
    public IBinder getServiceBrokerBinder() {
        Object r3 = this.zzq;
        monitor-enter(r3);
        IGmsServiceBroker r4 = this.zzr;     // Catch: Throwable -> L9
        if (r4 != null) goto L11;
        monitor-exit(r3);     // Catch: Throwable -> L9
        return null;
    L11:
        IBinder r5 = r4.asBinder();     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return r5;
    L9:
        th = move-exception;
        throw th;
    }

    @NonNull
    @KeepForSdk
    protected abstract String getServiceDescriptor();

    @NonNull
    @KeepForSdk
    public Intent getSignInIntent() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    @NonNull
    @KeepForSdk
    protected abstract String getStartServiceAction();

    @NonNull
    @KeepForSdk
    protected String getStartServicePackage() {
        return "com.google.android.gms";
    }

    @Nullable
    @KeepForSdk
    public ConnectionTelemetryConfiguration getTelemetryConfiguration() {
        zzj r3 = this.zzE;
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.zzd;
    }

    @KeepForSdk
    protected boolean getUseDynamicLookup() {
        if (getMinApkVersion() < 211700000) goto L6;
        return true;
    L6:
        return false;
    }

    @KeepForSdk
    public boolean hasConnectionInfo() {
        if (this.zzE == null) goto L6;
        return true;
    L6:
        return false;
    }

    @KeepForSdk
    public boolean isConnected() {
        Object r3 = this.zzp;
        monitor-enter(r3);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.zzv != 4) goto L7;
        boolean r4 = true;
    L8:
        monitor-exit(r3);     // Catch: Throwable -> L10
        return r4;
    L7:
        r4 = false;
        goto L8
    }

    @KeepForSdk
    public boolean isConnecting() {
        Object r3 = this.zzp;
        monitor-enter(r3);
        int r4 = this.zzv;     // Catch: Throwable -> L12
        boolean r5 = true;
        if (r4 != 2) goto L7;
    L10:
        monitor-exit(r3);     // Catch: Throwable -> L12
        return r5;
    L7:
        if (r4 == 3) goto L10;
        r5 = false;
    L12:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    @CallSuper
    protected void onConnectedLocked(@NonNull T r3) {
        this.zzh = System.currentTimeMillis();
    }

    @KeepForSdk
    @CallSuper
    protected void onConnectionFailed(@NonNull ConnectionResult r3) {
        this.zzi = r3.getErrorCode();
        this.zzj = System.currentTimeMillis();
    }

    @KeepForSdk
    @CallSuper
    protected void onConnectionSuspended(int r3) {
        this.zzf = r3;
        this.zzg = System.currentTimeMillis();
    }

    @KeepForSdk
    protected void onPostInitHandler(int r3, @Nullable IBinder r4, @Nullable Bundle r5, int r6) {
        zzf r7 = new zzf(this, r3, r4, r5);
        Handler r8 = this.zzb;
        r8.sendMessage(r8.obtainMessage(1, r6, -1, r7));
    }

    @KeepForSdk
    public void onUserSignOut(@NonNull SignOutCallbacks r3) {
        r3.onSignOutComplete();
    }

    @KeepForSdk
    public boolean providesSignIn() {
        return false;
    }

    @KeepForSdk
    public boolean requiresAccount() {
        return false;
    }

    @KeepForSdk
    public boolean requiresGooglePlayServices() {
        return true;
    }

    @KeepForSdk
    public boolean requiresSignIn() {
        return false;
    }

    @KeepForSdk
    public void setAttributionSourceWrapper(@NonNull AttributionSourceWrapper r3) {
        this.zzB = r3;
    }

    @KeepForSdk
    public void setAttributionTag(@NonNull String r3) {
        this.zzA = r3;
    }

    @KeepForSdk
    public void triggerConnectionSuspended(int r4) {
        int r3 = this.zzd.get();
        Handler r5 = this.zzb;
        r5.sendMessage(r5.obtainMessage(6, r3, r4));
    }

    @KeepForSdk
    @VisibleForTesting
    protected void triggerNotAvailable(@NonNull ConnectionProgressReportCallbacks r3, int r4, @Nullable PendingIntent r5) {
        Preconditions.checkNotNull(r3, "Connection progress callbacks cannot be null.");
        this.zzc = r3;
        int r6 = this.zzd.get();
        Handler r7 = this.zzb;
        r7.sendMessage(r7.obtainMessage(3, r6, r4, r5));
    }

    @KeepForSdk
    public boolean usesClientTelemetry() {
        return false;
    }

    @NonNull
    protected final String zza() {
        String r3 = this.zzz;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return this.zzl.getClass().getName();
    }

    protected final void zzb(int r3, @Nullable Bundle r4, int r5) {
        zzg r6 = new zzg(this, r3, r4);
        Handler r7 = this.zzb;
        r7.sendMessage(r7.obtainMessage(7, r5, -1, r6));
    }

    final /* synthetic */ void zzc(zzj r3) {
        this.zzE = r3;
        if (usesClientTelemetry() == false) goto L10;
        ConnectionTelemetryConfiguration r4 = r3.zzd;
        RootTelemetryConfigManager r5 = RootTelemetryConfigManager.getInstance();
        if (r4 != null) goto L7;
        RootTelemetryConfiguration r6 = null;
    L8:
        r5.zza(r6);
        return;
    L7:
        r6 = r4.zza();
        goto L8
    }

    final /* synthetic */ void zzd(int r3, IInterface r4) {
        zzp(r3, null);
    }

    final /* synthetic */ boolean zze(int r3, int r4, IInterface r5) {
        Object r6 = this.zzp;
        monitor-enter(r6);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.zzv == r3) goto L11;
        monitor-exit(r6);     // Catch: Throwable -> L9
        return false;
    L11:
        zzp(r4, r5);     // Catch: Throwable -> L9
        monitor-exit(r6);     // Catch: Throwable -> L9
        return true;
    }

    final /* synthetic */ void zzf(int r4) {
        Object r5 = this.zzp;
        monitor-enter(r5);
        int r3 = this.zzv;     // Catch: Throwable -> L12
        monitor-exit(r5);     // Catch: Throwable -> L12
        if (r3 != 3) goto L9;
        this.zzD = true;
        int r6 = 5;
    L10:
        Handler r7 = this.zzb;
        r7.sendMessage(r7.obtainMessage(r6, this.zzd.get(), 16));
        return;
    L9:
        r6 = 4;
    L12:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ boolean zzg() {
        if (this.zzD == false) goto L6;
        return false;
    L6:
        if (TextUtils.isEmpty(getServiceDescriptor()) == false) goto L9;
        return false;
    L9:
        if (TextUtils.isEmpty(getLocalStartServiceAction()) == false) goto L15;
        return false;
    L15:
        Class.forName(getServiceDescriptor());     // Catch: ClassNotFoundException -> L14
        return true;
    L14:
        return false;
    }

    final /* synthetic */ Object zzh() {
        return this.zzq;
    }

    final /* synthetic */ void zzi(IGmsServiceBroker r3) {
        this.zzr = r3;
    }

    final /* synthetic */ ArrayList zzj() {
        return this.zzt;
    }

    final /* synthetic */ BaseConnectionCallbacks zzk() {
        return this.zzw;
    }

    final /* synthetic */ BaseOnConnectionFailedListener zzl() {
        return this.zzx;
    }

    final /* synthetic */ ConnectionResult zzm() {
        return this.zzC;
    }

    final /* synthetic */ void zzn(ConnectionResult r3) {
        this.zzC = r3;
    }

    final /* synthetic */ boolean zzo() {
        return this.zzD;
    }

    @KeepForSdk
    protected BaseGmsClient(@NonNull Context r10, @NonNull Looper r11, int r12, @Nullable BaseConnectionCallbacks r13, @Nullable BaseOnConnectionFailedListener r14, @Nullable String r15) {
        GmsClientSupervisor r3 = GmsClientSupervisor.getInstance(r10);
        GoogleApiAvailabilityLight r4 = GoogleApiAvailabilityLight.getInstance();
        Preconditions.checkNotNull(r13);
        Preconditions.checkNotNull(r14);
        this(r10, r11, r3, r4, r12, r13, r14, r15);
    }

    @KeepForSdk
    public void disconnect(@NonNull String r3) {
        this.zzk = r3;
        disconnect();
    }

    @KeepForSdk
    @VisibleForTesting
    protected BaseGmsClient(@NonNull Context r3, @NonNull Looper r4, @NonNull GmsClientSupervisor r5, @NonNull GoogleApiAvailabilityLight r6, int r7, @Nullable BaseConnectionCallbacks r8, @Nullable BaseOnConnectionFailedListener r9, @Nullable String r10) {
        this.zzk = null;
        this.zzp = new Object();
        this.zzq = new Object();
        this.zzt = new ArrayList();
        this.zzv = 1;
        this.zzC = null;
        this.zzD = false;
        this.zzE = null;
        this.zzd = new AtomicInteger(0);
        Preconditions.checkNotNull(r3, "Context must not be null");
        this.zzl = r3;
        Preconditions.checkNotNull(r4, "Looper must not be null");
        this.zzm = r4;
        Preconditions.checkNotNull(r5, "Supervisor must not be null");
        this.zzn = r5;
        Preconditions.checkNotNull(r6, "API availability must not be null");
        this.zzo = r6;
        this.zzb = new zzb(this, r4);
        this.zzy = r7;
        this.zzw = r8;
        this.zzx = r9;
        this.zzz = r10;
    }
}
