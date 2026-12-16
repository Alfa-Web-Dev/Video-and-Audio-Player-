package com.rocks.themelibrary.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/rocks/themelibrary/model/HowToUseResponse;", "Ljava/io/Serializable;", "fbData", "Ljava/util/ArrayList;", "Lcom/rocks/themelibrary/model/Data;", "instaData", "<init>", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "getFbData", "()Ljava/util/ArrayList;", "setFbData", "(Ljava/util/ArrayList;)V", "getInstaData", "setInstaData", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HowToUseResponse implements Serializable {

    @SerializedName("fb")
    @Expose
    @NotNull
    private ArrayList<Data> fbData;

    @SerializedName("insta")
    @Expose
    @NotNull
    private ArrayList<Data> instaData;

    public HowToUseResponse(@NotNull ArrayList<Data> r3, @NotNull ArrayList<Data> r4) {
        Intrinsics.h(r3, "fbData");
        Intrinsics.h(r4, "instaData");
        this.fbData = r3;
        this.instaData = r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HowToUseResponse copy$default(HowToUseResponse r3, ArrayList r4, ArrayList r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r4 = r3.fbData;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r5 = r3.instaData;
    L9:
        return r3.copy(r4, r5);
    }

    @NotNull
    public final ArrayList<Data> component1() {
        return this.fbData;
    }

    @NotNull
    public final ArrayList<Data> component2() {
        return this.instaData;
    }

    @NotNull
    public final HowToUseResponse copy(@NotNull ArrayList<Data> r3, @NotNull ArrayList<Data> r4) {
        Intrinsics.h(r3, "fbData");
        Intrinsics.h(r4, "instaData");
        return new HowToUseResponse(r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof HowToUseResponse) == true) goto L8;
        return false;
    L8:
        HowToUseResponse r6 = (HowToUseResponse) r5;
        if (Intrinsics.c(this.fbData, r6.fbData) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.instaData, r6.instaData) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @NotNull
    public final ArrayList<Data> getFbData() {
        return this.fbData;
    }

    @NotNull
    public final ArrayList<Data> getInstaData() {
        return this.instaData;
    }

    public int hashCode() {
        return (this.fbData.hashCode() * 31) + this.instaData.hashCode();
    }

    public final void setFbData(@NotNull ArrayList<Data> r3) {
        Intrinsics.h(r3, "<set-?>");
        this.fbData = r3;
    }

    public final void setInstaData(@NotNull ArrayList<Data> r3) {
        Intrinsics.h(r3, "<set-?>");
        this.instaData = r3;
    }

    @NotNull
    public String toString() {
        return "HowToUseResponse(fbData=" + this.fbData + ", instaData=" + this.instaData + ")";
    }
}
