package ads_mobile_sdk;

import android.os.Process;
import com.google.common.base.Splitter;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class m14 implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Integer f9929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicInteger f9930c;

    public m14(Integer r3, String r4) {
        Intrinsics.h(r4, "poolName");
        this.f9928a = r4;
        this.f9929b = r3;
        this.f9930c = new AtomicInteger(1);
    }

    public static final void a(Integer r3, Runnable r4) {
        Intrinsics.h(r4, "$runnable");
        Splitter r5 = j21.f7516a;
        j21.b(new l14(r3));
        Process.setThreadPriority(r3.intValue());
        r4.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(final Runnable r5) {
        Intrinsics.h(r5, "runnable");
        String r3 = "GMA(" + this.f9928a + ") " + this.f9930c.getAndIncrement();
        final Integer r4 = this.f9929b;
        if (r4 != null) goto L7;
        Splitter r6 = j21.f7516a;
        j21.b(k14.f8269a);
        return new Thread(r5, r3);
    L7:
        return new Thread(new wj4(r4, r5), r3);
    }
}
