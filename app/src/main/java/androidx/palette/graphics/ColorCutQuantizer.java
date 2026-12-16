package androidx.palette.graphics;

import android.graphics.Color;
import android.util.TimingLogger;
import androidx.annotation.Nullable;
import androidx.core.graphics.ColorUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes2.dex */
final class ColorCutQuantizer {
    static final int COMPONENT_BLUE = -1;
    static final int COMPONENT_GREEN = -2;
    static final int COMPONENT_RED = -3;
    private static final String LOG_TAG = "ColorCutQuantizer";
    private static final boolean LOG_TIMINGS = false;
    private static final int QUANTIZE_WORD_MASK = 31;
    private static final int QUANTIZE_WORD_WIDTH = 5;
    private static final Comparator<Vbox> VBOX_COMPARATOR_VOLUME = null;
    final int[] mColors;
    final Palette.Filter[] mFilters;
    final int[] mHistogram;
    final List<Palette.Swatch> mQuantizedColors;
    private final float[] mTempHsl;

    @Nullable
    final TimingLogger mTimingLogger;

    private class Vbox {
        private int mLowerIndex;
        private int mMaxBlue;
        private int mMaxGreen;
        private int mMaxRed;
        private int mMinBlue;
        private int mMinGreen;
        private int mMinRed;
        private int mPopulation;
        private int mUpperIndex;
        final /* synthetic */ ColorCutQuantizer this$0;

        Vbox(ColorCutQuantizer r3, int r4, int r5) {
            this.this$0 = r3;
            this.mLowerIndex = r4;
            this.mUpperIndex = r5;
            fitBox();
        }

        final boolean canSplit() {
            if (getColorCount() <= 1) goto L5;
            return true;
        L5:
            return false;
        }

        final int findSplitPoint() {
            int r3 = getLongestColorDimension();
            ColorCutQuantizer r4 = this.this$0;
            int[] r5 = r4.mColors;
            int[] r6 = r4.mHistogram;
            ColorCutQuantizer.modifySignificantOctet(r5, r3, this.mLowerIndex, this.mUpperIndex);
            Arrays.sort(r5, this.mLowerIndex, this.mUpperIndex + 1);
            ColorCutQuantizer.modifySignificantOctet(r5, r3, this.mLowerIndex, this.mUpperIndex);
            int r7 = this.mPopulation / 2;
            int r8 = this.mLowerIndex;
            int r9 = 0;
        L3:
            int r10 = this.mUpperIndex;
            if (r8 > r10) goto L11;
            r9 = r9 + r6[r5[r8]];
            if (r9 >= r7) goto L8;
            r8 = r8 + 1;
            goto L3
        L8:
            return Math.min(r10 - 1, r8);
        L11:
            return this.mLowerIndex;
        }

        final void fitBox() {
            ColorCutQuantizer r3 = this.this$0;
            int[] r4 = r3.mColors;
            int[] r5 = r3.mHistogram;
            int r6 = this.mLowerIndex;
            int r7 = Integer.MAX_VALUE;
            int r8 = Integer.MIN_VALUE;
            int r9 = Integer.MIN_VALUE;
            int r10 = Integer.MIN_VALUE;
            int r11 = 0;
            int r12 = Integer.MAX_VALUE;
            int r13 = Integer.MAX_VALUE;
        L4:
            if (r6 > this.mUpperIndex) goto L19;
            int r14 = r4[r6];
            r11 = r11 + r5[r14];
            int r15 = ColorCutQuantizer.quantizedRed(r14);
            int r16 = ColorCutQuantizer.quantizedGreen(r14);
            int r17 = ColorCutQuantizer.quantizedBlue(r14);
            if (r15 <= r8) goto L8;
            r8 = r15;
        L8:
            if (r15 >= r7) goto L10;
            r7 = r15;
        L10:
            if (r16 <= r9) goto L12;
            r9 = r16;
        L12:
            if (r16 >= r12) goto L14;
            r12 = r16;
        L14:
            if (r17 <= r10) goto L16;
            r10 = r17;
        L16:
            if (r17 >= r13) goto L18;
            r13 = r17;
        L18:
            r6 = r6 + 1;
            goto L4
        L19:
            this.mMinRed = r7;
            this.mMaxRed = r8;
            this.mMinGreen = r12;
            this.mMaxGreen = r9;
            this.mMinBlue = r13;
            this.mMaxBlue = r10;
            this.mPopulation = r11;
        }

        final Palette.Swatch getAverageColor() {
            ColorCutQuantizer r3 = this.this$0;
            int[] r4 = r3.mColors;
            int[] r5 = r3.mHistogram;
            int r6 = this.mLowerIndex;
            int r7 = 0;
            int r8 = 0;
            int r9 = 0;
            int r10 = 0;
        L4:
            if (r6 > this.mUpperIndex) goto L6;
            int r11 = r4[r6];
            int r12 = r5[r11];
            r8 = r8 + r12;
            r7 = r7 + (ColorCutQuantizer.quantizedRed(r11) * r12);
            r9 = r9 + (ColorCutQuantizer.quantizedGreen(r11) * r12);
            r10 = r10 + (r12 * ColorCutQuantizer.quantizedBlue(r11));
            r6 = r6 + 1;
            goto L4
        L6:
            float r13 = r8;
            return new Palette.Swatch(ColorCutQuantizer.approximateToRgb888(Math.round(r7 / r13), Math.round(r9 / r13), Math.round(r10 / r13)), r8);
        }

        final int getColorCount() {
            return (this.mUpperIndex + 1) - this.mLowerIndex;
        }

        final int getLongestColorDimension() {
            int r3 = this.mMaxRed - this.mMinRed;
            int r4 = this.mMaxGreen - this.mMinGreen;
            int r5 = this.mMaxBlue - this.mMinBlue;
            if (r3 < r4) goto L7;
            if (r3 < r5) goto L7;
            return -3;
        L7:
            if (r4 < r3) goto L11;
            if (r4 < r5) goto L13;
            return -2;
        L13:
            return -1;
        L11:
            return -1;
        }

        final int getVolume() {
            return (((this.mMaxRed - this.mMinRed) + 1) * ((this.mMaxGreen - this.mMinGreen) + 1)) * ((this.mMaxBlue - this.mMinBlue) + 1);
        }

        final Vbox splitBox() {
            if (canSplit() == false) goto L7;
            int r3 = findSplitPoint();
            Vbox r4 = new Vbox(this.this$0, r3 + 1, this.mUpperIndex);
            this.mUpperIndex = r3;
            fitBox();
            return r4;
        L7:
            throw new IllegalStateException("Can not split a box with only 1 color");
        }
    }

    static {
        VBOX_COMPARATOR_VOLUME = new AnonymousClass1();
    }

    ColorCutQuantizer(int[] r7, int r8, Palette.Filter[] r9) {
        this.mTempHsl = new float[3];
        this.mTimingLogger = null;
        this.mFilters = r9;
        int[] r3 = new int[32768];
        this.mHistogram = r3;
        int r4 = 0;
        int r5 = 0;
    L4:
        if (r5 >= r7.length) goto L6;
        int r6 = quantizeFromRgb888(r7[r5]);
        r7[r5] = r6;
        r3[r6] = r3[r6] + 1;
        r5 = r5 + 1;
        goto L4
    L6:
        int r10 = 0;
        int r11 = 0;
    L7:
        if (r10 >= 32768) goto L17;
        if (r3[r10] <= 0) goto L14;
        if (shouldIgnoreColor(r10) == false) goto L14;
        r3[r10] = 0;
    L14:
        if (r3[r10] <= 0) goto L16;
        r11 = r11 + 1;
    L16:
        r10 = r10 + 1;
        goto L7
    L17:
        int[] r12 = new int[r11];
        this.mColors = r12;
        int r13 = 0;
        int r14 = 0;
    L18:
        if (r13 >= 32768) goto L23;
        if (r3[r13] <= 0) goto L22;
        r12[r14] = r13;
        r14 = r14 + 1;
    L22:
        r13 = r13 + 1;
        goto L18
    L23:
        if (r11 > r8) goto L28;
        this.mQuantizedColors = new ArrayList();
    L25:
        if (r4 >= r11) goto L27;
        int r15 = r12[r4];
        this.mQuantizedColors.add(new Palette.Swatch(approximateToRgb888(r15), r3[r15]));
        r4 = r4 + 1;
        goto L25
    L27:
        return;
    L28:
        this.mQuantizedColors = quantizePixels(r8);
    }

    static int approximateToRgb888(int r3, int r4, int r5) {
        return Color.rgb(modifyWordWidth(r3, 5, 8), modifyWordWidth(r4, 5, 8), modifyWordWidth(r5, 5, 8));
    }

    private List<Palette.Swatch> generateAverageColors(Collection<Vbox> r4) {
        ArrayList r3 = new ArrayList(r4.size());
        Iterator<Vbox> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        Palette.Swatch r6 = r5.next().getAverageColor();
        if (shouldIgnoreColor(r6) == true) goto L4;
        r3.add(r6);
        goto L4
    L8:
        return r3;
    }

    static void modifySignificantOctet(int[] r3, int r4, int r5, int r6) {
        if (r4 != (-2)) goto L5;
    L9:
        if (r5 > r6) goto L15;
        int r7 = r3[r5];
        int r8 = (quantizedGreen(r7) << 10) | (quantizedRed(r7) << 5);
        r3[r5] = quantizedBlue(r7) | r8;
        r5 = r5 + 1;
        goto L9
    L15:
        return;
    L5:
        if (r4 != (-1)) goto L11;
    L7:
        if (r5 > r6) goto L14;
        int r9 = r3[r5];
        int r10 = (quantizedBlue(r9) << 10) | (quantizedGreen(r9) << 5);
        r3[r5] = quantizedRed(r9) | r10;
        r5 = r5 + 1;
        goto L7
    L14:
        return;
    }

    private static int modifyWordWidth(int r3, int r4, int r5) {
        if (r5 <= r4) goto L4;
        int r6 = r3 << (r5 - r4);
    L6:
        return r6 & ((1 << r5) - 1);
    L4:
        r6 = r3 >> (r4 - r5);
        goto L6
    }

    private static int quantizeFromRgb888(int r4) {
        int r3 = modifyWordWidth(Color.red(r4), 8, 5);
        int r5 = modifyWordWidth(Color.green(r4), 8, 5);
        return modifyWordWidth(Color.blue(r4), 8, 5) | ((r3 << 10) | (r5 << 5));
    }

    private List<Palette.Swatch> quantizePixels(int r5) {
        PriorityQueue<Vbox> r3 = new PriorityQueue(r5, VBOX_COMPARATOR_VOLUME);
        r3.offer(new Vbox(this, 0, this.mColors.length - 1));
        splitBoxes(r3, r5);
        return generateAverageColors(r3);
    }

    static int quantizedBlue(int r3) {
        return r3 & 31;
    }

    static int quantizedGreen(int r3) {
        return (r3 >> 5) & 31;
    }

    static int quantizedRed(int r3) {
        return (r3 >> 10) & 31;
    }

    private boolean shouldIgnoreColor(int r3) {
        int r4 = approximateToRgb888(r3);
        ColorUtils.colorToHSL(r4, this.mTempHsl);
        return shouldIgnoreColor(r4, this.mTempHsl);
    }

    private void splitBoxes(PriorityQueue<Vbox> r3, int r4) {
    L3:
        if (r3.size() >= r4) goto L9;
        Vbox r5 = r3.poll();
        if (r5 == null) goto L13;
        if (r5.canSplit() == false) goto L14;
        r3.offer(r5.splitBox());
        r3.offer(r5);
        goto L3
    L14:
        return;
    L13:
        return;
    }

    List<Palette.Swatch> getQuantizedColors() {
        return this.mQuantizedColors;
    }

    private boolean shouldIgnoreColor(Palette.Swatch r3) {
        return shouldIgnoreColor(r3.getRgb(), r3.getHsl());
    }

    private static int approximateToRgb888(int r3) {
        return approximateToRgb888(quantizedRed(r3), quantizedGreen(r3), quantizedBlue(r3));
    }

    private boolean shouldIgnoreColor(int r5, float[] r6) {
        Palette.Filter[] r3 = this.mFilters;
        if (r3 != null) goto L5;
    L13:
        return false;
    L5:
        if (r3.length <= 0) goto L13;
        int r4 = r3.length;
        int r7 = 0;
    L7:
        if (r7 >= r4) goto L13;
        if (this.mFilters[r7].isAllowed(r5, r6) == false) goto L10;
        r7 = r7 + 1;
        goto L7
    L10:
        return true;
    }
}
