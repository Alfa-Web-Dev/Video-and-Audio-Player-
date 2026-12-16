package org.jacoco.agent.rt.internal_8ff85ea.core.data;

/* JADX INFO: loaded from: classes7.dex */
public class SessionInfo implements Comparable<SessionInfo> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f98810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f98811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f98812c;

    public SessionInfo(String r3, long r4, long r5) {
        if (r3 == null) goto L7;
        this.f98810a = r3;
        this.f98811b = r4;
        this.f98812c = r5;
        return;
    L7:
        throw new IllegalArgumentException();
    }

    public int a(SessionInfo r5) {
        long r3 = this.f98812c;
        long r4 = r5.f98812c;
        if (r3 >= r4) goto L7;
        return -1;
    L7:
        if (r3 <= r4) goto L10;
        return 1;
    L10:
        return 0;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(SessionInfo r3) {
        return a(r3);
    }

    public long d() {
        return this.f98812c;
    }

    public long e() {
        return this.f98811b;
    }

    public String getId() {
        return this.f98810a;
    }

    public String toString() {
        return "SessionInfo[" + this.f98810a + "]";
    }
}
