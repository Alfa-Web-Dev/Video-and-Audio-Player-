package androidx.media3.exoplayer.source;

import android.util.SparseArray;
import androidx.media3.common.util.Consumer;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class SpannedData<V> {
    private int memoizedReadIndex;
    private final Consumer<V> removeCallback;
    private final SparseArray<V> spans;

    public SpannedData() {
        this(new e0());
    }

    public static /* synthetic */ void a(Object r3) {
    }

    public void appendSpan(int r5, V r6) {
        boolean r3 = false;
        if (this.memoizedReadIndex != (-1)) goto L10;
        if (this.spans.size() != 0) goto L7;
        boolean r4 = true;
    L8:
        Preconditions.z(r4);
        this.memoizedReadIndex = 0;
        goto L10
    L7:
        r4 = false;
    L10:
        if (this.spans.size() <= 0) goto L17;
        SparseArray<V> r7 = this.spans;
        int r8 = r7.keyAt(r7.size() - 1);
        if (r5 < r8) goto L14;
        r3 = true;
    L14:
        Preconditions.d(r3);
        if (r8 != r5) goto L17;
        Consumer<V> r9 = this.removeCallback;
        SparseArray<V> r10 = this.spans;
        r9.accept(r10.valueAt(r10.size() - 1));
    L17:
        this.spans.append(r5, r6);
    }

    public void clear() {
        int r3 = 0;
    L4:
        if (r3 >= this.spans.size()) goto L6;
        this.removeCallback.accept(this.spans.valueAt(r3));
        r3 = r3 + 1;
        goto L4
    L6:
        this.memoizedReadIndex = -1;
        this.spans.clear();
    }

    public void discardFrom(int r4) {
        int r3 = this.spans.size() - 1;
    L3:
        if (r3 < 0) goto L8;
        if (r4 >= this.spans.keyAt(r3)) goto L8;
        this.removeCallback.accept(this.spans.valueAt(r3));
        this.spans.removeAt(r3);
        r3 = r3 - 1;
    L8:
        if (this.spans.size() <= 0) goto L10;
        int r5 = Math.min(this.memoizedReadIndex, this.spans.size() - 1);
    L11:
        this.memoizedReadIndex = r5;
        return;
    L10:
        r5 = -1;
        goto L11
    }

    public void discardTo(int r5) {
        int r3 = 0;
    L4:
        if (r3 >= (this.spans.size() - 1)) goto L11;
        int r4 = r3 + 1;
        if (r5 < this.spans.keyAt(r4)) goto L16;
        this.removeCallback.accept(this.spans.valueAt(r3));
        this.spans.removeAt(r3);
        int r6 = this.memoizedReadIndex;
        if (r6 <= 0) goto L10;
        this.memoizedReadIndex = r6 - 1;
    L10:
        r3 = r4;
        goto L4
    L16:
        return;
    }

    public V get(int r3) {
        if (this.memoizedReadIndex != (-1)) goto L5;
        this.memoizedReadIndex = 0;
    L5:
        int r4 = this.memoizedReadIndex;
        if (r4 <= 0) goto L11;
        if (r3 >= this.spans.keyAt(r4)) goto L11;
        this.memoizedReadIndex--;
    L11:
        if (this.memoizedReadIndex >= (this.spans.size() - 1)) goto L16;
        if (r3 < this.spans.keyAt(this.memoizedReadIndex + 1)) goto L16;
        this.memoizedReadIndex++;
    L16:
        return this.spans.valueAt(this.memoizedReadIndex);
    }

    public V getEndValue() {
        SparseArray<V> r3 = this.spans;
        return r3.valueAt(r3.size() - 1);
    }

    public boolean isEmpty() {
        if (this.spans.size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public SpannedData(Consumer<V> r3) {
        this.spans = new SparseArray();
        this.removeCallback = r3;
        this.memoizedReadIndex = -1;
    }
}
