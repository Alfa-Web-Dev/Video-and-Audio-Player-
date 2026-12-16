package io.ktor.utils.io.jvm.javaio;

import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lio/ktor/utils/io/jvm/javaio/DefaultParking;", "Lio/ktor/utils/io/jvm/javaio/Parking;", "Ljava/lang/Thread;", "<init>", "()V", "", "timeNanos", "", "a", "(J)V", BidResponsed.KEY_TOKEN, "c", "(Ljava/lang/Thread;)V", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
final class DefaultParking implements Parking<Thread> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DefaultParking f84934a = null;

    static {
        f84934a = new DefaultParking();
    }

    private DefaultParking() {
    }

    @Override // io.ktor.utils.io.jvm.javaio.Parking
    public void a(long r3) {
        if (r3 < 0) goto L7;
        LockSupport.parkNanos(r3);
        return;
    L7:
        throw new IllegalArgumentException("Failed requirement.");
    }

    @Override // io.ktor.utils.io.jvm.javaio.Parking
    public /* bridge */ /* synthetic */ void b(Object r3) {
        c((Thread) r3);
    }

    public void c(Thread r3) {
        Intrinsics.h(r3, BidResponsed.KEY_TOKEN);
        LockSupport.unpark(r3);
    }
}
