package androidx.recyclerview.widget;

import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class AdapterHelper implements OpReorderer.Callback {
    private static final boolean DEBUG = false;
    static final int POSITION_TYPE_INVISIBLE = 0;
    static final int POSITION_TYPE_NEW_OR_LAID_OUT = 1;
    private static final String TAG = "AHT";
    final Callback mCallback;
    final boolean mDisableRecycler;
    private int mExistingUpdateTypes;
    Runnable mOnItemProcessedCallback;
    final OpReorderer mOpReorderer;
    final ArrayList<UpdateOp> mPendingUpdates;
    final ArrayList<UpdateOp> mPostponedList;
    private Pools.Pool<UpdateOp> mUpdateOpPool;

    interface Callback {
        RecyclerView.ViewHolder findViewHolder(int r3);

        void markViewHoldersUpdated(int r3, int r4, Object r5);

        void offsetPositionsForAdd(int r3, int r4);

        void offsetPositionsForMove(int r3, int r4);

        void offsetPositionsForRemovingInvisible(int r3, int r4);

        void offsetPositionsForRemovingLaidOutOrNewView(int r3, int r4);

        void onDispatchFirstPass(UpdateOp r3);

        void onDispatchSecondPass(UpdateOp r3);
    }

    static final class UpdateOp {
        static final int ADD = 1;
        static final int MOVE = 8;
        static final int POOL_SIZE = 30;
        static final int REMOVE = 2;
        static final int UPDATE = 4;
        int cmd;
        int itemCount;
        Object payload;
        int positionStart;

        UpdateOp(int r3, int r4, int r5, Object r6) {
            this.cmd = r3;
            this.positionStart = r4;
            this.itemCount = r5;
            this.payload = r6;
        }

        String cmdToString() {
            int r3 = this.cmd;
            if (r3 != 1) goto L5;
            return "add";
        L5:
            if (r3 != 2) goto L7;
            return "rm";
        L7:
            if (r3 != 4) goto L9;
            return "up";
        L9:
            if (r3 == 8) goto L12;
            return "??";
        L12:
            return "mv";
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof UpdateOp) == true) goto L8;
            return false;
        L8:
            UpdateOp r6 = (UpdateOp) r5;
            int r3 = this.cmd;
            if (r3 == r6.cmd) goto L12;
            return false;
        L12:
            if (r3 != 8) goto L21;
            if (Math.abs(this.itemCount - this.positionStart) != 1) goto L21;
            if (this.itemCount != r6.positionStart) goto L21;
            if (this.positionStart != r6.itemCount) goto L21;
            return true;
        L21:
            if (this.itemCount == r6.itemCount) goto L24;
            return false;
        L24:
            if (this.positionStart == r6.positionStart) goto L26;
            return false;
        L26:
            Object r4 = this.payload;
            if (r4 == null) goto L32;
            if (r4.equals(r6.payload) == true) goto L34;
            return false;
        L34:
            return true;
        L32:
            if (r6.payload == null) goto L34;
            return false;
        }

        public int hashCode() {
            return (((this.cmd * 31) + this.positionStart) * 31) + this.itemCount;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + cmdToString() + ",s:" + this.positionStart + "c:" + this.itemCount + ",p:" + this.payload + "]";
        }
    }

    AdapterHelper(Callback r3) {
        this(r3, false);
    }

    private void applyAdd(UpdateOp r3) {
        postponeAndUpdateViewHolders(r3);
    }

    private void applyMove(UpdateOp r3) {
        postponeAndUpdateViewHolders(r3);
    }

    private void applyRemove(UpdateOp r11) {
        int r3 = r11.positionStart;
        int r4 = r11.itemCount + r3;
        byte r5 = -1;
        int r6 = r3;
        int r7 = 0;
    L4:
        if (r6 >= r4) goto L23;
        if (this.mCallback.findViewHolder(r6) == null) goto L8;
    L14:
        if (r5 != 0) goto L16;
        dispatchAndUpdateViewHolders(obtainUpdateOp(2, r3, r7, null));
        boolean r8 = true;
    L17:
        byte r9 = 1;
    L18:
        if (r8 == false) goto L20;
        r6 = r6 - r7;
        r4 = r4 - r7;
        r7 = 1;
    L21:
        r6 = r6 + 1;
        r5 = r9;
        goto L4
    L20:
        r7 = r7 + 1;
        goto L21
    L16:
        r8 = false;
        goto L17
    L8:
        if (canFindInPreLayout(r6) == true) goto L14;
        if (r5 != 1) goto L12;
        postponeAndUpdateViewHolders(obtainUpdateOp(2, r3, r7, null));
        r8 = true;
    L13:
        r9 = 0;
        goto L18
    L12:
        r8 = false;
        goto L13
    L23:
        if (r7 == r11.itemCount) goto L25;
        recycleUpdateOp(r11);
        r11 = obtainUpdateOp(2, r3, r7, null);
    L25:
        if (r5 != 0) goto L28;
        dispatchAndUpdateViewHolders(r11);
        return;
    L28:
        postponeAndUpdateViewHolders(r11);
    }

    private void applyUpdate(UpdateOp r10) {
        int r3 = r10.positionStart;
        int r4 = r10.itemCount + r3;
        int r5 = 0;
        byte r6 = -1;
        int r7 = r3;
    L4:
        if (r3 >= r4) goto L18;
        if (this.mCallback.findViewHolder(r3) == null) goto L8;
    L13:
        if (r6 != 0) goto L15;
        dispatchAndUpdateViewHolders(obtainUpdateOp(4, r7, r5, r10.payload));
        r7 = r3;
        r5 = 0;
    L15:
        r6 = 1;
    L16:
        r5 = r5 + 1;
        r3 = r3 + 1;
        goto L4
    L8:
        if (canFindInPreLayout(r3) == true) goto L13;
        if (r6 != 1) goto L12;
        postponeAndUpdateViewHolders(obtainUpdateOp(4, r7, r5, r10.payload));
        r7 = r3;
        r5 = 0;
    L12:
        r6 = 0;
        goto L16
    L18:
        if (r5 == r10.itemCount) goto L20;
        Object r8 = r10.payload;
        recycleUpdateOp(r10);
        r10 = obtainUpdateOp(4, r7, r5, r8);
    L20:
        if (r6 != 0) goto L23;
        dispatchAndUpdateViewHolders(r10);
        return;
    L23:
        postponeAndUpdateViewHolders(r10);
    }

    private boolean canFindInPreLayout(int r8) {
        int r3 = this.mPostponedList.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L17;
        UpdateOp r5 = this.mPostponedList.get(r4);
        int r6 = r5.cmd;
        if (r6 == 8) goto L7;
        if (r6 != 1) goto L16;
        int r7 = r5.positionStart;
        int r9 = r5.itemCount + r7;
    L11:
        if (r7 >= r9) goto L16;
        if (findPositionOffset(r7, r4 + 1) == r8) goto L14;
        r7 = r7 + 1;
        goto L11
    L14:
        return true;
    L16:
        r4 = r4 + 1;
        goto L3
    L7:
        if (findPositionOffset(r5.itemCount, r4 + 1) != r8) goto L16;
        return true;
    L17:
        return false;
    }

    private void dispatchAndUpdateViewHolders(UpdateOp r12) {
        int r3 = r12.cmd;
        if (r3 == 1) goto L35;
        if (r3 == 8) goto L35;
        int r4 = updatePositionWithPostponed(r12.positionStart, r3);
        int r5 = r12.positionStart;
        int r6 = r12.cmd;
        if (r6 == 2) goto L12;
        if (r6 != 4) goto L11;
        int r7 = 1;
    L13:
        int r8 = 1;
        int r9 = 1;
    L15:
        if (r8 >= r12.itemCount) goto L30;
        int r10 = updatePositionWithPostponed(r12.positionStart + (r7 * r8), r12.cmd);
        int r11 = r12.cmd;
        if (r11 == 2) goto L23;
        if (r11 == 4) goto L21;
    L25:
        UpdateOp r13 = obtainUpdateOp(r11, r4, r9, r12.payload);
        dispatchFirstPassAndUpdateViewHolders(r13, r5);
        recycleUpdateOp(r13);
        if (r12.cmd != 4) goto L28;
        r5 = r5 + r9;
    L28:
        r9 = 1;
        r4 = r10;
    L29:
        r8 = r8 + 1;
        goto L15
    L21:
        if (r10 != (r4 + 1)) goto L25;
    L24:
        r9 = r9 + 1;
        goto L29
    L23:
        if (r10 != r4) goto L25;
    L30:
        Object r14 = r12.payload;
        recycleUpdateOp(r12);
        if (r9 <= 0) goto L39;
        UpdateOp r15 = obtainUpdateOp(r12.cmd, r4, r9, r14);
        dispatchFirstPassAndUpdateViewHolders(r15, r5);
        recycleUpdateOp(r15);
        return;
    L39:
        return;
    L11:
        throw new IllegalArgumentException("op should be remove or update." + r12);
    L12:
        r7 = 0;
    L35:
        throw new IllegalArgumentException("should not dispatch add or move for pre layout");
    }

    private void postponeAndUpdateViewHolders(UpdateOp r4) {
        this.mPostponedList.add(r4);
        int r3 = r4.cmd;
        if (r3 != 1) goto L5;
        this.mCallback.offsetPositionsForAdd(r4.positionStart, r4.itemCount);
        return;
    L5:
        if (r3 != 2) goto L7;
        this.mCallback.offsetPositionsForRemovingLaidOutOrNewView(r4.positionStart, r4.itemCount);
        return;
    L7:
        if (r3 != 4) goto L9;
        this.mCallback.markViewHoldersUpdated(r4.positionStart, r4.itemCount, r4.payload);
        return;
    L9:
        if (r3 != 8) goto L13;
        this.mCallback.offsetPositionsForMove(r4.positionStart, r4.itemCount);
        return;
    L13:
        throw new IllegalArgumentException("Unknown update op type for " + r4);
    }

    private int updatePositionWithPostponed(int r9, int r10) {
        int r3 = this.mPostponedList.size() - 1;
    L4:
        if (r3 < 0) goto L40;
        UpdateOp r4 = this.mPostponedList.get(r3);
        int r5 = r4.cmd;
        if (r5 != 8) goto L29;
        int r6 = r4.positionStart;
        int r7 = r4.itemCount;
        if (r6 >= r7) goto L10;
        int r8 = r6;
        int r11 = r7;
    L11:
        if (r9 < r8) goto L24;
        if (r9 > r11) goto L24;
        if (r8 != r6) goto L19;
        if (r10 != 1) goto L16;
        r4.itemCount = r7 + 1;
    L18:
        r9 = r9 + 1;
    L39:
        r3 = r3 - 1;
        goto L4
    L16:
        if (r10 != 2) goto L18;
        r4.itemCount = r7 - 1;
        goto L18
    L19:
        if (r10 != 1) goto L21;
        r4.positionStart = r6 + 1;
    L23:
        r9 = r9 - 1;
        goto L39
    L21:
        if (r10 != 2) goto L23;
        r4.positionStart = r6 - 1;
    L24:
        if (r9 >= r6) goto L39;
        if (r10 != 1) goto L27;
        r4.positionStart = r6 + 1;
        r4.itemCount = r7 + 1;
        goto L39
    L27:
        if (r10 != 2) goto L39;
        r4.positionStart = r6 - 1;
        r4.itemCount = r7 - 1;
        goto L39
    L10:
        r11 = r6;
        r8 = r7;
        goto L11
    L29:
        int r12 = r4.positionStart;
        if (r12 > r9) goto L35;
        if (r5 != 1) goto L33;
        r9 = r9 - r4.itemCount;
        goto L39
    L33:
        if (r5 != 2) goto L39;
        r9 = r9 + r4.itemCount;
        goto L39
    L35:
        if (r10 != 1) goto L37;
        r4.positionStart = r12 + 1;
        goto L39
    L37:
        if (r10 != 2) goto L39;
        r4.positionStart = r12 - 1;
        goto L39
    L40:
        int r13 = this.mPostponedList.size() - 1;
    L41:
        if (r13 < 0) goto L52;
        UpdateOp r14 = this.mPostponedList.get(r13);
        if (r14.cmd != 8) goto L49;
        int r15 = r14.itemCount;
        if (r15 == r14.positionStart) goto L47;
        if (r15 < 0) goto L47;
    L51:
        r13 = r13 - 1;
    L47:
        this.mPostponedList.remove(r13);
        recycleUpdateOp(r14);
        goto L51
    L49:
        if (r14.itemCount > 0) goto L51;
        this.mPostponedList.remove(r13);
        recycleUpdateOp(r14);
        goto L51
    L52:
        return r9;
    }

    AdapterHelper addUpdateOp(UpdateOp... r3) {
        Collections.addAll(this.mPendingUpdates, r3);
        return this;
    }

    public int applyPendingUpdatesToPosition(int r6) {
        int r3 = this.mPendingUpdates.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L30;
        UpdateOp r5 = this.mPendingUpdates.get(r4);
        int r7 = r5.cmd;
        if (r7 == 1) goto L27;
        if (r7 != 2) goto L9;
        int r8 = r5.positionStart;
        if (r8 > r6) goto L29;
        int r9 = r5.itemCount;
        if ((r8 + r9) > r6) goto L23;
        r6 = r6 - r9;
        goto L29
    L23:
        return -1;
    L29:
        r4 = r4 + 1;
        goto L3
    L9:
        if (r7 != 8) goto L29;
        int r10 = r5.positionStart;
        if (r10 != r6) goto L14;
        r6 = r5.itemCount;
        goto L29
    L14:
        if (r10 >= r6) goto L17;
        r6 = r6 - 1;
    L17:
        if (r5.itemCount > r6) goto L29;
        r6 = r6 + 1;
        goto L29
    L27:
        if (r5.positionStart > r6) goto L29;
        r6 = r6 + r5.itemCount;
        goto L29
    L30:
        return r6;
    }

    void consumePostponedUpdates() {
        int r3 = this.mPostponedList.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        this.mCallback.onDispatchSecondPass(this.mPostponedList.get(r4));
        r4 = r4 + 1;
        goto L3
    L5:
        recycleUpdateOpsAndClearList(this.mPostponedList);
        this.mExistingUpdateTypes = 0;
    }

    void consumeUpdatesInOnePass() {
        consumePostponedUpdates();
        int r3 = this.mPendingUpdates.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L21;
        UpdateOp r5 = this.mPendingUpdates.get(r4);
        int r6 = r5.cmd;
        if (r6 != 1) goto L7;
        this.mCallback.onDispatchSecondPass(r5);
        this.mCallback.offsetPositionsForAdd(r5.positionStart, r5.itemCount);
    L17:
        Runnable r7 = this.mOnItemProcessedCallback;
        if (r7 == null) goto L20;
        r7.run();
    L20:
        r4 = r4 + 1;
        goto L3
    L7:
        if (r6 != 2) goto L9;
        this.mCallback.onDispatchSecondPass(r5);
        this.mCallback.offsetPositionsForRemovingInvisible(r5.positionStart, r5.itemCount);
        goto L17
    L9:
        if (r6 != 4) goto L11;
        this.mCallback.onDispatchSecondPass(r5);
        this.mCallback.markViewHoldersUpdated(r5.positionStart, r5.itemCount, r5.payload);
        goto L17
    L11:
        if (r6 != 8) goto L17;
        this.mCallback.onDispatchSecondPass(r5);
        this.mCallback.offsetPositionsForMove(r5.positionStart, r5.itemCount);
        goto L17
    L21:
        recycleUpdateOpsAndClearList(this.mPendingUpdates);
        this.mExistingUpdateTypes = 0;
    }

    void dispatchFirstPassAndUpdateViewHolders(UpdateOp r3, int r4) {
        this.mCallback.onDispatchFirstPass(r3);
        int r5 = r3.cmd;
        if (r5 != 2) goto L5;
        this.mCallback.offsetPositionsForRemovingInvisible(r4, r3.itemCount);
        return;
    L5:
        if (r5 != 4) goto L9;
        this.mCallback.markViewHoldersUpdated(r4, r3.itemCount, r3.payload);
        return;
    L9:
        throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
    }

    int findPositionOffset(int r3) {
        return findPositionOffset(r3, 0);
    }

    boolean hasAnyUpdateTypes(int r3) {
        if ((r3 & this.mExistingUpdateTypes) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    boolean hasPendingUpdates() {
        if (this.mPendingUpdates.size() <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    boolean hasUpdates() {
        if (this.mPostponedList.isEmpty() == false) goto L5;
        return false;
    L5:
        if (this.mPendingUpdates.isEmpty() == true) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // androidx.recyclerview.widget.OpReorderer.Callback
    public UpdateOp obtainUpdateOp(int r3, int r4, int r5, Object r6) {
        UpdateOp r7 = this.mUpdateOpPool.acquire();
        if (r7 == null) goto L5;
        r7.cmd = r3;
        r7.positionStart = r4;
        r7.itemCount = r5;
        r7.payload = r6;
        return r7;
    L5:
        return new UpdateOp(r3, r4, r5, r6);
    }

    boolean onItemRangeChanged(int r5, int r6, Object r7) {
        if (r6 >= 1) goto L5;
        return false;
    L5:
        this.mPendingUpdates.add(obtainUpdateOp(4, r5, r6, r7));
        this.mExistingUpdateTypes |= 4;
        if (this.mPendingUpdates.size() != 1) goto L8;
        return true;
    L8:
        return false;
    }

    boolean onItemRangeInserted(int r5, int r6) {
        if (r6 >= 1) goto L5;
        return false;
    L5:
        this.mPendingUpdates.add(obtainUpdateOp(1, r5, r6, null));
        this.mExistingUpdateTypes |= 1;
        if (this.mPendingUpdates.size() != 1) goto L8;
        return true;
    L8:
        return false;
    }

    boolean onItemRangeMoved(int r5, int r6, int r7) {
        if (r5 != r6) goto L6;
        return false;
    L6:
        if (r7 != 1) goto L12;
        this.mPendingUpdates.add(obtainUpdateOp(8, r5, r6, null));
        this.mExistingUpdateTypes |= 8;
        if (this.mPendingUpdates.size() != 1) goto L10;
        return true;
    L10:
        return false;
    L12:
        throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
    }

    boolean onItemRangeRemoved(int r6, int r7) {
        if (r7 >= 1) goto L5;
        return false;
    L5:
        this.mPendingUpdates.add(obtainUpdateOp(2, r6, r7, null));
        this.mExistingUpdateTypes |= 2;
        if (this.mPendingUpdates.size() != 1) goto L8;
        return true;
    L8:
        return false;
    }

    void preProcess() {
        this.mOpReorderer.reorderOps(this.mPendingUpdates);
        int r3 = this.mPendingUpdates.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L21;
        UpdateOp r5 = this.mPendingUpdates.get(r4);
        int r6 = r5.cmd;
        if (r6 != 1) goto L7;
        applyAdd(r5);
    L17:
        Runnable r7 = this.mOnItemProcessedCallback;
        if (r7 == null) goto L20;
        r7.run();
    L20:
        r4 = r4 + 1;
        goto L3
    L7:
        if (r6 != 2) goto L9;
        applyRemove(r5);
        goto L17
    L9:
        if (r6 != 4) goto L11;
        applyUpdate(r5);
        goto L17
    L11:
        if (r6 != 8) goto L17;
        applyMove(r5);
        goto L17
    L21:
        this.mPendingUpdates.clear();
    }

    @Override // androidx.recyclerview.widget.OpReorderer.Callback
    public void recycleUpdateOp(UpdateOp r3) {
        if (this.mDisableRecycler == true) goto L6;
        r3.payload = null;
        this.mUpdateOpPool.release(r3);
        return;
    }

    void recycleUpdateOpsAndClearList(List<UpdateOp> r4) {
        int r3 = r4.size();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        recycleUpdateOp(r4.get(r5));
        r5 = r5 + 1;
        goto L3
    L5:
        r4.clear();
    }

    void reset() {
        recycleUpdateOpsAndClearList(this.mPendingUpdates);
        recycleUpdateOpsAndClearList(this.mPostponedList);
        this.mExistingUpdateTypes = 0;
    }

    AdapterHelper(Callback r3, boolean r4) {
        this.mUpdateOpPool = new Pools.SimplePool(30);
        this.mPendingUpdates = new ArrayList();
        this.mPostponedList = new ArrayList();
        this.mExistingUpdateTypes = 0;
        this.mCallback = r3;
        this.mDisableRecycler = r4;
        this.mOpReorderer = new OpReorderer(this);
    }

    int findPositionOffset(int r6, int r7) {
        int r3 = this.mPostponedList.size();
    L3:
        if (r7 >= r3) goto L27;
        UpdateOp r4 = this.mPostponedList.get(r7);
        int r5 = r4.cmd;
        if (r5 != 8) goto L14;
        int r8 = r4.positionStart;
        if (r8 != r6) goto L9;
        r6 = r4.itemCount;
    L26:
        r7 = r7 + 1;
        goto L3
    L9:
        if (r8 >= r6) goto L12;
        r6 = r6 - 1;
    L12:
        if (r4.itemCount > r6) goto L26;
        r6 = r6 + 1;
        goto L26
    L14:
        int r9 = r4.positionStart;
        if (r9 > r6) goto L26;
        if (r5 != 2) goto L24;
        int r10 = r4.itemCount;
        if (r6 < (r9 + r10)) goto L20;
        r6 = r6 - r10;
        goto L26
    L20:
        return -1;
    L24:
        if (r5 != 1) goto L26;
        r6 = r6 + r4.itemCount;
        goto L26
    L27:
        return r6;
    }
}
