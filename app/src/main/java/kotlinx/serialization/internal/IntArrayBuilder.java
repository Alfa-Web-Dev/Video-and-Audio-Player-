package kotlinx.serialization.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R$\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00068\u0010@RX\u0090\u000e¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lkotlinx/serialization/internal/IntArrayBuilder;", "Lkotlinx/serialization/internal/PrimitiveArrayBuilder;", "", "bufferWithData", "<init>", "([I)V", "", "requiredCapacity", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)V", "c", "e", "f", "()[I", "a", "[I", "buffer", "value", "I", "d", "()I", "position", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
public final class IntArrayBuilder extends PrimitiveArrayBuilder<int[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f93026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f93027b;

    public IntArrayBuilder(int[] r3) {
        Intrinsics.h(r3, "bufferWithData");
        this.f93026a = r3;
        this.f93027b = r3.length;
        b(10);
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public /* bridge */ /* synthetic */ Object a() {
        return f();
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public void b(int r3) {
        int[] r4 = this.f93026a;
        if (r4.length >= r3) goto L6;
        int[] r5 = Arrays.copyOf(r4, RangesKt.e(r3, r4.length * 2));
        Intrinsics.g(r5, "copyOf(...)");
        this.f93026a = r5;
        return;
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public int d() {
        return this.f93027b;
    }

    public final void e(int r4) {
        PrimitiveArrayBuilder.c(this, 0, 1, null);
        int[] r3 = this.f93026a;
        int r5 = d();
        this.f93027b = r5 + 1;
        r3[r5] = r4;
    }

    public int[] f() {
        int[] r3 = Arrays.copyOf(this.f93026a, d());
        Intrinsics.g(r3, "copyOf(...)");
        return r3;
    }
}
