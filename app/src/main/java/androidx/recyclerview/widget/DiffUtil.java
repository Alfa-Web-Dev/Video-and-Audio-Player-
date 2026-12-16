package androidx.recyclerview.widget;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DiffUtil {
    private static final Comparator<Diagonal> DIAGONAL_COMPARATOR = null;

    public static abstract class Callback {
        public Callback() {
        }

        public abstract boolean areContentsTheSame(int r3, int r4);

        public abstract boolean areItemsTheSame(int r3, int r4);

        @Nullable
        public Object getChangePayload(int r3, int r4) {
            return null;
        }

        public abstract int getNewListSize();

        public abstract int getOldListSize();
    }

    static class CenteredArray {
        private final int[] mData;
        private final int mMid;

        CenteredArray(int r3) {
            int[] r4 = new int[r3];
            this.mData = r4;
            this.mMid = r4.length / 2;
        }

        int[] backingData() {
            return this.mData;
        }

        public void fill(int r3) {
            Arrays.fill(this.mData, r3);
        }

        int get(int r3) {
            return this.mData[r3 + this.mMid];
        }

        void set(int r3, int r4) {
            this.mData[r3 + this.mMid] = r4;
        }
    }

    static class Diagonal {
        public final int size;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final int f21946x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final int f21947y;

        Diagonal(int r3, int r4, int r5) {
            this.f21946x = r3;
            this.f21947y = r4;
            this.size = r5;
        }

        int endX() {
            return this.f21946x + this.size;
        }

        int endY() {
            return this.f21947y + this.size;
        }
    }

    public static class DiffResult {
        private static final int FLAG_CHANGED = 2;
        private static final int FLAG_MASK = 15;
        private static final int FLAG_MOVED = 12;
        private static final int FLAG_MOVED_CHANGED = 4;
        private static final int FLAG_MOVED_NOT_CHANGED = 8;
        private static final int FLAG_NOT_CHANGED = 1;
        private static final int FLAG_OFFSET = 4;
        public static final int NO_POSITION = -1;
        private final Callback mCallback;
        private final boolean mDetectMoves;
        private final List<Diagonal> mDiagonals;
        private final int[] mNewItemStatuses;
        private final int mNewListSize;
        private final int[] mOldItemStatuses;
        private final int mOldListSize;

        DiffResult(Callback r3, List<Diagonal> r4, int[] r5, int[] r6, boolean r7) {
            this.mDiagonals = r4;
            this.mOldItemStatuses = r5;
            this.mNewItemStatuses = r6;
            Arrays.fill(r5, 0);
            Arrays.fill(r6, 0);
            this.mCallback = r3;
            this.mOldListSize = r3.getOldListSize();
            this.mNewListSize = r3.getNewListSize();
            this.mDetectMoves = r7;
            addEdgeDiagonals();
            findMatchingItems();
        }

        private void addEdgeDiagonals() {
            if (this.mDiagonals.isEmpty() == false) goto L5;
            Diagonal r3 = null;
        L6:
            if (r3 != null) goto L8;
        L11:
            this.mDiagonals.add(0, new Diagonal(0, 0, 0));
        L12:
            this.mDiagonals.add(new Diagonal(this.mOldListSize, this.mNewListSize, 0));
            return;
        L8:
            if (r3.f21946x != 0) goto L11;
            if (r3.f21947y == 0) goto L12;
        L5:
            r3 = this.mDiagonals.get(0);
            goto L6
        }

        private void findMatchingAddition(int r6) {
            int r3 = this.mDiagonals.size();
            int r4 = 0;
            int r5 = 0;
        L3:
            if (r4 >= r3) goto L19;
            Diagonal r7 = this.mDiagonals.get(r4);
        L6:
            if (r5 >= r7.f21947y) goto L18;
            if (this.mNewItemStatuses[r5] != 0) goto L17;
            if (this.mCallback.areItemsTheSame(r6, r5) == false) goto L17;
            if (this.mCallback.areContentsTheSame(r6, r5) == false) goto L14;
            int r8 = 8;
        L15:
            this.mOldItemStatuses[r6] = (r5 << 4) | r8;
            this.mNewItemStatuses[r5] = (r6 << 4) | r8;
            return;
        L14:
            r8 = 4;
        L17:
            r5 = r5 + 1;
            goto L6
        L18:
            r5 = r7.endY();
            r4 = r4 + 1;
            goto L3
        }

        private void findMatchingItems() {
            Iterator<Diagonal> r3 = this.mDiagonals.iterator();
        L4:
            if (r3.hasNext() == false) goto L14;
            Diagonal r4 = r3.next();
            int r5 = 0;
        L7:
            if (r5 >= r4.size) goto L4;
            int r6 = r4.f21946x + r5;
            int r7 = r4.f21947y + r5;
            if (this.mCallback.areContentsTheSame(r6, r7) == false) goto L11;
            int r8 = 1;
        L12:
            this.mOldItemStatuses[r6] = (r7 << 4) | r8;
            this.mNewItemStatuses[r7] = (r6 << 4) | r8;
            r5 = r5 + 1;
            goto L7
        L11:
            r8 = 2;
            goto L12
        L14:
            if (this.mDetectMoves == false) goto L21;
            findMoveMatches();
            return;
        }

        private void findMoveMatches() {
            Iterator<Diagonal> r3 = this.mDiagonals.iterator();
            int r4 = 0;
        L4:
            if (r3.hasNext() == false) goto L13;
            Diagonal r5 = r3.next();
        L7:
            if (r4 >= r5.f21946x) goto L12;
            if (this.mOldItemStatuses[r4] != 0) goto L11;
            findMatchingAddition(r4);
        L11:
            r4 = r4 + 1;
            goto L7
        L12:
            r4 = r5.endX();
            goto L4
        }

        @Nullable
        private static PostponedUpdate getPostponedUpdate(Collection<PostponedUpdate> r3, int r4, boolean r5) {
            Iterator<PostponedUpdate> r6 = r3.iterator();
        L4:
            if (r6.hasNext() == false) goto L10;
            PostponedUpdate r7 = r6.next();
            if (r7.posInOwnerList != r4) goto L4;
            if (r7.removal != r5) goto L4;
            r6.remove();
        L12:
            if (r6.hasNext() == false) goto L17;
            PostponedUpdate r8 = r6.next();
            if (r5 == true) goto L15;
            r8.currentPos++;
            goto L12
        L15:
            r8.currentPos--;
            goto L12
        L17:
            return r7;
        L10:
            r7 = null;
            goto L12
        }

        public int convertNewPositionToOld(@IntRange(from = 0) int r4) {
            if (r4 < 0) goto L12;
            if (r4 >= this.mNewListSize) goto L12;
            int r5 = this.mNewItemStatuses[r4];
            if ((r5 & 15) != 0) goto L10;
            return -1;
        L10:
            return r5 >> 4;
        L12:
            throw new IndexOutOfBoundsException("Index out of bounds - passed position = " + r4 + ", new list size = " + this.mNewListSize);
        }

        public int convertOldPositionToNew(@IntRange(from = 0) int r4) {
            if (r4 < 0) goto L12;
            if (r4 >= this.mOldListSize) goto L12;
            int r5 = this.mOldItemStatuses[r4];
            if ((r5 & 15) != 0) goto L10;
            return -1;
        L10:
            return r5 >> 4;
        L12:
            throw new IndexOutOfBoundsException("Index out of bounds - passed position = " + r4 + ", old list size = " + this.mOldListSize);
        }

        public void dispatchUpdatesTo(@NonNull RecyclerView.Adapter r3) {
            dispatchUpdatesTo(new AdapterListUpdateCallback(r3));
        }

        public void dispatchUpdatesTo(@NonNull ListUpdateCallback r13) {
            if ((r13 instanceof BatchingListUpdateCallback) == false) goto L5;
            BatchingListUpdateCallback r14 = (BatchingListUpdateCallback) r13;
        L6:
            int r3 = this.mOldListSize;
            ArrayDeque r4 = new ArrayDeque();
            int r5 = this.mOldListSize;
            int r6 = this.mNewListSize;
            int r7 = this.mDiagonals.size() - 1;
        L7:
            if (r7 < 0) goto L38;
            Diagonal r8 = this.mDiagonals.get(r7);
            int r9 = r8.endX();
            int r10 = r8.endY();
        L9:
            int r11 = 0;
            if (r5 <= r9) goto L20;
            r5 = r5 - 1;
            int r12 = this.mOldItemStatuses[r5];
            if ((r12 & 12) != 0) goto L13;
            r14.onRemoved(r5, 1);
            r3 = r3 - 1;
            goto L9
        L13:
            int r15 = r12 >> 4;
            PostponedUpdate r16 = getPostponedUpdate(r4, r15, false);
            if (r16 != null) goto L15;
            r4.add(new PostponedUpdate(r5, (r3 - r5) - 1, true));
            goto L9
        L15:
            int r17 = (r3 - r16.currentPos) - 1;
            r14.onMoved(r5, r17);
            if ((r12 & 4) == 0) goto L9;
            r14.onChanged(r17, 1, this.mCallback.getChangePayload(r5, r15));
        L20:
            if (r6 <= r10) goto L30;
            r6 = r6 - 1;
            int r18 = this.mNewItemStatuses[r6];
            if ((r18 & 12) != 0) goto L23;
            r14.onInserted(r5, 1);
            r3 = r3 + 1;
            goto L20
        L23:
            int r19 = r18 >> 4;
            PostponedUpdate r110 = getPostponedUpdate(r4, r19, true);
            if (r110 == null) goto L25;
            r14.onMoved((r3 - r110.currentPos) - 1, r5);
            if ((r18 & 4) == 0) goto L20;
            r14.onChanged(r5, 1, this.mCallback.getChangePayload(r19, r6));
            goto L20
        L25:
            r4.add(new PostponedUpdate(r6, r3 - r5, false));
            goto L20
        L30:
            int r20 = r8.f21946x;
            int r21 = r8.f21947y;
        L32:
            if (r11 >= r8.size) goto L37;
            if ((this.mOldItemStatuses[r20] & 15) != 2) goto L36;
            r14.onChanged(r20, 1, this.mCallback.getChangePayload(r20, r21));
        L36:
            r20 = r20 + 1;
            r21 = r21 + 1;
            r11 = r11 + 1;
            goto L32
        L37:
            r5 = r8.f21946x;
            r6 = r8.f21947y;
            r7 = r7 - 1;
            goto L7
        L38:
            r14.dispatchLastEvent();
            return;
        L5:
            r14 = new BatchingListUpdateCallback(r13);
            goto L6
        }
    }

    public static abstract class ItemCallback<T> {
        public ItemCallback() {
        }

        public abstract boolean areContentsTheSame(@NonNull T r3, @NonNull T r4);

        public abstract boolean areItemsTheSame(@NonNull T r3, @NonNull T r4);

        @Nullable
        public Object getChangePayload(@NonNull T r3, @NonNull T r4) {
            return null;
        }
    }

    private static class PostponedUpdate {
        int currentPos;
        int posInOwnerList;
        boolean removal;

        PostponedUpdate(int r3, int r4, boolean r5) {
            this.posInOwnerList = r3;
            this.currentPos = r4;
            this.removal = r5;
        }
    }

    static class Range {
        int newListEnd;
        int newListStart;
        int oldListEnd;
        int oldListStart;

        public Range() {
        }

        int newSize() {
            return this.newListEnd - this.newListStart;
        }

        int oldSize() {
            return this.oldListEnd - this.oldListStart;
        }

        public Range(int r3, int r4, int r5, int r6) {
            this.oldListStart = r3;
            this.oldListEnd = r4;
            this.newListStart = r5;
            this.newListEnd = r6;
        }
    }

    static class Snake {
        public int endX;
        public int endY;
        public boolean reverse;
        public int startX;
        public int startY;

        Snake() {
        }

        int diagonalSize() {
            return Math.min(this.endX - this.startX, this.endY - this.startY);
        }

        boolean hasAdditionOrRemoval() {
            if ((this.endY - this.startY) == (this.endX - this.startX)) goto L6;
            return true;
        L6:
            return false;
        }

        boolean isAddition() {
            if ((this.endY - this.startY) <= (this.endX - this.startX)) goto L6;
            return true;
        L6:
            return false;
        }

        @NonNull
        Diagonal toDiagonal() {
            if (hasAdditionOrRemoval() == true) goto L5;
            int r3 = this.startX;
            return new Diagonal(r3, this.startY, this.endX - r3);
        L5:
            if (this.reverse == false) goto L9;
            return new Diagonal(this.startX, this.startY, diagonalSize());
        L9:
            if (isAddition() == false) goto L13;
            return new Diagonal(this.startX, this.startY + 1, diagonalSize());
        L13:
            return new Diagonal(this.startX + 1, this.startY, diagonalSize());
        }
    }

    static {
        DIAGONAL_COMPARATOR = new AnonymousClass1();
    }

    private DiffUtil() {
    }

    @Nullable
    private static Snake backward(Range r11, Callback r12, CenteredArray r13, CenteredArray r14, int r15) {
        if (((r11.oldSize() - r11.newSize()) % 2) != 0) goto L5;
        boolean r3 = true;
    L6:
        int r4 = r11.oldSize() - r11.newSize();
        int r5 = -r15;
        int r6 = r5;
    L7:
        if (r6 > r15) goto L38;
        if (r6 == r5) goto L14;
        if (r6 != r15) goto L11;
    L13:
        int r7 = r14.get(r6 - 1);
        int r8 = r7 - 1;
    L15:
        int r9 = r11.newListEnd - ((r11.oldListEnd - r8) - r6);
        if (r15 == 0) goto L20;
        if (r8 != r7) goto L20;
        int r10 = r9 + 1;
    L22:
        if (r8 <= r11.oldListStart) goto L28;
        if (r9 <= r11.newListStart) goto L28;
        if (r12.areItemsTheSame(r8 - 1, r9 - 1) == false) goto L28;
        r8 = r8 - 1;
        r9 = r9 - 1;
    L28:
        r14.set(r6, r8);
        if (r3 == false) goto L37;
        int r16 = r4 - r6;
        if (r16 < r5) goto L37;
        if (r16 > r15) goto L37;
        if (r13.get(r16) < r8) goto L37;
        Snake r17 = new Snake();
        r17.startX = r8;
        r17.startY = r9;
        r17.endX = r7;
        r17.endY = r10;
        r17.reverse = true;
        return r17;
    L37:
        r6 = r6 + 2;
    L20:
        r10 = r9;
        goto L22
    L11:
        if (r14.get(r6 + 1) >= r14.get(r6 - 1)) goto L13;
    L14:
        r7 = r14.get(r6 + 1);
        r8 = r7;
        goto L15
    L38:
        return null;
    L5:
        r3 = false;
        goto L6
    }

    @NonNull
    public static DiffResult calculateDiff(@NonNull Callback r3) {
        return calculateDiff(r3, true);
    }

    @Nullable
    private static Snake forward(Range r11, Callback r12, CenteredArray r13, CenteredArray r14, int r15) {
        boolean r3 = true;
        if ((Math.abs(r11.oldSize() - r11.newSize()) % 2) == 1) goto L6;
        r3 = false;
    L6:
        int r4 = r11.oldSize() - r11.newSize();
        int r5 = -r15;
        int r6 = r5;
    L7:
        if (r6 > r15) goto L39;
        if (r6 == r5) goto L14;
        if (r6 != r15) goto L11;
    L13:
        int r7 = r13.get(r6 - 1);
        int r8 = r7 + 1;
    L15:
        int r9 = (r11.newListStart + (r8 - r11.oldListStart)) - r6;
        if (r15 == 0) goto L20;
        if (r8 != r7) goto L20;
        int r10 = r9 - 1;
    L22:
        if (r8 >= r11.oldListEnd) goto L28;
        if (r9 >= r11.newListEnd) goto L28;
        if (r12.areItemsTheSame(r8, r9) == false) goto L28;
        r8 = r8 + 1;
        r9 = r9 + 1;
    L28:
        r13.set(r6, r8);
        if (r3 == false) goto L38;
        int r16 = r4 - r6;
        if (r16 < (r5 + 1)) goto L38;
        if (r16 > (r15 - 1)) goto L38;
        if (r14.get(r16) > r8) goto L38;
        Snake r17 = new Snake();
        r17.startX = r7;
        r17.startY = r10;
        r17.endX = r8;
        r17.endY = r9;
        r17.reverse = false;
        return r17;
    L38:
        r6 = r6 + 2;
    L20:
        r10 = r9;
        goto L22
    L11:
        if (r13.get(r6 + 1) <= r13.get(r6 - 1)) goto L13;
    L14:
        r7 = r13.get(r6 + 1);
        r8 = r7;
        goto L15
    L39:
        return null;
    }

    @Nullable
    private static Snake midPoint(Range r4, Callback r5, CenteredArray r6, CenteredArray r7) {
        if (r4.oldSize() >= 1) goto L5;
    L16:
        return null;
    L5:
        if (r4.newSize() < 1) goto L16;
        int r3 = ((r4.oldSize() + r4.newSize()) + 1) / 2;
        r6.set(1, r4.oldListStart);
        r7.set(1, r4.oldListEnd);
        int r8 = 0;
    L8:
        if (r8 >= r3) goto L16;
        Snake r9 = forward(r4, r5, r6, r7, r8);
        if (r9 != null) goto L11;
        Snake r10 = backward(r4, r5, r6, r7, r8);
        if (r10 != null) goto L14;
        r8 = r8 + 1;
        goto L8
    L14:
        return r10;
    L11:
        return r9;
    }

    @NonNull
    public static DiffResult calculateDiff(@NonNull Callback r9, boolean r10) {
        int r3 = r9.getOldListSize();
        int r4 = r9.getNewListSize();
        ArrayList r5 = new ArrayList();
        ArrayList r6 = new ArrayList();
        r6.add(new Range(0, r3, 0, r4));
        int r7 = ((((r3 + r4) + 1) / 2) * 2) + 1;
        CenteredArray r8 = new CenteredArray(r7);
        CenteredArray r11 = new CenteredArray(r7);
        ArrayList r12 = new ArrayList();
    L4:
        if (r6.isEmpty() == true) goto L16;
        Range r13 = (Range) r6.remove(r6.size() - 1);
        Snake r14 = midPoint(r13, r9, r8, r11);
        if (r14 != null) goto L8;
        r12.add(r13);
        goto L4
    L8:
        if (r14.diagonalSize() <= 0) goto L11;
        r5.add(r14.toDiagonal());
    L11:
        if (r12.isEmpty() == false) goto L13;
        Range r15 = new Range();
    L14:
        r15.oldListStart = r13.oldListStart;
        r15.newListStart = r13.newListStart;
        r15.oldListEnd = r14.startX;
        r15.newListEnd = r14.startY;
        r6.add(r15);
        r13.oldListEnd = r13.oldListEnd;
        r13.newListEnd = r13.newListEnd;
        r13.oldListStart = r14.endX;
        r13.newListStart = r14.endY;
        r6.add(r13);
        goto L4
    L13:
        r15 = (Range) r12.remove(r12.size() - 1);
        goto L14
    L16:
        Collections.sort(r5, DIAGONAL_COMPARATOR);
        return new DiffResult(r9, r5, r8.backingData(), r11.backingData(), r10);
    }
}
