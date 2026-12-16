package com.google.firebase.analytics.connector;

import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface AnalyticsConnector {

    @KeepForSdk
    public interface AnalyticsConnectorHandle {
    }

    @KeepForSdk
    public interface AnalyticsConnectorListener {
        void a(int r3, Bundle r4);
    }

    @KeepForSdk
    public static class ConditionalUserProperty {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f41756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f41757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f41758c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f41759d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f41760e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f41761f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Bundle f41762g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f41763h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Bundle f41764i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f41765j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f41766k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Bundle f41767l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f41768m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f41769n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public long f41770o;

        public ConditionalUserProperty() {
        }
    }

    void a(String r3, String r4, Bundle r5);

    void b(String r3, String r4, Object r5);

    int c(String r3);

    void clearConditionalUserProperty(String r3, String r4, Bundle r5);

    List d(String r3, String r4);

    AnalyticsConnectorHandle e(String r3, AnalyticsConnectorListener r4);

    void f(ConditionalUserProperty r3);

    Map g(boolean r3);
}
