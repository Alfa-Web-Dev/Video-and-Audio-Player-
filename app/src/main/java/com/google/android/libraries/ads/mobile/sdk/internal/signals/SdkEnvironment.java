package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/SdkEnvironment;", "", "", "isInstantApp", "Ljava/lang/Boolean;", "isPrivilegedProcess", "Z", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class SdkEnvironment {

    @SerializedName("instant_app")
    @JvmField
    @Nullable
    public Boolean isInstantApp;

    @SerializedName("is_privileged_process")
    @JvmField
    public boolean isPrivilegedProcess;

    public SdkEnvironment() {
        this(0);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof SdkEnvironment) == true) goto L8;
        return false;
    L8:
        SdkEnvironment r6 = (SdkEnvironment) r5;
        if (Intrinsics.c(this.isInstantApp, r6.isInstantApp) == true) goto L12;
        return false;
    L12:
        if (this.isPrivilegedProcess == r6.isPrivilegedProcess) goto L14;
        return false;
    L14:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        Boolean r3 = this.isInstantApp;
        if (r3 != null) goto L5;
        int r4 = 0;
    L6:
        int r5 = r4 * 31;
        boolean r6 = this.isPrivilegedProcess;
        ?? r7 = r6;
        if (r6 == false) goto L10;
        r7 = 1;
    L10:
        return r5 + r7;
    L5:
        r4 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "SdkEnvironment(isInstantApp=" + this.isInstantApp + ", isPrivilegedProcess=" + this.isPrivilegedProcess + ")";
    }

    public SdkEnvironment(Boolean r3, boolean r4) {
        this.isInstantApp = r3;
        this.isPrivilegedProcess = r4;
    }

    public /* synthetic */ SdkEnvironment(int r3) {
        this(null, false);
    }
}
