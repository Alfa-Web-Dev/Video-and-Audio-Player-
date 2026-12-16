package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class ji3 implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f7826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7827b;

    public ji3(Runnable r3, long r4) {
        this.f7826a = r3;
        this.f7827b = r4;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object r5) {
        return Long.compare(this.f7827b, ((ji3) r5).f7827b);
    }
}
