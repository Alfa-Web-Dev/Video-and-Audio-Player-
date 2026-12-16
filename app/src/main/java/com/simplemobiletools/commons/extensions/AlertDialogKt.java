package com.simplemobiletools.commons.extensions;

import android.view.Window;
import android.widget.EditText;
import androidx.appcompat.app.AlertDialog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import v1.m;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/appcompat/app/AlertDialog;", "Landroid/widget/EditText;", "editText", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/appcompat/app/AlertDialog;Landroid/widget/EditText;)V", "common_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AlertDialogKt {
    public static /* synthetic */ Unit a(EditText r3) {
        return c(r3);
    }

    public static final void b(AlertDialog r3, final EditText r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "editText");
        Window r5 = r3.getWindow();
        Intrinsics.e(r5);
        r5.setSoftInputMode(5);
        r4.requestFocus();
        ViewKt.e(r4, new m(r4));
    }

    private static final Unit c(EditText r3) {
        r3.setSelection(r3.getText().toString().length());
        return Unit.f86163a;
    }
}
