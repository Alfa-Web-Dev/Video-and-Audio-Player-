package com.google.android.gms.measurement.api;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.internal.measurement.zzdf;
import com.google.android.gms.internal.measurement.zzfb;
import com.google.android.gms.measurement.internal.zzjp;
import com.google.android.gms.measurement.internal.zzjq;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@ShowFirstParty
@KeepForSdk
public class AppMeasurementSdk {
    private final zzfb zza;

    @KeepForSdk
    public static final class ConditionalUserProperty {

        @NonNull
        @KeepForSdk
        public static final String ACTIVE = "active";

        @NonNull
        @KeepForSdk
        public static final String CREATION_TIMESTAMP = "creation_timestamp";

        @NonNull
        @KeepForSdk
        public static final String EXPIRED_EVENT_NAME = "expired_event_name";

        @NonNull
        @KeepForSdk
        public static final String EXPIRED_EVENT_PARAMS = "expired_event_params";

        @NonNull
        @KeepForSdk
        public static final String NAME = "name";

        @NonNull
        @KeepForSdk
        public static final String ORIGIN = "origin";

        @NonNull
        @KeepForSdk
        public static final String TIMED_OUT_EVENT_NAME = "timed_out_event_name";

        @NonNull
        @KeepForSdk
        public static final String TIMED_OUT_EVENT_PARAMS = "timed_out_event_params";

        @NonNull
        @KeepForSdk
        public static final String TIME_TO_LIVE = "time_to_live";

        @NonNull
        @KeepForSdk
        public static final String TRIGGERED_EVENT_NAME = "triggered_event_name";

        @NonNull
        @KeepForSdk
        public static final String TRIGGERED_EVENT_PARAMS = "triggered_event_params";

        @NonNull
        @KeepForSdk
        public static final String TRIGGERED_TIMESTAMP = "triggered_timestamp";

        @NonNull
        @KeepForSdk
        public static final String TRIGGER_EVENT_NAME = "trigger_event_name";

        @NonNull
        @KeepForSdk
        public static final String TRIGGER_TIMEOUT = "trigger_timeout";

        @NonNull
        @KeepForSdk
        public static final String VALUE = "value";

        private ConditionalUserProperty() {
        }
    }

    @ShowFirstParty
    @KeepForSdk
    public interface EventInterceptor extends zzjp {
        @Override // com.google.android.gms.measurement.internal.zzjp
        @ShowFirstParty
        @KeepForSdk
        @WorkerThread
        void interceptEvent(@NonNull String r3, @NonNull String r4, @NonNull Bundle r5, long r6);
    }

    @ShowFirstParty
    @KeepForSdk
    public interface OnEventListener extends zzjq {
        @Override // com.google.android.gms.measurement.internal.zzjq
        @ShowFirstParty
        @KeepForSdk
        @WorkerThread
        void onEvent(@NonNull String r3, @NonNull String r4, @NonNull Bundle r5, long r6);
    }

    public AppMeasurementSdk(zzfb r3) {
        this.zza = r3;
    }

    @NonNull
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    @ShowFirstParty
    @KeepForSdk
    public static AppMeasurementSdk getInstance(@NonNull Context r3) {
        return zzfb.zza(r3, null).zzb();
    }

    @KeepForSdk
    public void beginAdUnitExposure(@NonNull @Size(min = 1) String r3) {
        this.zza.zzu(r3);
    }

    @KeepForSdk
    public void clearConditionalUserProperty(@NonNull @Size(max = 24, min = 1) String r3, @Nullable String r4, @Nullable Bundle r5) {
        this.zza.zzm(r3, r4, r5);
    }

    @KeepForSdk
    public void endAdUnitExposure(@NonNull @Size(min = 1) String r3) {
        this.zza.zzv(r3);
    }

    @KeepForSdk
    public long generateEventId() {
        return this.zza.zzz();
    }

    @Nullable
    @KeepForSdk
    public String getAppIdOrigin() {
        return this.zza.zzI();
    }

    @Nullable
    @KeepForSdk
    public String getAppInstanceId() {
        return this.zza.zzy();
    }

    @NonNull
    @KeepForSdk
    @WorkerThread
    public List<Bundle> getConditionalUserProperties(@Nullable String r3, @Nullable @Size(max = 23, min = 1) String r4) {
        return this.zza.zzn(r3, r4);
    }

    @Nullable
    @KeepForSdk
    public String getCurrentScreenClass() {
        return this.zza.zzB();
    }

    @Nullable
    @KeepForSdk
    public String getCurrentScreenName() {
        return this.zza.zzA();
    }

    @Nullable
    @KeepForSdk
    public String getGmpAppId() {
        return this.zza.zzx();
    }

    @KeepForSdk
    @WorkerThread
    public int getMaxUserProperties(@NonNull @Size(min = 1) String r3) {
        return this.zza.zzF(r3);
    }

    @NonNull
    @KeepForSdk
    @WorkerThread
    public Map<String, Object> getUserProperties(@Nullable String r3, @Nullable @Size(max = 24, min = 1) String r4, boolean r5) {
        return this.zza.zzC(r3, r4, r5);
    }

    @KeepForSdk
    public void logEvent(@NonNull String r3, @NonNull String r4, @Nullable Bundle r5) {
        this.zza.zzi(r3, r4, r5);
    }

    @KeepForSdk
    public void logEventNoInterceptor(@NonNull String r7, @NonNull String r8, @Nullable Bundle r9, long r10) {
        this.zza.zzj(r7, r8, r9, r10);
    }

    @KeepForSdk
    public void performAction(@NonNull Bundle r3) {
        this.zza.zzE(r3, false);
    }

    @Nullable
    @KeepForSdk
    public Bundle performActionWithResponse(@NonNull Bundle r3) {
        return this.zza.zzE(r3, true);
    }

    @ShowFirstParty
    @KeepForSdk
    public void registerOnMeasurementEventListener(@NonNull OnEventListener r3) {
        this.zza.zzf(r3);
    }

    @KeepForSdk
    public void setConditionalUserProperty(@NonNull Bundle r3) {
        this.zza.zzl(r3);
    }

    @KeepForSdk
    @Deprecated
    public void setConsent(@NonNull Bundle r3) {
    }

    @KeepForSdk
    public void setCurrentScreen(@NonNull Activity r3, @Nullable @Size(max = 36, min = 1) String r4, @Nullable @Size(max = 36, min = 1) String r5) {
        this.zza.zzp(zzdf.zza(r3), r4, r5);
    }

    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    public void setEventInterceptor(@NonNull EventInterceptor r3) {
        this.zza.zzd(r3);
    }

    @KeepForSdk
    @Deprecated
    public void setMeasurementEnabled(@Nullable Boolean r3) {
    }

    @KeepForSdk
    public void setUserProperty(@NonNull String r3, @NonNull String r4, @NonNull Object r5) {
        this.zza.zzk(r3, r4, r5, true);
    }

    @ShowFirstParty
    @KeepForSdk
    public void unregisterOnMeasurementEventListener(@NonNull OnEventListener r3) {
        this.zza.zzg(r3);
    }

    public final void zza(boolean r3) {
        this.zza.zzK(r3);
    }

    @KeepForSdk
    @Deprecated
    public void setMeasurementEnabled(boolean r3) {
    }

    @NonNull
    @Deprecated
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    @KeepForSdk
    public static AppMeasurementSdk getInstance(@NonNull Context r3, @NonNull String r4, @NonNull String r5, @Nullable String r6, @NonNull Bundle r7) {
        return zzfb.zza(r3, r7).zzb();
    }
}
