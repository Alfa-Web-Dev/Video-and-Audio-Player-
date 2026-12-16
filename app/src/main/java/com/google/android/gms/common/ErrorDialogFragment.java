package com.google.android.gms.common;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public class ErrorDialogFragment extends DialogFragment {
    private Dialog zaa;
    private DialogInterface.OnCancelListener zab;

    @Nullable
    private Dialog zac;

    public ErrorDialogFragment() {
    }

    @NonNull
    public static ErrorDialogFragment newInstance(@NonNull Dialog r3) {
        return newInstance(r3, null);
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(@NonNull DialogInterface r3) {
        DialogInterface.OnCancelListener r4 = this.zab;
        if (r4 == null) goto L6;
        r4.onCancel(r3);
        return;
    }

    @Override // android.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle r3) {
        Dialog r4 = this.zaa;
        if (r4 != null) goto L9;
        setShowsDialog(false);
        if (this.zac != null) goto L8;
        this.zac = new AlertDialog.Builder((Context) Preconditions.checkNotNull(getActivity())).create();
    L8:
        return this.zac;
    L9:
        return r4;
    }

    @Override // android.app.DialogFragment
    public void show(@NonNull FragmentManager r3, @Nullable String r4) {
        super.show(r3, r4);
    }

    @NonNull
    public static ErrorDialogFragment newInstance(@NonNull Dialog r3, @Nullable DialogInterface.OnCancelListener r4) {
        ErrorDialogFragment r5 = new ErrorDialogFragment();
        Dialog r6 = (Dialog) Preconditions.checkNotNull(r3, "Cannot display null dialog");
        r6.setOnCancelListener(null);
        r6.setOnDismissListener(null);
        r5.zaa = r6;
        if (r4 == null) goto L5;
        r5.zab = r4;
    L5:
        return r5;
    }
}
