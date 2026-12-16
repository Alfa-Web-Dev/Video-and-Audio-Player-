package com.simplemobiletools.commons.helpers;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/simplemobiletools/commons/helpers/AlphanumericComparator;", "", "<init>", "()V", "", TypedValues.Custom.S_STRING, "", "length", "marker", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;II)Ljava/lang/String;", "", "ch", "", "c", "(C)Z", "string1", "string2", "a", "(Ljava/lang/String;Ljava/lang/String;)I", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AlphanumericComparator {
    public AlphanumericComparator() {
    }

    private final String b(String r4, int r5, int r6) {
        StringBuilder r3 = new StringBuilder();
        char r7 = r4.charAt(r6);
        r3.append(r7);
        int r8 = r6 + 1;
        if (c(r7) == false) goto L9;
    L4:
        if (r8 >= r5) goto L14;
        char r9 = r4.charAt(r8);
        if (c(r9) == false) goto L14;
        r3.append(r9);
        r8 = r8 + 1;
    L14:
        String r10 = r3.toString();
        Intrinsics.g(r10, "toString(...)");
        return r10;
    L9:
        if (r8 >= r5) goto L14;
        char r11 = r4.charAt(r8);
        if (c(r11) == true) goto L14;
        r3.append(r11);
        r8 = r8 + 1;
        goto L9
    }

    private final boolean c(char r3) {
        if ('0' <= r3) goto L5;
    L8:
        return false;
    L5:
        if (r3 >= ':') goto L8;
        return true;
    }

    public final int a(String r12, String r13) {
        Intrinsics.h(r12, "string1");
        Intrinsics.h(r13, "string2");
        int r3 = r12.length();
        int r4 = r13.length();
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r5 >= r3) goto L21;
        if (r6 >= r4) goto L21;
        String r7 = b(r12, r3, r5);
        r5 = r5 + r7.length();
        String r8 = b(r13, r4, r6);
        r6 = r6 + r8.length();
        if (c(r7.charAt(0)) == true) goto L8;
    L17:
        int r9 = r7.compareTo(r8);
    L18:
        if (r9 == 0) goto L3;
        return r9;
    L8:
        if (c(r8.charAt(0)) == false) goto L17;
        int r10 = r7.length();
        r9 = r10 - r8.length();
        if (r9 != 0) goto L18;
        int r11 = 0;
    L12:
        if (r11 >= r10) goto L18;
        r9 = r7.charAt(r11) - r8.charAt(r11);
        if (r9 != 0) goto L15;
        r11 = r11 + 1;
        goto L12
    L15:
        return r9;
    L21:
        return r3 - r4;
    }
}
