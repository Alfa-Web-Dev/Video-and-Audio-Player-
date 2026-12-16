package okio;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00192\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#R\"\u0010\u0002\u001a\u00020\u00018\u0007@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010$\u001a\u0004\b%\u0010\u0017\"\u0004\b&\u0010\u0004¨\u0006'"}, d2 = {"Lokio/ForwardingTimeout;", "Lokio/Timeout;", "delegate", "<init>", "(Lokio/Timeout;)V", CmcdData.STREAM_TYPE_LIVE, "(Lokio/Timeout;)Lokio/ForwardingTimeout;", "", "timeout", "Ljava/util/concurrent/TimeUnit;", "unit", CmcdData.STREAMING_FORMAT_HLS, "(JLjava/util/concurrent/TimeUnit;)Lokio/Timeout;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()J", "", "f", "()Z", "d", "deadlineNanoTime", "e", "(J)Lokio/Timeout;", "c", "()Lokio/Timeout;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "g", "()V", "Ljava/util/concurrent/locks/Condition;", "condition", "a", "(Ljava/util/concurrent/locks/Condition;)V", "", "monitor", "j", "(Ljava/lang/Object;)V", "Lokio/Timeout;", CampaignEx.JSON_KEY_AD_K, "setDelegate", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class ForwardingTimeout extends Timeout {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Timeout f97308g;

    public ForwardingTimeout(Timeout r3) {
        Intrinsics.h(r3, "delegate");
        this.f97308g = r3;
    }

    @Override // okio.Timeout
    public void a(Condition r3) {
        Intrinsics.h(r3, "condition");
        this.f97308g.a(r3);
    }

    @Override // okio.Timeout
    public Timeout b() {
        return this.f97308g.b();
    }

    @Override // okio.Timeout
    public Timeout c() {
        return this.f97308g.c();
    }

    @Override // okio.Timeout
    public long d() {
        return this.f97308g.d();
    }

    @Override // okio.Timeout
    public Timeout e(long r3) {
        return this.f97308g.e(r3);
    }

    @Override // okio.Timeout
    public boolean f() {
        return this.f97308g.f();
    }

    @Override // okio.Timeout
    public void g() {
        this.f97308g.g();
    }

    @Override // okio.Timeout
    public Timeout h(long r3, TimeUnit r4) {
        Intrinsics.h(r4, "unit");
        return this.f97308g.h(r3, r4);
    }

    @Override // okio.Timeout
    public long i() {
        return this.f97308g.i();
    }

    @Override // okio.Timeout
    public void j(Object r3) {
        Intrinsics.h(r3, "monitor");
        this.f97308g.j(r3);
    }

    public final Timeout k() {
        return this.f97308g;
    }

    public final ForwardingTimeout l(Timeout r3) {
        Intrinsics.h(r3, "delegate");
        this.f97308g = r3;
        return this;
    }
}
