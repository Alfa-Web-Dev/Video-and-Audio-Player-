package org.jacoco.core.data;

/* JADX INFO: loaded from: classes7.dex */
public final class ExecutionData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f98900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f98901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean[] f98902c;

    public ExecutionData(long r3, String r4, int r5) {
        this.f98900a = r3;
        this.f98901b = r4;
        this.f98902c = new boolean[r5];
    }

    public void a(long r3, String r5, int r6) {
        if (this.f98900a != r3) goto L14;
        if (this.f98901b.equals(r5) == false) goto L12;
        if (this.f98902c.length != r6) goto L10;
        return;
    L10:
        throw new IllegalStateException(String.format("Incompatible execution data for class %s with id %016x.", new Object[]{r5, Long.valueOf(r3)}));
    L12:
        throw new IllegalStateException(String.format("Different class names %s and %s for id %016x.", new Object[]{this.f98901b, r5, Long.valueOf(r3)}));
    L14:
        throw new IllegalStateException(String.format("Different ids (%016x and %016x).", new Object[]{Long.valueOf(this.f98900a), Long.valueOf(r3)}));
    }

    public boolean[] b() {
        return this.f98902c;
    }

    public String toString() {
        return String.format("ExecutionData[name=%s, id=%016x]", new Object[]{this.f98901b, Long.valueOf(this.f98900a)});
    }
}
