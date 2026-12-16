package io.ktor.utils.io.internal;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0001\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u0015\u0010\u0019\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u0015\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\r\u0010\u001c\u001a\u00020\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b\u001e\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010\u0011J\r\u0010 \u001a\u00020\u0013¢\u0006\u0004\b \u0010\u001dJ\r\u0010!\u001a\u00020\u0013¢\u0006\u0004\b!\u0010\u001dJ\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010%¨\u0006&"}, d2 = {"Lio/ktor/utils/io/internal/RingBufferCapacity;", "", "", "totalCapacity", "<init>", "(I)V", "remaining", "update", "n", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(III)Ljava/lang/Void;", "pending", "d", "(II)Ljava/lang/Void;", "", "j", "()V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", CmcdData.OBJECT_TYPE_MANIFEST, "(I)Z", CmcdData.STREAM_TYPE_LIVE, "(I)I", "p", "o", "a", "c", "e", "()Z", CampaignEx.JSON_KEY_AD_K, "f", "g", CmcdData.STREAMING_FORMAT_HLS, "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "I", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RingBufferCapacity {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f84891b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f84892c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final /* synthetic */ AtomicIntegerFieldUpdater f84893d = null;

    @NotNull
    public volatile /* synthetic */ int _availableForRead$internal;

    @NotNull
    public volatile /* synthetic */ int _availableForWrite$internal;

    @NotNull
    volatile /* synthetic */ int _pendingToFlush;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f84894a;

    static {
        f84891b = AtomicIntegerFieldUpdater.newUpdater(RingBufferCapacity.class, "_availableForRead$internal");
        f84892c = AtomicIntegerFieldUpdater.newUpdater(RingBufferCapacity.class, "_availableForWrite$internal");
        f84893d = AtomicIntegerFieldUpdater.newUpdater(RingBufferCapacity.class, "_pendingToFlush");
    }

    public RingBufferCapacity(int r3) {
        this.f84894a = r3;
        this._availableForRead$internal = 0;
        this._availableForWrite$internal = r3;
        this._pendingToFlush = 0;
    }

    private final Void b(int r4, int r5, int r6) {
        throw new IllegalArgumentException("Completed read overflow: " + r4 + " + " + r6 + " = " + r5 + " > " + this.f84894a);
    }

    private final Void d(int r4, int r5) {
        throw new IllegalArgumentException("Complete write overflow: " + r4 + " + " + r5 + " > " + this.f84894a);
    }

    public final void a(int r4) {
    L2:
        int r3 = this._availableForWrite$internal;
        int r5 = r3 + r4;
        if (r5 > this.f84894a) goto L8;
        if (f84892c.compareAndSet(this, r3, r5) == false) goto L2;
        return;
    L8:
        b(r3, r5, r4);
        throw new KotlinNothingValueException();
    }

    public final void c(int r4) {
    L2:
        int r3 = this._pendingToFlush;
        int r5 = r3 + r4;
        if (r5 > this.f84894a) goto L8;
        if (f84893d.compareAndSet(this, r3, r5) == false) goto L2;
        return;
    L8:
        d(r3, r4);
        throw new KotlinNothingValueException();
    }

    public final boolean e() {
        int r3 = f84893d.getAndSet(this, 0);
        if (r3 != 0) goto L9;
        if (this._availableForRead$internal <= 0) goto L7;
        return true;
    L7:
        return false;
    L9:
        if (f84891b.addAndGet(this, r3) <= 0) goto L11;
        return true;
    L11:
        return false;
    }

    public final void f() {
        f84892c.getAndSet(this, 0);
    }

    public final boolean g() {
        if (this._availableForWrite$internal != this.f84894a) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean h() {
        if (this._availableForWrite$internal != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final void i() {
        this._availableForRead$internal = this.f84894a;
        this._availableForWrite$internal = 0;
        this._pendingToFlush = 0;
    }

    public final void j() {
        this._availableForRead$internal = 0;
        this._pendingToFlush = 0;
        this._availableForWrite$internal = this.f84894a;
    }

    public final boolean k() {
    L2:
        int r3 = this._availableForWrite$internal;
        if (this._pendingToFlush > 0) goto L14;
        if (this._availableForRead$internal > 0) goto L14;
        if (r3 != this.f84894a) goto L14;
        if (f84892c.compareAndSet(this, r3, 0) == false) goto L2;
        return true;
    L14:
        return false;
    }

    public final int l(int r4) {
    L2:
        int r3 = this._availableForRead$internal;
        int r5 = Math.min(r4, r3);
        if (r5 == 0) goto L4;
        AtomicIntegerFieldUpdater r6 = f84891b;
        if (r6.compareAndSet(this, r3, r3 - r5) == false) goto L2;
        return Math.min(r4, r3);
    L4:
        return 0;
    }

    public final boolean m(int r4) {
    L2:
        int r3 = this._availableForRead$internal;
        if (r3 < r4) goto L4;
        AtomicIntegerFieldUpdater r5 = f84891b;
        if (r5.compareAndSet(this, r3, r3 - r4) == false) goto L2;
        return true;
    L4:
        return false;
    }

    public final int n(int r4) {
    L2:
        int r3 = this._availableForWrite$internal;
        if (r3 < r4) goto L4;
        if (f84892c.compareAndSet(this, r3, 0) == false) goto L2;
        return r3;
    L4:
        return 0;
    }

    public final int o(int r4) {
    L2:
        int r3 = this._availableForWrite$internal;
        int r5 = Math.min(r4, r3);
        if (r5 == 0) goto L4;
        AtomicIntegerFieldUpdater r6 = f84892c;
        if (r6.compareAndSet(this, r3, r3 - r5) == false) goto L2;
        return Math.min(r4, r3);
    L4:
        return 0;
    }

    public final boolean p(int r4) {
    L2:
        int r3 = this._availableForWrite$internal;
        if (r3 < r4) goto L4;
        AtomicIntegerFieldUpdater r5 = f84892c;
        if (r5.compareAndSet(this, r3, r3 - r4) == false) goto L2;
        return true;
    L4:
        return false;
    }

    public String toString() {
        return "RingBufferCapacity[read: " + this._availableForRead$internal + ", write: " + this._availableForWrite$internal + ", flush: " + this._pendingToFlush + ", capacity: " + this.f84894a + ']';
    }
}
