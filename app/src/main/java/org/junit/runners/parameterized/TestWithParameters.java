package org.junit.runners.parameterized;

import java.util.List;
import org.junit.runners.model.TestClass;

/* JADX INFO: loaded from: classes4.dex */
public class TestWithParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f99556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TestClass f99557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f99558c;

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L9;
        return false;
    L9:
        if (getClass() == r5.getClass()) goto L11;
        return false;
    L11:
        TestWithParameters r6 = (TestWithParameters) r5;
        if (this.f99556a.equals(r6.f99556a) == true) goto L14;
    L18:
        return false;
    L14:
        if (this.f99558c.equals(r6.f99558c) == false) goto L18;
        if (this.f99557b.equals(r6.f99557b) == false) goto L18;
        return true;
    }

    public int hashCode() {
        return ((((this.f99556a.hashCode() + 14747) * 14747) + this.f99557b.hashCode()) * 14747) + this.f99558c.hashCode();
    }

    public String toString() {
        return this.f99557b.j() + " '" + this.f99556a + "' with parameters " + this.f99558c;
    }
}
