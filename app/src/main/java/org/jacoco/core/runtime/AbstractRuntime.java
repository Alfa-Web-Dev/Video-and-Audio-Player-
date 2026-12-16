package org.jacoco.core.runtime;

import java.util.Random;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractRuntime implements IRuntime {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Random f98939b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected RuntimeData f98940a;

    static {
        f98939b = new Random();
    }
}
