package com.inmobi.media;

import android.content.Context;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class Gh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f46645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f46646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f46647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f46648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Cb f46649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Gi f46650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f46651g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ConcurrentHashMap f46652h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f46653i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f46654j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicInteger f46655k;

    public Gh(Context r3, double r4, Ab r5, long r6, int r8) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r5, "logLevel");
        this.f46645a = r3;
        this.f46646b = r6;
        this.f46647c = r8;
        this.f46648d = false;
        this.f46649e = new Cb(r5);
        this.f46650f = new Gi(r4);
        this.f46651g = Collections.synchronizedList(new ArrayList());
        this.f46652h = new ConcurrentHashMap();
        this.f46653i = new AtomicBoolean(false);
        this.f46654j = "";
        this.f46655k = new AtomicInteger(0);
    }

    public final void a(Ab r5, String r6, String r7) {
        Intrinsics.h(r5, "logLevel");
        Intrinsics.h(r6, ViewHierarchyConstants.TAG_KEY);
        Intrinsics.h(r7, PglCryptUtils.KEY_MESSAGE);
        if (this.f46653i.get() == false) goto L5;
        return;
    L5:
        SimpleDateFormat r3 = Db.f46425a;
        Intrinsics.h(r5, "logLevel");
        Intrinsics.h(r6, ViewHierarchyConstants.TAG_KEY);
        Intrinsics.h(r7, PglCryptUtils.KEY_MESSAGE);
        JSONObject r4 = new JSONObject();
        r4.put("scope", r5.name());
        r4.put(CampaignEx.JSON_KEY_TIMESTAMP, Db.f46425a.format(new Date()));
        r4.put(ViewHierarchyConstants.TAG_KEY, r6);
        r4.put("data", r7);
        CoroutineScope r8 = Sb.f47405a;
        Rb.a(new Eh(this, r5, r4, null));
    }

    public final void b() {
        Objects.toString(this.f46653i);
        if (this.f46648d == true) goto L7;
        if (this.f46650f.a() == true) goto L7;
        return;
    L7:
        if (this.f46653i.getAndSet(true) == true) goto L11;
        CoroutineScope r3 = Sb.f47405a;
        Rb.a(new Dh(this, null));
        return;
    }

    public final String c() {
        JSONObject r3 = new JSONObject();
        JSONObject r4 = new JSONObject();
        ConcurrentHashMap r5 = this.f46652h;
        monitor-enter(r5);
        Iterator r6 = this.f46652h.entrySet().iterator();     // Catch: Throwable -> L8
    L6:
        if (r6.hasNext() == false) goto L10;
        Map.Entry r7 = (Map.Entry) r6.next();     // Catch: Throwable -> L8
        r4.put((String) r7.getKey(), r7.getValue());     // Catch: Throwable -> L8
        goto L6
    L10:
        Unit r8 = Unit.f86163a;     // Catch: Throwable -> L8
        monitor-exit(r5);
        r3.put("vitals", r4);
        r3.put("log", d());
        String r9 = r3.toString();
        Intrinsics.g(r9, "toString(...)");
        return r9;
    L8:
        th = move-exception;
        throw th;
    }

    public final JSONArray d() {
        JSONArray r3 = new JSONArray();
        List r4 = this.f46651g;
        Intrinsics.g(r4, "logData");
        monitor-enter(r4);
        List r5 = this.f46651g;     // Catch: Throwable -> L8
        Intrinsics.g(r5, "logData");     // Catch: Throwable -> L8
        Iterator r6 = r5.iterator();     // Catch: Throwable -> L8
    L6:
        if (r6.hasNext() == false) goto L10;
        r3.put((JSONObject) r6.next());     // Catch: Throwable -> L8
        goto L6
    L10:
        Unit r7 = Unit.f86163a;     // Catch: Throwable -> L8
        monitor-exit(r4);
        return r3;
    L8:
        th = move-exception;
        throw th;
    }

    public final boolean e() {
        if (this.f46651g.isEmpty() == false) goto L5;
        return true;
    L5:
        if (this.f46652h.isEmpty() == true) goto L13;
        String r3 = c();
        Intrinsics.h(r3, "<this>");
        if (Intrinsics.c(r3, "{}") == true) goto L14;
        return false;
    L14:
        return true;
    L13:
        return true;
    }

    public final void b(boolean r3) {
        Objects.toString(this.f46653i);
        if (this.f46653i.get() == false) goto L5;
        return;
    L5:
        this.f46648d = r3;
    }

    public final void a(String r3, String r4) {
        Intrinsics.h(r3, "key");
        Intrinsics.h(r4, "value");
        Objects.toString(this.f46653i);
        if (this.f46653i.get() == false) goto L5;
        return;
    L5:
        this.f46652h.put(r3, r4);
    }

    public final void a() {
        Objects.toString(this.f46653i);
        if (this.f46648d == true) goto L7;
        if (this.f46650f.a() == true) goto L7;
        return;
    L7:
        if (this.f46653i.get() == true) goto L11;
        CoroutineScope r3 = Sb.f47405a;
        Rb.a(new Ch(this, null));
        return;
    }

    public final void a(final boolean r3) {
        Objects.toString(this.f46653i);
        CoroutineScope r4 = Sb.f47405a;
        if (Result.f(Rb.a(new i0.y0(this, r3))) == null) goto L11;
        Result.b(Unit.f86163a);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        Result.Companion r5 = Result.f86128b;
        Result.b(ResultKt.a(th));
        return;
    }

    public static final Unit a(Gh r7, boolean r8) {
        if (r7.e() == true) goto L5;
        long r3 = Calendar.getInstance().getTimeInMillis();
        if (r7.f46654j.length() != 0) goto L10;
        CoroutineScope r4 = Sb.f47405a;
        r7.f46654j = Rb.a(r7.f46645a, r3);
    L10:
        if (r7.a(r7.f46654j) == false) goto L13;
        BuildersKt.f(null, new Fh(r7, r3, r8, null), 1, null);
    L13:
        return Unit.f86163a;
    L5:
        return Unit.f86163a;
    }

    public final boolean a(String r3) {
        return Tb.a("RemoteLogger", c(), r3);
    }
}
