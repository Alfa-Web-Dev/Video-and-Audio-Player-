package androidx.recyclerview.widget;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class BatchingListUpdateCallback implements ListUpdateCallback {
    private static final int TYPE_ADD = 1;
    private static final int TYPE_CHANGE = 3;
    private static final int TYPE_NONE = 0;
    private static final int TYPE_REMOVE = 2;
    int mLastEventCount;
    Object mLastEventPayload;
    int mLastEventPosition;
    int mLastEventType;
    final ListUpdateCallback mWrapped;

    public BatchingListUpdateCallback(@NonNull ListUpdateCallback r3) {
        this.mLastEventType = 0;
        this.mLastEventPosition = -1;
        this.mLastEventCount = -1;
        this.mLastEventPayload = null;
        this.mWrapped = r3;
    }

    public void dispatchLastEvent() {
        int r3 = this.mLastEventType;
        if (r3 != 0) goto L6;
        return;
    L6:
        if (r3 != 1) goto L8;
        this.mWrapped.onInserted(this.mLastEventPosition, this.mLastEventCount);
    L15:
        this.mLastEventPayload = null;
        this.mLastEventType = 0;
        return;
    L8:
        if (r3 != 2) goto L10;
        this.mWrapped.onRemoved(this.mLastEventPosition, this.mLastEventCount);
        goto L15
    L10:
        if (r3 != 3) goto L15;
        this.mWrapped.onChanged(this.mLastEventPosition, this.mLastEventCount, this.mLastEventPayload);
        goto L15
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public void onChanged(int r6, int r7, Object r8) {
        if (this.mLastEventType != 3) goto L12;
        int r3 = this.mLastEventPosition;
        int r4 = this.mLastEventCount;
        if (r6 > (r3 + r4)) goto L12;
        int r5 = r6 + r7;
        if (r5 < r3) goto L12;
        if (this.mLastEventPayload != r8) goto L12;
        this.mLastEventPosition = Math.min(r6, r3);
        this.mLastEventCount = Math.max(r4 + r3, r5) - this.mLastEventPosition;
        return;
    L12:
        dispatchLastEvent();
        this.mLastEventPosition = r6;
        this.mLastEventCount = r7;
        this.mLastEventPayload = r8;
        this.mLastEventType = 3;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public void onInserted(int r5, int r6) {
        if (this.mLastEventType != 1) goto L10;
        int r3 = this.mLastEventPosition;
        if (r5 < r3) goto L10;
        int r4 = this.mLastEventCount;
        if (r5 > (r3 + r4)) goto L10;
        this.mLastEventCount = r4 + r6;
        this.mLastEventPosition = Math.min(r5, r3);
        return;
    L10:
        dispatchLastEvent();
        this.mLastEventPosition = r5;
        this.mLastEventCount = r6;
        this.mLastEventType = 1;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public void onMoved(int r3, int r4) {
        dispatchLastEvent();
        this.mWrapped.onMoved(r3, r4);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public void onRemoved(int r4, int r5) {
        if (this.mLastEventType != 2) goto L10;
        int r3 = this.mLastEventPosition;
        if (r3 < r4) goto L10;
        if (r3 > (r4 + r5)) goto L10;
        this.mLastEventCount += r5;
        this.mLastEventPosition = r4;
        return;
    L10:
        dispatchLastEvent();
        this.mLastEventPosition = r4;
        this.mLastEventCount = r5;
        this.mLastEventType = 2;
    }
}
