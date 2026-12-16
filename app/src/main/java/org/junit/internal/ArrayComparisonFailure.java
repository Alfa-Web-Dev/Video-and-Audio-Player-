package org.junit.internal;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class ArrayComparisonFailure extends AssertionError {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f99306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f99307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AssertionError f99308c;

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (super.getCause() != null) goto L8;
        Throwable r3 = this.f99308c;     // Catch: Throwable -> L6
    L9:
        monitor-exit(this);
        return r3;
    L8:
        r3 = super.getCause();     // Catch: Throwable -> L6
        goto L9
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder r3 = new StringBuilder();
        String r4 = this.f99307b;
        if (r4 == null) goto L5;
        r3.append(r4);
    L5:
        r3.append("arrays first differed at element ");
        Iterator r5 = this.f99306a.iterator();
    L7:
        if (r5.hasNext() == false) goto L9;
        int r6 = ((Integer) r5.next()).intValue();
        r3.append("[");
        r3.append(r6);
        r3.append("]");
        goto L7
    L9:
        r3.append("; ");
        r3.append(getCause().getMessage());
        return r3.toString();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return getMessage();
    }
}
