package androidx.recyclerview.widget;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class OpReorderer {
    final Callback mCallback;

    interface Callback {
        AdapterHelper.UpdateOp obtainUpdateOp(int r3, int r4, int r5, Object r6);

        void recycleUpdateOp(AdapterHelper.UpdateOp r3);
    }

    OpReorderer(Callback r3) {
        this.mCallback = r3;
    }

    private int getLastMoveOutOfOrder(List<AdapterHelper.UpdateOp> r6) {
        int r3 = r6.size() - 1;
        boolean r4 = false;
    L3:
        if (r3 < 0) goto L10;
        if (r6.get(r3).cmd != 8) goto L8;
        if (r4 == false) goto L9;
        return r3;
    L9:
        r3 = r3 - 1;
        goto L3
    L8:
        r4 = true;
        goto L9
    L10:
        return -1;
    }

    private void swapMoveAdd(List<AdapterHelper.UpdateOp> r5, int r6, AdapterHelper.UpdateOp r7, int r8, AdapterHelper.UpdateOp r9) {
        int r3 = r7.itemCount;
        int r4 = r9.positionStart;
        if (r3 >= r4) goto L5;
        int r10 = -1;
    L6:
        int r11 = r7.positionStart;
        if (r11 >= r4) goto L9;
        r10 = r10 + 1;
    L9:
        if (r4 > r11) goto L11;
        r7.positionStart = r11 + r9.itemCount;
    L11:
        int r12 = r9.positionStart;
        if (r12 > r3) goto L14;
        r7.itemCount = r3 + r9.itemCount;
    L14:
        r9.positionStart = r12 + r10;
        r5.set(r6, r9);
        r5.set(r8, r7);
        return;
    L5:
        r10 = 0;
        goto L6
    }

    private void swapMoveOp(List<AdapterHelper.UpdateOp> r8, int r9, int r10) {
        AdapterHelper.UpdateOp r4 = r8.get(r9);
        AdapterHelper.UpdateOp r6 = r8.get(r10);
        int r3 = r6.cmd;
        if (r3 != 1) goto L5;
        swapMoveAdd(r8, r9, r4, r10, r6);
        return;
    L5:
        if (r3 != 2) goto L7;
        swapMoveRemove(r8, r9, r4, r10, r6);
        return;
    L7:
        if (r3 == 4) goto L9;
        return;
    L9:
        swapMoveUpdate(r8, r9, r4, r10, r6);
    }

    void reorderOps(List<AdapterHelper.UpdateOp> r3) {
    L2:
        int r4 = getLastMoveOutOfOrder(r3);
        if (r4 == (-1)) goto L5;
        swapMoveOp(r3, r4, r4 + 1);
        goto L2
    }

    void swapMoveRemove(List<AdapterHelper.UpdateOp> r10, int r11, AdapterHelper.UpdateOp r12, int r13, AdapterHelper.UpdateOp r14) {
        int r3 = r12.positionStart;
        int r4 = r12.itemCount;
        boolean r5 = false;
        if (r3 >= r4) goto L11;
        if (r14.positionStart == r3) goto L7;
    L9:
        boolean r6 = false;
    L16:
        int r7 = r14.positionStart;
        if (r4 >= r7) goto L19;
        r14.positionStart = r7 - 1;
    L25:
        int r8 = r12.positionStart;
        int r9 = r14.positionStart;
        AdapterHelper.UpdateOp r15 = null;
        if (r8 > r9) goto L28;
        r14.positionStart = r9 + 1;
    L31:
        if (r5 == false) goto L34;
        r10.set(r11, r14);
        r10.remove(r13);
        this.mCallback.recycleUpdateOp(r12);
        return;
    L34:
        if (r6 == false) goto L48;
        if (r15 == null) goto L42;
        int r16 = r12.positionStart;
        if (r16 <= r15.positionStart) goto L39;
        r12.positionStart = r16 - r15.itemCount;
    L39:
        int r17 = r12.itemCount;
        if (r17 <= r15.positionStart) goto L42;
        r12.itemCount = r17 - r15.itemCount;
    L42:
        int r18 = r12.positionStart;
        if (r18 <= r14.positionStart) goto L45;
        r12.positionStart = r18 - r14.itemCount;
    L45:
        int r19 = r12.itemCount;
        if (r19 <= r14.positionStart) goto L61;
        r12.itemCount = r19 - r14.itemCount;
    L61:
        r10.set(r11, r14);
        if (r12.positionStart == r12.itemCount) goto L64;
        r10.set(r13, r12);
    L65:
        if (r15 == null) goto L69;
        r10.add(r11, r15);
        return;
    L69:
        return;
    L64:
        r10.remove(r13);
        goto L65
    L48:
        if (r15 == null) goto L55;
        int r20 = r12.positionStart;
        if (r20 < r15.positionStart) goto L52;
        r12.positionStart = r20 - r15.itemCount;
    L52:
        int r21 = r12.itemCount;
        if (r21 < r15.positionStart) goto L55;
        r12.itemCount = r21 - r15.itemCount;
    L55:
        int r22 = r12.positionStart;
        if (r22 < r14.positionStart) goto L58;
        r12.positionStart = r22 - r14.itemCount;
    L58:
        int r23 = r12.itemCount;
        if (r23 < r14.positionStart) goto L61;
        r12.itemCount = r23 - r14.itemCount;
        goto L61
    L28:
        int r24 = r14.itemCount;
        if (r8 >= (r9 + r24)) goto L31;
        r15 = this.mCallback.obtainUpdateOp(2, r8 + 1, (r9 + r24) - r8, null);
        r14.itemCount = r12.positionStart - r14.positionStart;
        goto L31
    L19:
        int r25 = r14.itemCount;
        if (r4 >= (r7 + r25)) goto L25;
        r14.itemCount = r25 - 1;
        r12.cmd = 2;
        r12.itemCount = 1;
        if (r14.itemCount != 0) goto L68;
        r10.remove(r13);
        this.mCallback.recycleUpdateOp(r14);
        return;
    L68:
        return;
    L7:
        if (r14.itemCount != (r4 - r3)) goto L9;
        r6 = false;
        r5 = true;
        goto L16
    L11:
        if (r14.positionStart == (r4 + 1)) goto L13;
    L15:
        r6 = true;
        goto L16
    L13:
        if (r14.itemCount != (r3 - r4)) goto L15;
        r6 = true;
        r5 = true;
        goto L16
    }

    void swapMoveUpdate(List<AdapterHelper.UpdateOp> r9, int r10, AdapterHelper.UpdateOp r11, int r12, AdapterHelper.UpdateOp r13) {
        int r3 = r11.itemCount;
        int r4 = r13.positionStart;
        AdapterHelper.UpdateOp r5 = null;
        if (r3 >= r4) goto L5;
        r13.positionStart = r4 - 1;
    L8:
        AdapterHelper.UpdateOp r6 = null;
    L9:
        int r7 = r11.positionStart;
        int r8 = r13.positionStart;
        if (r7 > r8) goto L12;
        r13.positionStart = r8 + 1;
    L15:
        r9.set(r12, r11);
        if (r13.itemCount <= 0) goto L18;
        r9.set(r10, r13);
    L19:
        if (r6 == null) goto L21;
        r9.add(r10, r6);
    L21:
        if (r5 == null) goto L24;
        r9.add(r10, r5);
        return;
    L24:
        return;
    L18:
        r9.remove(r10);
        this.mCallback.recycleUpdateOp(r13);
        goto L19
    L12:
        int r14 = r13.itemCount;
        if (r7 >= (r8 + r14)) goto L15;
        int r15 = (r8 + r14) - r7;
        r5 = this.mCallback.obtainUpdateOp(4, r7 + 1, r15, r13.payload);
        r13.itemCount -= r15;
        goto L15
    L5:
        int r16 = r13.itemCount;
        if (r3 >= (r4 + r16)) goto L8;
        r13.itemCount = r16 - 1;
        r6 = this.mCallback.obtainUpdateOp(4, r11.positionStart, 1, r13.payload);
        goto L9
    }
}
