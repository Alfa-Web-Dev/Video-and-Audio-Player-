package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.R;
import androidx.emoji2.viewsintegration.EmojiEditTextHelper;

/* JADX INFO: loaded from: classes.dex */
class AppCompatEmojiEditTextHelper {

    @NonNull
    private final EmojiEditTextHelper mEmojiEditTextHelper;

    @NonNull
    private final EditText mView;

    AppCompatEmojiEditTextHelper(@NonNull EditText r3) {
        this.mView = r3;
        this.mEmojiEditTextHelper = new EmojiEditTextHelper(r3, false);
    }

    @Nullable
    KeyListener getKeyListener(@Nullable KeyListener r3) {
        if (isEmojiCapableKeyListener(r3) == true) goto L5;
        return r3;
    L5:
        return this.mEmojiEditTextHelper.getKeyListener(r3);
    }

    boolean isEmojiCapableKeyListener(KeyListener r3) {
        return !(r3 instanceof NumberKeyListener);
    }

    boolean isEnabled() {
        return this.mEmojiEditTextHelper.isEnabled();
    }

    void loadFromAttributes(@Nullable AttributeSet r4, int r5) {
        TypedArray r6 = this.mView.getContext().obtainStyledAttributes(r4, R.styleable.AppCompatTextView, r5, 0);
        boolean r3 = true;
        if (r6.hasValue(R.styleable.AppCompatTextView_emojiCompatEnabled) == false) goto L9;
        r3 = r6.getBoolean(R.styleable.AppCompatTextView_emojiCompatEnabled, true);     // Catch: Throwable -> L7
    L9:
        r6.recycle();
        setEnabled(r3);
        return;
    L7:
        th = move-exception;
        r6.recycle();
        throw th;
    }

    @Nullable
    InputConnection onCreateInputConnection(@Nullable InputConnection r3, @NonNull EditorInfo r4) {
        return this.mEmojiEditTextHelper.onCreateInputConnection(r3, r4);
    }

    void setEnabled(boolean r3) {
        this.mEmojiEditTextHelper.setEnabled(r3);
    }
}
