package com.rareprob.core_pulgin.plugins.reward.presentation.state;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/reward/presentation/state/ThemeDataState;", "", "", "", "Lcom/rareprob/core_pulgin/plugins/reward/domain/model/ThemeData;", "themeDataMap", "", "isLoading", "<init>", "(Ljava/util/Map;Z)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Map;", "()Ljava/util/Map;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "()Z", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThemeDataState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f59706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f59707b;

    public ThemeDataState(Map r3, boolean r4) {
        Intrinsics.h(r3, "themeDataMap");
        this.f59706a = r3;
        this.f59707b = r4;
    }

    public final Map a() {
        return this.f59706a;
    }

    public final boolean b() {
        return this.f59707b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ThemeDataState) == true) goto L8;
        return false;
    L8:
        ThemeDataState r6 = (ThemeDataState) r5;
        if (Intrinsics.c(this.f59706a, r6.f59706a) == true) goto L12;
        return false;
    L12:
        if (this.f59707b == r6.f59707b) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.f59706a.hashCode() * 31) + Boolean.hashCode(this.f59707b);
    }

    public String toString() {
        return "ThemeDataState(themeDataMap=" + this.f59706a + ", isLoading=" + this.f59707b + ")";
    }

    public /* synthetic */ ThemeDataState(Map r3, boolean r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r3 = MapsKt.j();
    L6:
        if ((r5 & 2) == 0) goto L8;
        r4 = false;
    L8:
        this(r3, r4);
    }
}
