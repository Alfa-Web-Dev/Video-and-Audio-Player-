package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import com.google.android.gms.common.util.BiConsumer;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigValue;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class ConfigGetParameterHandler {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Charset f44561e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Pattern f44562f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final Pattern f44563g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f44564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f44565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConfigCacheClient f44566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ConfigCacheClient f44567d;

    static {
        f44561e = Charset.forName("UTF-8");
        f44562f = Pattern.compile("^(1|true|t|yes|y|on)$", 2);
        f44563g = Pattern.compile("^(0|false|f|no|n|off|)$", 2);
    }

    public ConfigGetParameterHandler(Executor r3, ConfigCacheClient r4, ConfigCacheClient r5) {
        this.f44564a = new HashSet();
        this.f44565b = r3;
        this.f44566c = r4;
        this.f44567d = r5;
    }

    public static /* synthetic */ void a(BiConsumer r3, String r4, ConfigContainer r5) {
        r3.accept(r4, r5);
    }

    private void c(final String r6, final ConfigContainer r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        Set r3 = this.f44564a;
        monitor-enter(r3);
        Iterator r4 = this.f44564a.iterator();     // Catch: Throwable -> L10
    L8:
        if (r4.hasNext() == false) goto L12;
        final BiConsumer r5 = (BiConsumer) r4.next();     // Catch: Throwable -> L10
        this.f44565b.execute(new j(r5, r6, r7));     // Catch: Throwable -> L10
        goto L8
    L12:
        monitor-exit(r3);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    private static ConfigContainer f(ConfigCacheClient r3) {
        return r3.f();
    }

    private static Set g(ConfigCacheClient r3) {
        HashSet r4 = new HashSet();
        ConfigContainer r5 = f(r3);
        if (r5 == null) goto L9;
        Iterator<String> r6 = r5.g().keys();
    L7:
        if (r6.hasNext() == false) goto L9;
        r4.add(r6.next());
    L9:
        return r4;
    }

    private static Long i(ConfigCacheClient r3, String r4) {
        ConfigContainer r5 = f(r3);
        if (r5 != null) goto L8;
        return null;
    L8:
        return Long.valueOf(r5.g().getLong(r4));
    L7:
        return null;
    }

    private static String k(ConfigCacheClient r3, String r4) {
        ConfigContainer r5 = f(r3);
        if (r5 != null) goto L8;
        return null;
    L8:
        return r5.g().getString(r4);
    L7:
        return null;
    }

    private static void m(String r3, String r4) {
        Log.w("FirebaseRemoteConfig", String.format("No value of type '%s' exists for parameter key '%s'.", new Object[]{r4, r3}));
    }

    public void b(BiConsumer r3) {
        Set r4 = this.f44564a;
        monitor-enter(r4);
        this.f44564a.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public Map d() {
        HashSet r3 = new HashSet();
        r3.addAll(g(this.f44566c));
        r3.addAll(g(this.f44567d));
        HashMap r4 = new HashMap();
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        String r6 = (String) r5.next();
        r4.put(r6, l(r6));
        goto L4
    L6:
        return r4;
    }

    public boolean e(String r5) {
        String r3 = k(this.f44566c, r5);
        if (r3 != null) goto L5;
    L12:
        String r4 = k(this.f44567d, r5);
        if (r4 != null) goto L15;
    L20:
        m(r5, "Boolean");
        return false;
    L15:
        if (f44562f.matcher(r4).matches() == false) goto L18;
        return true;
    L18:
        if (f44563g.matcher(r4).matches() == false) goto L20;
        return false;
    L5:
        if (f44562f.matcher(r3).matches() == false) goto L9;
        c(r5, f(this.f44566c));
        return true;
    L9:
        if (f44563g.matcher(r3).matches() == false) goto L12;
        c(r5, f(this.f44566c));
        return false;
    }

    public long h(String r3) {
        Long r4 = i(this.f44566c, r3);
        if (r4 == null) goto L6;
        c(r3, f(this.f44566c));
        return r4.longValue();
    L6:
        Long r5 = i(this.f44567d, r3);
        if (r5 != null) goto L9;
        m(r3, "Long");
        return 0;
    L9:
        return r5.longValue();
    }

    public String j(String r3) {
        String r4 = k(this.f44566c, r3);
        if (r4 == null) goto L6;
        c(r3, f(this.f44566c));
        return r4;
    L6:
        String r5 = k(this.f44567d, r3);
        if (r5 == null) goto L9;
        return r5;
    L9:
        m(r3, "String");
        return "";
    }

    public FirebaseRemoteConfigValue l(String r3) {
        String r4 = k(this.f44566c, r3);
        if (r4 == null) goto L6;
        c(r3, f(this.f44566c));
        return new FirebaseRemoteConfigValueImpl(r4, 2);
    L6:
        String r5 = k(this.f44567d, r3);
        if (r5 != null) goto L9;
        m(r3, "FirebaseRemoteConfigValue");
        return new FirebaseRemoteConfigValueImpl("", 0);
    L9:
        return new FirebaseRemoteConfigValueImpl(r5, 1);
    }
}
