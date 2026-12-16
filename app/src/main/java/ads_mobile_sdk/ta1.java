package ads_mobile_sdk;

import android.net.Uri;
import cz.msebera.android.httpclient.client.methods.HttpPatch;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes.dex */
public final class ta1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public URL f15236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f15237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f15238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f15239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final uu0 f15240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t9 f15241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f15242g;

    public ta1() {
        this.f15237b = "GET";
        this.f15238c = new LinkedHashMap();
        this.f15242g = new ArrayList();
    }

    public final ta1 a(String r4, String r5) {
        Intrinsics.h(r4, "name");
        Intrinsics.h(r5, "value");
        String r3 = (String) this.f15238c.get(r4);
        LinkedHashMap r6 = this.f15238c;
        if (r3 == null) goto L6;
        r5 = r3 + ", " + r5;
    L6:
        r6.put(r4, r5);
        return this;
    }

    public final void b(String r3, String r4) {
        Intrinsics.h(r3, "name");
        Intrinsics.h(r4, "value");
        this.f15242g.add(TuplesKt.a(r3, r4));
    }

    public final ta1 c(String r3, String r4) {
        Intrinsics.h(r3, "name");
        Intrinsics.h(r4, "value");
        this.f15238c.put(r3, r4);
        return this;
    }

    public final ta1 b() {
        return a("GET", null);
    }

    public final ua1 a() {
        URL r3 = this.f15236a;
        if (r3 == null) goto L15;
        if (this.f15242g.isEmpty() == true) goto L11;
        String r4 = r3.toString();
        Intrinsics.g(r4, "toString(...)");
        Uri.Builder r5 = Uri.parse(r4).buildUpon();
        Iterator r6 = this.f15242g.iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        Pair r7 = (Pair) r6.next();
        r5.appendQueryParameter((String) r7.d(), (String) r7.g());
        goto L8
    L10:
        URL r8 = new URL(r5.build().toString());
    L13:
        return new ua1(r8, this.f15237b, MapsKt.y(this.f15238c), this.f15239d, this.f15240e, this.f15241f);
    L11:
        r8 = r3;
        goto L13
    L15:
        throw new IllegalStateException("HttpRequest.Builder: URL must be set before calling build()");
    }

    public final ta1 b(String r3, byte[] r4) {
        Intrinsics.h(r4, "body");
        Intrinsics.h(r3, DataTypes.OBJ_CONTENT_TYPE);
        ta1 r5 = a("POST", r4);
        Intrinsics.h("Content-Type", "name");
        Intrinsics.h(r3, "value");
        r5.f15238c.put("Content-Type", r3);
        return r5;
    }

    public ta1(ua1 r3) {
        Intrinsics.h(r3, "request");
        this.f15237b = "GET";
        LinkedHashMap r4 = new LinkedHashMap();
        this.f15238c = r4;
        this.f15242g = new ArrayList();
        this.f15236a = r3.f();
        this.f15237b = r3.e();
        r4.putAll(r3.c());
        this.f15239d = r3.a();
        this.f15240e = r3.b();
        this.f15241f = r3.d();
    }

    public final ta1 b(String r3) {
        Intrinsics.h(r3, "url");
        this.f15236a = new URL(r3);
        return this;
    }

    public final ta1 a(LinkedHashMap r3) {
        Intrinsics.h(r3, "headers");
        this.f15238c.clear();
        this.f15238c.putAll(r3);
        return this;
    }

    public final ta1 a(String r3, byte[] r4) {
        Intrinsics.h(r3, "method");
        if (r3.length() <= 0) goto L17;
        if (r4 == null) goto L6;
    L14:
        this.f15237b = r3;
        this.f15239d = r4;
        return this;
    L6:
        if (Intrinsics.c(r3, "POST") == true) goto L13;
        if (Intrinsics.c(r3, "PUT") == true) goto L13;
        if (Intrinsics.c(r3, HttpPatch.METHOD_NAME) == false) goto L14;
    L13:
        throw new IllegalArgumentException(("Method " + r3 + " must have a request body.").toString());
    L17:
        throw new IllegalArgumentException("HTTP method must not be empty");
    }

    public final void a(String r3) {
        Intrinsics.h(r3, "name");
        this.f15238c.remove(r3);
    }

    public final ta1 a(URL r3) {
        Intrinsics.h(r3, "url");
        this.f15236a = r3;
        return this;
    }
}
