package com.simplemobiletools.commons.extensions;

import android.database.Cursor;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroid/database/Cursor;", "", "key", "kotlin.jvm.PlatformType", "c", "(Landroid/database/Cursor;Ljava/lang/String;)Ljava/lang/String;", "", "a", "(Landroid/database/Cursor;Ljava/lang/String;)I", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/database/Cursor;Ljava/lang/String;)J", "common_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CursorKt {
    public static final int a(Cursor r3, String r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "key");
        return r3.getInt(r3.getColumnIndex(r4));
    }

    public static final long b(Cursor r3, String r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "key");
        return r3.getLong(r3.getColumnIndex(r4));
    }

    public static final String c(Cursor r3, String r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "key");
        return r3.getString(r3.getColumnIndex(r4));
    }
}
