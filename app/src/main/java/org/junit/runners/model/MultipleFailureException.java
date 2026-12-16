package org.junit.runners.model;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.junit.TestCouldNotBeSkippedException;
import org.junit.internal.AssumptionViolatedException;
import org.junit.internal.Throwables;

/* JADX INFO: loaded from: classes4.dex */
public class MultipleFailureException extends Exception {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f99537a;

    public MultipleFailureException(List r3) {
        if (r3.isEmpty() == true) goto L13;
        this.f99537a = new ArrayList(r3.size());
        Iterator r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L11;
        Throwable r5 = (Throwable) r4.next();
        if ((r5 instanceof AssumptionViolatedException) == false) goto L10;
        r5 = new TestCouldNotBeSkippedException((AssumptionViolatedException) r5);
    L10:
        this.f99537a.add(r5);
        goto L6
    L11:
        return;
    L13:
        throw new IllegalArgumentException("List of Throwables must not be empty");
    }

    public static void a(List r3) {
        if (r3.isEmpty() == false) goto L6;
        return;
    L6:
        if (r3.size() != 1) goto L10;
        throw Throwables.p((Throwable) r3.get(0));
    L10:
        throw new org.junit.internal.runners.model.MultipleFailureException(r3);
    }

    public List d() {
        return Collections.unmodifiableList(this.f99537a);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder r3 = new StringBuilder(String.format("There were %d errors:", new Object[]{Integer.valueOf(this.f99537a.size())}));
        Iterator r4 = this.f99537a.iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        Throwable r5 = (Throwable) r4.next();
        r3.append(String.format("%n  %s(%s)", new Object[]{r5.getClass().getName(), r5.getMessage()}));
        goto L4
    L7:
        return r3.toString();
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        Iterator r3 = this.f99537a.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((Throwable) r3.next()).printStackTrace();
        goto L4
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream r3) {
        Iterator r4 = this.f99537a.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ((Throwable) r4.next()).printStackTrace(r3);
        goto L4
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter r3) {
        Iterator r4 = this.f99537a.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ((Throwable) r4.next()).printStackTrace(r3);
        goto L4
    }
}
