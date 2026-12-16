package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.R;
import androidx.emoji2.viewsintegration.EmojiTextViewHelper;

/* JADX INFO: loaded from: classes.dex */
class AppCompatEmojiTextHelper {

    @NonNull
    private final EmojiTextViewHelper mEmojiTextViewHelper;

    @NonNull
    private final TextView mView;

    AppCompatEmojiTextHelper(@NonNull TextView r3) {
        this.mView = r3;
        this.mEmojiTextViewHelper = new EmojiTextViewHelper(r3, false);
    }

    @NonNull
    InputFilter[] getFilters(@NonNull InputFilter[] r3) {
        return this.mEmojiTextViewHelper.getFilters(r3);
    }

    public boolean isEnabled() {
        return this.mEmojiTextViewHelper.isEnabled();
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

    void setAllCaps(boolean r3) {
        this.mEmojiTextViewHelper.setAllCaps(r3);
    }

    void setEnabled(boolean r3) {
        this.mEmojiTextViewHelper.setEnabled(r3);
    }

    @Nullable
    public TransformationMethod wrapTransformationMethod(@Nullable TransformationMethod r3) {
        return this.mEmojiTextViewHelper.wrapTransformationMethod(r3);
    }
}
