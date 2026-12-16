package ads_mobile_sdk;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f64 extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f4361a;

    public f64(g02 r3) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f4361a = null;
    }

    public ps1 a() {
        return new ps1(getMessage());
    }
}
