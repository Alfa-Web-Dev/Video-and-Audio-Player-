package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.ArrayRes;
import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes.dex */
public class AlertDialog extends AppCompatDialog implements DialogInterface {
    static final int LAYOUT_HINT_NONE = 0;
    static final int LAYOUT_HINT_SIDE = 1;
    final AlertController mAlert;

    public static class Builder {
        private final AlertController.AlertParams P;
        private final int mTheme;

        public Builder(@NonNull Context r3) {
            this(r3, AlertDialog.resolveDialogTheme(r3, 0));
        }

        @NonNull
        public AlertDialog create() {
            AlertDialog r3 = new AlertDialog(this.P.mContext, this.mTheme);
            this.P.apply(r3.mAlert);
            r3.setCancelable(this.P.mCancelable);
            if (this.P.mCancelable == false) goto L5;
            r3.setCanceledOnTouchOutside(true);
        L5:
            r3.setOnCancelListener(this.P.mOnCancelListener);
            r3.setOnDismissListener(this.P.mOnDismissListener);
            DialogInterface.OnKeyListener r4 = this.P.mOnKeyListener;
            if (r4 == null) goto L8;
            r3.setOnKeyListener(r4);
        L8:
            return r3;
        }

        @NonNull
        public Context getContext() {
            return this.P.mContext;
        }

        public Builder setAdapter(ListAdapter r3, DialogInterface.OnClickListener r4) {
            AlertController.AlertParams r5 = this.P;
            r5.mAdapter = r3;
            r5.mOnClickListener = r4;
            return this;
        }

        public Builder setCancelable(boolean r3) {
            this.P.mCancelable = r3;
            return this;
        }

        public Builder setCursor(Cursor r3, DialogInterface.OnClickListener r4, String r5) {
            AlertController.AlertParams r6 = this.P;
            r6.mCursor = r3;
            r6.mLabelColumn = r5;
            r6.mOnClickListener = r4;
            return this;
        }

        public Builder setCustomTitle(@Nullable View r3) {
            this.P.mCustomTitleView = r3;
            return this;
        }

        public Builder setIcon(@DrawableRes int r3) {
            this.P.mIconId = r3;
            return this;
        }

        public Builder setIconAttribute(@AttrRes int r4) {
            TypedValue r3 = new TypedValue();
            this.P.mContext.getTheme().resolveAttribute(r4, r3, true);
            AlertController.AlertParams r5 = this.P;
            r5.mIconId = r3.resourceId;
            return this;
        }

        @Deprecated
        public Builder setInverseBackgroundForced(boolean r3) {
            this.P.mForceInverseBackground = r3;
            return this;
        }

        public Builder setItems(@ArrayRes int r3, DialogInterface.OnClickListener r4) {
            AlertController.AlertParams r5 = this.P;
            r5.mItems = r5.mContext.getResources().getTextArray(r3);
            this.P.mOnClickListener = r4;
            return this;
        }

        public Builder setMessage(@StringRes int r3) {
            AlertController.AlertParams r4 = this.P;
            r4.mMessage = r4.mContext.getText(r3);
            return this;
        }

        public Builder setMultiChoiceItems(@ArrayRes int r3, boolean[] r4, DialogInterface.OnMultiChoiceClickListener r5) {
            AlertController.AlertParams r6 = this.P;
            r6.mItems = r6.mContext.getResources().getTextArray(r3);
            AlertController.AlertParams r7 = this.P;
            r7.mOnCheckboxClickListener = r5;
            r7.mCheckedItems = r4;
            r7.mIsMultiChoice = true;
            return this;
        }

        public Builder setNegativeButton(@StringRes int r3, DialogInterface.OnClickListener r4) {
            AlertController.AlertParams r5 = this.P;
            r5.mNegativeButtonText = r5.mContext.getText(r3);
            this.P.mNegativeButtonListener = r4;
            return this;
        }

        public Builder setNegativeButtonIcon(Drawable r3) {
            this.P.mNegativeButtonIcon = r3;
            return this;
        }

        public Builder setNeutralButton(@StringRes int r3, DialogInterface.OnClickListener r4) {
            AlertController.AlertParams r5 = this.P;
            r5.mNeutralButtonText = r5.mContext.getText(r3);
            this.P.mNeutralButtonListener = r4;
            return this;
        }

        public Builder setNeutralButtonIcon(Drawable r3) {
            this.P.mNeutralButtonIcon = r3;
            return this;
        }

        public Builder setOnCancelListener(DialogInterface.OnCancelListener r3) {
            this.P.mOnCancelListener = r3;
            return this;
        }

        public Builder setOnDismissListener(DialogInterface.OnDismissListener r3) {
            this.P.mOnDismissListener = r3;
            return this;
        }

        public Builder setOnItemSelectedListener(AdapterView.OnItemSelectedListener r3) {
            this.P.mOnItemSelectedListener = r3;
            return this;
        }

        public Builder setOnKeyListener(DialogInterface.OnKeyListener r3) {
            this.P.mOnKeyListener = r3;
            return this;
        }

        public Builder setPositiveButton(@StringRes int r3, DialogInterface.OnClickListener r4) {
            AlertController.AlertParams r5 = this.P;
            r5.mPositiveButtonText = r5.mContext.getText(r3);
            this.P.mPositiveButtonListener = r4;
            return this;
        }

        public Builder setPositiveButtonIcon(Drawable r3) {
            this.P.mPositiveButtonIcon = r3;
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public Builder setRecycleOnMeasureEnabled(boolean r3) {
            this.P.mRecycleOnMeasure = r3;
            return this;
        }

        public Builder setSingleChoiceItems(@ArrayRes int r3, int r4, DialogInterface.OnClickListener r5) {
            AlertController.AlertParams r6 = this.P;
            r6.mItems = r6.mContext.getResources().getTextArray(r3);
            AlertController.AlertParams r7 = this.P;
            r7.mOnClickListener = r5;
            r7.mCheckedItem = r4;
            r7.mIsSingleChoice = true;
            return this;
        }

        public Builder setTitle(@StringRes int r3) {
            AlertController.AlertParams r4 = this.P;
            r4.mTitle = r4.mContext.getText(r3);
            return this;
        }

        public Builder setView(int r3) {
            AlertController.AlertParams r4 = this.P;
            r4.mView = null;
            r4.mViewLayoutResId = r3;
            r4.mViewSpacingSpecified = false;
            return this;
        }

        public AlertDialog show() {
            AlertDialog r3 = create();
            r3.show();
            return r3;
        }

        public Builder(@NonNull Context r4, @StyleRes int r5) {
            this.P = new AlertController.AlertParams(new ContextThemeWrapper(r4, AlertDialog.resolveDialogTheme(r4, r5)));
            this.mTheme = r5;
        }

        public Builder setIcon(@Nullable Drawable r3) {
            this.P.mIcon = r3;
            return this;
        }

        public Builder setMessage(@Nullable CharSequence r3) {
            this.P.mMessage = r3;
            return this;
        }

        public Builder setTitle(@Nullable CharSequence r3) {
            this.P.mTitle = r3;
            return this;
        }

        public Builder setItems(CharSequence[] r3, DialogInterface.OnClickListener r4) {
            AlertController.AlertParams r5 = this.P;
            r5.mItems = r3;
            r5.mOnClickListener = r4;
            return this;
        }

        public Builder setNegativeButton(CharSequence r3, DialogInterface.OnClickListener r4) {
            AlertController.AlertParams r5 = this.P;
            r5.mNegativeButtonText = r3;
            r5.mNegativeButtonListener = r4;
            return this;
        }

        public Builder setNeutralButton(CharSequence r3, DialogInterface.OnClickListener r4) {
            AlertController.AlertParams r5 = this.P;
            r5.mNeutralButtonText = r3;
            r5.mNeutralButtonListener = r4;
            return this;
        }

        public Builder setPositiveButton(CharSequence r3, DialogInterface.OnClickListener r4) {
            AlertController.AlertParams r5 = this.P;
            r5.mPositiveButtonText = r3;
            r5.mPositiveButtonListener = r4;
            return this;
        }

        public Builder setView(View r3) {
            AlertController.AlertParams r4 = this.P;
            r4.mView = r3;
            r4.mViewLayoutResId = 0;
            r4.mViewSpacingSpecified = false;
            return this;
        }

        public Builder setMultiChoiceItems(CharSequence[] r3, boolean[] r4, DialogInterface.OnMultiChoiceClickListener r5) {
            AlertController.AlertParams r6 = this.P;
            r6.mItems = r3;
            r6.mOnCheckboxClickListener = r5;
            r6.mCheckedItems = r4;
            r6.mIsMultiChoice = true;
            return this;
        }

        public Builder setSingleChoiceItems(Cursor r3, int r4, String r5, DialogInterface.OnClickListener r6) {
            AlertController.AlertParams r7 = this.P;
            r7.mCursor = r3;
            r7.mOnClickListener = r6;
            r7.mCheckedItem = r4;
            r7.mLabelColumn = r5;
            r7.mIsSingleChoice = true;
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        @Deprecated
        public Builder setView(View r3, int r4, int r5, int r6, int r7) {
            AlertController.AlertParams r8 = this.P;
            r8.mView = r3;
            r8.mViewLayoutResId = 0;
            r8.mViewSpacingSpecified = true;
            r8.mViewSpacingLeft = r4;
            r8.mViewSpacingTop = r5;
            r8.mViewSpacingRight = r6;
            r8.mViewSpacingBottom = r7;
            return this;
        }

        public Builder setMultiChoiceItems(Cursor r3, String r4, String r5, DialogInterface.OnMultiChoiceClickListener r6) {
            AlertController.AlertParams r7 = this.P;
            r7.mCursor = r3;
            r7.mOnCheckboxClickListener = r6;
            r7.mIsCheckedColumn = r4;
            r7.mLabelColumn = r5;
            r7.mIsMultiChoice = true;
            return this;
        }

        public Builder setSingleChoiceItems(CharSequence[] r3, int r4, DialogInterface.OnClickListener r5) {
            AlertController.AlertParams r6 = this.P;
            r6.mItems = r3;
            r6.mOnClickListener = r5;
            r6.mCheckedItem = r4;
            r6.mIsSingleChoice = true;
            return this;
        }

        public Builder setSingleChoiceItems(ListAdapter r3, int r4, DialogInterface.OnClickListener r5) {
            AlertController.AlertParams r6 = this.P;
            r6.mAdapter = r3;
            r6.mOnClickListener = r5;
            r6.mCheckedItem = r4;
            r6.mIsSingleChoice = true;
            return this;
        }
    }

    protected AlertDialog(@NonNull Context r3) {
        this(r3, 0);
    }

    static int resolveDialogTheme(@NonNull Context r3, @StyleRes int r4) {
        if (((r4 >>> 24) & 255) < 1) goto L5;
        return r4;
    L5:
        TypedValue r5 = new TypedValue();
        r3.getTheme().resolveAttribute(R.attr.alertDialogTheme, r5, true);
        return r5.resourceId;
    }

    public Button getButton(int r3) {
        return this.mAlert.getButton(r3);
    }

    public ListView getListView() {
        return this.mAlert.getListView();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    protected void onCreate(Bundle r3) {
        super.onCreate(r3);
        this.mAlert.installContent();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r3, KeyEvent r4) {
        if (this.mAlert.onKeyDown(r3, r4) == false) goto L7;
        return true;
    L7:
        return super.onKeyDown(r3, r4);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int r3, KeyEvent r4) {
        if (this.mAlert.onKeyUp(r3, r4) == false) goto L7;
        return true;
    L7:
        return super.onKeyUp(r3, r4);
    }

    public void setButton(int r7, CharSequence r8, Message r9) {
        this.mAlert.setButton(r7, r8, null, r9, null);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    void setButtonPanelLayoutHint(int r3) {
        this.mAlert.setButtonPanelLayoutHint(r3);
    }

    public void setCustomTitle(View r3) {
        this.mAlert.setCustomTitle(r3);
    }

    public void setIcon(int r3) {
        this.mAlert.setIcon(r3);
    }

    public void setIconAttribute(int r4) {
        TypedValue r3 = new TypedValue();
        getContext().getTheme().resolveAttribute(r4, r3, true);
        this.mAlert.setIcon(r3.resourceId);
    }

    public void setMessage(CharSequence r3) {
        this.mAlert.setMessage(r3);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setTitle(CharSequence r3) {
        super.setTitle(r3);
        this.mAlert.setTitle(r3);
    }

    public void setView(View r3) {
        this.mAlert.setView(r3);
    }

    protected AlertDialog(@NonNull Context r3, @StyleRes int r4) {
        super(r3, resolveDialogTheme(r3, r4));
        this.mAlert = new AlertController(getContext(), this, getWindow());
    }

    public void setButton(int r7, CharSequence r8, DialogInterface.OnClickListener r9) {
        this.mAlert.setButton(r7, r8, r9, null, null);
    }

    public void setIcon(Drawable r3) {
        this.mAlert.setIcon(r3);
    }

    public void setView(View r7, int r8, int r9, int r10, int r11) {
        this.mAlert.setView(r7, r8, r9, r10, r11);
    }

    public void setButton(int r7, CharSequence r8, Drawable r9, DialogInterface.OnClickListener r10) {
        this.mAlert.setButton(r7, r8, r10, null, r9);
    }

    protected AlertDialog(@NonNull Context r3, boolean r4, @Nullable DialogInterface.OnCancelListener r5) {
        this(r3, 0);
        setCancelable(r4);
        setOnCancelListener(r5);
    }
}
