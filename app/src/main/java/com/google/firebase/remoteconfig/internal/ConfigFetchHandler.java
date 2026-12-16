package com.google.firebase.remoteconfig.internal;

import android.text.format.DateUtils;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.installations.InstallationTokenResult;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigFetchThrottledException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.HttpURLConnection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class ConfigFetchHandler {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final long f44534j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int[] f44535k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FirebaseInstallationsApi f44536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f44537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f44538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Clock f44539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Random f44540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ConfigCacheClient f44541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ConfigFetchHttpClient f44542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ConfigSharedPrefsClient f44543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f44544i;

    public static class FetchResponse {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Date f44545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f44546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ConfigContainer f44547c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f44548d;

        @Retention(RetentionPolicy.SOURCE)
        public @interface Status {
        }

        private FetchResponse(Date r3, int r4, ConfigContainer r5, String r6) {
            this.f44545a = r3;
            this.f44546b = r4;
            this.f44547c = r5;
            this.f44548d = r6;
        }

        public static FetchResponse a(Date r3, ConfigContainer r4) {
            return new FetchResponse(r3, 1, r4, null);
        }

        public static FetchResponse b(ConfigContainer r3, String r4) {
            return new FetchResponse(r3.h(), 0, r3, r4);
        }

        public static FetchResponse c(Date r3) {
            return new FetchResponse(r3, 2, null, null);
        }

        public ConfigContainer d() {
            return this.f44547c;
        }

        String e() {
            return this.f44548d;
        }

        int f() {
            return this.f44546b;
        }
    }

    public static final enum FetchType extends Enum<FetchType> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final FetchType f44549b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final FetchType f44550c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ FetchType[] f44551d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f44552a;

        static {
            f44549b = new FetchType("BASE", 0, "BASE");
            f44550c = new FetchType("REALTIME", 1, "REALTIME");
            f44551d = d();
        }

        private FetchType(String r3, int r4, String r5) {
            super(r3, r4);
            this.f44552a = r5;
        }

        private static /* synthetic */ FetchType[] d() {
            return new FetchType[]{f44549b, f44550c};
        }

        public static FetchType valueOf(String r3) {
            return (FetchType) Enum.valueOf(FetchType.class, r3);
        }

        public static FetchType[] values() {
            return (FetchType[]) f44551d.clone();
        }

        String h() {
            return this.f44552a;
        }
    }

    static {
        f44534j = TimeUnit.HOURS.toSeconds(12);
        f44535k = new int[]{2, 4, 8, 16, 32, 64, 128, 256};
    }

    public ConfigFetchHandler(FirebaseInstallationsApi r3, Provider r4, Executor r5, Clock r6, Random r7, ConfigCacheClient r8, ConfigFetchHttpClient r9, ConfigSharedPrefsClient r10, Map r11) {
        this.f44536a = r3;
        this.f44537b = r4;
        this.f44538c = r5;
        this.f44539d = r6;
        this.f44540e = r7;
        this.f44541f = r8;
        this.f44542g = r9;
        this.f44543h = r10;
        this.f44544i = r11;
    }

    public static /* synthetic */ Task a(ConfigFetchHandler r3, Task r4, Task r5, Date r6, Map r7, Task r8) {
        r3.getClass();
        if (r4.isSuccessful() == true) goto L7;
        return Tasks.forException(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for fetch.", r4.getException()));
    L7:
        if (r5.isSuccessful() == true) goto L11;
        return Tasks.forException(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for fetch.", r5.getException()));
    L11:
        return r3.l((String) r4.getResult(), ((InstallationTokenResult) r5.getResult()).b(), r6, r7);
    }

    public static /* synthetic */ Task b(FetchResponse r3, ConfigContainer r4) {
        return Tasks.forResult(r3);
    }

    public static /* synthetic */ Task c(ConfigFetchHandler r3, Date r4, Task r5) {
        r3.x(r5, r4);
        return r5;
    }

    public static /* synthetic */ Task d(ConfigFetchHandler r3, Map r4, Task r5) {
        return r3.m(r5, 0, r4);
    }

    public static /* synthetic */ Task e(ConfigFetchHandler r3, long r4, Map r5, Task r6) {
        return r3.m(r6, r4, r5);
    }

    private boolean f(long r5, Date r7) {
        Date r3 = this.f44543h.f();
        if (r3.equals(ConfigSharedPrefsClient.f44603f) == false) goto L7;
        return false;
    L7:
        return r7.before(new Date(r3.getTime() + TimeUnit.SECONDS.toMillis(r5)));
    }

    private FirebaseRemoteConfigServerException g(FirebaseRemoteConfigServerException r6) {
        int r3 = r6.d();
        if (r3 != 401) goto L5;
        String r4 = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
    L19:
        return new FirebaseRemoteConfigServerException(r6.d(), "Fetch failed: " + r4, r6);
    L5:
        if (r3 != 403) goto L7;
        r4 = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
        goto L19
    L7:
        if (r3 == 429) goto L15;
        if (r3 == 500) goto L13;
        switch(r3) {
            case 502: goto L12;
            case 503: goto L12;
            case 504: goto L12;
            default: goto L11;
        };
    L11:
        r4 = "The server returned an unexpected error.";
        goto L19
    L12:
        r4 = "The server is unavailable. Please try again later.";
        goto L19
    L13:
        r4 = "There was an internal server error.";
        goto L19
    L15:
        throw new FirebaseRemoteConfigClientException("The throttled response from the server was not handled correctly by the FRC SDK.");
    }

    private String h(long r3) {
        return String.format("Fetch is throttled. Please wait before calling fetch again: %s", new Object[]{DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(r3))});
    }

    private FetchResponse k(String r12, String r13, Date r14, Map r15) {
        HttpURLConnection r3 = this.f44542g.d();     // Catch: FirebaseRemoteConfigServerException -> L14
        Date r9 = r14;
        FetchResponse r16 = this.f44542g.fetch(r3, r12, r13, s(), this.f44543h.e(), r15, p(), r9, this.f44543h.b());     // Catch: FirebaseRemoteConfigServerException -> L7
        if (r16.d() == null) goto L10;
        this.f44543h.o(r16.d().k());     // Catch: FirebaseRemoteConfigServerException -> L7
    L10:
        if (r16.e() == null) goto L12;
        this.f44543h.n(r16.e());     // Catch: FirebaseRemoteConfigServerException -> L7
    L12:
        this.f44543h.j();     // Catch: FirebaseRemoteConfigServerException -> L7
        return r16;
    L7:
        e = e;
    L8:
        FirebaseRemoteConfigServerException r17 = e;
        ConfigSharedPrefsClient.BackoffMetadata r18 = v(r17.d(), r9);
        if (u(r18, r17.d()) == false) goto L21;
        throw new FirebaseRemoteConfigFetchThrottledException(r18.a().getTime());
    L21:
        throw g(r17);
    L14:
        e = e;
        r9 = r14;
        goto L8
    }

    private Task l(String r3, String r4, Date r5, Map r6) {
        final FetchResponse r7 = k(r3, r4, r5, r6);     // Catch: FirebaseRemoteConfigException -> L6
        if (r7.f() == 0) goto L9;
        return Tasks.forResult(r7);
    L9:
        return this.f44541f.i(r7.d()).onSuccessTask(this.f44538c, new i(r7));
    L6:
        e = move-exception;
        return Tasks.forException(e);
    }

    private Task m(Task r7, long r8, final Map r10) {
        final Date r4 = new Date(this.f44539d.currentTimeMillis());
        if (r7.isSuccessful() == true) goto L5;
    L8:
        Date r9 = o(r4);
        if (r9 == null) goto L11;
        Task r11 = Tasks.forException(new FirebaseRemoteConfigFetchThrottledException(h(r9.getTime() - r4.getTime()), r9.getTime()));
        final ConfigFetchHandler r3 = this;
    L13:
        return r11.continueWithTask(r3.f44538c, new h(this, r4));
    L11:
        final Task r5 = this.f44536a.getId();
        final Task r6 = this.f44536a.a(false);
        r3 = this;
        r11 = Tasks.whenAllComplete(new Task[]{r5, r6}).continueWithTask(this.f44538c, new g(r3, r5, r6, r4, r10));
        goto L13
    L5:
        if (f(r8, r4) == false) goto L8;
        return Tasks.forResult(FetchResponse.c(r4));
    }

    private Date o(Date r3) {
        Date r4 = this.f44543h.a().a();
        if (r3.before(r4) == false) goto L5;
        return r4;
    L5:
        return null;
    }

    private Long p() {
        AnalyticsConnector r3 = (AnalyticsConnector) this.f44537b.get();
        if (r3 != null) goto L7;
        return null;
    L7:
        return (Long) r3.g(true).get("_fot");
    }

    private long q(int r5) {
        TimeUnit r3 = TimeUnit.MINUTES;
        int[] r4 = f44535k;
        long r6 = r3.toMillis(r4[Math.min(r5, r4.length) - 1]);
        return (r6 / 2) + ((long) this.f44540e.nextInt((int) r6));
    }

    private Map s() {
        HashMap r3 = new HashMap();
        AnalyticsConnector r4 = (AnalyticsConnector) this.f44537b.get();
        if (r4 == null) goto L9;
        Iterator r5 = r4.g(false).entrySet().iterator();
    L7:
        if (r5.hasNext() == false) goto L9;
        Map.Entry r6 = (Map.Entry) r5.next();
        r3.put((String) r6.getKey(), r6.getValue().toString());
    L9:
        return r3;
    }

    private boolean t(int r3) {
        if (r3 != 429) goto L5;
        return true;
    L5:
        if (r3 != 502) goto L7;
        return true;
    L7:
        if (r3 != 503) goto L9;
        return true;
    L9:
        if (r3 == 504) goto L17;
        return false;
    L17:
        return true;
    }

    private boolean u(ConfigSharedPrefsClient.BackoffMetadata r3, int r4) {
        if (r3.b() <= 1) goto L5;
    L9:
        return true;
    L5:
        if (r4 == 429) goto L9;
        return false;
    }

    private ConfigSharedPrefsClient.BackoffMetadata v(int r3, Date r4) {
        if (t(r3) == false) goto L6;
        w(r4);
    L6:
        return this.f44543h.a();
    }

    private void w(Date r7) {
        int r3 = this.f44543h.a().b() + 1;
        long r4 = q(r3);
        Date r5 = new Date(r7.getTime() + r4);
        this.f44543h.l(r3, r5);
    }

    private void x(Task r3, Date r4) {
        if (r3.isSuccessful() == false) goto L6;
        this.f44543h.s(r4);
        return;
    L6:
        Exception r5 = r3.getException();
        if (r5 != null) goto L10;
        return;
    L10:
        if ((r5 instanceof FirebaseRemoteConfigFetchThrottledException) == false) goto L13;
        this.f44543h.t();
        return;
    L13:
        this.f44543h.r();
    }

    public Task i() {
        return j(this.f44543h.h());
    }

    public Task j(final long r5) {
        final HashMap r3 = new HashMap(this.f44544i);
        r3.put("X-Firebase-RC-Fetch-Type", FetchType.f44549b.h() + "/1");
        return this.f44541f.e().continueWithTask(this.f44538c, new f(this, r5, r3));
    }

    public Task n(FetchType r3, int r4) {
        final HashMap r5 = new HashMap(this.f44544i);
        r5.put("X-Firebase-RC-Fetch-Type", r3.h() + "/" + r4);
        return this.f44541f.e().continueWithTask(this.f44538c, new e(this, r5));
    }

    public long r() {
        return this.f44543h.g();
    }
}
