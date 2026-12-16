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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001,BG\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0019\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bHÆ\u0003JX\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bHÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R.\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006-"}, d2 = {"Lcom/rocks/themelibrary/model/TopCountryResponse;", "Ljava/io/Serializable;", "headerTitle", "", "showHeaderImage", "headerImgColor", "showItemTitle", "", "list", "Ljava/util/ArrayList;", "Lcom/rocks/themelibrary/model/TopCountryResponse$TopCountryData;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/ArrayList;)V", "getHeaderTitle", "()Ljava/lang/String;", "setHeaderTitle", "(Ljava/lang/String;)V", "getShowHeaderImage", "setShowHeaderImage", "getHeaderImgColor", "setHeaderImgColor", "getShowItemTitle", "()Ljava/lang/Boolean;", "setShowItemTitle", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getList", "()Ljava/util/ArrayList;", "setList", "(Ljava/util/ArrayList;)V", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/ArrayList;)Lcom/rocks/themelibrary/model/TopCountryResponse;", "equals", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "TopCountryData", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TopCountryResponse implements Serializable {

    @SerializedName("header_img_color")
    @Expose
    @Nullable
    private String headerImgColor;

    @SerializedName("header_title")
    @Expose
    @Nullable
    private String headerTitle;

    @SerializedName("list")
    @Expose
    @NotNull
    private ArrayList<TopCountryData> list;

    @SerializedName("header_img")
    @Expose
    @Nullable
    private String showHeaderImage;

    @SerializedName("show_item_title")
    @Expose
    @Nullable
    private Boolean showItemTitle;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/rocks/themelibrary/model/TopCountryResponse$TopCountryData;", "", "itemTitle", "", "itemImage", "itemPlaylistId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getItemTitle", "()Ljava/lang/String;", "setItemTitle", "(Ljava/lang/String;)V", "getItemImage", "setItemImage", "getItemPlaylistId", "setItemPlaylistId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class TopCountryData {

        @SerializedName("itemImage")
        @Expose
        @Nullable
        private String itemImage;

        @SerializedName("itemPlaylistId")
        @Expose
        @Nullable
        private String itemPlaylistId;

        @SerializedName("itemTitle")
        @Expose
        @Nullable
        private String itemTitle;

        public TopCountryData(@Nullable String r3, @Nullable String r4, @Nullable String r5) {
            this.itemTitle = r3;
            this.itemImage = r4;
            this.itemPlaylistId = r5;
        }

        public static /* synthetic */ TopCountryData copy$default(TopCountryData r3, String r4, String r5, String r6, int r7, Object r8) {
            if ((r7 & 1) == 0) goto L6;
            r4 = r3.itemTitle;
        L6:
            if ((r7 & 2) == 0) goto L9;
            r5 = r3.itemImage;
        L9:
            if ((r7 & 4) == 0) goto L12;
            r6 = r3.itemPlaylistId;
        L12:
            return r3.copy(r4, r5, r6);
        }

        @Nullable
        public final String component1() {
            return this.itemTitle;
        }

        @Nullable
        public final String component2() {
            return this.itemImage;
        }

        @Nullable
        public final String component3() {
            return this.itemPlaylistId;
        }

        @NotNull
        public final TopCountryData copy(@Nullable String r3, @Nullable String r4, @Nullable String r5) {
            return new TopCountryData(r3, r4, r5);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof TopCountryData) == true) goto L8;
            return false;
        L8:
            TopCountryData r6 = (TopCountryData) r5;
            if (Intrinsics.c(this.itemTitle, r6.itemTitle) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.itemImage, r6.itemImage) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.itemPlaylistId, r6.itemPlaylistId) == true) goto L17;
            return false;
        L17:
            return true;
        }

        @Nullable
        public final String getItemImage() {
            return this.itemImage;
        }

        @Nullable
        public final String getItemPlaylistId() {
            return this.itemPlaylistId;
        }

        @Nullable
        public final String getItemTitle() {
            return this.itemTitle;
        }

        public int hashCode() {
            String r3 = this.itemTitle;
            int r4 = 0;
            if (r3 != null) goto L5;
            int r5 = 0;
        L6:
            int r6 = r5 * 31;
            String r7 = this.itemImage;
            if (r7 != null) goto L9;
            int r8 = 0;
        L10:
            int r9 = (r6 + r8) * 31;
            String r10 = this.itemPlaylistId;
            if (r10 == null) goto L15;
            r4 = r10.hashCode();
        L15:
            return r9 + r4;
        L9:
            r8 = r7.hashCode();
            goto L10
        L5:
            r5 = r3.hashCode();
            goto L6
        }

        public final void setItemImage(@Nullable String r3) {
            this.itemImage = r3;
        }

        public final void setItemPlaylistId(@Nullable String r3) {
            this.itemPlaylistId = r3;
        }

        public final void setItemTitle(@Nullable String r3) {
            this.itemTitle = r3;
        }

        @NotNull
        public String toString() {
            return "TopCountryData(itemTitle=" + this.itemTitle + ", itemImage=" + this.itemImage + ", itemPlaylistId=" + this.itemPlaylistId + ")";
        }
    }

    public TopCountryResponse(@Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable Boolean r6, @NotNull ArrayList<TopCountryData> r7) {
        Intrinsics.h(r7, "list");
        this.headerTitle = r3;
        this.showHeaderImage = r4;
        this.headerImgColor = r5;
        this.showItemTitle = r6;
        this.list = r7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TopCountryResponse copy$default(TopCountryResponse r3, String r4, String r5, String r6, Boolean r7, ArrayList r8, int r9, Object r10) {
        if ((r9 & 1) == 0) goto L6;
        r4 = r3.headerTitle;
    L6:
        if ((r9 & 2) == 0) goto L9;
        r5 = r3.showHeaderImage;
    L9:
        if ((r9 & 4) == 0) goto L12;
        r6 = r3.headerImgColor;
    L12:
        if ((r9 & 8) == 0) goto L15;
        r7 = r3.showItemTitle;
    L15:
        if ((r9 & 16) == 0) goto L17;
        r8 = r3.list;
    L17:
        Boolean r11 = r7;
        ArrayList r12 = r8;
        String r13 = r6;
        String r14 = r4;
        return r3.copy(r14, r5, r13, r11, r12);
    }

    @Nullable
    public final String component1() {
        return this.headerTitle;
    }

    @Nullable
    public final String component2() {
        return this.showHeaderImage;
    }

    @Nullable
    public final String component3() {
        return this.headerImgColor;
    }

    @Nullable
    public final Boolean component4() {
        return this.showItemTitle;
    }

    @NotNull
    public final ArrayList<TopCountryData> component5() {
        return this.list;
    }

    @NotNull
    public final TopCountryResponse copy(@Nullable String r8, @Nullable String r9, @Nullable String r10, @Nullable Boolean r11, @NotNull ArrayList<TopCountryData> r12) {
        Intrinsics.h(r12, "list");
        return new TopCountryResponse(r8, r9, r10, r11, r12);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof TopCountryResponse) == true) goto L8;
        return false;
    L8:
        TopCountryResponse r6 = (TopCountryResponse) r5;
        if (Intrinsics.c(this.headerTitle, r6.headerTitle) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.showHeaderImage, r6.showHeaderImage) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.headerImgColor, r6.headerImgColor) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.showItemTitle, r6.showItemTitle) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.list, r6.list) == true) goto L23;
        return false;
    L23:
        return true;
    }

    @Nullable
    public final String getHeaderImgColor() {
        return this.headerImgColor;
    }

    @Nullable
    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    @NotNull
    public final ArrayList<TopCountryData> getList() {
        return this.list;
    }

    @Nullable
    public final String getShowHeaderImage() {
        return this.showHeaderImage;
    }

    @Nullable
    public final Boolean getShowItemTitle() {
        return this.showItemTitle;
    }

    public int hashCode() {
        String r3 = this.headerTitle;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.showHeaderImage;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.headerImgColor;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        Boolean r13 = this.showItemTitle;
        if (r13 == null) goto L19;
        r4 = r13.hashCode();
    L19:
        return ((r12 + r4) * 31) + this.list.hashCode();
    L13:
        r11 = r10.hashCode();
        goto L14
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final void setHeaderImgColor(@Nullable String r3) {
        this.headerImgColor = r3;
    }

    public final void setHeaderTitle(@Nullable String r3) {
        this.headerTitle = r3;
    }

    public final void setList(@NotNull ArrayList<TopCountryData> r3) {
        Intrinsics.h(r3, "<set-?>");
        this.list = r3;
    }

    public final void setShowHeaderImage(@Nullable String r3) {
        this.showHeaderImage = r3;
    }

    public final void setShowItemTitle(@Nullable Boolean r3) {
        this.showItemTitle = r3;
    }

    @NotNull
    public String toString() {
        return "TopCountryResponse(headerTitle=" + this.headerTitle + ", showHeaderImage=" + this.showHeaderImage + ", headerImgColor=" + this.headerImgColor + ", showItemTitle=" + this.showItemTitle + ", list=" + this.list + ")";
    }
}
