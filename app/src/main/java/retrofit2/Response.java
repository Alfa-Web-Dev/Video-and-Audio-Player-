package retrofit2;

import java.util.Objects;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes8.dex */
public final class Response<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final okhttp3.Response f100058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f100059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ResponseBody f100060c;

    private Response(okhttp3.Response r3, Object r4, ResponseBody r5) {
        this.f100058a = r3;
        this.f100059b = r4;
        this.f100060c = r5;
    }

    public static Response c(ResponseBody r3, okhttp3.Response r4) {
        Objects.requireNonNull(r3, "body == null");
        Objects.requireNonNull(r4, "rawResponse == null");
        if (r4.v0() == true) goto L7;
        return new Response(r4, null, r3);
    L7:
        throw new IllegalArgumentException("rawResponse should not be successful response");
    }

    public static Response g(Object r3, okhttp3.Response r4) {
        Objects.requireNonNull(r4, "rawResponse == null");
        if (r4.v0() == false) goto L7;
        return new Response(r4, r3, null);
    L7:
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    public Object a() {
        return this.f100059b;
    }

    public int b() {
        return this.f100058a.m();
    }

    public ResponseBody d() {
        return this.f100060c;
    }

    public boolean e() {
        return this.f100058a.v0();
    }

    public String f() {
        return this.f100058a.D();
    }

    public String toString() {
        return this.f100058a.toString();
    }
}
