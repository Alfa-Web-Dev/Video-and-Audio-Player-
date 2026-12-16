package com.simplemobiletools.commons.extensions;

import android.view.View;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0006\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a\u001f\u0010\u000b\u001a\u00020\u0003*\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\r\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroid/view/View;", "", "beVisible", "", "c", "(Landroid/view/View;Z)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/View;)V", "a", "Lkotlin/Function0;", "callback", "e", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;)V", "d", "(Landroid/view/View;)Z", "common_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ViewKt {
    public static final void a(View r3) {
        Intrinsics.h(r3, "<this>");
        r3.setVisibility(8);
    }

    public static final void b(View r3) {
        Intrinsics.h(r3, "<this>");
        r3.setVisibility(0);
    }

    public static final void c(View r3, boolean r4) {
        Intrinsics.h(r3, "<this>");
        if (r4 == false) goto L6;
        b(r3);
        return;
    L6:
        a(r3);
    }

    public static final boolean d(View r3) {
        Intrinsics.h(r3, "<this>");
        if (r3.getVisibility() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static final void e(final View r3, final Function0 r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "callback");
        r3.getViewTreeObserver().addOnGlobalLayoutListener(new ViewKt$onGlobalLayout$1(r3, r4));
    }
}
