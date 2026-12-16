package org.jacoco.agent.rt.internal_8ff85ea.core.runtime;

import java.util.Random;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractRuntime implements IRuntime {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Random f98823a = null;

    static {
        f98823a = new Random();
    }

    public static String a() {
        return Integer.toHexString(f98823a.nextInt());
    }
}
