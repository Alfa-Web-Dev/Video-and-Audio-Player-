package androidx.appcompat.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.drawable.DrawableCompat;

/* JADX INFO: loaded from: classes.dex */
public class DrawableContainerCompat extends Drawable implements Drawable.Callback {
    private static final boolean DEBUG = false;
    private static final boolean DEFAULT_DITHER = true;
    private static final String TAG = "DrawableContainerCompat";
    private int mAlpha;
    private Runnable mAnimationRunnable;
    private BlockInvalidateCallback mBlockInvalidateCallback;
    private int mCurIndex;
    private Drawable mCurrDrawable;
    private DrawableContainerState mDrawableContainerState;
    private long mEnterAnimationEnd;
    private long mExitAnimationEnd;
    private boolean mHasAlpha;
    private Rect mHotspotBounds;
    private Drawable mLastDrawable;
    private boolean mMutated;

    @RequiresApi(21)
    private static class Api21Impl {
        private Api21Impl() {
        }

        public static boolean canApplyTheme(Drawable.ConstantState r3) {
            return r3.canApplyTheme();
        }

        public static void getOutline(Drawable r3, Outline r4) {
            r3.getOutline(r4);
        }

        public static Resources getResources(Resources.Theme r3) {
            return r3.getResources();
        }
    }

    static class BlockInvalidateCallback implements Drawable.Callback {
        private Drawable.Callback mCallback;

        BlockInvalidateCallback() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@NonNull Drawable r3) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(@NonNull Drawable r3, @NonNull Runnable r4, long r5) {
            Drawable.Callback r6 = this.mCallback;
            if (r6 == null) goto L6;
            r6.scheduleDrawable(r3, r4, r5);
            return;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(@NonNull Drawable r3, @NonNull Runnable r4) {
            Drawable.Callback r5 = this.mCallback;
            if (r5 == null) goto L6;
            r5.unscheduleDrawable(r3, r4);
            return;
        }

        public Drawable.Callback unwrap() {
            Drawable.Callback r3 = this.mCallback;
            this.mCallback = null;
            return r3;
        }

        public BlockInvalidateCallback wrap(Drawable.Callback r3) {
            this.mCallback = r3;
            return this;
        }
    }

    static abstract class DrawableContainerState extends Drawable.ConstantState {
        boolean mAutoMirrored;
        boolean mCanConstantState;
        int mChangingConfigurations;
        boolean mCheckedConstantSize;
        boolean mCheckedConstantState;
        boolean mCheckedOpacity;
        boolean mCheckedPadding;
        boolean mCheckedStateful;
        int mChildrenChangingConfigurations;
        ColorFilter mColorFilter;
        int mConstantHeight;
        int mConstantMinimumHeight;
        int mConstantMinimumWidth;
        Rect mConstantPadding;
        boolean mConstantSize;
        int mConstantWidth;
        int mDensity;
        boolean mDither;
        SparseArray<Drawable.ConstantState> mDrawableFutures;
        Drawable[] mDrawables;
        int mEnterFadeDuration;
        int mExitFadeDuration;
        boolean mHasColorFilter;
        boolean mHasTintList;
        boolean mHasTintMode;
        int mLayoutDirection;
        boolean mMutated;
        int mNumChildren;
        int mOpacity;
        final DrawableContainerCompat mOwner;
        Resources mSourceRes;
        boolean mStateful;
        ColorStateList mTintList;
        PorterDuff.Mode mTintMode;
        boolean mVariablePadding;

        DrawableContainerState(DrawableContainerState r4, DrawableContainerCompat r5, Resources r6) {
            int r3 = 0;
            this.mVariablePadding = false;
            this.mConstantSize = false;
            this.mDither = true;
            this.mEnterFadeDuration = 0;
            this.mExitFadeDuration = 0;
            this.mOwner = r5;
            Rect r7 = null;
            if (r6 == null) goto L5;
            Resources r8 = r6;
        L8:
            this.mSourceRes = r8;
            if (r4 == null) goto L11;
            int r9 = r4.mDensity;
        L12:
            int r10 = DrawableContainerCompat.resolveDensity(r6, r9);
            this.mDensity = r10;
            if (r4 == null) goto L45;
            this.mChangingConfigurations = r4.mChangingConfigurations;
            this.mChildrenChangingConfigurations = r4.mChildrenChangingConfigurations;
            this.mCheckedConstantState = true;
            this.mCanConstantState = true;
            this.mVariablePadding = r4.mVariablePadding;
            this.mConstantSize = r4.mConstantSize;
            this.mDither = r4.mDither;
            this.mMutated = r4.mMutated;
            this.mLayoutDirection = r4.mLayoutDirection;
            this.mEnterFadeDuration = r4.mEnterFadeDuration;
            this.mExitFadeDuration = r4.mExitFadeDuration;
            this.mAutoMirrored = r4.mAutoMirrored;
            this.mColorFilter = r4.mColorFilter;
            this.mHasColorFilter = r4.mHasColorFilter;
            this.mTintList = r4.mTintList;
            this.mTintMode = r4.mTintMode;
            this.mHasTintList = r4.mHasTintList;
            this.mHasTintMode = r4.mHasTintMode;
            if (r4.mDensity != r10) goto L26;
            if (r4.mCheckedPadding == false) goto L23;
            if (r4.mConstantPadding == null) goto L21;
            r7 = new Rect(r4.mConstantPadding);
        L21:
            this.mConstantPadding = r7;
            this.mCheckedPadding = true;
        L23:
            if (r4.mCheckedConstantSize == false) goto L26;
            this.mConstantWidth = r4.mConstantWidth;
            this.mConstantHeight = r4.mConstantHeight;
            this.mConstantMinimumWidth = r4.mConstantMinimumWidth;
            this.mConstantMinimumHeight = r4.mConstantMinimumHeight;
            this.mCheckedConstantSize = true;
        L26:
            if (r4.mCheckedOpacity == false) goto L29;
            this.mOpacity = r4.mOpacity;
            this.mCheckedOpacity = true;
        L29:
            if (r4.mCheckedStateful == false) goto L31;
            this.mStateful = r4.mStateful;
            this.mCheckedStateful = true;
        L31:
            Drawable[] r11 = r4.mDrawables;
            this.mDrawables = new Drawable[r11.length];
            this.mNumChildren = r4.mNumChildren;
            SparseArray<Drawable.ConstantState> r12 = r4.mDrawableFutures;
            if (r12 == null) goto L34;
            this.mDrawableFutures = r12.clone();
        L35:
            int r13 = this.mNumChildren;
        L36:
            if (r3 >= r13) goto L44;
            Drawable r14 = r11[r3];
            if (r14 == null) goto L43;
            Drawable.ConstantState r15 = r14.getConstantState();
            if (r15 == null) goto L42;
            this.mDrawableFutures.put(r3, r15);
            goto L43
        L42:
            this.mDrawables[r3] = r11[r3];
        L43:
            r3 = r3 + 1;
            goto L36
        L44:
            return;
        L34:
            this.mDrawableFutures = new SparseArray(this.mNumChildren);
            goto L35
        L45:
            this.mDrawables = new Drawable[10];
            this.mNumChildren = 0;
            return;
        L11:
            r9 = 0;
            goto L12
        L5:
            if (r4 == null) goto L7;
            r8 = r4.mSourceRes;
            goto L8
        L7:
            r8 = null;
            goto L8
        }

        private void createAllFutures() {
            SparseArray<Drawable.ConstantState> r3 = this.mDrawableFutures;
            if (r3 == null) goto L10;
            int r4 = r3.size();
            int r5 = 0;
        L5:
            if (r5 >= r4) goto L7;
            int r6 = this.mDrawableFutures.keyAt(r5);
            Drawable.ConstantState r7 = this.mDrawableFutures.valueAt(r5);
            this.mDrawables[r6] = prepareDrawable(r7.newDrawable(this.mSourceRes));
            r5 = r5 + 1;
            goto L5
        L7:
            this.mDrawableFutures = null;
            return;
        }

        private Drawable prepareDrawable(Drawable r3) {
            DrawableCompat.setLayoutDirection(r3, this.mLayoutDirection);
            Drawable r4 = r3.mutate();
            r4.setCallback(this.mOwner);
            return r4;
        }

        public final int addChild(Drawable r5) {
            int r3 = this.mNumChildren;
            if (r3 < this.mDrawables.length) goto L5;
            growArray(r3, r3 + 10);
        L5:
            r5.mutate();
            r5.setVisible(false, true);
            r5.setCallback(this.mOwner);
            this.mDrawables[r3] = r5;
            this.mNumChildren++;
            this.mChildrenChangingConfigurations = r5.getChangingConfigurations() | this.mChildrenChangingConfigurations;
            invalidateCache();
            this.mConstantPadding = null;
            this.mCheckedPadding = false;
            this.mCheckedConstantSize = false;
            this.mCheckedConstantState = false;
            return r3;
        }

        @RequiresApi(21)
        final void applyTheme(Resources.Theme r6) {
            if (r6 == null) goto L17;
            createAllFutures();
            int r3 = this.mNumChildren;
            Drawable[] r4 = this.mDrawables;
            int r5 = 0;
        L4:
            if (r5 >= r3) goto L11;
            Drawable r7 = r4[r5];
            if (r7 == null) goto L10;
            if (DrawableCompat.canApplyTheme(r7) == false) goto L10;
            DrawableCompat.applyTheme(r4[r5], r6);
            this.mChildrenChangingConfigurations |= r4[r5].getChangingConfigurations();
        L10:
            r5 = r5 + 1;
            goto L4
        L11:
            updateDensity(Api21Impl.getResources(r6));
            return;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @RequiresApi(21)
        public boolean canApplyTheme() {
            int r3 = this.mNumChildren;
            Drawable[] r4 = this.mDrawables;
            int r5 = 0;
        L3:
            if (r5 >= r3) goto L15;
            Drawable r6 = r4[r5];
            if (r6 != null) goto L7;
            Drawable.ConstantState r7 = this.mDrawableFutures.get(r5);
            if (r7 == null) goto L14;
            if (Api21Impl.canApplyTheme(r7) == false) goto L14;
            return true;
        L14:
            r5 = r5 + 1;
            goto L3
        L7:
            if (DrawableCompat.canApplyTheme(r6) == false) goto L14;
            return true;
        L15:
            return false;
        }

        public boolean canConstantState() {
            if (this.mCheckedConstantState == true) goto L5;
            createAllFutures();
            this.mCheckedConstantState = true;
            int r3 = this.mNumChildren;
            Drawable[] r4 = this.mDrawables;
            int r5 = 0;
        L7:
            if (r5 >= r3) goto L13;
            if (r4[r5].getConstantState() == null) goto L10;
            r5 = r5 + 1;
            goto L7
        L10:
            this.mCanConstantState = false;
            return false;
        L13:
            this.mCanConstantState = true;
            return true;
        L5:
            return this.mCanConstantState;
        }

        final void clearMutated() {
            this.mMutated = false;
        }

        protected void computeConstantSize() {
            this.mCheckedConstantSize = true;
            createAllFutures();
            int r3 = this.mNumChildren;
            Drawable[] r4 = this.mDrawables;
            this.mConstantHeight = -1;
            this.mConstantWidth = -1;
            int r5 = 0;
            this.mConstantMinimumHeight = 0;
            this.mConstantMinimumWidth = 0;
        L3:
            if (r5 >= r3) goto L17;
            Drawable r6 = r4[r5];
            int r7 = r6.getIntrinsicWidth();
            if (r7 <= this.mConstantWidth) goto L7;
            this.mConstantWidth = r7;
        L7:
            int r8 = r6.getIntrinsicHeight();
            if (r8 <= this.mConstantHeight) goto L10;
            this.mConstantHeight = r8;
        L10:
            int r9 = r6.getMinimumWidth();
            if (r9 <= this.mConstantMinimumWidth) goto L13;
            this.mConstantMinimumWidth = r9;
        L13:
            int r10 = r6.getMinimumHeight();
            if (r10 <= this.mConstantMinimumHeight) goto L16;
            this.mConstantMinimumHeight = r10;
        L16:
            r5 = r5 + 1;
            goto L3
        }

        final int getCapacity() {
            return this.mDrawables.length;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.mChangingConfigurations | this.mChildrenChangingConfigurations;
        }

        public final Drawable getChild(int r5) {
            Drawable r3 = this.mDrawables[r5];
            if (r3 == null) goto L5;
            return r3;
        L5:
            SparseArray<Drawable.ConstantState> r4 = this.mDrawableFutures;
            if (r4 == null) goto L13;
            int r6 = r4.indexOfKey(r5);
            if (r6 < 0) goto L13;
            Drawable r7 = prepareDrawable(this.mDrawableFutures.valueAt(r6).newDrawable(this.mSourceRes));
            this.mDrawables[r5] = r7;
            this.mDrawableFutures.removeAt(r6);
            if (this.mDrawableFutures.size() != 0) goto L12;
            this.mDrawableFutures = null;
        L12:
            return r7;
        L13:
            return null;
        }

        public final int getChildCount() {
            return this.mNumChildren;
        }

        public final int getConstantHeight() {
            if (this.mCheckedConstantSize == true) goto L6;
            computeConstantSize();
        L6:
            return this.mConstantHeight;
        }

        public final int getConstantMinimumHeight() {
            if (this.mCheckedConstantSize == true) goto L6;
            computeConstantSize();
        L6:
            return this.mConstantMinimumHeight;
        }

        public final int getConstantMinimumWidth() {
            if (this.mCheckedConstantSize == true) goto L6;
            computeConstantSize();
        L6:
            return this.mConstantMinimumWidth;
        }

        public final Rect getConstantPadding() {
            Rect r3 = null;
            if (this.mVariablePadding == false) goto L5;
            return null;
        L5:
            Rect r4 = this.mConstantPadding;
            if (r4 == null) goto L8;
        L31:
            return r4;
        L8:
            if (this.mCheckedPadding == true) goto L31;
            createAllFutures();
            Rect r5 = new Rect();
            int r6 = this.mNumChildren;
            Drawable[] r7 = this.mDrawables;
            int r8 = 0;
        L11:
            if (r8 >= r6) goto L29;
            if (r7[r8].getPadding(r5) == false) goto L28;
            if (r3 != null) goto L16;
            r3 = new Rect(0, 0, 0, 0);
        L16:
            int r9 = r5.left;
            if (r9 <= r3.left) goto L19;
            r3.left = r9;
        L19:
            int r10 = r5.top;
            if (r10 <= r3.top) goto L22;
            r3.top = r10;
        L22:
            int r11 = r5.right;
            if (r11 <= r3.right) goto L25;
            r3.right = r11;
        L25:
            int r12 = r5.bottom;
            if (r12 <= r3.bottom) goto L28;
            r3.bottom = r12;
        L28:
            r8 = r8 + 1;
            goto L11
        L29:
            this.mCheckedPadding = true;
            this.mConstantPadding = r3;
            return r3;
        }

        public final int getConstantWidth() {
            if (this.mCheckedConstantSize == true) goto L6;
            computeConstantSize();
        L6:
            return this.mConstantWidth;
        }

        public final int getEnterFadeDuration() {
            return this.mEnterFadeDuration;
        }

        public final int getExitFadeDuration() {
            return this.mExitFadeDuration;
        }

        public final int getOpacity() {
            if (this.mCheckedOpacity == true) goto L5;
            createAllFutures();
            int r3 = this.mNumChildren;
            Drawable[] r4 = this.mDrawables;
            if (r3 <= 0) goto L9;
            int r5 = r4[0].getOpacity();
        L10:
            int r6 = 1;
        L11:
            if (r6 >= r3) goto L13;
            r5 = Drawable.resolveOpacity(r5, r4[r6].getOpacity());
            r6 = r6 + 1;
            goto L11
        L13:
            this.mOpacity = r5;
            this.mCheckedOpacity = true;
            return r5;
        L9:
            r5 = -2;
            goto L10
        L5:
            return this.mOpacity;
        }

        public void growArray(int r3, int r4) {
            Drawable[] r5 = new Drawable[r4];
            Drawable[] r6 = this.mDrawables;
            if (r6 == null) goto L5;
            System.arraycopy(r6, 0, r5, 0, r3);
        L5:
            this.mDrawables = r5;
        }

        void invalidateCache() {
            this.mCheckedOpacity = false;
            this.mCheckedStateful = false;
        }

        public final boolean isConstantSize() {
            return this.mConstantSize;
        }

        public final boolean isStateful() {
            if (this.mCheckedStateful == true) goto L5;
            createAllFutures();
            int r3 = this.mNumChildren;
            Drawable[] r4 = this.mDrawables;
            boolean r5 = false;
            int r6 = 0;
        L8:
            if (r6 >= r3) goto L13;
            if (r4[r6].isStateful() == true) goto L11;
            r6 = r6 + 1;
            goto L8
        L11:
            r5 = true;
        L13:
            this.mStateful = r5;
            this.mCheckedStateful = true;
            return r5;
        L5:
            return this.mStateful;
        }

        void mutate() {
            int r3 = this.mNumChildren;
            Drawable[] r4 = this.mDrawables;
            int r5 = 0;
        L3:
            if (r5 >= r3) goto L8;
            Drawable r6 = r4[r5];
            if (r6 == null) goto L7;
            r6.mutate();
        L7:
            r5 = r5 + 1;
            goto L3
        L8:
            this.mMutated = true;
        }

        public final void setConstantSize(boolean r3) {
            this.mConstantSize = r3;
        }

        public final void setEnterFadeDuration(int r3) {
            this.mEnterFadeDuration = r3;
        }

        public final void setExitFadeDuration(int r3) {
            this.mExitFadeDuration = r3;
        }

        final boolean setLayoutDirection(int r6, int r7) {
            int r3 = this.mNumChildren;
            Drawable[] r4 = this.mDrawables;
            int r5 = 0;
            boolean r8 = false;
        L3:
            if (r5 >= r3) goto L10;
            Drawable r9 = r4[r5];
            if (r9 == null) goto L9;
            boolean r10 = DrawableCompat.setLayoutDirection(r9, r6);
            if (r5 != r7) goto L9;
            r8 = r10;
        L9:
            r5 = r5 + 1;
            goto L3
        L10:
            this.mLayoutDirection = r6;
            return r8;
        }

        public final void setVariablePadding(boolean r3) {
            this.mVariablePadding = r3;
        }

        final void updateDensity(Resources r3) {
            if (r3 == null) goto L7;
            this.mSourceRes = r3;
            int r4 = DrawableContainerCompat.resolveDensity(r3, this.mDensity);
            int r5 = this.mDensity;
            this.mDensity = r4;
            if (r5 == r4) goto L8;
            this.mCheckedConstantSize = false;
            this.mCheckedPadding = false;
            return;
        L8:
            return;
        }
    }

    public DrawableContainerCompat() {
        this.mAlpha = 255;
        this.mCurIndex = -1;
    }

    private void initializeDrawableForDisplay(Drawable r5) {
        if (this.mBlockInvalidateCallback != null) goto L5;
        this.mBlockInvalidateCallback = new BlockInvalidateCallback();
    L5:
        r5.setCallback(this.mBlockInvalidateCallback.wrap(r5.getCallback()));
    L11:
        th = move-exception;
        r5.setCallback(this.mBlockInvalidateCallback.unwrap());
        throw th;
    L7:
        if (this.mDrawableContainerState.mEnterFadeDuration <= 0) goto L9;
    L13:
        DrawableContainerState r3 = this.mDrawableContainerState;     // Catch: Throwable -> L11
        if (r3.mHasColorFilter == false) goto L17;
        r5.setColorFilter(r3.mColorFilter);     // Catch: Throwable -> L11
    L22:
        r5.setVisible(isVisible(), true);     // Catch: Throwable -> L11
        r5.setDither(this.mDrawableContainerState.mDither);     // Catch: Throwable -> L11
        r5.setState(getState());     // Catch: Throwable -> L11
        r5.setLevel(getLevel());     // Catch: Throwable -> L11
        r5.setBounds(getBounds());     // Catch: Throwable -> L11
        DrawableCompat.setLayoutDirection(r5, DrawableCompat.getLayoutDirection(this));     // Catch: Throwable -> L11
        DrawableCompat.setAutoMirrored(r5, this.mDrawableContainerState.mAutoMirrored);     // Catch: Throwable -> L11
        Rect r4 = this.mHotspotBounds;     // Catch: Throwable -> L11
        if (r4 == null) goto L25;
        DrawableCompat.setHotspotBounds(r5, r4.left, r4.top, r4.right, r4.bottom);     // Catch: Throwable -> L11
    L25:
        r5.setCallback(this.mBlockInvalidateCallback.unwrap());
        return;
    L17:
        if (r3.mHasTintList == false) goto L19;
        DrawableCompat.setTintList(r5, r3.mTintList);     // Catch: Throwable -> L11
    L19:
        DrawableContainerState r6 = this.mDrawableContainerState;     // Catch: Throwable -> L11
        if (r6.mHasTintMode == false) goto L22;
        DrawableCompat.setTintMode(r5, r6.mTintMode);     // Catch: Throwable -> L11
        goto L22
    L9:
        if (this.mHasAlpha == false) goto L13;
        r5.setAlpha(this.mAlpha);     // Catch: Throwable -> L11
        goto L13
    }

    private boolean needsMirroring() {
        if (isAutoMirrored() == true) goto L5;
        return false;
    L5:
        if (DrawableCompat.getLayoutDirection(this) != 1) goto L9;
        return true;
    L9:
        return false;
    }

    static int resolveDensity(@Nullable Resources r3, int r4) {
        if (r3 == null) goto L5;
        r4 = r3.getDisplayMetrics().densityDpi;
    L5:
        if (r4 != 0) goto L8;
        return 160;
    L8:
        return r4;
    }

    void animate(boolean r14) {
        boolean r3 = true;
        this.mHasAlpha = true;
        long r4 = SystemClock.uptimeMillis();
        Drawable r5 = this.mCurrDrawable;
        if (r5 == null) goto L10;
        long r9 = this.mEnterAnimationEnd;
        if (r9 != 0) goto L7;
    L11:
        boolean r6 = false;
    L12:
        Drawable r10 = this.mLastDrawable;
        if (r10 == null) goto L20;
        long r11 = this.mExitAnimationEnd;
        if (r11 != 0) goto L17;
    L21:
        r3 = r6;
    L22:
        if (r14 == false) goto L26;
        if (r3 == false) goto L27;
        scheduleSelf(this.mAnimationRunnable, r4 + 16);
        return;
    L27:
        return;
    L26:
        return;
    L17:
        if (r11 > r4) goto L19;
        r10.setVisible(false, false);
        this.mLastDrawable = null;
        this.mExitAnimationEnd = 0;
        goto L21
    L19:
        r10.setAlpha(((((int) ((r11 - r4) * 255)) / this.mDrawableContainerState.mExitFadeDuration) * this.mAlpha) / 255);
        goto L22
    L20:
        this.mExitAnimationEnd = 0;
        goto L21
    L7:
        if (r9 > r4) goto L9;
        r5.setAlpha(this.mAlpha);
        this.mEnterAnimationEnd = 0;
        goto L11
    L9:
        r5.setAlpha(((255 - (((int) ((r9 - r4) * 255)) / this.mDrawableContainerState.mEnterFadeDuration)) * this.mAlpha) / 255);
        r6 = true;
        goto L12
    L10:
        this.mEnterAnimationEnd = 0;
        goto L11
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(21)
    public void applyTheme(@NonNull Resources.Theme r3) {
        this.mDrawableContainerState.applyTheme(r3);
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(21)
    public boolean canApplyTheme() {
        return this.mDrawableContainerState.canApplyTheme();
    }

    void clearMutated() {
        this.mDrawableContainerState.clearMutated();
        this.mMutated = false;
    }

    DrawableContainerState cloneConstantState() {
        return this.mDrawableContainerState;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas r3) {
        Drawable r4 = this.mCurrDrawable;
        if (r4 == null) goto L5;
        r4.draw(r3);
    L5:
        Drawable r5 = this.mLastDrawable;
        if (r5 == null) goto L9;
        r5.draw(r3);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.mAlpha;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.mDrawableContainerState.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.mDrawableContainerState.canConstantState() == false) goto L6;
        DrawableContainerState r3 = this.mDrawableContainerState;
        r3.mChangingConfigurations = getChangingConfigurations();
        return this.mDrawableContainerState;
    L6:
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable getCurrent() {
        return this.mCurrDrawable;
    }

    int getCurrentIndex() {
        return this.mCurIndex;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(@NonNull Rect r3) {
        Rect r4 = this.mHotspotBounds;
        if (r4 == null) goto L6;
        r3.set(r4);
        return;
    L6:
        super.getHotspotBounds(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.mDrawableContainerState.isConstantSize() == true) goto L5;
        Drawable r3 = this.mCurrDrawable;
        if (r3 != null) goto L9;
        return -1;
    L9:
        return r3.getIntrinsicHeight();
    L5:
        return this.mDrawableContainerState.getConstantHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.mDrawableContainerState.isConstantSize() == true) goto L5;
        Drawable r3 = this.mCurrDrawable;
        if (r3 != null) goto L9;
        return -1;
    L9:
        return r3.getIntrinsicWidth();
    L5:
        return this.mDrawableContainerState.getConstantWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.mDrawableContainerState.isConstantSize() == true) goto L5;
        Drawable r3 = this.mCurrDrawable;
        if (r3 != null) goto L9;
        return 0;
    L9:
        return r3.getMinimumHeight();
    L5:
        return this.mDrawableContainerState.getConstantMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.mDrawableContainerState.isConstantSize() == true) goto L5;
        Drawable r3 = this.mCurrDrawable;
        if (r3 != null) goto L9;
        return 0;
    L9:
        return r3.getMinimumWidth();
    L5:
        return this.mDrawableContainerState.getConstantMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable r3 = this.mCurrDrawable;
        if (r3 != null) goto L5;
        return -2;
    L5:
        if (r3.isVisible() == true) goto L8;
        return -2;
    L8:
        return this.mDrawableContainerState.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(21)
    public void getOutline(@NonNull Outline r3) {
        Drawable r4 = this.mCurrDrawable;
        if (r4 == null) goto L6;
        Api21Impl.getOutline(r4, r3);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect r4) {
        Rect r3 = this.mDrawableContainerState.getConstantPadding();
        if (r3 == null) goto L8;
        r4.set(r3);
        int r5 = (r3.left | r3.top) | r3.bottom;
        if ((r3.right | r5) == 0) goto L7;
        boolean r6 = true;
    L13:
        if (needsMirroring() == false) goto L15;
        int r7 = r4.left;
        r4.left = r4.right;
        r4.right = r7;
    L15:
        return r6;
    L7:
        r6 = false;
        goto L13
    L8:
        Drawable r8 = this.mCurrDrawable;
        if (r8 == null) goto L11;
        r6 = r8.getPadding(r4);
        goto L13
    L11:
        r6 = super.getPadding(r4);
        goto L13
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable r3) {
        DrawableContainerState r4 = this.mDrawableContainerState;
        if (r4 == null) goto L6;
        r4.invalidateCache();
    L6:
        if (r3 == this.mCurrDrawable) goto L8;
        return;
    L8:
        if (getCallback() == null) goto L12;
        getCallback().invalidateDrawable(this);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.mDrawableContainerState.mAutoMirrored;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.mDrawableContainerState.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        Drawable r3 = this.mLastDrawable;
        boolean r4 = true;
        if (r3 == null) goto L5;
        r3.jumpToCurrentState();
        this.mLastDrawable = null;
        boolean r5 = true;
    L6:
        Drawable r6 = this.mCurrDrawable;
        if (r6 == null) goto L12;
        r6.jumpToCurrentState();
        if (this.mHasAlpha == false) goto L12;
        this.mCurrDrawable.setAlpha(this.mAlpha);
    L12:
        if (this.mExitAnimationEnd == 0) goto L15;
        this.mExitAnimationEnd = 0;
        r5 = true;
    L15:
        if (this.mEnterAnimationEnd == 0) goto L17;
        this.mEnterAnimationEnd = 0;
    L18:
        if (r4 == false) goto L21;
        invalidateSelf();
        return;
    L21:
        return;
    L17:
        r4 = r5;
        goto L18
    L5:
        r5 = false;
        goto L6
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (this.mMutated == false) goto L5;
    L7:
        return this;
    L5:
        if (super.mutate() != this) goto L7;
        DrawableContainerState r3 = cloneConstantState();
        r3.mutate();
        setConstantState(r3);
        this.mMutated = true;
        goto L7
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r3) {
        Drawable r4 = this.mLastDrawable;
        if (r4 == null) goto L5;
        r4.setBounds(r3);
    L5:
        Drawable r5 = this.mCurrDrawable;
        if (r5 == null) goto L9;
        r5.setBounds(r3);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int r3) {
        return this.mDrawableContainerState.setLayoutDirection(r3, getCurrentIndex());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int r3) {
        Drawable r4 = this.mLastDrawable;
        if (r4 != null) goto L5;
        Drawable r5 = this.mCurrDrawable;
        if (r5 != null) goto L9;
        return false;
    L9:
        return r5.setLevel(r3);
    L5:
        return r4.setLevel(r3);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(@NonNull int[] r3) {
        Drawable r4 = this.mLastDrawable;
        if (r4 != null) goto L5;
        Drawable r5 = this.mCurrDrawable;
        if (r5 != null) goto L9;
        return false;
    L9:
        return r5.setState(r3);
    L5:
        return r4.setState(r3);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable r3, @NonNull Runnable r4, long r5) {
        if (r3 == this.mCurrDrawable) goto L5;
        return;
    L5:
        if (getCallback() == null) goto L9;
        getCallback().scheduleDrawable(this, r4, r5);
        return;
    }

    boolean selectDrawable(int r10) {
        if (r10 != this.mCurIndex) goto L5;
        return false;
    L5:
        long r3 = SystemClock.uptimeMillis();
        if (this.mDrawableContainerState.mExitFadeDuration <= 0) goto L14;
        Drawable r4 = this.mLastDrawable;
        if (r4 == null) goto L10;
        r4.setVisible(false, false);
    L10:
        Drawable r5 = this.mCurrDrawable;
        if (r5 == null) goto L13;
        this.mLastDrawable = r5;
        this.mExitAnimationEnd = ((long) this.mDrawableContainerState.mExitFadeDuration) + r3;
    L17:
        if (r10 < 0) goto L26;
        DrawableContainerState r6 = this.mDrawableContainerState;
        if (r10 >= r6.mNumChildren) goto L26;
        Drawable r7 = r6.getChild(r10);
        this.mCurrDrawable = r7;
        this.mCurIndex = r10;
        if (r7 == null) goto L28;
        int r11 = this.mDrawableContainerState.mEnterFadeDuration;
        if (r11 <= 0) goto L25;
        this.mEnterAnimationEnd = r3 + ((long) r11);
    L25:
        initializeDrawableForDisplay(r7);
    L28:
        if (this.mEnterAnimationEnd == 0) goto L30;
    L31:
        Runnable r12 = this.mAnimationRunnable;
        if (r12 != null) goto L34;
        this.mAnimationRunnable = new AnonymousClass1(this);
    L35:
        animate(true);
    L36:
        invalidateSelf();
        return true;
    L34:
        unscheduleSelf(r12);
        goto L35
    L30:
        if (this.mExitAnimationEnd == 0) goto L36;
    L26:
        this.mCurrDrawable = null;
        this.mCurIndex = -1;
        goto L28
    L13:
        this.mLastDrawable = null;
        this.mExitAnimationEnd = 0;
        goto L17
    L14:
        Drawable r8 = this.mCurrDrawable;
        if (r8 == null) goto L17;
        r8.setVisible(false, false);
        goto L17
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r6) {
        if (this.mHasAlpha == true) goto L5;
    L6:
        this.mHasAlpha = true;
        this.mAlpha = r6;
        Drawable r3 = this.mCurrDrawable;
        if (r3 != null) goto L9;
        return;
    L9:
        if (this.mEnterAnimationEnd != 0) goto L12;
        r3.setAlpha(r6);
        return;
    L12:
        animate(false);
        return;
    L5:
        if (this.mAlpha != r6) goto L6;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean r3) {
        DrawableContainerState r4 = this.mDrawableContainerState;
        if (r4.mAutoMirrored == r3) goto L8;
        r4.mAutoMirrored = r3;
        Drawable r5 = this.mCurrDrawable;
        if (r5 == null) goto L9;
        DrawableCompat.setAutoMirrored(r5, r3);
        return;
    L9:
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r3) {
        DrawableContainerState r4 = this.mDrawableContainerState;
        r4.mHasColorFilter = true;
        if (r4.mColorFilter == r3) goto L8;
        r4.mColorFilter = r3;
        Drawable r5 = this.mCurrDrawable;
        if (r5 == null) goto L9;
        r5.setColorFilter(r3);
        return;
    L9:
        return;
    }

    void setConstantState(DrawableContainerState r3) {
        this.mDrawableContainerState = r3;
        int r4 = this.mCurIndex;
        if (r4 < 0) goto L7;
        Drawable r5 = r3.getChild(r4);
        this.mCurrDrawable = r5;
        if (r5 == null) goto L7;
        initializeDrawableForDisplay(r5);
    L7:
        this.mLastDrawable = null;
    }

    void setCurrentIndex(int r3) {
        selectDrawable(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean r3) {
        DrawableContainerState r4 = this.mDrawableContainerState;
        if (r4.mDither == r3) goto L8;
        r4.mDither = r3;
        Drawable r5 = this.mCurrDrawable;
        if (r5 == null) goto L9;
        r5.setDither(r3);
        return;
    L9:
        return;
    }

    public void setEnterFadeDuration(int r3) {
        this.mDrawableContainerState.mEnterFadeDuration = r3;
    }

    public void setExitFadeDuration(int r3) {
        this.mDrawableContainerState.mExitFadeDuration = r3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float r3, float r4) {
        Drawable r5 = this.mCurrDrawable;
        if (r5 == null) goto L6;
        DrawableCompat.setHotspot(r5, r3, r4);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int r3, int r4, int r5, int r6) {
        Rect r7 = this.mHotspotBounds;
        if (r7 != null) goto L5;
        this.mHotspotBounds = new Rect(r3, r4, r5, r6);
    L6:
        Drawable r8 = this.mCurrDrawable;
        if (r8 == null) goto L10;
        DrawableCompat.setHotspotBounds(r8, r3, r4, r5, r6);
        return;
    L10:
        return;
    L5:
        r7.set(r3, r4, r5, r6);
        goto L6
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(@ColorInt int r3) {
        setTintList(ColorStateList.valueOf(r3));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList r3) {
        DrawableContainerState r4 = this.mDrawableContainerState;
        r4.mHasTintList = true;
        if (r4.mTintList == r3) goto L6;
        r4.mTintList = r3;
        DrawableCompat.setTintList(this.mCurrDrawable, r3);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(@NonNull PorterDuff.Mode r3) {
        DrawableContainerState r4 = this.mDrawableContainerState;
        r4.mHasTintMode = true;
        if (r4.mTintMode == r3) goto L6;
        r4.mTintMode = r3;
        DrawableCompat.setTintMode(this.mCurrDrawable, r3);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean r3, boolean r4) {
        boolean r5 = super.setVisible(r3, r4);
        Drawable r6 = this.mLastDrawable;
        if (r6 == null) goto L5;
        r6.setVisible(r3, r4);
    L5:
        Drawable r7 = this.mCurrDrawable;
        if (r7 == null) goto L8;
        r7.setVisible(r3, r4);
    L8:
        return r5;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable r3, @NonNull Runnable r4) {
        if (r3 == this.mCurrDrawable) goto L5;
        return;
    L5:
        if (getCallback() == null) goto L9;
        getCallback().unscheduleDrawable(this, r4);
        return;
    }

    final void updateDensity(Resources r3) {
        this.mDrawableContainerState.updateDensity(r3);
    }
}
