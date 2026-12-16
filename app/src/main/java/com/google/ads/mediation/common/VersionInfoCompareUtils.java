package com.google.ads.mediation.common;

import com.google.android.gms.ads.VersionInfo;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¨\u0006\b"}, d2 = {"Lcom/google/ads/mediation/common/VersionInfoCompareUtils;", "", "()V", "isVersionGreaterThanOrEqualTo", "", "version1", "Lcom/google/android/gms/ads/VersionInfo;", "version2", "common_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class VersionInfoCompareUtils {

    @NotNull
    public static final VersionInfoCompareUtils INSTANCE = null;

    static {
        INSTANCE = new VersionInfoCompareUtils();
    }

    private VersionInfoCompareUtils() {
    }

    @JvmStatic
    public static final boolean isVersionGreaterThanOrEqualTo(@NotNull VersionInfo r4, @NotNull VersionInfo r5) {
        Intrinsics.h(r4, "version1");
        Intrinsics.h(r5, "version2");
        if (r4.getMajorVersion() <= r5.getMajorVersion()) goto L6;
        return true;
    L6:
        if (r4.getMajorVersion() == r5.getMajorVersion()) goto L8;
    L15:
        return false;
    L8:
        if (r4.getMinorVersion() <= r5.getMinorVersion()) goto L11;
        return true;
    L11:
        if (r4.getMinorVersion() != r5.getMinorVersion()) goto L15;
        if (r4.getMicroVersion() < r5.getMicroVersion()) goto L15;
        return true;
    }
}
