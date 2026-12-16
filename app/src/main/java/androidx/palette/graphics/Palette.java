package androidx.palette.graphics;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.util.SparseBooleanArray;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.collection.ArrayMap;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class Palette {
    static final int DEFAULT_CALCULATE_NUMBER_COLORS = 16;
    static final Filter DEFAULT_FILTER = null;
    static final int DEFAULT_RESIZE_BITMAP_AREA = 12544;
    static final String LOG_TAG = "Palette";
    static final boolean LOG_TIMINGS = false;
    static final float MIN_CONTRAST_BODY_TEXT = 4.5f;
    static final float MIN_CONTRAST_TITLE_TEXT = 3.0f;

    @Nullable
    private final Swatch mDominantSwatch;
    private final Map<Target, Swatch> mSelectedSwatches;
    private final List<Swatch> mSwatches;
    private final List<Target> mTargets;
    private final SparseBooleanArray mUsedColors;

    public static final class Builder {

        @Nullable
        private final Bitmap mBitmap;
        private final List<Filter> mFilters;
        private int mMaxColors;

        @Nullable
        private Rect mRegion;
        private int mResizeArea;
        private int mResizeMaxDimension;

        @Nullable
        private final List<Swatch> mSwatches;
        private final List<Target> mTargets;

        public Builder(@NonNull Bitmap r4) {
            ArrayList r3 = new ArrayList();
            this.mTargets = r3;
            this.mMaxColors = 16;
            this.mResizeArea = Palette.DEFAULT_RESIZE_BITMAP_AREA;
            this.mResizeMaxDimension = -1;
            ArrayList r5 = new ArrayList();
            this.mFilters = r5;
            if (r4 == null) goto L9;
            if (r4.isRecycled() == true) goto L9;
            r5.add(Palette.DEFAULT_FILTER);
            this.mBitmap = r4;
            this.mSwatches = null;
            r3.add(Target.LIGHT_VIBRANT);
            r3.add(Target.VIBRANT);
            r3.add(Target.DARK_VIBRANT);
            r3.add(Target.LIGHT_MUTED);
            r3.add(Target.MUTED);
            r3.add(Target.DARK_MUTED);
            return;
        L9:
            throw new IllegalArgumentException("Bitmap is not valid");
        }

        private int[] getPixelsFromBitmap(Bitmap r9) {
            int r3 = r9.getWidth();
            int r7 = r9.getHeight();
            int[] r4 = new int[r3 * r7];
            r9.getPixels(r4, 0, r3, 0, 0, r3, r7);
            Rect r10 = this.mRegion;
            if (r10 != null) goto L5;
            return r4;
        L5:
            int r11 = r10.width();
            int r5 = this.mRegion.height();
            int[] r6 = new int[r11 * r5];
            int r8 = 0;
        L6:
            if (r8 >= r5) goto L8;
            Rect r12 = this.mRegion;
            System.arraycopy(r4, ((r12.top + r8) * r3) + r12.left, r6, r8 * r11, r11);
            r8 = r8 + 1;
            goto L6
        L8:
            return r6;
        }

        private Bitmap scaleBitmapDown(Bitmap r6) {
            double r3 = -1.0d;
            if (this.mResizeArea <= 0) goto L8;
            int r4 = r6.getWidth() * r6.getHeight();
            int r5 = this.mResizeArea;
            if (r4 <= r5) goto L13;
            r3 = Math.sqrt(((double) r5) / ((double) r4));
        L13:
            if (r3 > 0.0d) goto L16;
            return r6;
        L16:
            return Bitmap.createScaledBitmap(r6, (int) Math.ceil(((double) r6.getWidth()) * r3), (int) Math.ceil(((double) r6.getHeight()) * r3), false);
        L8:
            if (this.mResizeMaxDimension <= 0) goto L13;
            int r7 = Math.max(r6.getWidth(), r6.getHeight());
            int r8 = this.mResizeMaxDimension;
            if (r7 <= r8) goto L13;
            r3 = ((double) r8) / ((double) r7);
            goto L13
        }

        @NonNull
        public Builder addFilter(Filter r3) {
            if (r3 == null) goto L4;
            this.mFilters.add(r3);
        L4:
            return this;
        }

        @NonNull
        public Builder addTarget(@NonNull Target r3) {
            if (this.mTargets.contains(r3) == true) goto L5;
            this.mTargets.add(r3);
        L5:
            return this;
        }

        @NonNull
        public Builder clearFilters() {
            this.mFilters.clear();
            return this;
        }

        @NonNull
        public Builder clearRegion() {
            this.mRegion = null;
            return this;
        }

        @NonNull
        public Builder clearTargets() {
            List<Target> r3 = this.mTargets;
            if (r3 == null) goto L5;
            r3.clear();
        L5:
            return this;
        }

        @NonNull
        public Palette generate() {
            Bitmap r3 = this.mBitmap;
            if (r3 == null) goto L16;
            Bitmap r4 = scaleBitmapDown(r3);
            Rect r5 = this.mRegion;
            if (r4 == this.mBitmap) goto L8;
            if (r5 == null) goto L8;
            double r6 = ((double) r4.getWidth()) / ((double) this.mBitmap.getWidth());
            r5.left = (int) Math.floor(((double) r5.left) * r6);
            r5.top = (int) Math.floor(((double) r5.top) * r6);
            r5.right = Math.min((int) Math.ceil(((double) r5.right) * r6), r4.getWidth());
            r5.bottom = Math.min((int) Math.ceil(((double) r5.bottom) * r6), r4.getHeight());
        L8:
            int[] r7 = getPixelsFromBitmap(r4);
            int r8 = this.mMaxColors;
            if (this.mFilters.isEmpty() == false) goto L11;
            Filter[] r9 = null;
        L12:
            ColorCutQuantizer r10 = new ColorCutQuantizer(r7, r8, r9);
            if (r4 == this.mBitmap) goto L15;
            r4.recycle();
        L15:
            List<Swatch> r11 = r10.getQuantizedColors();
        L18:
            Palette r12 = new Palette(r11, this.mTargets);
            r12.generate();
            return r12;
        L11:
            List<Filter> r13 = this.mFilters;
            r9 = (Filter[]) r13.toArray(new Filter[r13.size()]);
            goto L12
        L16:
            r11 = this.mSwatches;
            if (r11 != null) goto L18;
            throw new AssertionError();
        }

        @NonNull
        public Builder maximumColorCount(int r3) {
            this.mMaxColors = r3;
            return this;
        }

        @NonNull
        public Builder resizeBitmapArea(int r3) {
            this.mResizeArea = r3;
            this.mResizeMaxDimension = -1;
            return this;
        }

        @NonNull
        @Deprecated
        public Builder resizeBitmapSize(int r3) {
            this.mResizeMaxDimension = r3;
            this.mResizeArea = -1;
            return this;
        }

        @NonNull
        public Builder setRegion(@Px int r5, @Px int r6, @Px int r7, @Px int r8) {
            if (this.mBitmap != null) goto L5;
        L12:
            return this;
        L5:
            if (this.mRegion != null) goto L7;
            this.mRegion = new Rect();
        L7:
            this.mRegion.set(0, 0, this.mBitmap.getWidth(), this.mBitmap.getHeight());
            if (this.mRegion.intersect(r5, r6, r7, r8) == true) goto L12;
            throw new IllegalArgumentException("The given region must intersect with the Bitmap's dimensions.");
        }

        public Builder(@NonNull List<Swatch> r3) {
            this.mTargets = new ArrayList();
            this.mMaxColors = 16;
            this.mResizeArea = Palette.DEFAULT_RESIZE_BITMAP_AREA;
            this.mResizeMaxDimension = -1;
            ArrayList r4 = new ArrayList();
            this.mFilters = r4;
            if (r3 == null) goto L9;
            if (r3.isEmpty() == true) goto L9;
            r4.add(Palette.DEFAULT_FILTER);
            this.mSwatches = r3;
            this.mBitmap = null;
            return;
        L9:
            throw new IllegalArgumentException("List of Swatches is not valid");
        }

        @NonNull
        public AsyncTask<Bitmap, Void, Palette> generate(@NonNull final PaletteAsyncListener r3) {
            if (r3 == null) goto L6;
            return new AnonymousClass1(this, r3).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Bitmap[]{this.mBitmap});
        L6:
            throw new IllegalArgumentException("listener can not be null");
        }
    }

    public interface Filter {
        boolean isAllowed(@ColorInt int r3, @NonNull float[] r4);
    }

    public interface PaletteAsyncListener {
        void onGenerated(@Nullable Palette r3);
    }

    public static final class Swatch {
        private final int mBlue;
        private int mBodyTextColor;
        private boolean mGeneratedTextColors;
        private final int mGreen;

        @Nullable
        private float[] mHsl;
        private final int mPopulation;
        private final int mRed;
        private final int mRgb;
        private int mTitleTextColor;

        public Swatch(@ColorInt int r3, int r4) {
            this.mRed = Color.red(r3);
            this.mGreen = Color.green(r3);
            this.mBlue = Color.blue(r3);
            this.mRgb = r3;
            this.mPopulation = r4;
        }

        private void ensureTextColorsGenerated() {
            if (this.mGeneratedTextColors == true) goto L23;
            int r3 = ColorUtils.calculateMinimumAlpha(-1, this.mRgb, Palette.MIN_CONTRAST_BODY_TEXT);
            int r4 = ColorUtils.calculateMinimumAlpha(-1, this.mRgb, Palette.MIN_CONTRAST_TITLE_TEXT);
            if (r3 == (-1)) goto L9;
            if (r4 == (-1)) goto L9;
            this.mBodyTextColor = ColorUtils.setAlphaComponent(-1, r3);
            this.mTitleTextColor = ColorUtils.setAlphaComponent(-1, r4);
            this.mGeneratedTextColors = true;
            return;
        L9:
            int r5 = ColorUtils.calculateMinimumAlpha(ViewCompat.MEASURED_STATE_MASK, this.mRgb, Palette.MIN_CONTRAST_BODY_TEXT);
            int r6 = ColorUtils.calculateMinimumAlpha(ViewCompat.MEASURED_STATE_MASK, this.mRgb, Palette.MIN_CONTRAST_TITLE_TEXT);
            if (r5 == (-1)) goto L14;
            if (r6 == (-1)) goto L14;
            this.mBodyTextColor = ColorUtils.setAlphaComponent(ViewCompat.MEASURED_STATE_MASK, r5);
            this.mTitleTextColor = ColorUtils.setAlphaComponent(ViewCompat.MEASURED_STATE_MASK, r6);
            this.mGeneratedTextColors = true;
            return;
        L14:
            if (r3 == (-1)) goto L16;
            int r7 = ColorUtils.setAlphaComponent(-1, r3);
        L17:
            this.mBodyTextColor = r7;
            if (r4 == (-1)) goto L20;
            int r8 = ColorUtils.setAlphaComponent(-1, r4);
        L21:
            this.mTitleTextColor = r8;
            this.mGeneratedTextColors = true;
            return;
        L20:
            r8 = ColorUtils.setAlphaComponent(ViewCompat.MEASURED_STATE_MASK, r6);
            goto L21
        L16:
            r7 = ColorUtils.setAlphaComponent(ViewCompat.MEASURED_STATE_MASK, r5);
            goto L17
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if (r5 != null) goto L8;
        L15:
            return false;
        L8:
            if (Swatch.class != r5.getClass()) goto L15;
            Swatch r6 = (Swatch) r5;
            if (this.mPopulation != r6.mPopulation) goto L15;
            if (this.mRgb != r6.mRgb) goto L15;
            return true;
        }

        @ColorInt
        public int getBodyTextColor() {
            ensureTextColorsGenerated();
            return this.mBodyTextColor;
        }

        @NonNull
        public float[] getHsl() {
            if (this.mHsl != null) goto L5;
            this.mHsl = new float[3];
        L5:
            ColorUtils.RGBToHSL(this.mRed, this.mGreen, this.mBlue, this.mHsl);
            return this.mHsl;
        }

        public int getPopulation() {
            return this.mPopulation;
        }

        @ColorInt
        public int getRgb() {
            return this.mRgb;
        }

        @ColorInt
        public int getTitleTextColor() {
            ensureTextColorsGenerated();
            return this.mTitleTextColor;
        }

        public int hashCode() {
            return (this.mRgb * 31) + this.mPopulation;
        }

        public String toString() {
            return Swatch.class.getSimpleName() + " [RGB: #" + Integer.toHexString(getRgb()) + "] [HSL: " + Arrays.toString(getHsl()) + "] [Population: " + this.mPopulation + "] [Title Text: #" + Integer.toHexString(getTitleTextColor()) + "] [Body Text: #" + Integer.toHexString(getBodyTextColor()) + ']';
        }

        Swatch(int r3, int r4, int r5, int r6) {
            this.mRed = r3;
            this.mGreen = r4;
            this.mBlue = r5;
            this.mRgb = Color.rgb(r3, r4, r5);
            this.mPopulation = r6;
        }

        Swatch(float[] r3, int r4) {
            this(ColorUtils.HSLToColor(r3), r4);
            this.mHsl = r3;
        }
    }

    static {
        DEFAULT_FILTER = new AnonymousClass1();
    }

    Palette(List<Swatch> r3, List<Target> r4) {
        this.mSwatches = r3;
        this.mTargets = r4;
        this.mUsedColors = new SparseBooleanArray();
        this.mSelectedSwatches = new ArrayMap();
        this.mDominantSwatch = findDominantSwatch();
    }

    @Nullable
    private Swatch findDominantSwatch() {
        int r3 = this.mSwatches.size();
        int r4 = Integer.MIN_VALUE;
        Swatch r5 = null;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L8;
        Swatch r7 = this.mSwatches.get(r6);
        if (r7.getPopulation() <= r4) goto L7;
        r4 = r7.getPopulation();
        r5 = r7;
    L7:
        r6 = r6 + 1;
        goto L3
    L8:
        return r5;
    }

    @NonNull
    public static Builder from(@NonNull Bitmap r3) {
        return new Builder(r3);
    }

    @Deprecated
    public static Palette generate(Bitmap r3) {
        return from(r3).generate();
    }

    @Deprecated
    public static AsyncTask<Bitmap, Void, Palette> generateAsync(Bitmap r3, PaletteAsyncListener r4) {
        return from(r3).generate(r4);
    }

    private float generateScore(Swatch r8, Target r9) {
        float[] r3 = r8.getHsl();
        Swatch r4 = this.mDominantSwatch;
        if (r4 == null) goto L5;
        int r5 = r4.getPopulation();
    L6:
        float r6 = 0.0f;
        if (r9.getSaturationWeight() <= 0.0f) goto L9;
        float r7 = r9.getSaturationWeight() * (1.0f - Math.abs(r3[1] - r9.getTargetSaturation()));
    L11:
        if (r9.getLightnessWeight() <= 0.0f) goto L13;
        float r10 = r9.getLightnessWeight() * (1.0f - Math.abs(r3[2] - r9.getTargetLightness()));
    L15:
        if (r9.getPopulationWeight() <= 0.0f) goto L18;
        r6 = r9.getPopulationWeight() * (r8.getPopulation() / r5);
    L18:
        return (r7 + r10) + r6;
    L13:
        r10 = 0.0f;
        goto L15
    L9:
        r7 = 0.0f;
        goto L11
    L5:
        r5 = 1;
        goto L6
    }

    @Nullable
    private Swatch generateScoredTarget(Target r4) {
        Swatch r3 = getMaxScoredSwatchForTarget(r4);
        if (r3 != null) goto L5;
    L7:
        return r3;
    L5:
        if (r4.isExclusive() == false) goto L7;
        this.mUsedColors.append(r3.getRgb(), true);
        goto L7
    }

    @Nullable
    private Swatch getMaxScoredSwatchForTarget(Target r8) {
        int r3 = this.mSwatches.size();
        float r4 = 0.0f;
        Swatch r5 = null;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L12;
        Swatch r7 = this.mSwatches.get(r6);
        if (shouldBeScoredForTarget(r7, r8) == false) goto L11;
        float r9 = generateScore(r7, r8);
        if (r5 != null) goto L9;
    L10:
        r5 = r7;
        r4 = r9;
        goto L11
    L9:
        if (r9 > r4) goto L10;
    L11:
        r6 = r6 + 1;
        goto L3
    L12:
        return r5;
    }

    private boolean shouldBeScoredForTarget(Swatch r6, Target r7) {
        float[] r3 = r6.getHsl();
        if (r3[1] >= r7.getMinimumSaturation()) goto L5;
        return false;
    L5:
        if (r3[1] <= r7.getMaximumSaturation()) goto L7;
        return false;
    L7:
        if (r3[2] >= r7.getMinimumLightness()) goto L9;
        return false;
    L9:
        if (r3[2] <= r7.getMaximumLightness()) goto L11;
        return false;
    L11:
        if (this.mUsedColors.get(r6.getRgb()) == true) goto L18;
        return true;
    L18:
        return false;
    }

    @ColorInt
    public int getColorForTarget(@NonNull Target r3, @ColorInt int r4) {
        Swatch r5 = getSwatchForTarget(r3);
        if (r5 != null) goto L5;
        return r4;
    L5:
        return r5.getRgb();
    }

    @ColorInt
    public int getDarkMutedColor(@ColorInt int r3) {
        return getColorForTarget(Target.DARK_MUTED, r3);
    }

    @Nullable
    public Swatch getDarkMutedSwatch() {
        return getSwatchForTarget(Target.DARK_MUTED);
    }

    @ColorInt
    public int getDarkVibrantColor(@ColorInt int r3) {
        return getColorForTarget(Target.DARK_VIBRANT, r3);
    }

    @Nullable
    public Swatch getDarkVibrantSwatch() {
        return getSwatchForTarget(Target.DARK_VIBRANT);
    }

    @ColorInt
    public int getDominantColor(@ColorInt int r3) {
        Swatch r4 = this.mDominantSwatch;
        if (r4 != null) goto L5;
        return r3;
    L5:
        return r4.getRgb();
    }

    @Nullable
    public Swatch getDominantSwatch() {
        return this.mDominantSwatch;
    }

    @ColorInt
    public int getLightMutedColor(@ColorInt int r3) {
        return getColorForTarget(Target.LIGHT_MUTED, r3);
    }

    @Nullable
    public Swatch getLightMutedSwatch() {
        return getSwatchForTarget(Target.LIGHT_MUTED);
    }

    @ColorInt
    public int getLightVibrantColor(@ColorInt int r3) {
        return getColorForTarget(Target.LIGHT_VIBRANT, r3);
    }

    @Nullable
    public Swatch getLightVibrantSwatch() {
        return getSwatchForTarget(Target.LIGHT_VIBRANT);
    }

    @ColorInt
    public int getMutedColor(@ColorInt int r3) {
        return getColorForTarget(Target.MUTED, r3);
    }

    @Nullable
    public Swatch getMutedSwatch() {
        return getSwatchForTarget(Target.MUTED);
    }

    @Nullable
    public Swatch getSwatchForTarget(@NonNull Target r3) {
        return this.mSelectedSwatches.get(r3);
    }

    @NonNull
    public List<Swatch> getSwatches() {
        return Collections.unmodifiableList(this.mSwatches);
    }

    @NonNull
    public List<Target> getTargets() {
        return Collections.unmodifiableList(this.mTargets);
    }

    @ColorInt
    public int getVibrantColor(@ColorInt int r3) {
        return getColorForTarget(Target.VIBRANT, r3);
    }

    @Nullable
    public Swatch getVibrantSwatch() {
        return getSwatchForTarget(Target.VIBRANT);
    }

    @NonNull
    public static Palette from(@NonNull List<Swatch> r3) {
        return new Builder(r3).generate();
    }

    @Deprecated
    public static Palette generate(Bitmap r3, int r4) {
        return from(r3).maximumColorCount(r4).generate();
    }

    @Deprecated
    public static AsyncTask<Bitmap, Void, Palette> generateAsync(Bitmap r3, int r4, PaletteAsyncListener r5) {
        return from(r3).maximumColorCount(r4).generate(r5);
    }

    void generate() {
        int r3 = this.mTargets.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        Target r5 = this.mTargets.get(r4);
        r5.normalizeWeights();
        this.mSelectedSwatches.put(r5, generateScoredTarget(r5));
        r4 = r4 + 1;
        goto L3
    L5:
        this.mUsedColors.clear();
    }
}
