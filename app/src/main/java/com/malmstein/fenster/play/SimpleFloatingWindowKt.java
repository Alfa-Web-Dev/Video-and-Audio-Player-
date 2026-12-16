package com.malmstein.fenster.play;

import android.content.Context;
import android.widget.Toast;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import es.dmoral.toasty.Toasty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u001b\u0010\b\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\b\u0010\u0005\u001a\u001b\u0010\t\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\t\u0010\u0005\"\u0018\u0010\f\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u000b¨\u0006\r"}, d2 = {"Landroid/content/Context;", "", PglCryptUtils.KEY_MESSAGE, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;Ljava/lang/CharSequence;)V", "d", "a", "e", "c", "Landroid/widget/Toast;", "Landroid/widget/Toast;", "toast", "texture_library_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class SimpleFloatingWindowKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Toast f50965a;

    static {
    }

    public static final void a(Context r3, CharSequence r4) {
        Intrinsics.h(r3, "<this>");
        if (r4 == null) goto L6;
        Toasty.success(r3, r4, 1).show();
        return;
    }

    public static final void b(Context r3, CharSequence r4) {
        Intrinsics.h(r3, "<this>");
        if (r4 == null) goto L9;
        Toast r5 = f50965a;
        if (r5 == null) goto L7;
        r5.cancel();
    L7:
        Toast r6 = Toast.makeText(r3, r4, 0);
        r6.show();
        f50965a = r6;
        return;
    }

    public static final void c(Context r3, CharSequence r4) {
        Intrinsics.h(r3, "<this>");
        if (r4 == null) goto L6;
        Toasty.info(r3, r4, 0).show();
        return;
    }

    public static final void d(Context r3, CharSequence r4) {
        Intrinsics.h(r3, "<this>");
        if (r4 == null) goto L6;
        Toasty.success(r3, r4, 0).show();
        return;
    }

    public static final void e(Context r3, CharSequence r4) {
        Intrinsics.h(r3, "<this>");
        if (r4 == null) goto L6;
        Toasty.warning(r3, r4, 0).show();
        return;
    }
}
