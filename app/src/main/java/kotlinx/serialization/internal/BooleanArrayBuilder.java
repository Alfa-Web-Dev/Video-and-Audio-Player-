package kotlinx.serialization.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R$\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00068\u0010@RX\u0090\u000e¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lkotlinx/serialization/internal/BooleanArrayBuilder;", "Lkotlinx/serialization/internal/PrimitiveArrayBuilder;", "", "bufferWithData", "<init>", "([Z)V", "", "requiredCapacity", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)V", "", "c", "e", "(Z)V", "f", "()[Z", "a", "[Z", "buffer", "value", "I", "d", "()I", "position", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
public final class BooleanArrayBuilder extends PrimitiveArrayBuilder<boolean[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean[] f92970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f92971b;

    public BooleanArrayBuilder(boolean[] r3) {
        Intrinsics.h(r3, "bufferWithData");
        this.f92970a = r3;
        this.f92971b = r3.length;
        b(10);
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public /* bridge */ /* synthetic */ Object a() {
        return f();
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public void b(int r3) {
        boolean[] r4 = this.f92970a;
        if (r4.length >= r3) goto L6;
        boolean[] r5 = Arrays.copyOf(r4, RangesKt.e(r3, r4.length * 2));
        Intrinsics.g(r5, "copyOf(...)");
        this.f92970a = r5;
        return;
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public int d() {
        return this.f92971b;
    }

    public final void e(boolean r4) {
        PrimitiveArrayBuilder.c(this, 0, 1, null);
        boolean[] r3 = this.f92970a;
        int r5 = d();
        this.f92971b = r5 + 1;
        r3[r5] = r4;
    }

    public boolean[] f() {
        boolean[] r3 = Arrays.copyOf(this.f92970a, d());
        Intrinsics.g(r3, "copyOf(...)");
        return r3;
    }
}
