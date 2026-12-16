package com.google.firebase.analytics.connector;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzfb;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzjh;
import com.google.android.gms.measurement.internal.zzlt;
import com.google.firebase.DataCollectionDefaultChange;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.internal.zzc;
import com.google.firebase.analytics.connector.internal.zze;
import com.google.firebase.analytics.connector.internal.zzg;
import com.google.firebase.events.Event;
import com.google.firebase.events.Subscriber;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class AnalyticsConnectorImpl implements AnalyticsConnector {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile AnalyticsConnector f41771c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AppMeasurementSdk f41772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map f41773b;

    AnalyticsConnectorImpl(AppMeasurementSdk r3) {
        Preconditions.checkNotNull(r3);
        this.f41772a = r3;
        this.f41773b = new ConcurrentHashMap();
    }

    public static AnalyticsConnector h(FirebaseApp r5, Context r6, Subscriber r7) {
        Preconditions.checkNotNull(r5);
        Preconditions.checkNotNull(r6);
        Preconditions.checkNotNull(r7);
        Preconditions.checkNotNull(r6.getApplicationContext());
        if (f41771c != null) goto L19;
        monitor-enter(AnalyticsConnectorImpl.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (f41771c != null) goto L14;
        Bundle r3 = new Bundle(1);     // Catch: Throwable -> L11
        if (r5.u() == false) goto L13;
        r7.b(DataCollectionDefaultChange.class, zzb.f41794a, zza.f41793a);     // Catch: Throwable -> L11
        r3.putBoolean("dataCollectionDefaultEnabled", r5.t());     // Catch: Throwable -> L11
    L13:
        f41771c = new AnalyticsConnectorImpl(zzfb.zza(r6, r3).zzb());     // Catch: Throwable -> L11
    L14:
        monitor-exit(AnalyticsConnectorImpl.class);     // Catch: Throwable -> L11
    L19:
        return f41771c;
    }

    static /* synthetic */ void i(Event r3) {
        boolean r4 = ((DataCollectionDefaultChange) r3.a()).f41694a;
        monitor-enter(AnalyticsConnectorImpl.class);
        ((AnalyticsConnectorImpl) Preconditions.checkNotNull(f41771c)).f41772a.zza(r4);     // Catch: Throwable -> L7
        monitor-exit(AnalyticsConnectorImpl.class);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private final boolean j(String r3) {
        if (r3.isEmpty() == true) goto L10;
        Map r4 = this.f41773b;
        if (r4.containsKey(r3) == true) goto L7;
        return false;
    L7:
        if (r4.get(r3) == null) goto L13;
        return true;
    L13:
        return false;
    L10:
        return false;
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    public void a(String r4, String r5, Bundle r6) {
        if (r6 != null) goto L5;
        r6 = new Bundle();
    L5:
        if (zzc.a(r4) == true) goto L8;
        return;
    L8:
        if (zzc.b(r5, r6) == true) goto L10;
        return;
    L10:
        if (zzc.e(r4, r5, r6) == true) goto L12;
        return;
    L12:
        if ("clx".equals(r4) == true) goto L14;
    L16:
        this.f41772a.logEvent(r4, r5, r6);
        return;
    L14:
        if ("_ae".equals(r5) == false) goto L16;
        r6.putLong("_r", 1);
        goto L16
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    public void b(String r3, String r4, Object r5) {
        if (zzc.a(r3) == true) goto L6;
        return;
    L6:
        if (zzc.d(r3, r4) == false) goto L9;
        this.f41772a.setUserProperty(r3, r4, r5);
        return;
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    public int c(String r3) {
        return this.f41772a.getMaxUserProperties(r3);
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    public void clearConditionalUserProperty(String r3, String r4, Bundle r5) {
        if (r4 != null) goto L4;
    L6:
        this.f41772a.clearConditionalUserProperty(r3, r4, r5);
        return;
    L4:
        if (zzc.b(r4, r5) == true) goto L6;
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    public List d(String r11, String r12) {
        ArrayList r3 = new ArrayList();
        Iterator<Bundle> r13 = this.f41772a.getConditionalUserProperties(r11, r12).iterator();
    L4:
        if (r13.hasNext() == false) goto L6;
        Bundle r14 = r13.next();
        int r4 = zzc.f41783g;
        Preconditions.checkNotNull(r14);
        AnalyticsConnector.ConditionalUserProperty r5 = new AnalyticsConnector.ConditionalUserProperty();
        r5.f41756a = (String) Preconditions.checkNotNull((String) zzjh.zzb(r14, "origin", String.class, null));
        r5.f41757b = (String) Preconditions.checkNotNull((String) zzjh.zzb(r14, "name", String.class, null));
        r5.f41758c = zzjh.zzb(r14, "value", Object.class, null);
        r5.f41759d = (String) zzjh.zzb(r14, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, String.class, null);
        r5.f41760e = ((Long) zzjh.zzb(r14, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, Long.class, 0L)).longValue();
        r5.f41761f = (String) zzjh.zzb(r14, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME, String.class, null);
        r5.f41762g = (Bundle) zzjh.zzb(r14, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS, Bundle.class, null);
        r5.f41763h = (String) zzjh.zzb(r14, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME, String.class, null);
        r5.f41764i = (Bundle) zzjh.zzb(r14, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS, Bundle.class, null);
        r5.f41765j = ((Long) zzjh.zzb(r14, AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, Long.class, 0L)).longValue();
        r5.f41766k = (String) zzjh.zzb(r14, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, String.class, null);
        r5.f41767l = (Bundle) zzjh.zzb(r14, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, Bundle.class, null);
        r5.f41769n = ((Boolean) zzjh.zzb(r14, AppMeasurementSdk.ConditionalUserProperty.ACTIVE, Boolean.class, Boolean.FALSE)).booleanValue();
        r5.f41768m = ((Long) zzjh.zzb(r14, AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, Long.class, 0L)).longValue();
        r5.f41770o = ((Long) zzjh.zzb(r14, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, Long.class, 0L)).longValue();
        r3.add(r5);
        goto L4
    L6:
        return r3;
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    public AnalyticsConnector.AnalyticsConnectorHandle e(final String r4, AnalyticsConnector.AnalyticsConnectorListener r5) {
        Preconditions.checkNotNull(r5);
        if (zzc.a(r4) == true) goto L6;
    L17:
        return null;
    L6:
        if (j(r4) == true) goto L17;
        AppMeasurementSdk r3 = this.f41772a;
        if (AppMeasurement.FIAM_ORIGIN.equals(r4) == false) goto L11;
        com.google.firebase.analytics.connector.internal.zza r6 = new zze(r3, r5);
    L14:
        if (r6 == null) goto L17;
        this.f41773b.put(r4, r6);
        return new AnonymousClass1(this, r4);
    L11:
        if ("clx".equals(r4) == false) goto L13;
        r6 = new zzg(r3, r5);
        goto L14
    L13:
        r6 = null;
        goto L14
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    public void f(AnalyticsConnector.ConditionalUserProperty r6) {
        int r3 = zzc.f41783g;
        if (r6 == null) goto L78;
        String r4 = r6.f41756a;
        if (r4 != null) goto L8;
        return;
    L8:
        if (r4.isEmpty() == true) goto L68;
        Object r5 = r6.f41758c;
        if (r5 == null) goto L14;
        if (zzlt.zzb(r5) != null) goto L14;
        return;
    L14:
        if (zzc.a(r4) == true) goto L16;
        return;
    L16:
        if (zzc.d(r4, r6.f41757b) == false) goto L71;
        String r7 = r6.f41766k;
        if (r7 != null) goto L20;
    L23:
        String r8 = r6.f41763h;
        if (r8 != null) goto L26;
    L29:
        String r9 = r6.f41761f;
        if (r9 != null) goto L32;
    L35:
        AppMeasurementSdk r10 = this.f41772a;
        Bundle r11 = new Bundle();
        String r12 = r6.f41756a;
        if (r12 == null) goto L38;
        r11.putString("origin", r12);
    L38:
        String r13 = r6.f41757b;
        if (r13 == null) goto L41;
        r11.putString("name", r13);
    L41:
        Object r14 = r6.f41758c;
        if (r14 == null) goto L44;
        zzjh.zza(r11, r14);
    L44:
        String r15 = r6.f41759d;
        if (r15 == null) goto L47;
        r11.putString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, r15);
    L47:
        r11.putLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, r6.f41760e);
        String r16 = r6.f41761f;
        if (r16 == null) goto L50;
        r11.putString(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME, r16);
    L50:
        Bundle r17 = r6.f41762g;
        if (r17 == null) goto L53;
        r11.putBundle(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS, r17);
    L53:
        String r18 = r6.f41763h;
        if (r18 == null) goto L56;
        r11.putString(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME, r18);
    L56:
        Bundle r19 = r6.f41764i;
        if (r19 == null) goto L59;
        r11.putBundle(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS, r19);
    L59:
        r11.putLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, r6.f41765j);
        String r20 = r6.f41766k;
        if (r20 == null) goto L62;
        r11.putString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, r20);
    L62:
        Bundle r21 = r6.f41767l;
        if (r21 == null) goto L65;
        r11.putBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, r21);
    L65:
        r11.putLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, r6.f41768m);
        r11.putBoolean(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, r6.f41769n);
        r11.putLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, r6.f41770o);
        r10.setConditionalUserProperty(r11);
        return;
    L32:
        if (zzc.b(r9, r6.f41762g) == true) goto L34;
        return;
    L34:
        if (zzc.e(r4, r6.f41761f, r6.f41762g) == true) goto L35;
        return;
    L26:
        if (zzc.b(r8, r6.f41764i) == true) goto L28;
        return;
    L28:
        if (zzc.e(r4, r6.f41763h, r6.f41764i) == true) goto L29;
        return;
    L20:
        if (zzc.b(r7, r6.f41767l) == true) goto L22;
        return;
    L22:
        if (zzc.e(r4, r6.f41766k, r6.f41767l) == true) goto L23;
        return;
    L71:
        return;
    L68:
        return;
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    public Map g(boolean r3) {
        return this.f41772a.getUserProperties(null, null, r3);
    }
}
