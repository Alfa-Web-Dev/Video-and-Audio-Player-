package kotlinx.coroutines.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lkotlinx/coroutines/internal/ResizableAtomicArray;", "T", "", "", "initialLength", "<init>", "(I)V", "a", "()I", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Ljava/lang/Object;", "value", "", "c", "(ILjava/lang/Object;)V", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "array", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ResizableAtomicArray<T> {

    @NotNull
    private volatile AtomicReferenceArray<T> array;

    public ResizableAtomicArray(int r3) {
        this.array = new AtomicReferenceArray(r3);
    }

    public final int a() {
        return this.array.length();
    }

    public final Object b(int r3) {
        AtomicReferenceArray<T> r4 = this.array;
        if (r3 < r4.length()) goto L5;
        return null;
    L5:
        return r4.get(r3);
    }

    public final void c(int r6, Object r7) {
        AtomicReferenceArray<T> r3 = this.array;
        int r4 = r3.length();
        if (r6 >= r4) goto L6;
        r3.set(r6, r7);
        return;
    L6:
        AtomicReferenceArray<T> r5 = new AtomicReferenceArray(RangesKt.e(r6 + 1, r4 * 2));
        int r8 = 0;
    L7:
        if (r8 >= r4) goto L9;
        r5.set(r8, r3.get(r8));
        r8 = r8 + 1;
        goto L7
    L9:
        r5.set(r6, r7);
        this.array = r5;
    }
}
