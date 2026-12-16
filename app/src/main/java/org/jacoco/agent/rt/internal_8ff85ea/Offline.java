package org.jacoco.agent.rt.internal_8ff85ea;

import org.jacoco.agent.rt.internal_8ff85ea.core.runtime.AgentOptions;
import org.jacoco.agent.rt.internal_8ff85ea.core.runtime.RuntimeData;

/* JADX INFO: loaded from: classes7.dex */
public final class Offline {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final RuntimeData f98751a = null;

    static {
        f98751a = Agent.d(new AgentOptions(ConfigLoader.a("/jacoco-agent.properties", System.getProperties()))).c();
    }

    public static boolean[] a(long r3, String r4, int r5) {
        return f98751a.b(Long.valueOf(r3), r4, r5).d();
    }
}
