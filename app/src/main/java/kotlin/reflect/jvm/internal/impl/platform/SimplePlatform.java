package kotlin.reflect.jvm.internal.impl.platform;

/* JADX INFO: loaded from: classes7.dex */
public abstract class SimplePlatform {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f89385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TargetPlatformVersion f89386b;

    public String a() {
        return b().getDescription();
    }

    public TargetPlatformVersion b() {
        return this.f89386b;
    }

    public String toString() {
        String r3 = a();
        if (r3.length() <= 0) goto L7;
        return this.f89385a + " (" + r3 + ')';
    L7:
        return this.f89385a;
    }
}
