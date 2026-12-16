package org.junit.runner;

import org.junit.runners.Suite;
import org.junit.runners.model.RunnerBuilder;

/* JADX INFO: loaded from: classes3.dex */
public class Computer {

    /* JADX INFO: renamed from: org.junit.runner.Computer$1, reason: invalid class name */
    class AnonymousClass1 extends RunnerBuilder {
    }

    /* JADX INFO: renamed from: org.junit.runner.Computer$2, reason: invalid class name */
    class AnonymousClass2 extends Suite {
        @Override // org.junit.runners.ParentRunner
        protected String l() {
            return "classes";
        }
    }
}
