package org.junit.rules;

import org.junit.runner.Description;
import org.junit.runners.model.Statement;

/* JADX INFO: loaded from: classes7.dex */
public class DisableOnDebug implements TestRule {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TestRule f99400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f99401b;

    @Override // org.junit.rules.TestRule
    public Statement apply(Statement r3, Description r4) {
        if (this.f99401b == false) goto L6;
        return r3;
    L6:
        return this.f99400a.apply(r3, r4);
    }
}
