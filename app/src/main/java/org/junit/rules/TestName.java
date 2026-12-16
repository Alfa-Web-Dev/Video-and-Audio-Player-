package org.junit.rules;

import org.junit.runner.Description;

/* JADX INFO: loaded from: classes7.dex */
public class TestName extends TestWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile String f99423a;

    @Override // org.junit.rules.TestWatcher
    protected void m(Description r3) {
        this.f99423a = r3.r();
    }
}
