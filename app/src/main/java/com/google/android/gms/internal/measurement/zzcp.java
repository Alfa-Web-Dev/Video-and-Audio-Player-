package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcp extends zzbl implements zzcr {
    zzcp(IBinder r3) {
        super(r3, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void beginAdUnitExposure(String r3, long r4) throws RemoteException {
        Parcel r5 = zza();
        r5.writeString(r3);
        r5.writeLong(r4);
        zzc(23, r5);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void clearConditionalUserProperty(String r3, String r4, Bundle r5) throws RemoteException {
        Parcel r6 = zza();
        r6.writeString(r3);
        r6.writeString(r4);
        zzbn.zzc(r6, r5);
        zzc(9, r6);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void clearMeasurementEnabled(long r3) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void endAdUnitExposure(String r3, long r4) throws RemoteException {
        Parcel r5 = zza();
        r5.writeString(r3);
        r5.writeLong(r4);
        zzc(24, r5);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void generateEventId(zzcu r3) throws RemoteException {
        Parcel r4 = zza();
        zzbn.zzd(r4, r3);
        zzc(22, r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void getAppInstanceId(zzcu r3) throws RemoteException {
        Parcel r4 = zza();
        zzbn.zzd(r4, r3);
        zzc(20, r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void getCachedAppInstanceId(zzcu r3) throws RemoteException {
        Parcel r4 = zza();
        zzbn.zzd(r4, r3);
        zzc(19, r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void getConditionalUserProperties(String r3, String r4, zzcu r5) throws RemoteException {
        Parcel r6 = zza();
        r6.writeString(r3);
        r6.writeString(r4);
        zzbn.zzd(r6, r5);
        zzc(10, r6);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void getCurrentScreenClass(zzcu r3) throws RemoteException {
        Parcel r4 = zza();
        zzbn.zzd(r4, r3);
        zzc(17, r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void getCurrentScreenName(zzcu r3) throws RemoteException {
        Parcel r4 = zza();
        zzbn.zzd(r4, r3);
        zzc(16, r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void getGmpAppId(zzcu r3) throws RemoteException {
        Parcel r4 = zza();
        zzbn.zzd(r4, r3);
        zzc(21, r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void getMaxUserProperties(String r3, zzcu r4) throws RemoteException {
        Parcel r5 = zza();
        r5.writeString(r3);
        zzbn.zzd(r5, r4);
        zzc(6, r5);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void getSessionId(zzcu r3) throws RemoteException {
        Parcel r4 = zza();
        zzbn.zzd(r4, r3);
        zzc(46, r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void getTestFlag(zzcu r3, int r4) throws RemoteException {
        Parcel r5 = zza();
        zzbn.zzd(r5, r3);
        r5.writeInt(r4);
        zzc(38, r5);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void getUserProperties(String r3, String r4, boolean r5, zzcu r6) throws RemoteException {
        Parcel r7 = zza();
        r7.writeString(r3);
        r7.writeString(r4);
        int r8 = zzbn.zza;
        r7.writeInt(r5 ? 1 : 0);
        zzbn.zzd(r7, r6);
        zzc(5, r7);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void initForTests(Map r3) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void initialize(IObjectWrapper r3, zzdd r4, long r5) throws RemoteException {
        Parcel r6 = zza();
        zzbn.zzd(r6, r3);
        zzbn.zzc(r6, r4);
        r6.writeLong(r5);
        zzc(1, r6);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void isDataCollectionEnabled(zzcu r3) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void logEvent(String r3, String r4, Bundle r5, boolean r6, boolean r7, long r8) throws RemoteException {
        Parcel r9 = zza();
        r9.writeString(r3);
        r9.writeString(r4);
        zzbn.zzc(r9, r5);
        r9.writeInt(r6 ? 1 : 0);
        r9.writeInt(r7 ? 1 : 0);
        r9.writeLong(r8);
        zzc(2, r9);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void logEventAndBundle(String r3, String r4, Bundle r5, zzcu r6, long r7) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void logHealthData(int r3, String r4, IObjectWrapper r5, IObjectWrapper r6, IObjectWrapper r7) throws RemoteException {
        Parcel r8 = zza();
        r8.writeInt(5);
        r8.writeString(r4);
        zzbn.zzd(r8, r5);
        zzbn.zzd(r8, r6);
        zzbn.zzd(r8, r7);
        zzc(33, r8);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void onActivityCreated(IObjectWrapper r3, Bundle r4, long r5) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void onActivityCreatedByScionActivityInfo(zzdf r3, Bundle r4, long r5) throws RemoteException {
        Parcel r6 = zza();
        zzbn.zzc(r6, r3);
        zzbn.zzc(r6, r4);
        r6.writeLong(r5);
        zzc(53, r6);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void onActivityDestroyed(IObjectWrapper r3, long r4) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void onActivityDestroyedByScionActivityInfo(zzdf r3, long r4) throws RemoteException {
        Parcel r5 = zza();
        zzbn.zzc(r5, r3);
        r5.writeLong(r4);
        zzc(54, r5);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void onActivityPaused(IObjectWrapper r3, long r4) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void onActivityPausedByScionActivityInfo(zzdf r3, long r4) throws RemoteException {
        Parcel r5 = zza();
        zzbn.zzc(r5, r3);
        r5.writeLong(r4);
        zzc(55, r5);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void onActivityResumed(IObjectWrapper r3, long r4) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void onActivityResumedByScionActivityInfo(zzdf r3, long r4) throws RemoteException {
        Parcel r5 = zza();
        zzbn.zzc(r5, r3);
        r5.writeLong(r4);
        zzc(56, r5);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void onActivitySaveInstanceState(IObjectWrapper r3, zzcu r4, long r5) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void onActivitySaveInstanceStateByScionActivityInfo(zzdf r3, zzcu r4, long r5) throws RemoteException {
        Parcel r6 = zza();
        zzbn.zzc(r6, r3);
        zzbn.zzd(r6, r4);
        r6.writeLong(r5);
        zzc(57, r6);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void onActivityStarted(IObjectWrapper r3, long r4) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void onActivityStartedByScionActivityInfo(zzdf r3, long r4) throws RemoteException {
        Parcel r5 = zza();
        zzbn.zzc(r5, r3);
        r5.writeLong(r4);
        zzc(51, r5);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void onActivityStopped(IObjectWrapper r3, long r4) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void onActivityStoppedByScionActivityInfo(zzdf r3, long r4) throws RemoteException {
        Parcel r5 = zza();
        zzbn.zzc(r5, r3);
        r5.writeLong(r4);
        zzc(52, r5);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void performAction(Bundle r3, zzcu r4, long r5) throws RemoteException {
        Parcel r6 = zza();
        zzbn.zzc(r6, r3);
        zzbn.zzd(r6, r4);
        r6.writeLong(r5);
        zzc(32, r6);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void registerOnMeasurementEventListener(zzda r3) throws RemoteException {
        Parcel r4 = zza();
        zzbn.zzd(r4, r3);
        zzc(35, r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void resetAnalyticsData(long r3) throws RemoteException {
        Parcel r4 = zza();
        r4.writeLong(r3);
        zzc(12, r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void retrieveAndUploadBatches(zzcx r3) throws RemoteException {
        Parcel r4 = zza();
        zzbn.zzd(r4, r3);
        zzc(58, r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setConditionalUserProperty(Bundle r3, long r4) throws RemoteException {
        Parcel r5 = zza();
        zzbn.zzc(r5, r3);
        r5.writeLong(r4);
        zzc(8, r5);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setConsent(Bundle r3, long r4) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setConsentThirdParty(Bundle r3, long r4) throws RemoteException {
        Parcel r5 = zza();
        zzbn.zzc(r5, r3);
        r5.writeLong(r4);
        zzc(45, r5);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setCurrentScreen(IObjectWrapper r3, String r4, String r5, long r6) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setCurrentScreenByScionActivityInfo(zzdf r3, String r4, String r5, long r6) throws RemoteException {
        Parcel r7 = zza();
        zzbn.zzc(r7, r3);
        r7.writeString(r4);
        r7.writeString(r5);
        r7.writeLong(r6);
        zzc(50, r7);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setDataCollectionEnabled(boolean r3) throws RemoteException {
        Parcel r4 = zza();
        int r5 = zzbn.zza;
        r4.writeInt(r3 ? 1 : 0);
        zzc(39, r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setDefaultEventParameters(Bundle r3) throws RemoteException {
        Parcel r4 = zza();
        zzbn.zzc(r4, r3);
        zzc(42, r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setEventInterceptor(zzda r3) throws RemoteException {
        Parcel r4 = zza();
        zzbn.zzd(r4, r3);
        zzc(34, r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setInstanceIdProvider(zzdc r3) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setMeasurementEnabled(boolean r3, long r4) throws RemoteException {
        Parcel r5 = zza();
        int r6 = zzbn.zza;
        r5.writeInt(r3 ? 1 : 0);
        r5.writeLong(r4);
        zzc(11, r5);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setMinimumSessionDuration(long r3) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setSessionTimeoutDuration(long r3) throws RemoteException {
        Parcel r4 = zza();
        r4.writeLong(r3);
        zzc(14, r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setSgtmDebugInfo(Intent r3) throws RemoteException {
        Parcel r4 = zza();
        zzbn.zzc(r4, r3);
        zzc(48, r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setUserId(String r3, long r4) throws RemoteException {
        Parcel r5 = zza();
        r5.writeString(r3);
        r5.writeLong(r4);
        zzc(7, r5);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setUserProperty(String r3, String r4, IObjectWrapper r5, boolean r6, long r7) throws RemoteException {
        Parcel r8 = zza();
        r8.writeString(r3);
        r8.writeString(r4);
        zzbn.zzd(r8, r5);
        r8.writeInt(r6 ? 1 : 0);
        r8.writeLong(r7);
        zzc(4, r8);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void unregisterOnMeasurementEventListener(zzda r3) throws RemoteException {
        Parcel r4 = zza();
        zzbn.zzd(r4, r3);
        zzc(36, r4);
    }
}
