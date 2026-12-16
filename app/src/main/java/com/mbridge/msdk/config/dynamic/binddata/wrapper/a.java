package com.mbridge.msdk.config.dynamic.binddata.wrapper;

import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, List<b<String>>> f52722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, Object> f52723b;

    public a() {
        this.f52722a = new HashMap();
        this.f52723b = new HashMap();
    }

    public static /* synthetic */ void b(b r3, String r4, Object r5) {
        a(r3, r4, r5);
    }

    public static /* synthetic */ List c(String r3) {
        return a(r3);
    }

    public void a(String r3, b<String> r4) {
        this.f52722a.computeIfAbsent(r3, new u0.a()).add(r4);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        q0.b("ObservableMap", "Failed to add map observer: " + e.getMessage(), e);
    }

    public boolean d() {
        return this.f52723b.isEmpty();
    }

    @NonNull
    public Set<String> e() {
        return this.f52723b.keySet();
    }

    public int f() {
        return this.f52723b.size();
    }

    @NonNull
    public Collection<Object> g() {
        return this.f52723b.values();
    }

    @NonNull
    public String toString() {
        return this.f52723b.toString();
    }

    public void b(String r3, b<String> r4) {
        a(r3, r4);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        q0.b("ObservableMap", "Failed to pre-register map observer: " + e.getMessage(), e);
    }

    public Map<String, List<b<String>>> c() {
        return this.f52722a;
    }

    private static /* synthetic */ List a(String r3) {
        return new CopyOnWriteArrayList();
    }

    @Nullable
    public Object c(@Nullable Object r3) {
        return this.f52723b.remove(r3);
    }

    public boolean a(@Nullable Object r3) {
        return this.f52723b.containsKey(r3);
    }

    public Map<String, Object> b() {
        return this.f52723b;
    }

    @NonNull
    public Set<Map.Entry<String, Object>> a() {
        return this.f52723b.entrySet();
    }

    public void b(Map<String, List<b<String>>> r3) {
        this.f52722a.clear();
        this.f52722a.putAll(r3);
    }

    public void a(@NonNull Map<? extends String, ?> r3) {
        Iterator<Map.Entry<? extends String, ?>> r4 = r3.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry<? extends String, ?> r5 = r4.next();
        a(r5.getKey(), r5.getValue());
        goto L4
    }

    @Nullable
    public Object b(@Nullable Object r3) {
        return this.f52723b.get(r3);
    }

    public Integer a(String r3, Object r4) {
        if (TextUtils.isEmpty(r3) == false) goto L11;
        return 0;
    L11:
        this.f52723b.put(r3, r4);     // Catch: Exception -> L8
        a(r3, r4, r3);     // Catch: Exception -> L8
        return 1;
    L8:
        e = move-exception;
        q0.b("ObservableMap", e.getMessage(), e);
        return 0;
    }

    public Integer a(String r3, String r4, Object r5) {
        if (TextUtils.isEmpty(r4) == false) goto L11;
        return 0;
    L11:
        this.f52723b.put(r4, r5);     // Catch: Exception -> L8
        a(r3, r5, r4);     // Catch: Exception -> L8
        return 1;
    L8:
        e = move-exception;
        q0.b("ObservableMap", "Failed to notify map observers: " + e.getMessage(), e);
        return 0;
    }

    private void a(final String r5, final Object r6, String r7) {
        if (this.f52722a.containsKey(r5) == false) goto L21;
        List<b<String>> r8 = this.f52722a.get(r5);
        if (r8 == null) goto L34;
        Iterator<b<String>> r9 = r8.iterator();
    L10:
        if (r9.hasNext() == false) goto L35;
        final b<String> r3 = r9.next();
        if ((r3 instanceof d) == true) goto L13;
        r3.a(r5, r6);
        goto L10
    L13:
        View r4 = ((d) r3).a();
        if (r4 != null) goto L16;
        r3.a(r5, r6);
        goto L10
    L16:
        if (Looper.myLooper() == Looper.getMainLooper()) goto L17;
        r4.post(new u0.b(r3, r5, r6));
        goto L10
    L17:
        r3.a(r5, r6);
        goto L10
    L35:
        return;
    L34:
        return;
    }

    private static /* synthetic */ void a(b r3, String r4, Object r5) {
        r3.a(r4, r5);
    }
}
