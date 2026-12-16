package androidx.emoji2.viewsintegration;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class EmojiEditTextHelper {
    private int mEmojiReplaceStrategy;
    private final HelperInternal mHelper;
    private int mMaxEmojiCount;

    static class HelperInternal {
        HelperInternal() {
        }

        @Nullable
        KeyListener getKeyListener(@Nullable KeyListener r3) {
            return r3;
        }

        boolean isEnabled() {
            return false;
        }

        InputConnection onCreateInputConnection(@NonNull InputConnection r3, @NonNull EditorInfo r4) {
            return r3;
        }

        void setEmojiReplaceStrategy(int r3) {
        }

        void setEnabled(boolean r3) {
        }

        void setMaxEmojiCount(int r3) {
        }
    }

    @RequiresApi(19)
    private static class HelperInternal19 extends HelperInternal {
        private final EditText mEditText;
        private final EmojiTextWatcher mTextWatcher;

        HelperInternal19(@NonNull EditText r3, boolean r4) {
            this.mEditText = r3;
            EmojiTextWatcher r5 = new EmojiTextWatcher(r3, r4);
            this.mTextWatcher = r5;
            r3.addTextChangedListener(r5);
            r3.setEditableFactory(EmojiEditableFactory.getInstance());
        }

        @Override // androidx.emoji2.viewsintegration.EmojiEditTextHelper.HelperInternal
        KeyListener getKeyListener(@Nullable KeyListener r3) {
            if ((r3 instanceof EmojiKeyListener) == false) goto L5;
            return r3;
        L5:
            if (r3 != null) goto L9;
            return null;
        L9:
            if ((r3 instanceof NumberKeyListener) == false) goto L12;
            return r3;
        L12:
            return new EmojiKeyListener(r3);
        }

        @Override // androidx.emoji2.viewsintegration.EmojiEditTextHelper.HelperInternal
        boolean isEnabled() {
            return this.mTextWatcher.isEnabled();
        }

        @Override // androidx.emoji2.viewsintegration.EmojiEditTextHelper.HelperInternal
        InputConnection onCreateInputConnection(@NonNull InputConnection r3, @NonNull EditorInfo r4) {
            if ((r3 instanceof EmojiInputConnection) == false) goto L6;
            return r3;
        L6:
            return new EmojiInputConnection(this.mEditText, r3, r4);
        }

        @Override // androidx.emoji2.viewsintegration.EmojiEditTextHelper.HelperInternal
        void setEmojiReplaceStrategy(int r3) {
            this.mTextWatcher.setEmojiReplaceStrategy(r3);
        }

        @Override // androidx.emoji2.viewsintegration.EmojiEditTextHelper.HelperInternal
        void setEnabled(boolean r3) {
            this.mTextWatcher.setEnabled(r3);
        }

        @Override // androidx.emoji2.viewsintegration.EmojiEditTextHelper.HelperInternal
        void setMaxEmojiCount(int r3) {
            this.mTextWatcher.setMaxEmojiCount(r3);
        }
    }

    public EmojiEditTextHelper(@NonNull EditText r3) {
        this(r3, true);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int getEmojiReplaceStrategy() {
        return this.mEmojiReplaceStrategy;
    }

    @Nullable
    public KeyListener getKeyListener(@Nullable KeyListener r3) {
        return this.mHelper.getKeyListener(r3);
    }

    public int getMaxEmojiCount() {
        return this.mMaxEmojiCount;
    }

    public boolean isEnabled() {
        return this.mHelper.isEnabled();
    }

    @Nullable
    public InputConnection onCreateInputConnection(@Nullable InputConnection r3, @NonNull EditorInfo r4) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return this.mHelper.onCreateInputConnection(r3, r4);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setEmojiReplaceStrategy(int r3) {
        this.mEmojiReplaceStrategy = r3;
        this.mHelper.setEmojiReplaceStrategy(r3);
    }

    public void setEnabled(boolean r3) {
        this.mHelper.setEnabled(r3);
    }

    public void setMaxEmojiCount(@IntRange(from = 0) int r3) {
        Preconditions.checkArgumentNonnegative(r3, "maxEmojiCount should be greater than 0");
        this.mMaxEmojiCount = r3;
        this.mHelper.setMaxEmojiCount(r3);
    }

    public EmojiEditTextHelper(@NonNull EditText r3, boolean r4) {
        this.mMaxEmojiCount = Integer.MAX_VALUE;
        this.mEmojiReplaceStrategy = 0;
        Preconditions.checkNotNull(r3, "editText cannot be null");
        this.mHelper = new HelperInternal19(r3, r4);
    }
}
