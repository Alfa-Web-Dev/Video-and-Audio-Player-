package org.hamcrest;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class StringDescription extends BaseDescription {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Appendable f98709b;

    public StringDescription() {
        this(new StringBuilder());
    }

    public static String l(SelfDescribing r3) {
        return m(r3);
    }

    public static String m(SelfDescribing r3) {
        return new StringDescription().d(r3).toString();
    }

    @Override // org.hamcrest.BaseDescription
    protected void e(char r3) {
        this.f98709b.append(r3);     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeException("Could not write description", e);
    }

    @Override // org.hamcrest.BaseDescription
    protected void f(String r3) {
        this.f98709b.append(r3);     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeException("Could not write description", e);
    }

    public String toString() {
        return this.f98709b.toString();
    }

    public StringDescription(Appendable r3) {
        this.f98709b = r3;
    }
}
