package junit.extensions;

import junit.framework.TestResult;

/* JADX INFO: loaded from: classes7.dex */
public class RepeatedTest extends TestDecorator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f86031b;

    @Override // junit.extensions.TestDecorator, junit.framework.Test
    public void a(TestResult r3) {
        int r4 = 0;
    L4:
        if (r4 >= this.f86031b) goto L9;
        if (r3.h() == true) goto L12;
        super.a(r3);
        r4 = r4 + 1;
        goto L4
    L12:
        return;
    }

    @Override // junit.extensions.TestDecorator, junit.framework.Test
    public int b() {
        return super.b() * this.f86031b;
    }

    @Override // junit.extensions.TestDecorator
    public String toString() {
        return super.toString() + "(repeated)";
    }
}
