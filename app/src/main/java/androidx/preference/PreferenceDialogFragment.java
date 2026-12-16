package androidx.preference;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PreferenceDialogFragment extends DialogFragment implements DialogInterface.OnClickListener {
    protected static final String ARG_KEY = "key";
    private static final String SAVE_STATE_ICON = "PreferenceDialogFragment.icon";
    private static final String SAVE_STATE_LAYOUT = "PreferenceDialogFragment.layout";
    private static final String SAVE_STATE_MESSAGE = "PreferenceDialogFragment.message";
    private static final String SAVE_STATE_NEGATIVE_TEXT = "PreferenceDialogFragment.negativeText";
    private static final String SAVE_STATE_POSITIVE_TEXT = "PreferenceDialogFragment.positiveText";
    private static final String SAVE_STATE_TITLE = "PreferenceDialogFragment.title";
    private BitmapDrawable mDialogIcon;

    @LayoutRes
    private int mDialogLayoutRes;
    private CharSequence mDialogMessage;
    private CharSequence mDialogTitle;
    private CharSequence mNegativeButtonText;
    private CharSequence mPositiveButtonText;
    private DialogPreference mPreference;
    private int mWhichButtonClicked;

    public PreferenceDialogFragment() {
    }

    private void requestInputMethod(Dialog r3) {
        r3.getWindow().setSoftInputMode(5);
    }

    public DialogPreference getPreference() {
        if (this.mPreference != null) goto L6;
        String r3 = getArguments().getString(ARG_KEY);
        this.mPreference = (DialogPreference) ((DialogPreference.TargetFragment) getTargetFragment()).findPreference(r3);
    L6:
        return this.mPreference;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected boolean needInputMethod() {
        return false;
    }

    protected void onBindDialogView(View r3) {
        View r4 = r3.findViewById(android.R.id.message);
        if (r4 == null) goto L15;
        CharSequence r5 = this.mDialogMessage;
        if (TextUtils.isEmpty(r5) == false) goto L7;
        int r6 = 8;
    L12:
        if (r4.getVisibility() == r6) goto L16;
        r4.setVisibility(r6);
        return;
    L16:
        return;
    L7:
        if ((r4 instanceof TextView) == false) goto L9;
        ((TextView) r4).setText(r5);
    L9:
        r6 = 0;
        goto L12
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface r3, int r4) {
        this.mWhichButtonClicked = r4;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle r6) {
        super.onCreate(r6);
        ComponentCallbacks2 r3 = getTargetFragment();
        if ((r3 instanceof DialogPreference.TargetFragment) == false) goto L20;
        DialogPreference.TargetFragment r4 = (DialogPreference.TargetFragment) r3;
        String r5 = getArguments().getString(ARG_KEY);
        if (r6 != null) goto L15;
        DialogPreference r7 = (DialogPreference) r4.findPreference(r5);
        this.mPreference = r7;
        this.mDialogTitle = r7.getDialogTitle();
        this.mPositiveButtonText = this.mPreference.getPositiveButtonText();
        this.mNegativeButtonText = this.mPreference.getNegativeButtonText();
        this.mDialogMessage = this.mPreference.getDialogMessage();
        this.mDialogLayoutRes = this.mPreference.getDialogLayoutResource();
        Drawable r8 = this.mPreference.getDialogIcon();
        if (r8 != null) goto L9;
    L13:
        this.mDialogIcon = (BitmapDrawable) r8;
        return;
    L9:
        if ((r8 instanceof BitmapDrawable) == true) goto L13;
        Bitmap r9 = Bitmap.createBitmap(r8.getIntrinsicWidth(), r8.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas r10 = new Canvas(r9);
        r8.setBounds(0, 0, r10.getWidth(), r10.getHeight());
        r8.draw(r10);
        this.mDialogIcon = new BitmapDrawable(getResources(), r9);
        return;
    L15:
        this.mDialogTitle = r6.getCharSequence(SAVE_STATE_TITLE);
        this.mPositiveButtonText = r6.getCharSequence(SAVE_STATE_POSITIVE_TEXT);
        this.mNegativeButtonText = r6.getCharSequence(SAVE_STATE_NEGATIVE_TEXT);
        this.mDialogMessage = r6.getCharSequence(SAVE_STATE_MESSAGE);
        this.mDialogLayoutRes = r6.getInt(SAVE_STATE_LAYOUT, 0);
        Bitmap r11 = (Bitmap) r6.getParcelable(SAVE_STATE_ICON);
        if (r11 == null) goto L21;
        this.mDialogIcon = new BitmapDrawable(getResources(), r11);
        return;
    L21:
        return;
    L20:
        throw new IllegalStateException("Target fragment must implement TargetFragment interface");
    }

    @Override // android.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(Bundle r3) {
        Activity r4 = getActivity();
        this.mWhichButtonClicked = -2;
        AlertDialog.Builder r5 = new AlertDialog.Builder(r4).setTitle(this.mDialogTitle).setIcon(this.mDialogIcon).setPositiveButton(this.mPositiveButtonText, this).setNegativeButton(this.mNegativeButtonText, this);
        View r6 = onCreateDialogView(r4);
        if (r6 == null) goto L5;
        onBindDialogView(r6);
        r5.setView(r6);
    L6:
        onPrepareDialogBuilder(r5);
        AlertDialog r7 = r5.create();
        if (needInputMethod() == false) goto L9;
        requestInputMethod(r7);
    L9:
        return r7;
    L5:
        r5.setMessage(this.mDialogMessage);
        goto L6
    }

    protected View onCreateDialogView(Context r3) {
        int r4 = this.mDialogLayoutRes;
        if (r4 != 0) goto L6;
        return null;
    L6:
        return LayoutInflater.from(r3).inflate(r4, null);
    }

    public abstract void onDialogClosed(boolean r3);

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface r3) {
        super.onDismiss(r3);
        if (this.mWhichButtonClicked != (-1)) goto L5;
        boolean r4 = true;
    L6:
        onDialogClosed(r4);
        return;
    L5:
        r4 = false;
        goto L6
    }

    protected void onPrepareDialogBuilder(AlertDialog.Builder r3) {
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onSaveInstanceState(@NonNull Bundle r3) {
        super.onSaveInstanceState(r3);
        r3.putCharSequence(SAVE_STATE_TITLE, this.mDialogTitle);
        r3.putCharSequence(SAVE_STATE_POSITIVE_TEXT, this.mPositiveButtonText);
        r3.putCharSequence(SAVE_STATE_NEGATIVE_TEXT, this.mNegativeButtonText);
        r3.putCharSequence(SAVE_STATE_MESSAGE, this.mDialogMessage);
        r3.putInt(SAVE_STATE_LAYOUT, this.mDialogLayoutRes);
        BitmapDrawable r4 = this.mDialogIcon;
        if (r4 == null) goto L6;
        r3.putParcelable(SAVE_STATE_ICON, r4.getBitmap());
        return;
    }
}
