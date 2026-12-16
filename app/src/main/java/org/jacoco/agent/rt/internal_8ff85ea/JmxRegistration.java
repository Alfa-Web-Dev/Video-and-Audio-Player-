package org.jacoco.agent.rt.internal_8ff85ea;

import java.lang.management.ManagementFactory;
import java.util.concurrent.Callable;
import javax.management.MBeanServer;
import javax.management.ObjectName;
import javax.management.StandardMBean;
import org.jacoco.agent.rt.IAgent;

/* JADX INFO: loaded from: classes7.dex */
class JmxRegistration implements Callable<Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MBeanServer f98749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ObjectName f98750b;

    JmxRegistration(IAgent r5) {
        MBeanServer r3 = ManagementFactory.getPlatformMBeanServer();
        this.f98749a = r3;
        ObjectName r4 = new ObjectName("org.jacoco:type=Runtime");
        this.f98750b = r4;
        r3.registerMBean(new StandardMBean(r5, IAgent.class), r4);
    }

    public Void a() {
        this.f98749a.unregisterMBean(this.f98750b);
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() {
        return a();
    }
}
