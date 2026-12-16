package kotlin.jvm.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.FloatIterator;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lkotlin/jvm/internal/ArrayFloatIterator;", "Lkotlin/collections/FloatIterator;", "", "array", "<init>", "([F)V", "", "hasNext", "()Z", "", "c", "()F", "a", "[F", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class ArrayFloatIterator extends FloatIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f86597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f86598b;

    public ArrayFloatIterator(float[] r3) {
        Intrinsics.h(r3, "array");
        this.f86597a = r3;
    }

    @Override // kotlin.collections.FloatIterator
    public float c() {
        float[] r3 = this.f86597a;     // Catch: ArrayIndexOutOfBoundsException -> L4
        int r4 = this.f86598b;     // Catch: ArrayIndexOutOfBoundsException -> L4
        this.f86598b = r4 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L4
        return r3[r4];
    L4:
        e = move-exception;
        this.f86598b--;
        throw new NoSuchElementException(e.getMessage());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f86598b >= this.f86597a.length) goto L6;
        return true;
    L6:
        return false;
    }
}
