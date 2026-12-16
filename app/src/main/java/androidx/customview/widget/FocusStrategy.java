package androidx.customview.widget;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
class FocusStrategy {

    public interface BoundsAdapter<T> {
        void obtainBounds(T r3, Rect r4);
    }

    public interface CollectionAdapter<T, V> {
        V get(T r3, int r4);

        int size(T r3);
    }

    private static class SequentialComparator<T> implements Comparator<T> {
        private final BoundsAdapter<T> mAdapter;
        private final boolean mIsLayoutRtl;
        private final Rect mTemp1;
        private final Rect mTemp2;

        SequentialComparator(boolean r3, BoundsAdapter<T> r4) {
            this.mTemp1 = new Rect();
            this.mTemp2 = new Rect();
            this.mIsLayoutRtl = r3;
            this.mAdapter = r4;
        }

        @Override // java.util.Comparator
        public int compare(T r5, T r6) {
            Rect r3 = this.mTemp1;
            Rect r4 = this.mTemp2;
            this.mAdapter.obtainBounds(r5, r3);
            this.mAdapter.obtainBounds(r6, r4);
            int r7 = r3.top;
            int r8 = r4.top;
            if (r7 >= r8) goto L6;
            return -1;
        L6:
            if (r7 <= r8) goto L8;
            return 1;
        L8:
            int r9 = r3.left;
            int r10 = r4.left;
            if (r9 < r10) goto L11;
            if (r9 > r10) goto L16;
            int r11 = r3.bottom;
            int r12 = r4.bottom;
            if (r11 >= r12) goto L22;
            return -1;
        L22:
            if (r11 <= r12) goto L24;
            return 1;
        L24:
            int r13 = r3.right;
            int r14 = r4.right;
            if (r13 < r14) goto L27;
            if (r13 > r14) goto L32;
            return 0;
        L32:
            if (this.mIsLayoutRtl == false) goto L34;
            return -1;
        L34:
            return 1;
        L27:
            if (this.mIsLayoutRtl == false) goto L29;
            return 1;
        L29:
            return -1;
        L16:
            if (this.mIsLayoutRtl == false) goto L18;
            return -1;
        L18:
            return 1;
        L11:
            if (this.mIsLayoutRtl == false) goto L13;
            return 1;
        L13:
            return -1;
        }
    }

    private FocusStrategy() {
    }

    private static boolean beamBeats(int r3, @NonNull Rect r4, @NonNull Rect r5, @NonNull Rect r6) {
        boolean r7 = beamsOverlap(r3, r4, r5);
        if (beamsOverlap(r3, r4, r6) == true) goto L19;
        if (r7 == false) goto L19;
        if (isToDirectionOf(r3, r4, r6) == true) goto L10;
        return true;
    L10:
        if (r3 != 17) goto L12;
    L18:
        return true;
    L12:
        if (r3 == 66) goto L18;
        if (majorAxisDistance(r3, r4, r5) >= majorAxisDistanceToFarEdge(r3, r4, r6)) goto L17;
        return true;
    L17:
        return false;
    L19:
        return false;
    }

    private static boolean beamsOverlap(int r3, @NonNull Rect r4, @NonNull Rect r5) {
        if (r3 == 17) goto L20;
        if (r3 == 33) goto L14;
        if (r3 == 66) goto L20;
        if (r3 == 130) goto L14;
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    L14:
        if (r5.right >= r4.left) goto L16;
    L18:
        return false;
    L16:
        if (r5.left > r4.right) goto L18;
        return true;
    L20:
        if (r5.bottom >= r4.top) goto L22;
    L24:
        return false;
    L22:
        if (r5.top > r4.bottom) goto L24;
        return true;
    }

    public static <L, T> T findNextFocusInAbsoluteDirection(@NonNull L r7, @NonNull CollectionAdapter<L, T> r8, @NonNull BoundsAdapter<T> r9, @Nullable T r10, @NonNull Rect r11, int r12) {
        Rect r3 = new Rect(r11);
        int r4 = 0;
        if (r12 != 17) goto L5;
        r3.offset(r11.width() + 1, 0);
    L16:
        int r5 = r8.size(r7);
        Rect r6 = new Rect();
        T r13 = null;
    L17:
        if (r4 >= r5) goto L25;
        T r14 = r8.get(r7, r4);
        if (r14 == r10) goto L24;
        r9.obtainBounds(r14, r6);
        if (isBetterCandidate(r12, r11, r6, r3) == false) goto L24;
        r3.set(r6);
        r13 = r14;
    L24:
        r4 = r4 + 1;
        goto L17
    L25:
        return r13;
    L5:
        if (r12 != 33) goto L7;
        r3.offset(0, r11.height() + 1);
        goto L16
    L7:
        if (r12 != 66) goto L9;
        r3.offset(-(r11.width() + 1), 0);
        goto L16
    L9:
        if (r12 != 130) goto L12;
        r3.offset(0, -(r11.height() + 1));
        goto L16
    L12:
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    }

    public static <L, T> T findNextFocusInRelativeDirection(@NonNull L r4, @NonNull CollectionAdapter<L, T> r5, @NonNull BoundsAdapter<T> r6, @Nullable T r7, int r8, boolean r9, boolean r10) {
        int r3 = r5.size(r4);
        ArrayList r11 = new ArrayList(r3);
        int r12 = 0;
    L3:
        if (r12 >= r3) goto L5;
        r11.add(r5.get(r4, r12));
        r12 = r12 + 1;
        goto L3
    L5:
        Collections.sort(r11, new SequentialComparator(r9, r6));
        if (r8 == 1) goto L14;
        if (r8 != 2) goto L12;
        return (T) getNextFocusable(r7, r11, r10);
    L12:
        throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
    L14:
        return (T) getPreviousFocusable(r7, r11, r10);
    }

    private static <T> T getNextFocusable(T r3, ArrayList<T> r4, boolean r5) {
        int r6 = r4.size();
        if (r3 != null) goto L5;
        int r7 = -1;
    L6:
        int r8 = r7 + 1;
        if (r8 < r6) goto L9;
        if (r5 == false) goto L14;
        if (r6 > 0) goto L13;
        return null;
    L13:
        return r4.get(0);
    L14:
        return null;
    L9:
        return r4.get(r8);
    L5:
        r7 = r4.lastIndexOf(r3);
        goto L6
    }

    private static <T> T getPreviousFocusable(T r3, ArrayList<T> r4, boolean r5) {
        int r6 = r4.size();
        if (r3 != null) goto L5;
        int r7 = r6;
    L6:
        int r8 = r7 - 1;
        if (r8 >= 0) goto L9;
        if (r5 == false) goto L14;
        if (r6 > 0) goto L13;
        return null;
    L13:
        return r4.get(r6 - 1);
    L14:
        return null;
    L9:
        return r4.get(r8);
    L5:
        r7 = r4.indexOf(r3);
        goto L6
    }

    private static int getWeightedDistanceFor(int r3, int r4) {
        return ((r3 * 13) * r3) + (r4 * r4);
    }

    private static boolean isBetterCandidate(int r3, @NonNull Rect r4, @NonNull Rect r5, @NonNull Rect r6) {
        if (isCandidate(r4, r5, r3) == true) goto L6;
        return false;
    L6:
        if (isCandidate(r4, r6, r3) == true) goto L9;
        return true;
    L9:
        if (beamBeats(r3, r4, r5, r6) == false) goto L12;
        return true;
    L12:
        if (beamBeats(r3, r4, r6, r5) == false) goto L15;
        return false;
    L15:
        if (getWeightedDistanceFor(majorAxisDistance(r3, r4, r5), minorAxisDistance(r3, r4, r5)) >= getWeightedDistanceFor(majorAxisDistance(r3, r4, r6), minorAxisDistance(r3, r4, r6))) goto L17;
        return true;
    L17:
        return false;
    }

    private static boolean isCandidate(@NonNull Rect r3, @NonNull Rect r4, int r5) {
        if (r5 != 17) goto L5;
        int r6 = r3.right;
        int r7 = r4.right;
        if (r6 > r7) goto L41;
        if (r3.left >= r7) goto L41;
    L43:
        return false;
    L41:
        if (r3.left <= r4.left) goto L43;
        return true;
    L5:
        if (r5 != 33) goto L7;
        int r8 = r3.bottom;
        int r9 = r4.bottom;
        if (r8 > r9) goto L33;
        if (r3.top >= r9) goto L33;
    L35:
        return false;
    L33:
        if (r3.top <= r4.top) goto L35;
        return true;
    L7:
        if (r5 != 66) goto L9;
        int r10 = r3.left;
        int r11 = r4.left;
        if (r10 < r11) goto L25;
        if (r3.right <= r11) goto L25;
    L27:
        return false;
    L25:
        if (r3.right >= r4.right) goto L27;
        return true;
    L9:
        if (r5 != 130) goto L19;
        int r12 = r3.top;
        int r13 = r4.top;
        if (r12 < r13) goto L15;
        if (r3.bottom <= r13) goto L15;
    L17:
        return false;
    L15:
        if (r3.bottom >= r4.bottom) goto L17;
        return true;
    L19:
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    }

    private static boolean isToDirectionOf(int r3, @NonNull Rect r4, @NonNull Rect r5) {
        if (r3 == 17) goto L25;
        if (r3 == 33) goto L21;
        if (r3 == 66) goto L17;
        if (r3 != 130) goto L15;
        if (r4.bottom > r5.top) goto L13;
        return true;
    L13:
        return false;
    L15:
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    L17:
        if (r4.right > r5.left) goto L19;
        return true;
    L19:
        return false;
    L21:
        if (r4.top < r5.bottom) goto L23;
        return true;
    L23:
        return false;
    L25:
        if (r4.left < r5.right) goto L27;
        return true;
    L27:
        return false;
    }

    private static int majorAxisDistance(int r3, @NonNull Rect r4, @NonNull Rect r5) {
        return Math.max(0, majorAxisDistanceRaw(r3, r4, r5));
    }

    private static int majorAxisDistanceRaw(int r3, @NonNull Rect r4, @NonNull Rect r5) {
        if (r3 != 17) goto L5;
        int r6 = r4.left;
        int r7 = r5.right;
    L12:
        return r6 - r7;
    L5:
        if (r3 != 33) goto L7;
        r6 = r4.top;
        r7 = r5.bottom;
        goto L12
    L7:
        if (r3 != 66) goto L9;
        r6 = r5.left;
        r7 = r4.right;
        goto L12
    L9:
        if (r3 != 130) goto L14;
        r6 = r5.top;
        r7 = r4.bottom;
        goto L12
    L14:
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    }

    private static int majorAxisDistanceToFarEdge(int r3, @NonNull Rect r4, @NonNull Rect r5) {
        return Math.max(1, majorAxisDistanceToFarEdgeRaw(r3, r4, r5));
    }

    private static int majorAxisDistanceToFarEdgeRaw(int r3, @NonNull Rect r4, @NonNull Rect r5) {
        if (r3 != 17) goto L5;
        int r6 = r4.left;
        int r7 = r5.left;
    L12:
        return r6 - r7;
    L5:
        if (r3 != 33) goto L7;
        r6 = r4.top;
        r7 = r5.top;
        goto L12
    L7:
        if (r3 != 66) goto L9;
        r6 = r5.right;
        r7 = r4.right;
        goto L12
    L9:
        if (r3 != 130) goto L14;
        r6 = r5.bottom;
        r7 = r4.bottom;
        goto L12
    L14:
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    }

    private static int minorAxisDistance(int r3, @NonNull Rect r4, @NonNull Rect r5) {
        if (r3 == 17) goto L16;
        if (r3 == 33) goto L14;
        if (r3 == 66) goto L16;
        if (r3 == 130) goto L14;
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    L14:
        return Math.abs((r4.left + (r4.width() / 2)) - (r5.left + (r5.width() / 2)));
    L16:
        return Math.abs((r4.top + (r4.height() / 2)) - (r5.top + (r5.height() / 2)));
    }
}
