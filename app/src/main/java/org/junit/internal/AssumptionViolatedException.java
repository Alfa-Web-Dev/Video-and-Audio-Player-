package org.junit.internal;

import java.io.IOException;
import java.io.ObjectOutputStream;
import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.hamcrest.SelfDescribing;
import org.hamcrest.StringDescription;

/* JADX INFO: loaded from: classes7.dex */
public class AssumptionViolatedException extends RuntimeException implements SelfDescribing {
    private static final long serialVersionUID = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f99309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f99310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f99311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Matcher f99312d;

    public AssumptionViolatedException(String r3, boolean r4, Object r5, Matcher r6) {
        this.f99309a = r3;
        this.f99311c = r5;
        this.f99312d = r6;
        this.f99310b = r4;
        if ((r5 instanceof Throwable) == false) goto L6;
        initCause((Throwable) r5);
        return;
    }

    private void writeObject(ObjectOutputStream r4) throws IOException {
        ObjectOutputStream.PutField r3 = r4.putFields();
        r3.put("fAssumption", this.f99309a);
        r3.put("fValueMatcher", this.f99310b);
        r3.put("fMatcher", SerializableMatcherDescription.d(this.f99312d));
        r3.put("fValue", SerializableValueDescription.a(this.f99311c));
        r4.writeFields();
    }

    @Override // org.hamcrest.SelfDescribing
    public void a(Description r3) {
        String r4 = this.f99309a;
        if (r4 == null) goto L6;
        r3.b(r4);
    L6:
        if (this.f99310b == true) goto L8;
        return;
    L8:
        if (this.f99309a == null) goto L10;
        r3.b(": ");
    L10:
        r3.b("got: ");
        r3.c(this.f99311c);
        if (this.f99312d == null) goto L15;
        r3.b(", expected: ");
        r3.d(this.f99312d);
        return;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return StringDescription.l(this);
    }

    public AssumptionViolatedException(Object r3, Matcher r4) {
        this(null, true, r3, r4);
    }
}
