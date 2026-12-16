package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.TintableImageSourceView;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageView extends ImageView implements TintableBackgroundView, TintableImageSourceView {
    private final AppCompatBackgroundHelper mBackgroundTintHelper;
    private boolean mHasLevel;
    private final AppCompatImageHelper mImageHelper;

    @RequiresApi(29)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final class InspectionCompanion implements android.view.inspector.InspectionCompanion {
        private int mBackgroundTintId;
        private int mBackgroundTintModeId;
        private boolean mPropertiesMapped;
        private int mTintId;
        private int mTintModeId;

        public InspectionCompanion() {
            this.mPropertiesMapped = false;
        }

        public void mapProperties(@NonNull PropertyMapper r3) {
            this.mBackgroundTintId = b.a(r3, "backgroundTint", R.attr.backgroundTint);
            this.mBackgroundTintModeId = b.a(r3, "backgroundTintMode", R.attr.backgroundTintMode);
            this.mTintId = b.a(r3, "tint", R.attr.tint);
            this.mTintModeId = b.a(r3, "tintMode", R.attr.tintMode);
            this.mPropertiesMapped = true;
        }

        public /* bridge */ /* synthetic */ void readProperties(@NonNull Object r3, @NonNull PropertyReader r4) {
            readProperties((AppCompatImageView) r3, r4);
        }

        public void readProperties(@NonNull AppCompatImageView r3, @NonNull PropertyReader r4) {
            if (this.mPropertiesMapped == false) goto L7;
            a.a(r4, this.mBackgroundTintId, r3.getBackgroundTintList());
            a.a(r4, this.mBackgroundTintModeId, r3.getBackgroundTintMode());
            a.a(r4, this.mTintId, r3.getImageTintList());
            a.a(r4, this.mTintModeId, r3.getImageTintMode());
            return;
        L7:
            throw c.a();
        }
    }

    public AppCompatImageView(@NonNull Context r3) {
        this(r3, null);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper r3 = this.mBackgroundTintHelper;
        if (r3 == null) goto L5;
        r3.applySupportBackgroundTint();
    L5:
        AppCompatImageHelper r4 = this.mImageHelper;
        if (r4 == null) goto L9;
        r4.applySupportImageTint();
        return;
    }

    @Override // androidx.core.view.TintableBackgroundView
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper r3 = this.mBackgroundTintHelper;
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3.getSupportBackgroundTintList();
    }

    @Override // androidx.core.view.TintableBackgroundView
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper r3 = this.mBackgroundTintHelper;
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3.getSupportBackgroundTintMode();
    }

    @Override // androidx.core.widget.TintableImageSourceView
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public ColorStateList getSupportImageTintList() {
        AppCompatImageHelper r3 = this.mImageHelper;
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3.getSupportImageTintList();
    }

    @Override // androidx.core.widget.TintableImageSourceView
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public PorterDuff.Mode getSupportImageTintMode() {
        AppCompatImageHelper r3 = this.mImageHelper;
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3.getSupportImageTintMode();
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        if (this.mImageHelper.hasOverlappingRendering() == true) goto L5;
        return false;
    L5:
        if (super.hasOverlappingRendering() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable r3) {
        super.setBackgroundDrawable(r3);
        AppCompatBackgroundHelper r4 = this.mBackgroundTintHelper;
        if (r4 == null) goto L6;
        r4.onSetBackgroundDrawable(r3);
        return;
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int r3) {
        super.setBackgroundResource(r3);
        AppCompatBackgroundHelper r4 = this.mBackgroundTintHelper;
        if (r4 == null) goto L6;
        r4.onSetBackgroundResource(r3);
        return;
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap r3) {
        super.setImageBitmap(r3);
        AppCompatImageHelper r4 = this.mImageHelper;
        if (r4 == null) goto L6;
        r4.applySupportImageTint();
        return;
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable r3) {
        AppCompatImageHelper r4 = this.mImageHelper;
        if (r4 == null) goto L8;
        if (r3 == null) goto L8;
        if (this.mHasLevel == true) goto L8;
        r4.obtainLevelFromDrawable(r3);
    L8:
        super.setImageDrawable(r3);
        AppCompatImageHelper r5 = this.mImageHelper;
        if (r5 == null) goto L14;
        r5.applySupportImageTint();
        if (this.mHasLevel == true) goto L15;
        this.mImageHelper.applyImageLevel();
        return;
    L15:
        return;
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int r3) {
        super.setImageLevel(r3);
        this.mHasLevel = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int r3) {
        AppCompatImageHelper r4 = this.mImageHelper;
        if (r4 == null) goto L6;
        r4.setImageResource(r3);
        return;
    }

    @Override // android.widget.ImageView
    public void setImageURI(@Nullable Uri r3) {
        super.setImageURI(r3);
        AppCompatImageHelper r4 = this.mImageHelper;
        if (r4 == null) goto L6;
        r4.applySupportImageTint();
        return;
    }

    @Override // androidx.core.view.TintableBackgroundView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintList(@Nullable ColorStateList r3) {
        AppCompatBackgroundHelper r4 = this.mBackgroundTintHelper;
        if (r4 == null) goto L6;
        r4.setSupportBackgroundTintList(r3);
        return;
    }

    @Override // androidx.core.view.TintableBackgroundView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode r3) {
        AppCompatBackgroundHelper r4 = this.mBackgroundTintHelper;
        if (r4 == null) goto L6;
        r4.setSupportBackgroundTintMode(r3);
        return;
    }

    @Override // androidx.core.widget.TintableImageSourceView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setSupportImageTintList(@Nullable ColorStateList r3) {
        AppCompatImageHelper r4 = this.mImageHelper;
        if (r4 == null) goto L6;
        r4.setSupportImageTintList(r3);
        return;
    }

    @Override // androidx.core.widget.TintableImageSourceView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setSupportImageTintMode(@Nullable PorterDuff.Mode r3) {
        AppCompatImageHelper r4 = this.mImageHelper;
        if (r4 == null) goto L6;
        r4.setSupportImageTintMode(r3);
        return;
    }

    public AppCompatImageView(@NonNull Context r3, @Nullable AttributeSet r4) {
        this(r3, r4, 0);
    }

    public AppCompatImageView(@NonNull Context r3, @Nullable AttributeSet r4, int r5) {
        super(TintContextWrapper.wrap(r3), r4, r5);
        this.mHasLevel = false;
        ThemeUtils.checkAppCompatTheme(this, getContext());
        AppCompatBackgroundHelper r6 = new AppCompatBackgroundHelper(this);
        this.mBackgroundTintHelper = r6;
        r6.loadFromAttributes(r4, r5);
        AppCompatImageHelper r7 = new AppCompatImageHelper(this);
        this.mImageHelper = r7;
        r7.loadFromAttributes(r4, r5);
    }
}
