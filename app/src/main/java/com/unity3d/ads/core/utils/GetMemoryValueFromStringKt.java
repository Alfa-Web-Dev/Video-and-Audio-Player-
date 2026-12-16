package com.unity3d.ads.core.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¨\u0006\u0004"}, d2 = {"getMemoryValueFromString", "", "memVal", "", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GetMemoryValueFromStringKt {
    public static final long getMemoryValueFromString(@Nullable String r4) {
        if (r4 != null) goto L5;
        return -1;
    L5:
        Matcher r5 = Pattern.compile("(\\d+)").matcher(r4);
        String r3 = null;
    L7:
        if (r5.find() == false) goto L9;
        r3 = r5.group(1);
        goto L7
    L9:
        if (r3 == null) goto L15;
        Long r6 = StringsKt.A(r3);
        if (r6 != null) goto L13;
        return -1;
    L13:
        return r6.longValue();
    L15:
        return -1;
    }
}
