package com.unity3d.services.core.extensions;

import com.unity3d.services.UnityAdsConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0001¨\u0006\u0002"}, d2 = {"toUnityMessage", "", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StringExtensionsKt {
    @NotNull
    public static final String toUnityMessage(@Nullable String r3) {
        if (r3 != null) goto L4;
        return "[Unity Ads] Internal error";
    L4:
        if (r3.length() != 0) goto L7;
        return "[Unity Ads] Internal error";
    L7:
        return UnityAdsConstants.Messages.MSG_UNITY_BASE + r3;
    }
}
