package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/BrowserSignals;", "", "", "isDefaultBrowserCustomTabsCapable", "Ljava/lang/Boolean;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class BrowserSignals {

    @SerializedName("is_browser_custom_tabs_capable")
    @JvmField
    @Nullable
    public Boolean isDefaultBrowserCustomTabsCapable;

    public BrowserSignals() {
        this(0);
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof BrowserSignals) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.isDefaultBrowserCustomTabsCapable, ((BrowserSignals) r4).isDefaultBrowserCustomTabsCapable) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        Boolean r3 = this.isDefaultBrowserCustomTabsCapable;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.hashCode();
    }

    public final String toString() {
        return "BrowserSignals(isDefaultBrowserCustomTabsCapable=" + this.isDefaultBrowserCustomTabsCapable + ")";
    }

    public BrowserSignals(Boolean r3) {
        this.isDefaultBrowserCustomTabsCapable = r3;
    }

    public /* synthetic */ BrowserSignals(int r3) {
        this(null);
    }
}
