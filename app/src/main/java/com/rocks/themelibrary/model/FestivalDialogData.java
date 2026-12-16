package com.rocks.themelibrary.model;

import androidx.annotation.Keep;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/rocks/themelibrary/model/FestivalDialogData;", "", "title", "", "description", "festivalName", "actionButtonColor", "visibilityStatus", "", "visibilityTime", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJ)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getFestivalName", "getActionButtonColor", "getVisibilityStatus", "()Z", "getVisibilityTime", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FestivalDialogData {

    @SerializedName("action_btn_color")
    @Expose
    @NotNull
    private final String actionButtonColor;

    @SerializedName("description")
    @Expose
    @NotNull
    private final String description;

    @SerializedName("festival_name")
    @Expose
    @NotNull
    private final String festivalName;

    @SerializedName("title")
    @Expose
    @NotNull
    private final String title;

    @SerializedName("visibility_status")
    @Expose
    private final boolean visibilityStatus;

    @SerializedName("visibility_time")
    @Expose
    private final long visibilityTime;

    public FestivalDialogData(@NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, boolean r7, long r8) {
        Intrinsics.h(r3, "title");
        Intrinsics.h(r4, "description");
        Intrinsics.h(r5, "festivalName");
        Intrinsics.h(r6, "actionButtonColor");
        this.title = r3;
        this.description = r4;
        this.festivalName = r5;
        this.actionButtonColor = r6;
        this.visibilityStatus = r7;
        this.visibilityTime = r8;
    }

    public static /* synthetic */ FestivalDialogData copy$default(FestivalDialogData r3, String r4, String r5, String r6, String r7, boolean r8, long r9, int r10, Object r11) {
        if ((r10 & 1) == 0) goto L6;
        r4 = r3.title;
    L6:
        if ((r10 & 2) == 0) goto L9;
        r5 = r3.description;
    L9:
        if ((r10 & 4) == 0) goto L12;
        r6 = r3.festivalName;
    L12:
        if ((r10 & 8) == 0) goto L15;
        r7 = r3.actionButtonColor;
    L15:
        if ((r10 & 16) == 0) goto L18;
        r8 = r3.visibilityStatus;
    L18:
        if ((r10 & 32) == 0) goto L20;
        r9 = r3.visibilityTime;
    L20:
        long r12 = r9;
        String r13 = r7;
        boolean r14 = r8;
        String r15 = r6;
        String r16 = r4;
        return r3.copy(r16, r5, r15, r13, r14, r12);
    }

    @NotNull
    public final String component1() {
        return this.title;
    }

    @NotNull
    public final String component2() {
        return this.description;
    }

    @NotNull
    public final String component3() {
        return this.festivalName;
    }

    @NotNull
    public final String component4() {
        return this.actionButtonColor;
    }

    public final boolean component5() {
        return this.visibilityStatus;
    }

    public final long component6() {
        return this.visibilityTime;
    }

    @NotNull
    public final FestivalDialogData copy(@NotNull String r10, @NotNull String r11, @NotNull String r12, @NotNull String r13, boolean r14, long r15) {
        Intrinsics.h(r10, "title");
        Intrinsics.h(r11, "description");
        Intrinsics.h(r12, "festivalName");
        Intrinsics.h(r13, "actionButtonColor");
        return new FestivalDialogData(r10, r11, r12, r13, r14, r15);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof FestivalDialogData) == true) goto L8;
        return false;
    L8:
        FestivalDialogData r9 = (FestivalDialogData) r8;
        if (Intrinsics.c(this.title, r9.title) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.description, r9.description) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.festivalName, r9.festivalName) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.actionButtonColor, r9.actionButtonColor) == true) goto L21;
        return false;
    L21:
        if (this.visibilityStatus == r9.visibilityStatus) goto L24;
        return false;
    L24:
        if (this.visibilityTime == r9.visibilityTime) goto L26;
        return false;
    L26:
        return true;
    }

    @NotNull
    public final String getActionButtonColor() {
        return this.actionButtonColor;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getFestivalName() {
        return this.festivalName;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final boolean getVisibilityStatus() {
        return this.visibilityStatus;
    }

    public final long getVisibilityTime() {
        return this.visibilityTime;
    }

    public int hashCode() {
        return (((((((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.festivalName.hashCode()) * 31) + this.actionButtonColor.hashCode()) * 31) + Boolean.hashCode(this.visibilityStatus)) * 31) + Long.hashCode(this.visibilityTime);
    }

    @NotNull
    public String toString() {
        return "FestivalDialogData(title=" + this.title + ", description=" + this.description + ", festivalName=" + this.festivalName + ", actionButtonColor=" + this.actionButtonColor + ", visibilityStatus=" + this.visibilityStatus + ", visibilityTime=" + this.visibilityTime + ")";
    }
}
