package androidx.media3.exoplayer.source;

import androidx.media3.common.util.UnstableApi;
import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface ShuffleOrder {

    public static class DefaultShuffleOrder implements ShuffleOrder {
        private final int[] indexInShuffled;
        private final Random random;
        private final int[] shuffled;

        public DefaultShuffleOrder(int r3) {
            this(r3, new Random());
        }

        private static int[] createShuffledList(int r5, Random r6) {
            int[] r3 = new int[r5];
            int r4 = 0;
        L3:
            if (r4 >= r5) goto L5;
            int r7 = r4 + 1;
            int r8 = r6.nextInt(r7);
            r3[r4] = r3[r8];
            r3[r8] = r4;
            r4 = r7;
            goto L3
        L5:
            return r3;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public ShuffleOrder cloneAndClear() {
            return new DefaultShuffleOrder(0, new Random(this.random.nextLong()));
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public ShuffleOrder cloneAndInsert(int r9, int r10) {
            int[] r3 = new int[r10];
            int[] r4 = new int[r10];
            int r5 = 0;
            int r6 = 0;
        L3:
            if (r6 >= r10) goto L5;
            r3[r6] = this.random.nextInt(this.shuffled.length + 1);
            int r7 = r6 + 1;
            int r8 = this.random.nextInt(r7);
            r4[r6] = r4[r8];
            r4[r8] = r6 + r9;
            r6 = r7;
            goto L3
        L5:
            Arrays.sort(r3);
            int[] r11 = new int[this.shuffled.length + r10];
            int r12 = 0;
            int r13 = 0;
        L6:
            int[] r14 = this.shuffled;
            if (r5 >= (r14.length + r10)) goto L18;
            if (r12 < r10) goto L10;
        L12:
            int r15 = r13 + 1;
            int r16 = r14[r13];
            r11[r5] = r16;
            if (r16 < r9) goto L15;
            r11[r5] = r16 + r10;
        L15:
            r13 = r15;
        L16:
            r5 = r5 + 1;
            goto L6
        L10:
            if (r13 != r3[r12]) goto L12;
            r11[r5] = r4[r12];
            r12 = r12 + 1;
            goto L16
        L18:
            return new DefaultShuffleOrder(r11, new Random(this.random.nextLong()));
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public ShuffleOrder cloneAndRemove(int r7, int r8) {
            int r3 = r8 - r7;
            int[] r4 = new int[this.shuffled.length - r3];
            int r5 = 0;
            int r6 = 0;
        L3:
            int[] r9 = this.shuffled;
            if (r5 >= r9.length) goto L15;
            int r10 = r9[r5];
            if (r10 < r7) goto L9;
            if (r10 >= r8) goto L9;
            r6 = r6 + 1;
        L13:
            r5 = r5 + 1;
        L9:
            int r11 = r5 - r6;
            if (r10 < r7) goto L12;
            r10 = r10 - r3;
        L12:
            r4[r11] = r10;
            goto L13
        L15:
            return new DefaultShuffleOrder(r4, new Random(this.random.nextLong()));
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getFirstIndex() {
            int[] r3 = this.shuffled;
            if (r3.length > 0) goto L5;
            return -1;
        L5:
            return r3[0];
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getLastIndex() {
            int[] r3 = this.shuffled;
            if (r3.length > 0) goto L5;
            return -1;
        L5:
            return r3[r3.length - 1];
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getLength() {
            return this.shuffled.length;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getNextIndex(int r3) {
            int r4 = this.indexInShuffled[r3] + 1;
            int[] r5 = this.shuffled;
            if (r4 < r5.length) goto L5;
            return -1;
        L5:
            return r5[r4];
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getPreviousIndex(int r3) {
            int r4 = this.indexInShuffled[r3] - 1;
            if (r4 >= 0) goto L5;
            return -1;
        L5:
            return this.shuffled[r4];
        }

        public DefaultShuffleOrder(int r3, long r4) {
            this(r3, new Random(r4));
        }

        public DefaultShuffleOrder(int[] r3, long r4) {
            this(Arrays.copyOf(r3, r3.length), new Random(r4));
        }

        private DefaultShuffleOrder(int r3, Random r4) {
            this(createShuffledList(r3, r4), r4);
        }

        private DefaultShuffleOrder(int[] r3, Random r4) {
            this.shuffled = r3;
            this.random = r4;
            this.indexInShuffled = new int[r3.length];
            int r5 = 0;
        L4:
            if (r5 >= r3.length) goto L6;
            this.indexInShuffled[r3[r5]] = r5;
            r5 = r5 + 1;
            goto L4
        }
    }

    public static final class UnshuffledShuffleOrder implements ShuffleOrder {
        private final int length;

        public UnshuffledShuffleOrder(int r3) {
            this.length = r3;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public ShuffleOrder cloneAndClear() {
            return new UnshuffledShuffleOrder(0);
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public ShuffleOrder cloneAndInsert(int r3, int r4) {
            return new UnshuffledShuffleOrder(this.length + r4);
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public ShuffleOrder cloneAndRemove(int r3, int r4) {
            return new UnshuffledShuffleOrder((this.length - r4) + r3);
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getFirstIndex() {
            if (this.length <= 0) goto L6;
            return 0;
        L6:
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getLastIndex() {
            int r3 = this.length;
            if (r3 > 0) goto L5;
            return -1;
        L5:
            return r3 - 1;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getLength() {
            return this.length;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getNextIndex(int r3) {
            int r4 = r3 + 1;
            if (r4 >= this.length) goto L5;
            return r4;
        L5:
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getPreviousIndex(int r3) {
            int r4 = r3 - 1;
            if (r4 < 0) goto L5;
            return r4;
        L5:
            return -1;
        }
    }

    ShuffleOrder cloneAndClear();

    ShuffleOrder cloneAndInsert(int r3, int r4);

    default ShuffleOrder cloneAndMove(int r3, int r4, int r5) {
        return this;
    }

    ShuffleOrder cloneAndRemove(int r3, int r4);

    default ShuffleOrder cloneAndSet(int r3, int r4) {
        return cloneAndClear().cloneAndInsert(0, r3);
    }

    int getFirstIndex();

    int getLastIndex();

    int getLength();

    int getNextIndex(int r3);

    int getPreviousIndex(int r3);
}
