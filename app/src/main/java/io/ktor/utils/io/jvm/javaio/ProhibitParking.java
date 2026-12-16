package io.ktor.utils.io.jvm.javaio;

import com.mbridge.msdk.mbbid.out.BidResponsed;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lio/ktor/utils/io/jvm/javaio/ProhibitParking;", "Lio/ktor/utils/io/jvm/javaio/Parking;", "Ljava/lang/Thread;", "<init>", "()V", "", "c", "()Ljava/lang/Void;", "", "timeNanos", "", "a", "(J)V", BidResponsed.KEY_TOKEN, "d", "(Ljava/lang/Thread;)V", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
final class ProhibitParking implements Parking<Thread> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ProhibitParking f84956a = null;

    static {
        f84956a = new ProhibitParking();
    }

    private ProhibitParking() {
    }

    private final Void c() {
        throw new UnsupportedOperationException("Parking is prohibited on this thread. Most likely you are using blocking operation on the wrong thread/dispatcher that doesn't allow blocking. Consider wrapping you blocking code withContext(Dispatchers.IO) {...}.");
    }

    @Override // io.ktor.utils.io.jvm.javaio.Parking
    public void a(long r3) {
        c();
        throw new KotlinNothingValueException();
    }

    @Override // io.ktor.utils.io.jvm.javaio.Parking
    public /* bridge */ /* synthetic */ void b(Object r3) {
        d((Thread) r3);
    }

    public void d(Thread r3) {
        Intrinsics.h(r3, BidResponsed.KEY_TOKEN);
        DefaultParking.f84934a.c(r3);
    }
}
