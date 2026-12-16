package com.simplemobiletools.commons.extensions;

import androidx.documentfile.provider.DocumentFile;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u0019\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Landroidx/documentfile/provider/DocumentFile;", "", "countHiddenItems", "", "d", "(Landroidx/documentfile/provider/DocumentFile;Z)J", "dir", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "c", "(Landroidx/documentfile/provider/DocumentFile;Z)I", "a", "common_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DocumentFileKt {
    private static final int a(DocumentFile r8, boolean r9) {
        if (r8.exists() == false) goto L15;
        DocumentFile[] r10 = r8.listFiles();
        Intrinsics.g(r10, "listFiles(...)");
        int r3 = r10.length;
        int r4 = 0;
        int r5 = 0;
    L5:
        if (r4 >= r3) goto L14;
        DocumentFile r6 = r10[r4];
        if (r6.isDirectory() == false) goto L9;
        Intrinsics.e(r6);
        r5 = (r5 + 1) + a(r6, r9);
    L13:
        r4 = r4 + 1;
        goto L5
    L9:
        String r7 = r6.getName();
        Intrinsics.e(r7);
        if (StringsKt.a0(r7, ".", false, 2, null) == false) goto L12;
        if (r9 == false) goto L13;
    L12:
        r5 = r5 + 1;
        goto L13
    L14:
        return r5;
    L15:
        return 0;
    }

    private static final long b(DocumentFile r10, boolean r11) {
        long r3 = 0;
        if (r10.exists() == false) goto L15;
        DocumentFile[] r12 = r10.listFiles();
        Intrinsics.g(r12, "listFiles(...)");
        int r4 = r12.length;
        int r5 = 0;
    L5:
        if (r5 >= r4) goto L15;
        DocumentFile r6 = r12[r5];
        if (r6.isDirectory() == false) goto L10;
        Intrinsics.e(r6);
        long r7 = b(r6, r11);
    L9:
        r3 = r3 + r7;
    L14:
        r5 = r5 + 1;
        goto L5
    L10:
        String r8 = r6.getName();
        Intrinsics.e(r8);
        if (StringsKt.a0(r8, ".", false, 2, null) == false) goto L13;
        if (r11 == false) goto L14;
    L13:
        r7 = r6.length();
    L15:
        return r3;
    }

    public static final int c(DocumentFile r3, boolean r4) {
        Intrinsics.h(r3, "<this>");
        if (r3.isDirectory() == true) goto L5;
        return 1;
    L5:
        return a(r3, r4);
    }

    public static final long d(DocumentFile r3, boolean r4) {
        Intrinsics.h(r3, "<this>");
        if (r3.isDirectory() == false) goto L7;
        return b(r3, r4);
    L7:
        return r3.length();
    }
}
