package retrofit2;

import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public class HttpException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f99917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f99918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient Response f99919c;

    public HttpException(Response r3) {
        super(a(r3));
        this.f99917a = r3.b();
        this.f99918b = r3.f();
        this.f99919c = r3;
    }

    private static String a(Response r3) {
        Objects.requireNonNull(r3, "response == null");
        return "HTTP " + r3.b() + " " + r3.f();
    }
}
