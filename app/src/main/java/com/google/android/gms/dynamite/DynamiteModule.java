package com.google.android.gms.dynamite;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CrashUtils;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public final class DynamiteModule {

    @KeepForSdk
    public static final int LOCAL = -1;

    @KeepForSdk
    public static final int NONE = 0;

    @KeepForSdk
    public static final int NO_SELECTION = 0;

    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION = null;

    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = null;

    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_HIGHEST_OR_REMOTE_VERSION = null;

    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_LOCAL = null;

    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_REMOTE = null;

    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_REMOTE_VERSION_NO_FORCE_STAGING = null;

    @KeepForSdk
    public static final int REMOTE = 1;

    @NonNull
    public static final VersionPolicy zza = null;

    @NonNull
    public static final VersionPolicy zzb = null;
    private static Boolean zzc = null;
    private static String zzd = null;
    private static boolean zze = false;
    private static int zzf = -1;
    private static Boolean zzg;
    private static final ThreadLocal zzh = null;
    private static final ThreadLocal zzi = null;
    private static final VersionPolicy.IVersions zzj = null;
    private static zzp zzl;
    private static zzq zzm;
    private final Context zzk;

    @DynamiteApi
    public static class DynamiteLoaderClassLoader {

        @NonNull
        public static ClassLoader sClassLoader;

        public DynamiteLoaderClassLoader() {
        }
    }

    @KeepForSdk
    public static class LoadingException extends Exception {
        /* synthetic */ LoadingException(String r3, Throwable r4, byte[] r5) {
            super(r3, r4);
        }

        /* synthetic */ LoadingException(String r3, byte[] r4) {
            super(r3);
        }
    }

    public interface VersionPolicy {

        @KeepForSdk
        public interface IVersions {
            int zza(@NonNull Context r3, @NonNull String r4, boolean r5) throws LoadingException;

            int zzb(@NonNull Context r3, @NonNull String r4);
        }

        @KeepForSdk
        public static class SelectionResult {

            @KeepForSdk
            public int localVersion;

            @KeepForSdk
            public int remoteVersion;

            @KeepForSdk
            public int selection;

            public SelectionResult() {
                this.localVersion = 0;
                this.remoteVersion = 0;
                this.selection = 0;
            }
        }

        @NonNull
        @KeepForSdk
        SelectionResult selectModule(@NonNull Context r3, @NonNull String r4, @NonNull IVersions r5) throws LoadingException;
    }

    static {
        zzh = new ThreadLocal();
        zzi = new zze();
        zzj = new zzf();
        PREFER_REMOTE = new zzg();
        PREFER_LOCAL = new zzh();
        PREFER_REMOTE_VERSION_NO_FORCE_STAGING = new zzi();
        PREFER_HIGHEST_OR_LOCAL_VERSION = new zzj();
        PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = new zzk();
        PREFER_HIGHEST_OR_REMOTE_VERSION = new zzl();
        zza = new zzm();
        zzb = new zzc();
    }

    private DynamiteModule(Context r3) {
        Preconditions.checkNotNull(r3);
        this.zzk = r3;
    }

    @KeepForSdk
    public static int getLocalVersion(@NonNull Context r9, @NonNull String r10) {
        ClassLoader r11 = r9.getApplicationContext().getClassLoader();     // Catch: Exception -> L7 ClassNotFoundException -> L12
        StringBuilder r8 = new StringBuilder(String.valueOf(r10).length() + 61);     // Catch: Exception -> L7 ClassNotFoundException -> L12
        r8.append("com.google.android.gms.dynamite.descriptors.");     // Catch: Exception -> L7 ClassNotFoundException -> L12
        r8.append(r10);     // Catch: Exception -> L7 ClassNotFoundException -> L12
        r8.append(".ModuleDescriptor");     // Catch: Exception -> L7 ClassNotFoundException -> L12
        Class<?> r12 = r11.loadClass(r8.toString());     // Catch: Exception -> L7 ClassNotFoundException -> L12
        Field r4 = r12.getDeclaredField("MODULE_ID");     // Catch: Exception -> L7 ClassNotFoundException -> L12
        Field r13 = r12.getDeclaredField("MODULE_VERSION");     // Catch: Exception -> L7 ClassNotFoundException -> L12
        if (Objects.equal(r4.get(null), r10) == true) goto L10;
        String r14 = String.valueOf(r4.get(null));     // Catch: Exception -> L7 ClassNotFoundException -> L12
        StringBuilder r5 = new StringBuilder(((r14.length() + 50) + String.valueOf(r10).length()) + 1);     // Catch: Exception -> L7 ClassNotFoundException -> L12
        r5.append("Module descriptor id '");     // Catch: Exception -> L7 ClassNotFoundException -> L12
        r5.append(r14);     // Catch: Exception -> L7 ClassNotFoundException -> L12
        r5.append("' didn't match expected id '");     // Catch: Exception -> L7 ClassNotFoundException -> L12
        r5.append(r10);     // Catch: Exception -> L7 ClassNotFoundException -> L12
        r5.append("'");     // Catch: Exception -> L7 ClassNotFoundException -> L12
        Log.e("DynamiteModule", r5.toString());     // Catch: Exception -> L7 ClassNotFoundException -> L12
        return 0;
    L10:
        return r13.getInt(null);
    L12:
        StringBuilder r3 = new StringBuilder(String.valueOf(r10).length() + 45);
        r3.append("Local module descriptor class for ");
        r3.append(r10);
        r3.append(" not found.");
        Log.w("DynamiteModule", r3.toString());
    L13:
        return 0;
    L7:
        e = move-exception;
        Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e.getMessage())));
        goto L13
    }

    @KeepForSdk
    public static int getRemoteVersion(@NonNull Context r3, @NonNull String r4) {
        return zza(r3, r4, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r31v0, types: [com.google.android.gms.dynamite.DynamiteModule$VersionPolicy] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v9, types: [android.content.Context] */
    @NonNull
    @KeepForSdk
    public static DynamiteModule load(@NonNull Context r30, @NonNull VersionPolicy r31, @NonNull String r32) throws LoadingException {
        String r4 = ":";
        Context r12 = r30.getApplicationContext();
        byte[] r13 = null;
        if (r12 == null) goto L148;
        ThreadLocal r14 = zzh;
        zzn r15 = (zzn) r14.get();
        zzn r7 = new zzn(null);
        r14.set(r7);
        ThreadLocal r16 = zzi;
        Long r8 = (Long) r16.get();
        long r20 = r8.longValue();
        r16.set(Long.valueOf(SystemClock.uptimeMillis()));     // Catch: Throwable -> L13
        VersionPolicy.SelectionResult r9 = r31.selectModule(r30, r32, zzj);     // Catch: Throwable -> L13
        int r6 = r9.localVersion;     // Catch: Throwable -> L13
        int r3 = r9.remoteVersion;     // Catch: Throwable -> L13
        StringBuilder r5 = new StringBuilder((((((String.valueOf(r32).length() + 26) + String.valueOf(r6).length()) + 19) + String.valueOf(r32).length()) + 1) + String.valueOf(r3).length());     // Catch: Throwable -> L13
        r5.append("Considering local module ");     // Catch: Throwable -> L13
        r5.append(r32);     // Catch: Throwable -> L13
        r5.append(":");     // Catch: Throwable -> L13
        r5.append(r6);     // Catch: Throwable -> L13
        r5.append(" and remote module ");     // Catch: Throwable -> L13
        r5.append(r32);     // Catch: Throwable -> L13
        r5.append(":");     // Catch: Throwable -> L13
        r5.append(r3);     // Catch: Throwable -> L13
        Log.i("DynamiteModule", r5.toString());     // Catch: Throwable -> L13
        int r10 = r9.selection;     // Catch: Throwable -> L13
        if (r10 != 0) goto L8;
    L136:
        int r11 = r9.localVersion;     // Catch: Throwable -> L13
        int r17 = r9.remoteVersion;     // Catch: Throwable -> L13
        StringBuilder r18 = new StringBuilder(((((String.valueOf(r32).length() + 46) + String.valueOf(r11).length()) + 23) + String.valueOf(r17).length()) + 1);     // Catch: Throwable -> L13
        r18.append("No acceptable module ");     // Catch: Throwable -> L13
        r18.append(r32);     // Catch: Throwable -> L13
        r18.append(" found. Local version is ");     // Catch: Throwable -> L13
        r18.append(r11);     // Catch: Throwable -> L13
        r18.append(" and remote version is ");     // Catch: Throwable -> L13
        r18.append(r17);     // Catch: Throwable -> L13
        r18.append(".");     // Catch: Throwable -> L13
        throw new LoadingException(r18.toString(), null);     // Catch: Throwable -> L13
    L8:
        if (r10 != (-1)) goto L15;
        if (r9.localVersion == 0) goto L136;
        r10 = -1;
    L15:
        if (r10 == 1) goto L17;
    L18:
        if (r10 != (-1)) goto L30;
        DynamiteModule r19 = zze(r12, r32);     // Catch: Throwable -> L13
        if (r20 != 0) goto L23;
        r16.remove();
    L24:
        Cursor r21 = r7.zza;
        if (r21 == null) goto L27;
        r21.close();
    L27:
        r14.set(r15);
        return r19;
    L23:
        r16.set(r8);
        goto L24
    L30:
        if (r10 == 1) goto L153;
        StringBuilder r22 = new StringBuilder(String.valueOf(r10).length() + 36);     // Catch: Throwable -> L13
        r22.append("VersionPolicy returned invalid code:");     // Catch: Throwable -> L13
        r22.append(r10);     // Catch: Throwable -> L13
        throw new LoadingException(r22.toString(), null);     // Catch: Throwable -> L13
    L153:
        int r23 = r9.remoteVersion;     // Catch: Throwable -> L13 LoadingException -> L116
        monitor-enter(DynamiteModule.class);     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
    L103:
        th = move-exception;
        throw th;     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
    L36:
        if (zzb(r30) == false) goto L106;
        Boolean r24 = zzc;     // Catch: Throwable -> L103
        monitor-exit(DynamiteModule.class);     // Catch: Throwable -> L103
        if (r24 == null) goto L102;
        if (r24.booleanValue() == false) goto L82;
        StringBuilder r110 = new StringBuilder((String.valueOf(r32).length() + 40) + String.valueOf(r23).length());     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        r110.append("Selected remote version of ");     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        r110.append(r32);     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        r110.append(", version >= ");     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        r110.append(r23);     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        Log.i("DynamiteModule", r110.toString());     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        monitor-enter(DynamiteModule.class);     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        zzq r25 = zzm;     // Catch: Throwable -> L79
        monitor-exit(DynamiteModule.class);     // Catch: Throwable -> L79
        if (r25 == null) goto L78;
        zzn r26 = (zzn) r14.get();     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        if (r26 == null) goto L76;
        if (r26.zza == null) goto L76;
        Context r111 = r30.getApplicationContext();     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        Cursor r27 = r26.zza;     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        ObjectWrapper.wrap(null);     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        monitor-enter(DynamiteModule.class);     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
    L72:
        th = move-exception;
        throw th;     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
    L54:
        if (zzf < 2) goto L56;
        boolean r29 = true;
    L57:
        monitor-exit(DynamiteModule.class);     // Catch: Throwable -> L72
        if (r29 == false) goto L66;
        Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        IObjectWrapper r28 = r25.zzf(ObjectWrapper.wrap(r111), r32, r23, ObjectWrapper.wrap(r27));     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
    L67:
        Context r33 = (Context) ObjectWrapper.unwrap(r28);     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        if (r33 == null) goto L71;
        DynamiteModule r34 = new DynamiteModule(r33);     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
    L124:
        if (r20 != 0) goto L126;
        zzi.remove();
    L127:
        Cursor r35 = r7.zza;
        if (r35 == null) goto L130;
        r35.close();
    L130:
        zzh.set(r15);
        return r34;
    L126:
        zzi.set(r8);
        goto L127
    L71:
        throw new LoadingException("Failed to get module context", r13);     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
    L66:
        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        r28 = r25.zze(ObjectWrapper.wrap(r111), r32, r23, ObjectWrapper.wrap(r27));     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        goto L67
    L56:
        r29 = false;
    L76:
        throw new LoadingException("No result cursor", null);     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
    L78:
        throw new LoadingException("DynamiteLoaderV2 was not cached.", null);     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
    L79:
        th = move-exception;
        throw th;     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
    L82:
        StringBuilder r112 = new StringBuilder((String.valueOf(r32).length() + 40) + String.valueOf(r23).length());     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        r112.append("Selected remote version of ");     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        r112.append(r32);     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        r112.append(", version >= ");     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        r112.append(r23);     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        Log.i("DynamiteModule", r112.toString());     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        zzp r36 = zzg(r30);     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        if (r36 == null) goto L100;
        int r37 = r36.zzi();     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        if (r37 < 3) goto L91;
        zzn r38 = (zzn) r14.get();     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        if (r38 == null) goto L90;
        IObjectWrapper r39 = r36.zzk(ObjectWrapper.wrap(r30), r32, r23, ObjectWrapper.wrap(r38.zza));     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
    L94:
        Object r40 = ObjectWrapper.unwrap(r39);     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        if (r40 == null) goto L98;
        r34 = new DynamiteModule((Context) r40);     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        goto L124
    L98:
        throw new LoadingException("Failed to load remote module.", null);     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
    L90:
        throw new LoadingException("No cached result cursor holder", null);     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
    L91:
        if (r37 != 2) goto L93;
        Log.w("DynamiteModule", "IDynamite loader version = 2");     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        r39 = r36.zzg(ObjectWrapper.wrap(r30), r32, r23);     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        goto L94
    L93:
        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        r39 = r36.zze(ObjectWrapper.wrap(r30), r32, r23);     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
        goto L94
    L100:
        throw new LoadingException("Failed to create IDynamiteLoader.", null);     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
    L102:
        throw new LoadingException("Failed to determine which loading route to use.", null);     // Catch: Throwable -> L60 LoadingException -> L62 RemoteException -> L64
    L106:
        throw new LoadingException("Remote loading disabled", null);     // Catch: Throwable -> L103
    L64:
        e = move-exception;
        throw new LoadingException("Failed to load remote module.", e, null);     // Catch: Throwable -> L13 LoadingException -> L111
    L62:
        e = move-exception;
        throw e;     // Catch: Throwable -> L13 LoadingException -> L111
    L60:
        th = move-exception;
        CrashUtils.addDynamiteErrorToDropBox(r30, th);     // Catch: Throwable -> L13 LoadingException -> L111
        throw new LoadingException("Failed to load remote module.", th, null);     // Catch: Throwable -> L13 LoadingException -> L111
    L116:
        e = e;
        ?? r41 = r30;
    L118:
        String r42 = e.getMessage();     // Catch: Throwable -> L13
        StringBuilder r113 = new StringBuilder(String.valueOf(r42).length() + 30);     // Catch: Throwable -> L13
        r113.append("Failed to load remote module: ");     // Catch: Throwable -> L13
        r113.append(r42);     // Catch: Throwable -> L13
        Log.w("DynamiteModule", r113.toString());     // Catch: Throwable -> L13
        int r43 = r9.localVersion;     // Catch: Throwable -> L13
        if (r43 == 0) goto L133;
        if (r31.selectModule(r41, r32, new zzo(r43, 0)).selection != (-1)) goto L133;
        r34 = zze(r12, r32);     // Catch: Throwable -> L13
    L133:
        throw new LoadingException("Remote load failed. No local fallback found.", e, null);     // Catch: Throwable -> L13
    L111:
        e = e;
        r41 = r4;
        goto L118
    L17:
        if (r9.remoteVersion == 0) goto L136;
    L13:
        th = move-exception;
        if (r20 != 0) goto L141;
        zzi.remove();
    L142:
        Cursor r44 = r7.zza;
        if (r44 == null) goto L145;
        r44.close();
    L145:
        zzh.set(r15);
        throw th;
    L141:
        zzi.set(r8);
        goto L142
    L148:
        throw new LoadingException("null application Context", null);
    }

    public static int zza(@NonNull Context r12, @NonNull String r13, boolean r14) {
        monitor-enter(DynamiteModule.class);     // Catch: Throwable -> L69
        Boolean r3 = zzc;     // Catch: Throwable -> L24
        Cursor r4 = null;
        int r5 = 0;
        if (r3 == null) goto L145;
    L64:
        monitor-exit(DynamiteModule.class);     // Catch: Throwable -> L24
        if (r3.booleanValue() == true) goto L138;
        zzp r6 = zzg(r12);     // Catch: Throwable -> L69
        if (r6 != null) goto L133;
    L121:
        return r5;
    L133:
        int r7 = r6.zzi();     // Catch: RemoteException -> L85 Throwable -> L122
        if (r7 < 3) goto L112;
        zzn r8 = (zzn) zzh.get();     // Catch: RemoteException -> L85 Throwable -> L122
        if (r8 == null) goto L87;
        Cursor r9 = r8.zza;     // Catch: RemoteException -> L85 Throwable -> L122
        if (r9 == null) goto L87;
        r5 = r9.getInt(0);     // Catch: RemoteException -> L85 Throwable -> L122
    L132:
    L87:
        Cursor r15 = (Cursor) ObjectWrapper.unwrap(r6.zzj(ObjectWrapper.wrap(r12), r13, r14, ((Long) zzi.get()).longValue()));     // Catch: RemoteException -> L85 Throwable -> L122
        if (r15 != null) goto L147;
    L105:
        Log.w("DynamiteModule", "Failed to retrieve remote module version.");     // Catch: Throwable -> L97 RemoteException -> L99
        if (r15 == null) goto L132;
        r15.close();     // Catch: Throwable -> L69
        goto L132
    L147:
    L99:
        e = move-exception;
        RemoteException r16 = e;
        r4 = r15;
    L118:
        String r17 = r16.getMessage();     // Catch: Throwable -> L122
        StringBuilder r10 = new StringBuilder(String.valueOf(r17).length() + 42);     // Catch: Throwable -> L122
        r10.append("Failed to retrieve remote module version: ");     // Catch: Throwable -> L122
        r10.append(r17);     // Catch: Throwable -> L122
        Log.w("DynamiteModule", r10.toString());     // Catch: Throwable -> L122
        if (r4 == null) goto L121;
        r4.close();     // Catch: Throwable -> L69
    L97:
        th = move-exception;
        Throwable r18 = th;
        r4 = r15;
    L124:
        if (r4 == null) goto L148;
        r4.close();     // Catch: Throwable -> L69
        throw r18;     // Catch: Throwable -> L69
    L148:
        throw r18;     // Catch: Throwable -> L69
    L90:
        if (r15.moveToFirst() == false) goto L105;
        int r19 = r15.getInt(0);     // Catch: Throwable -> L97 RemoteException -> L99
        if (r19 > 0) goto L95;
    L101:
        r4 = r15;
    L102:
        if (r4 == null) goto L104;
        r4.close();     // Catch: Throwable -> L69
    L104:
        r5 = r19;
        goto L132
    L95:
        if (zzd(r15) == false) goto L101;
    L112:
        if (r7 != 2) goto L114;
        Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");     // Catch: RemoteException -> L85 Throwable -> L122
        r5 = r6.zzh(ObjectWrapper.wrap(r12), r13, r14);     // Catch: RemoteException -> L85 Throwable -> L122
        goto L132
    L114:
        Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");     // Catch: RemoteException -> L85 Throwable -> L122
        r5 = r6.zzf(ObjectWrapper.wrap(r12), r13, r14);     // Catch: RemoteException -> L85 Throwable -> L122
    L85:
        e = move-exception;
        r16 = e;
    L122:
        th = move-exception;
        r18 = th;
        goto L124
    L138:
        return zzc(r12, r13, r14, false);
    L71:
        e = move-exception;
        String r110 = e.getMessage();     // Catch: Throwable -> L69
        StringBuilder r11 = new StringBuilder(String.valueOf(r110).length() + 42);     // Catch: Throwable -> L69
        r11.append("Failed to retrieve remote module version: ");     // Catch: Throwable -> L69
        r11.append(r110);     // Catch: Throwable -> L69
        Log.w("DynamiteModule", r11.toString());     // Catch: Throwable -> L69
        return 0;
    L145:
        Field r20 = r12.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");     // Catch: Throwable -> L24 Throwable -> L57 IllegalAccessException -> L59 ClassNotFoundException -> L61
        Class<?> r21 = r20.getDeclaringClass();     // Catch: Throwable -> L24 Throwable -> L57 IllegalAccessException -> L59 ClassNotFoundException -> L61
        monitor-enter(r21);     // Catch: Throwable -> L24 Throwable -> L57 IllegalAccessException -> L59 ClassNotFoundException -> L61
        ClassLoader r22 = (ClassLoader) r20.get(null);     // Catch: Throwable -> L14
        if (r22 != ClassLoader.getSystemClassLoader()) goto L16;
        r3 = Boolean.FALSE;     // Catch: Throwable -> L14
    L53:
        monitor-exit(r21);     // Catch: Throwable -> L14
    L63:
        zzc = r3;     // Catch: Throwable -> L24
        goto L64
    L16:
        if (r22 == null) goto L20;
        zzf(r22);     // Catch: Throwable -> L14 LoadingException -> L131
    L18:
        r3 = Boolean.TRUE;     // Catch: Throwable -> L14
        goto L53
    L20:
        if (zzb(r12) == true) goto L27;
        monitor-exit(r21);     // Catch: Throwable -> L14
        monitor-exit(DynamiteModule.class);     // Catch: Throwable -> L24
        return 0;
    L27:
        if (zze == true) goto L52;
        Boolean r23 = Boolean.TRUE;     // Catch: Throwable -> L14
        if (r23.equals(null) == true) goto L52;
        int r24 = zzc(r12, r13, r14, true);     // Catch: Throwable -> L14 LoadingException -> L51
        String r25 = zzd;     // Catch: Throwable -> L14 LoadingException -> L51
        if (r25 != null) goto L35;
    L48:
        monitor-exit(r21);     // Catch: Throwable -> L14
        monitor-exit(DynamiteModule.class);     // Catch: Throwable -> L24
        return r24;
    L35:
        if (r25.isEmpty() == true) goto L48;
        ClassLoader r26 = zzb.zza();     // Catch: Throwable -> L14 LoadingException -> L51
        if (r26 == null) goto L41;
    L44:
        zzf(r26);     // Catch: Throwable -> L14 LoadingException -> L51
        r20.set(null, r26);     // Catch: Throwable -> L14 LoadingException -> L51
        zzc = r23;     // Catch: Throwable -> L14 LoadingException -> L51
        monitor-exit(r21);     // Catch: Throwable -> L14
        monitor-exit(DynamiteModule.class);     // Catch: Throwable -> L24
        return r24;
    L41:
        if (Build.VERSION.SDK_INT < 29) goto L43;
        b.a();     // Catch: Throwable -> L14 LoadingException -> L51
        String r27 = zzd;     // Catch: Throwable -> L14 LoadingException -> L51
        Preconditions.checkNotNull(r27);     // Catch: Throwable -> L14 LoadingException -> L51
        r26 = a.a(r27, ClassLoader.getSystemClassLoader());     // Catch: Throwable -> L14 LoadingException -> L51
        goto L44
    L43:
        String r111 = zzd;     // Catch: Throwable -> L14 LoadingException -> L51
        Preconditions.checkNotNull(r111);     // Catch: Throwable -> L14 LoadingException -> L51
        r26 = new zzd(r111, ClassLoader.getSystemClassLoader());     // Catch: Throwable -> L14 LoadingException -> L51
    L51:
        r20.set(null, ClassLoader.getSystemClassLoader());     // Catch: Throwable -> L14
        r3 = Boolean.FALSE;     // Catch: Throwable -> L14
    L52:
        r20.set(null, ClassLoader.getSystemClassLoader());     // Catch: Throwable -> L14
        r3 = Boolean.FALSE;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L24 Throwable -> L57 IllegalAccessException -> L59 ClassNotFoundException -> L61
    L57:
        e = move-exception;
        String r28 = e.toString();     // Catch: Throwable -> L24
        StringBuilder r29 = new StringBuilder(r28.length() + 30);     // Catch: Throwable -> L24
        r29.append("Failed to load module via V2: ");     // Catch: Throwable -> L24
        r29.append(r28);     // Catch: Throwable -> L24
        Log.w("DynamiteModule", r29.toString());     // Catch: Throwable -> L24
        r3 = Boolean.FALSE;     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;     // Catch: Throwable -> L69
    L69:
        th = move-exception;
        CrashUtils.addDynamiteErrorToDropBox(r12, th);
        throw th;
    }

    private static boolean zzb(Context r6) {
        Boolean r3 = Boolean.TRUE;
        if (r3.equals(null) == false) goto L6;
        return true;
    L6:
        if (r3.equals(zzg) == false) goto L8;
        return true;
    L8:
        boolean r4 = false;
        if (zzg != null) goto L27;
        PackageManager r5 = r6.getPackageManager();
        if (true == PlatformVersion.isAtLeastQ()) goto L13;
        int r7 = 0;
    L14:
        ProviderInfo r8 = r5.resolveContentProvider("com.google.android.gms.chimera", r7);
        if (GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(r6, 10000000) != 0) goto L20;
        if (r8 == null) goto L20;
        if ("com.google.android.gms".equals(r8.packageName) == false) goto L20;
        r4 = true;
    L20:
        zzg = Boolean.valueOf(r4);
        if (r4 == false) goto L27;
        ApplicationInfo r9 = r8.applicationInfo;
        if (r9 == null) goto L27;
        if ((r9.flags & 129) != 0) goto L27;
        Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
        zze = true;
        goto L27
    L13:
        r7 = 268435456;
    L27:
        if (r4 == true) goto L29;
        Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
    L29:
        return r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0147: MOVE (r2 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:328), block:B:92:0x0147 */
    private static int zzc(Context r14, String r15, boolean r16, boolean r17) throws LoadingException {
        Cursor r3 = null;
        Object[] r4 = 0;
        Object[] r5 = 0;
        Object[] r6 = 0;
        long r7 = ((Long) zzi.get()).longValue();     // Catch: Throwable -> L15 Exception -> L17
        String r8 = "api_force_staging";
        boolean r9 = true;
        if (true == r16) goto L6;
        r8 = "api";
    L6:
        Uri r10 = new Uri.Builder().scheme(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT).authority("com.google.android.gms.chimera").path(r8).appendPath(r15).appendQueryParameter("requestStartUptime", String.valueOf(r7)).build();     // Catch: Throwable -> L15 Exception -> L17
        ContentProviderClient r11 = r14.getContentResolver().acquireUnstableContentProviderClient(r10);     // Catch: Throwable -> L15 Exception -> L17
        boolean r12 = false;
        if (r11 != null) goto L115;
    L9:
        MatrixCursor r13 = null;
    L58:
        if (r13 != null) goto L114;
    L96:
        Log.w("DynamiteModule", "Failed to retrieve remote module version.");     // Catch: Throwable -> L88 Exception -> L90
        throw new LoadingException("Failed to connect to dynamite module ContentResolver.", r6 == true ? 1 : 0);     // Catch: Throwable -> L88 Exception -> L90
    L114:
    L90:
        e = move-exception;
        Exception r18 = e;
    L100:
        if ((r18 instanceof LoadingException) == true) goto L103;
        String r19 = r18.getMessage();     // Catch: Throwable -> L88
        StringBuilder r20 = new StringBuilder(String.valueOf(r19).length() + 25);     // Catch: Throwable -> L88
        r20.append("V2 version check failed: ");     // Catch: Throwable -> L88
        r20.append(r19);     // Catch: Throwable -> L88
        throw new LoadingException(r20.toString(), r18, r4 == true ? 1 : 0);     // Catch: Throwable -> L88
    L103:
        throw r18;     // Catch: Throwable -> L88
    L60:
        if (r13.moveToFirst() == false) goto L96;
        int r21 = r13.getInt(0);     // Catch: Throwable -> L88 Exception -> L90
        if (r21 > 0) goto L64;
    L83:
        if (r17 == false) goto L93;
        if (r12 == false) goto L93;
        throw new LoadingException("forcing fallback to container DynamiteLoader impl", r5 == true ? 1 : 0);     // Catch: Throwable -> L88 Exception -> L90
    L93:
        if (r13 == null) goto L95;
        r13.close();
    L95:
        return r21;
    L64:
        monitor-enter(DynamiteModule.class);     // Catch: Throwable -> L88 Exception -> L90
        zzd = r13.getString(2);     // Catch: Throwable -> L68
        int r110 = r13.getColumnIndex("loaderVersion");     // Catch: Throwable -> L68
        if (r110 < 0) goto L70;
        zzf = r13.getInt(r110);     // Catch: Throwable -> L68
    L70:
        int r111 = r13.getColumnIndex("disableStandaloneDynamiteLoader2");     // Catch: Throwable -> L68
        if (r111 >= 0) goto L73;
    L77:
        monitor-exit(DynamiteModule.class);     // Catch: Throwable -> L68
        if (zzd(r13) == false) goto L83;
        r13 = null;
        goto L83
    L73:
        if (r13.getInt(r111) != 0) goto L76;
        r9 = false;
    L76:
        zze = r9;     // Catch: Throwable -> L68
        r12 = r9;
    L68:
        th = move-exception;
        throw th;     // Catch: Throwable -> L88 Exception -> L90
    L115:
        Cursor r22 = r11.query(r10, null, null, null, null);     // Catch: RemoteException -> L107 Throwable -> L49
        if (r22 == null) goto L13;
        int r23 = r22.getCount();     // Catch: Throwable -> L34
        int r24 = r22.getColumnCount();     // Catch: Throwable -> L34
        r13 = new MatrixCursor(r22.getColumnNames(), r23);     // Catch: Throwable -> L34
        int r25 = 0;
    L20:
        if (r25 >= r23) goto L46;
        if (r22.moveToPosition(r25) == false) goto L45;
        Object[] r112 = new Object[r24];     // Catch: Throwable -> L34
        int r113 = 0;
    L24:
        if (r113 >= r24) goto L43;
        int r114 = r22.getType(r113);     // Catch: Throwable -> L34
        if (r114 == 0) goto L41;
        if (r114 == 1) goto L40;
        if (r114 != 2) goto L30;
        r112[r113] = Double.valueOf(r22.getDouble(r113));     // Catch: Throwable -> L34
    L42:
        r113 = r113 + 1;     // Catch: Throwable -> L34
        goto L24
    L30:
        if (r114 != 3) goto L32;
        r112[r113] = r22.getString(r113);     // Catch: Throwable -> L34
        goto L42
    L32:
        if (r114 != 4) goto L37;
        r112[r113] = r22.getBlob(r113);     // Catch: Throwable -> L34
        goto L42
    L37:
        throw new RemoteException("Unknown column type");     // Catch: Throwable -> L34
    L40:
        r112[r113] = Long.valueOf(r22.getLong(r113));     // Catch: Throwable -> L34
        goto L42
    L41:
        r112[r113] = null;     // Catch: Throwable -> L34
        goto L42
    L43:
        r13.addRow(r112);     // Catch: Throwable -> L34
        r25 = r25 + 1;     // Catch: Throwable -> L34
        goto L20
    L45:
        throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");     // Catch: Throwable -> L34
    L46:
        r22.close();     // Catch: RemoteException -> L107 Throwable -> L49
        r11.release();     // Catch: Throwable -> L15 Exception -> L17
    L34:
        th = move-exception;
        r22.close();     // Catch: Throwable -> L53
        goto L13
    L125:
        throw th;     // Catch: RemoteException -> L107 Throwable -> L49
    L53:
        th = move-exception;
        th.addSuppressed(th);     // Catch: RemoteException -> L107 Throwable -> L49
        throw th;     // Catch: RemoteException -> L107 Throwable -> L49
    L49:
        th = move-exception;
        r11.release();     // Catch: Throwable -> L15 Exception -> L17
        throw th;     // Catch: Throwable -> L15 Exception -> L17
    L13:
        r11.release();     // Catch: Throwable -> L15 Exception -> L17
    L88:
        th = move-exception;
        Throwable r115 = th;
        r3 = r8;
    L104:
        if (r3 == null) goto L126;
        r3.close();
        throw r115;
    L126:
        throw r115;
    L17:
        e = move-exception;
        r18 = e;
    L15:
        th = move-exception;
        r115 = th;
        goto L104
    }

    private static boolean zzd(Cursor r3) {
        zzn r4 = (zzn) zzh.get();
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.zza != null) goto L10;
        r4.zza = r3;
        return true;
    L10:
        return false;
    }

    private static DynamiteModule zze(Context r3, String r4) {
        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(r4)));
        return new DynamiteModule(r3);
    }

    private static void zzf(ClassLoader r3) throws LoadingException {
        byte[] r4 = null;
        IBinder r5 = (IBinder) r3.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);     // Catch: NoSuchMethodException -> L9 InvocationTargetException -> L11 InstantiationException -> L13 IllegalAccessException -> L15 ClassNotFoundException -> L17
        if (r5 != null) goto L6;
        zzq r6 = null;
    L20:
        zzm = r6;     // Catch: NoSuchMethodException -> L9 InvocationTargetException -> L11 InstantiationException -> L13 IllegalAccessException -> L15 ClassNotFoundException -> L17
        return;
    L6:
        IInterface r7 = r5.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");     // Catch: NoSuchMethodException -> L9 InvocationTargetException -> L11 InstantiationException -> L13 IllegalAccessException -> L15 ClassNotFoundException -> L17
        if ((r7 instanceof zzq) == false) goto L19;
        r6 = (zzq) r7;     // Catch: NoSuchMethodException -> L9 InvocationTargetException -> L11 InstantiationException -> L13 IllegalAccessException -> L15 ClassNotFoundException -> L17
        goto L20
    L19:
        r6 = new zzq(r5);     // Catch: NoSuchMethodException -> L9 InvocationTargetException -> L11 InstantiationException -> L13 IllegalAccessException -> L15 ClassNotFoundException -> L17
    L17:
        e = e;
    L23:
        throw new LoadingException("Failed to instantiate dynamite loader", e, r4);
    L15:
        e = e;
    L13:
        e = e;
    L9:
        e = e;
    L11:
        e = e;
        goto L23
    }

    private static zzp zzg(Context r6) {
        monitor-enter(DynamiteModule.class);
        zzp r3 = zzl;     // Catch: Throwable -> L8
        if (r3 == null) goto L29;
        monitor-exit(DynamiteModule.class);     // Catch: Throwable -> L8
        return r3;
    L29:
        IBinder r7 = (IBinder) r6.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();     // Catch: Throwable -> L8 Exception -> L17
        if (r7 != null) goto L14;
        zzp r4 = null;
    L20:
        if (r4 == null) goto L25;
        zzl = r4;     // Catch: Throwable -> L8 Exception -> L17
        monitor-exit(DynamiteModule.class);     // Catch: Throwable -> L8
        return r4;
    L25:
        monitor-exit(DynamiteModule.class);     // Catch: Throwable -> L8
        return null;
    L14:
        IInterface r5 = r7.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");     // Catch: Throwable -> L8 Exception -> L17
        if ((r5 instanceof zzp) == false) goto L19;
        r4 = (zzp) r5;     // Catch: Throwable -> L8 Exception -> L17
        goto L20
    L19:
        r4 = new zzp(r7);     // Catch: Throwable -> L8 Exception -> L17
    L17:
        e = move-exception;
        String r8 = e.getMessage();     // Catch: Throwable -> L8
        StringBuilder r9 = new StringBuilder(String.valueOf(r8).length() + 45);     // Catch: Throwable -> L8
        r9.append("Failed to load IDynamiteLoader from GmsCore: ");     // Catch: Throwable -> L8
        r9.append(r8);     // Catch: Throwable -> L8
        Log.e("DynamiteModule", r9.toString());     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    @NonNull
    @KeepForSdk
    public Context getModuleContext() {
        return this.zzk;
    }

    @NonNull
    @KeepForSdk
    public IBinder instantiate(@NonNull String r4) throws LoadingException {
        return (IBinder) this.zzk.getClassLoader().loadClass(r4).newInstance();
    L4:
        e = move-exception;
        throw new LoadingException("Failed to instantiate module class: ".concat(String.valueOf(r4)), e, null);
    }
}
