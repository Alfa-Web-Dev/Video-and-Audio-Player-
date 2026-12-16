package com.rocks.themelibrary;

import android.graphics.Point;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroid/graphics/Point;", "", "a", "(Landroid/graphics/Point;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "themelibrary_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FormatAsResolutionKt {
    public static final String a(Point r3) {
        Intrinsics.h(r3, "<this>");
        return r3.x + " x " + r3.y + " " + b(r3);
    }

    public static final String b(Point r3) {
        Intrinsics.h(r3, "<this>");
        return "(" + (MathKt.d(((r3.x * r3.y) / 1000000.0f) * 10) / 10.0f) + "MP)";
    }
}
