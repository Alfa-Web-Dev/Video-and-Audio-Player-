package com.simplemobiletools.commons.extensions;

import com.google.android.material.timepicker.TimeModel;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "", "forceShowHours", "", "a", "(IZ)Ljava/lang/String;", "common_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class IntKt {
    public static final String a(int r9, boolean r10) {
        StringBuilder r3 = new StringBuilder(8);
        int r4 = r9 / 3600;
        int r5 = (r9 % 3600) / 60;
        int r6 = r9 % 60;
        if (r9 < 3600) goto L5;
        StringCompanionObject r11 = StringCompanionObject.f86636a;
        String r12 = String.format(Locale.getDefault(), TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(r4)}, 1));
        Intrinsics.g(r12, "format(...)");
        r3.append(r12);
        r3.append(":");
    L7:
        StringCompanionObject r13 = StringCompanionObject.f86636a;
        String r14 = String.format(Locale.getDefault(), TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(r5)}, 1));
        Intrinsics.g(r14, "format(...)");
        r3.append(r14);
        r3.append(":");
        String r15 = String.format(Locale.getDefault(), TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(r6)}, 1));
        Intrinsics.g(r15, "format(...)");
        r3.append(r15);
        String r16 = r3.toString();
        Intrinsics.g(r16, "toString(...)");
        return r16;
    L5:
        if (r10 == false) goto L7;
        r3.append("0:");
        goto L7
    }

    public static /* synthetic */ String b(int r3, boolean r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = false;
    L6:
        return a(r3, r4);
    }
}
