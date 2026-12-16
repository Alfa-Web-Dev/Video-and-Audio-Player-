package com.rocks.themelibrary;

import androidx.annotation.Keep;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R*\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/rocks/themelibrary/HDRFilterConfigData;", "", "freeFilterIndices", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "trialTimeInMinutes", "", "showDialog", "", "<init>", "(Ljava/util/ArrayList;JZ)V", "getFreeFilterIndices", "()Ljava/util/ArrayList;", "getTrialTimeInMinutes", "()J", "setTrialTimeInMinutes", "(J)V", "getShowDialog", "()Z", "setShowDialog", "(Z)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HDRFilterConfigData {

    @SerializedName("free_filter_indices")
    @Nullable
    private final ArrayList<Integer> freeFilterIndices;

    @SerializedName("show_dialog")
    private boolean showDialog;

    @SerializedName("trial_time")
    private long trialTimeInMinutes;

    public HDRFilterConfigData(@Nullable ArrayList<Integer> r3, long r4, boolean r5) {
        this.freeFilterIndices = r3;
        this.trialTimeInMinutes = r4;
        this.showDialog = r5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HDRFilterConfigData copy$default(HDRFilterConfigData r3, ArrayList r4, long r5, boolean r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r4 = r3.freeFilterIndices;
    L6:
        if ((r7 & 2) == 0) goto L9;
        r5 = r3.trialTimeInMinutes;
    L9:
        if ((r7 & 4) == 0) goto L12;
        r6 = r3.showDialog;
    L12:
        return r3.copy(r4, r5, r6);
    }

    @Nullable
    public final ArrayList<Integer> component1() {
        return this.freeFilterIndices;
    }

    public final long component2() {
        return this.trialTimeInMinutes;
    }

    public final boolean component3() {
        return this.showDialog;
    }

    @NotNull
    public final HDRFilterConfigData copy(@Nullable ArrayList<Integer> r3, long r4, boolean r5) {
        return new HDRFilterConfigData(r3, r4, r5);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof HDRFilterConfigData) == true) goto L8;
        return false;
    L8:
        HDRFilterConfigData r9 = (HDRFilterConfigData) r8;
        if (Intrinsics.c(this.freeFilterIndices, r9.freeFilterIndices) == true) goto L12;
        return false;
    L12:
        if (this.trialTimeInMinutes == r9.trialTimeInMinutes) goto L15;
        return false;
    L15:
        if (this.showDialog == r9.showDialog) goto L17;
        return false;
    L17:
        return true;
    }

    @Nullable
    public final ArrayList<Integer> getFreeFilterIndices() {
        return this.freeFilterIndices;
    }

    public final boolean getShowDialog() {
        return this.showDialog;
    }

    public final long getTrialTimeInMinutes() {
        return this.trialTimeInMinutes;
    }

    public int hashCode() {
        ArrayList<Integer> r3 = this.freeFilterIndices;
        if (r3 != null) goto L5;
        int r4 = 0;
    L7:
        return (((r4 * 31) + Long.hashCode(this.trialTimeInMinutes)) * 31) + Boolean.hashCode(this.showDialog);
    L5:
        r4 = r3.hashCode();
        goto L7
    }

    public final void setShowDialog(boolean r3) {
        this.showDialog = r3;
    }

    public final void setTrialTimeInMinutes(long r3) {
        this.trialTimeInMinutes = r3;
    }

    @NotNull
    public String toString() {
        return "HDRFilterConfigData(freeFilterIndices=" + this.freeFilterIndices + ", trialTimeInMinutes=" + this.trialTimeInMinutes + ", showDialog=" + this.showDialog + ")";
    }

    public /* synthetic */ HDRFilterConfigData(ArrayList r3, long r4, boolean r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 2) == 0) goto L6;
        r4 = 0;
    L6:
        if ((r6 & 4) == 0) goto L8;
        r5 = false;
    L8:
        this(r3, r4, r5);
    }
}
