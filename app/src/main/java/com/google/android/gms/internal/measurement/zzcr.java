package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface zzcr extends IInterface {
    void beginAdUnitExposure(String r3, long r4) throws RemoteException;

    void clearConditionalUserProperty(String r3, String r4, Bundle r5) throws RemoteException;

    void clearMeasurementEnabled(long r3) throws RemoteException;

    void endAdUnitExposure(String r3, long r4) throws RemoteException;

    void generateEventId(zzcu r3) throws RemoteException;

    void getAppInstanceId(zzcu r3) throws RemoteException;

    void getCachedAppInstanceId(zzcu r3) throws RemoteException;

    void getConditionalUserProperties(String r3, String r4, zzcu r5) throws RemoteException;

    void getCurrentScreenClass(zzcu r3) throws RemoteException;

    void getCurrentScreenName(zzcu r3) throws RemoteException;

    void getGmpAppId(zzcu r3) throws RemoteException;

    void getMaxUserProperties(String r3, zzcu r4) throws RemoteException;

    void getSessionId(zzcu r3) throws RemoteException;

    void getTestFlag(zzcu r3, int r4) throws RemoteException;

    void getUserProperties(String r3, String r4, boolean r5, zzcu r6) throws RemoteException;

    void initForTests(Map r3) throws RemoteException;

    void initialize(IObjectWrapper r3, zzdd r4, long r5) throws RemoteException;

    void isDataCollectionEnabled(zzcu r3) throws RemoteException;

    void logEvent(String r3, String r4, Bundle r5, boolean r6, boolean r7, long r8) throws RemoteException;

    void logEventAndBundle(String r3, String r4, Bundle r5, zzcu r6, long r7) throws RemoteException;

    void logHealthData(int r3, String r4, IObjectWrapper r5, IObjectWrapper r6, IObjectWrapper r7) throws RemoteException;

    void onActivityCreated(IObjectWrapper r3, Bundle r4, long r5) throws RemoteException;

    void onActivityCreatedByScionActivityInfo(zzdf r3, Bundle r4, long r5) throws RemoteException;

    void onActivityDestroyed(IObjectWrapper r3, long r4) throws RemoteException;

    void onActivityDestroyedByScionActivityInfo(zzdf r3, long r4) throws RemoteException;

    void onActivityPaused(IObjectWrapper r3, long r4) throws RemoteException;

    void onActivityPausedByScionActivityInfo(zzdf r3, long r4) throws RemoteException;

    void onActivityResumed(IObjectWrapper r3, long r4) throws RemoteException;

    void onActivityResumedByScionActivityInfo(zzdf r3, long r4) throws RemoteException;

    void onActivitySaveInstanceState(IObjectWrapper r3, zzcu r4, long r5) throws RemoteException;

    void onActivitySaveInstanceStateByScionActivityInfo(zzdf r3, zzcu r4, long r5) throws RemoteException;

    void onActivityStarted(IObjectWrapper r3, long r4) throws RemoteException;

    void onActivityStartedByScionActivityInfo(zzdf r3, long r4) throws RemoteException;

    void onActivityStopped(IObjectWrapper r3, long r4) throws RemoteException;

    void onActivityStoppedByScionActivityInfo(zzdf r3, long r4) throws RemoteException;

    void performAction(Bundle r3, zzcu r4, long r5) throws RemoteException;

    void registerOnMeasurementEventListener(zzda r3) throws RemoteException;

    void resetAnalyticsData(long r3) throws RemoteException;

    void retrieveAndUploadBatches(zzcx r3) throws RemoteException;

    void setConditionalUserProperty(Bundle r3, long r4) throws RemoteException;

    void setConsent(Bundle r3, long r4) throws RemoteException;

    void setConsentThirdParty(Bundle r3, long r4) throws RemoteException;

    void setCurrentScreen(IObjectWrapper r3, String r4, String r5, long r6) throws RemoteException;

    void setCurrentScreenByScionActivityInfo(zzdf r3, String r4, String r5, long r6) throws RemoteException;

    void setDataCollectionEnabled(boolean r3) throws RemoteException;

    void setDefaultEventParameters(Bundle r3) throws RemoteException;

    void setEventInterceptor(zzda r3) throws RemoteException;

    void setInstanceIdProvider(zzdc r3) throws RemoteException;

    void setMeasurementEnabled(boolean r3, long r4) throws RemoteException;

    void setMinimumSessionDuration(long r3) throws RemoteException;

    void setSessionTimeoutDuration(long r3) throws RemoteException;

    void setSgtmDebugInfo(Intent r3) throws RemoteException;

    void setUserId(String r3, long r4) throws RemoteException;

    void setUserProperty(String r3, String r4, IObjectWrapper r5, boolean r6, long r7) throws RemoteException;

    void unregisterOnMeasurementEventListener(zzda r3) throws RemoteException;
}
