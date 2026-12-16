package com.rocks.music.widget;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\t*\u001a\u0010\r\"\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¨\u0006\u000e"}, d2 = {"Ljava/lang/Class;", "serviceClass", "Landroid/content/Context;", "context", "", "a", "(Ljava/lang/Class;Landroid/content/Context;)Z", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;)V", "c", "", "Lcom/malmstein/fenster/model/VideoFileInfo;", "VideoInfoList", "videoplayer_freeRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TypeAliasKt {
    public static final boolean a(Class r3, Context r4) {
        Intrinsics.h(r3, "serviceClass");
        Intrinsics.h(r4, "context");
        Object r5 = r4.getSystemService("activity");
        Intrinsics.f(r5, "null cannot be cast to non-null type android.app.ActivityManager");
        Iterator<ActivityManager.RunningServiceInfo> r6 = ((ActivityManager) r5).getRunningServices(Integer.MAX_VALUE).iterator();
    L4:
        if (r6.hasNext() == false) goto L9;
        ActivityManager.RunningServiceInfo r7 = r6.next();
        if (Intrinsics.c(r3.getName(), r7.service.getClassName()) == false) goto L4;
        return true;
    L9:
        return false;
    }

    public static final void b(Context r3) {
        Intrinsics.h(r3, "context");
        if (a(MediaTrackerService.class, r3) == true) goto L9;
        r3.startService(new Intent(r3, MediaTrackerService.class));     // Catch: Exception -> L6
        return;
    L10:
        return;
    }

    public static final void c(Context r3) {
        Intrinsics.h(r3, "context");
        if (a(MediaTrackerService.class, r3) == false) goto L9;
        r3.stopService(new Intent(r3, MediaTrackerService.class));     // Catch: Exception -> L6
        return;
    L10:
        return;
    }
}
