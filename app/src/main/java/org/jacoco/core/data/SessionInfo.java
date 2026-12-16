package org.jacoco.core.data;

/* JADX INFO: loaded from: classes7.dex */
public class SessionInfo implements Comparable<SessionInfo> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f98905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f98906b;

    public int a(SessionInfo r5) {
        long r3 = this.f98906b;
        long r4 = r5.f98906b;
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

    public String toString() {
        return "SessionInfo[" + this.f98905a + "]";
    }
}
