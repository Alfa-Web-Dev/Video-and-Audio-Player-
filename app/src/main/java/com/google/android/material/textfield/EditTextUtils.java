package com.google.android.material.textfield;

import android.widget.EditText;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
class EditTextUtils {
    private EditTextUtils() {
    }

    static boolean isEditable(@NonNull EditText r3) {
        if (r3.getInputType() == 0) goto L6;
        return true;
    L6:
        return false;
    }
}
