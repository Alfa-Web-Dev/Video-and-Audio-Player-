package androidx.emoji2.viewsintegration;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.util.Preconditions;
import androidx.emoji2.text.EmojiCompat;

/* JADX INFO: loaded from: classes.dex */
public final class EmojiTextViewHelper {
    private final HelperInternal mHelper;

    static class HelperInternal {
        HelperInternal() {
        }

        @NonNull
        InputFilter[] getFilters(@NonNull InputFilter[] r3) {
            return r3;
        }

        public boolean isEnabled() {
            return false;
        }

        void setAllCaps(boolean r3) {
        }

        void setEnabled(boolean r3) {
        }

        void updateTransformationMethod() {
        }

        @Nullable
        TransformationMethod wrapTransformationMethod(@Nullable TransformationMethod r3) {
            return r3;
        }
    }

    @RequiresApi(19)
    private static class HelperInternal19 extends HelperInternal {
        private final EmojiInputFilter mEmojiInputFilter;
        private boolean mEnabled;
        private final TextView mTextView;

        HelperInternal19(TextView r3) {
            this.mTextView = r3;
            this.mEnabled = true;
            this.mEmojiInputFilter = new EmojiInputFilter(r3);
        }

        @NonNull
        private InputFilter[] addEmojiInputFilterIfMissing(@NonNull InputFilter[] r6) {
            int r3 = r6.length;
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L8;
            if (r6[r4] == this.mEmojiInputFilter) goto L6;
            r4 = r4 + 1;
            goto L3
        L6:
            return r6;
        L8:
            InputFilter[] r5 = new InputFilter[r6.length + 1];
            System.arraycopy(r6, 0, r5, 0, r3);
            r5[r3] = this.mEmojiInputFilter;
            return r5;
        }

        private SparseArray<InputFilter> getEmojiInputFilterPositionArray(@NonNull InputFilter[] r5) {
            SparseArray<InputFilter> r3 = new SparseArray(1);
            int r4 = 0;
        L4:
            if (r4 >= r5.length) goto L9;
            InputFilter r6 = r5[r4];
            if ((r6 instanceof EmojiInputFilter) == false) goto L8;
            r3.put(r4, r6);
        L8:
            r4 = r4 + 1;
            goto L4
        L9:
            return r3;
        }

        @NonNull
        private InputFilter[] removeEmojiInputFilterIfPresent(@NonNull InputFilter[] r7) {
            SparseArray<InputFilter> r3 = getEmojiInputFilterPositionArray(r7);
            if (r3.size() != 0) goto L5;
            return r7;
        L5:
            int r4 = r7.length;
            InputFilter[] r5 = new InputFilter[r7.length - r3.size()];
            int r6 = 0;
            int r8 = 0;
        L6:
            if (r6 >= r4) goto L11;
            if (r3.indexOfKey(r6) >= 0) goto L10;
            r5[r8] = r7[r6];
            r8 = r8 + 1;
        L10:
            r6 = r6 + 1;
            goto L6
        L11:
            return r5;
        }

        @Nullable
        private TransformationMethod unwrapForDisabled(@Nullable TransformationMethod r3) {
            if ((r3 instanceof EmojiTransformationMethod) == true) goto L5;
            return r3;
        L5:
            return ((EmojiTransformationMethod) r3).getOriginalTransformationMethod();
        }

        private void updateFilters() {
            InputFilter[] r3 = this.mTextView.getFilters();
            this.mTextView.setFilters(getFilters(r3));
        }

        @NonNull
        private TransformationMethod wrapForEnabled(@Nullable TransformationMethod r3) {
            if ((r3 instanceof EmojiTransformationMethod) == false) goto L6;
            return r3;
        L6:
            if ((r3 instanceof PasswordTransformationMethod) == false) goto L9;
            return r3;
        L9:
            return new EmojiTransformationMethod(r3);
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        @NonNull
        InputFilter[] getFilters(@NonNull InputFilter[] r3) {
            if (this.mEnabled == true) goto L7;
            return removeEmojiInputFilterIfPresent(r3);
        L7:
            return addEmojiInputFilterIfMissing(r3);
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        public boolean isEnabled() {
            return this.mEnabled;
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        void setAllCaps(boolean r3) {
            if (r3 == false) goto L5;
            updateTransformationMethod();
            return;
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        void setEnabled(boolean r3) {
            this.mEnabled = r3;
            updateTransformationMethod();
            updateFilters();
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        void setEnabledUnsafe(boolean r3) {
            this.mEnabled = r3;
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        void updateTransformationMethod() {
            TransformationMethod r3 = wrapTransformationMethod(this.mTextView.getTransformationMethod());
            this.mTextView.setTransformationMethod(r3);
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        @Nullable
        TransformationMethod wrapTransformationMethod(@Nullable TransformationMethod r3) {
            if (this.mEnabled == false) goto L7;
            return wrapForEnabled(r3);
        L7:
            return unwrapForDisabled(r3);
        }
    }

    @RequiresApi(19)
    private static class SkippingHelper19 extends HelperInternal {
        private final HelperInternal19 mHelperDelegate;

        SkippingHelper19(TextView r3) {
            this.mHelperDelegate = new HelperInternal19(r3);
        }

        private boolean skipBecauseEmojiCompatNotInitialized() {
            return !EmojiCompat.isConfigured();
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        @NonNull
        InputFilter[] getFilters(@NonNull InputFilter[] r3) {
            if (skipBecauseEmojiCompatNotInitialized() == false) goto L6;
            return r3;
        L6:
            return this.mHelperDelegate.getFilters(r3);
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        public boolean isEnabled() {
            return this.mHelperDelegate.isEnabled();
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        void setAllCaps(boolean r3) {
            if (skipBecauseEmojiCompatNotInitialized() == false) goto L5;
            return;
        L5:
            this.mHelperDelegate.setAllCaps(r3);
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        void setEnabled(boolean r3) {
            if (skipBecauseEmojiCompatNotInitialized() == false) goto L6;
            this.mHelperDelegate.setEnabledUnsafe(r3);
            return;
        L6:
            this.mHelperDelegate.setEnabled(r3);
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        void updateTransformationMethod() {
            if (skipBecauseEmojiCompatNotInitialized() == false) goto L5;
            return;
        L5:
            this.mHelperDelegate.updateTransformationMethod();
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        @Nullable
        TransformationMethod wrapTransformationMethod(@Nullable TransformationMethod r3) {
            if (skipBecauseEmojiCompatNotInitialized() == false) goto L6;
            return r3;
        L6:
            return this.mHelperDelegate.wrapTransformationMethod(r3);
        }
    }

    public EmojiTextViewHelper(@NonNull TextView r3) {
        this(r3, true);
    }

    @NonNull
    public InputFilter[] getFilters(@NonNull InputFilter[] r3) {
        return this.mHelper.getFilters(r3);
    }

    public boolean isEnabled() {
        return this.mHelper.isEnabled();
    }

    public void setAllCaps(boolean r3) {
        this.mHelper.setAllCaps(r3);
    }

    public void setEnabled(boolean r3) {
        this.mHelper.setEnabled(r3);
    }

    public void updateTransformationMethod() {
        this.mHelper.updateTransformationMethod();
    }

    @Nullable
    public TransformationMethod wrapTransformationMethod(@Nullable TransformationMethod r3) {
        return this.mHelper.wrapTransformationMethod(r3);
    }

    public EmojiTextViewHelper(@NonNull TextView r3, boolean r4) {
        Preconditions.checkNotNull(r3, "textView cannot be null");
        if (r4 == true) goto L6;
        this.mHelper = new SkippingHelper19(r3);
        return;
    L6:
        this.mHelper = new HelperInternal19(r3);
    }
}
