package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.TypedArrayUtils;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DialogPreference extends Preference {
    private Drawable mDialogIcon;
    private int mDialogLayoutResId;
    private CharSequence mDialogMessage;
    private CharSequence mDialogTitle;
    private CharSequence mNegativeButtonText;
    private CharSequence mPositiveButtonText;

    public interface TargetFragment {
        Preference findPreference(CharSequence r3);
    }

    public DialogPreference(Context r3, AttributeSet r4, int r5, int r6) {
        super(r3, r4, r5, r6);
        TypedArray r7 = r3.obtainStyledAttributes(r4, R.styleable.DialogPreference, r5, r6);
        String r8 = TypedArrayUtils.getString(r7, R.styleable.DialogPreference_dialogTitle, R.styleable.DialogPreference_android_dialogTitle);
        this.mDialogTitle = r8;
        if (r8 != null) goto L5;
        this.mDialogTitle = getTitle();
    L5:
        this.mDialogMessage = TypedArrayUtils.getString(r7, R.styleable.DialogPreference_dialogMessage, R.styleable.DialogPreference_android_dialogMessage);
        this.mDialogIcon = TypedArrayUtils.getDrawable(r7, R.styleable.DialogPreference_dialogIcon, R.styleable.DialogPreference_android_dialogIcon);
        this.mPositiveButtonText = TypedArrayUtils.getString(r7, R.styleable.DialogPreference_positiveButtonText, R.styleable.DialogPreference_android_positiveButtonText);
        this.mNegativeButtonText = TypedArrayUtils.getString(r7, R.styleable.DialogPreference_negativeButtonText, R.styleable.DialogPreference_android_negativeButtonText);
        this.mDialogLayoutResId = TypedArrayUtils.getResourceId(r7, R.styleable.DialogPreference_dialogLayout, R.styleable.DialogPreference_android_dialogLayout, 0);
        r7.recycle();
    }

    public Drawable getDialogIcon() {
        return this.mDialogIcon;
    }

    public int getDialogLayoutResource() {
        return this.mDialogLayoutResId;
    }

    public CharSequence getDialogMessage() {
        return this.mDialogMessage;
    }

    public CharSequence getDialogTitle() {
        return this.mDialogTitle;
    }

    public CharSequence getNegativeButtonText() {
        return this.mNegativeButtonText;
    }

    public CharSequence getPositiveButtonText() {
        return this.mPositiveButtonText;
    }

    @Override // androidx.preference.Preference
    protected void onClick() {
        getPreferenceManager().showDialog(this);
    }

    public void setDialogIcon(Drawable r3) {
        this.mDialogIcon = r3;
    }

    public void setDialogLayoutResource(int r3) {
        this.mDialogLayoutResId = r3;
    }

    public void setDialogMessage(CharSequence r3) {
        this.mDialogMessage = r3;
    }

    public void setDialogTitle(CharSequence r3) {
        this.mDialogTitle = r3;
    }

    public void setNegativeButtonText(CharSequence r3) {
        this.mNegativeButtonText = r3;
    }

    public void setPositiveButtonText(CharSequence r3) {
        this.mPositiveButtonText = r3;
    }

    public void setDialogIcon(int r3) {
        this.mDialogIcon = ContextCompat.getDrawable(getContext(), r3);
    }

    public void setDialogMessage(int r3) {
        setDialogMessage(getContext().getString(r3));
    }

    public void setDialogTitle(int r3) {
        setDialogTitle(getContext().getString(r3));
    }

    public void setNegativeButtonText(int r3) {
        setNegativeButtonText(getContext().getString(r3));
    }

    public void setPositiveButtonText(int r3) {
        setPositiveButtonText(getContext().getString(r3));
    }

    public DialogPreference(Context r3, AttributeSet r4, int r5) {
        this(r3, r4, r5, 0);
    }

    public DialogPreference(Context r3, AttributeSet r4) {
        this(r3, r4, TypedArrayUtils.getAttr(r3, R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle));
    }

    public DialogPreference(Context r3) {
        this(r3, null);
    }
}
