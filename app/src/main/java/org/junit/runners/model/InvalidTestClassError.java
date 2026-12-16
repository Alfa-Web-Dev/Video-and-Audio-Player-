package org.junit.runners.model;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class InvalidTestClassError extends InitializationError {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f99536b;

    public InvalidTestClassError(Class r3, List r4) {
        super(r4);
        this.f99536b = f(r3, r4);
    }

    private static String f(Class r4, List r5) {
        StringBuilder r3 = new StringBuilder();
        r3.append(String.format("Invalid test class '%s':", new Object[]{r4.getName()}));
        Iterator r6 = r5.iterator();
        int r7 = 1;
    L4:
        if (r6.hasNext() == false) goto L7;
        Throwable r8 = (Throwable) r6.next();
        StringBuilder r9 = new StringBuilder();
        r9.append("\n  ");
        int r10 = r7 + 1;
        r9.append(r7);
        r9.append(". ");
        r9.append(r8.getMessage());
        r3.append(r9.toString());
        r7 = r10;
        goto L4
    L7:
        return r3.toString();
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f99536b;
    }
}
