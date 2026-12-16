package com.rocks.themelibrary.notification;

import android.content.Context;
import android.os.Build;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.widget.Toast;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/rocks/themelibrary/notification/SettingsFeedback;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "text", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;Ljava/lang/CharSequence;)V", "a", "(Landroid/content/Context;)V", "Landroid/widget/Toast;", "Landroid/widget/Toast;", "current", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class SettingsFeedback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SettingsFeedback f76387a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Toast f76388b;

    static {
        f76387a = new SettingsFeedback();
    }

    private SettingsFeedback() {
    }

    public static final void a(Context r5) {
        Intrinsics.h(r5, "context");
        int r3 = Build.VERSION.SDK_INT;     // Catch: Throwable -> L24
        Vibrator r4 = null;
        if (r3 < 31) goto L11;
        Object r6 = r5.getSystemService("vibrator_manager");     // Catch: Throwable -> L24
        if (r.a(r6) == false) goto L8;
        VibratorManager r7 = s.a(r6);     // Catch: Throwable -> L24
    L9:
        if (r7 == null) goto L14;
        r4 = t.a(r7);     // Catch: Throwable -> L24
    L14:
        if (r4 != null) goto L16;
        return;
    L16:
        if (r4.hasVibrator() == true) goto L19;
        return;
    L19:
        if (r3 < 26) goto L22;
        v.a(r4, u.a(150, -1));     // Catch: Throwable -> L24
        return;
    L22:
        r4.vibrate(150);     // Catch: Throwable -> L24
        return;
    L8:
        r7 = null;
        goto L9
    L11:
        Object r8 = r5.getSystemService("vibrator");     // Catch: Throwable -> L24
        if ((r8 instanceof Vibrator) == false) goto L14;
        r4 = (Vibrator) r8;     // Catch: Throwable -> L24
        goto L14
    }

    public static final void b(Context r3, CharSequence r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "text");
        Toast r5 = f76388b;
        if (r5 == null) goto L5;
        r5.cancel();
    L5:
        Toast r6 = Toast.makeText(r3.getApplicationContext(), r4, 0);
        r6.show();
        f76388b = r6;
    }
}
