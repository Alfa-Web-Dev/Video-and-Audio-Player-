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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001$B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0019\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR.\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/rocks/themelibrary/model/FestivalCardData;", "Ljava/io/Serializable;", "headerImg", "", "firstCard", "url", "list", "Ljava/util/ArrayList;", "Lcom/rocks/themelibrary/model/FestivalCardData$TopCountryData;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "getHeaderImg", "()Ljava/lang/String;", "setHeaderImg", "(Ljava/lang/String;)V", "getFirstCard", "setFirstCard", "getUrl", "setUrl", "getList", "()Ljava/util/ArrayList;", "setList", "(Ljava/util/ArrayList;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "TopCountryData", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FestivalCardData implements Serializable {

    @SerializedName("first_card")
    @Expose
    @Nullable
    private String firstCard;

    @SerializedName("header_img")
    @Expose
    @Nullable
    private String headerImg;

    @SerializedName("list")
    @Expose
    @NotNull
    private ArrayList<TopCountryData> list;

    @SerializedName("url")
    @Expose
    @Nullable
    private String url;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006&"}, d2 = {"Lcom/rocks/themelibrary/model/FestivalCardData$TopCountryData;", "", "itemTitle", "", "itemImage", "url", "itemDescription", "itemImage2", "itemImage3", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getItemTitle", "()Ljava/lang/String;", "setItemTitle", "(Ljava/lang/String;)V", "getItemImage", "setItemImage", "getUrl", "setUrl", "getItemDescription", "setItemDescription", "getItemImage2", "setItemImage2", "getItemImage3", "setItemImage3", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class TopCountryData {

        @SerializedName("itemDescription")
        @Expose
        @Nullable
        private String itemDescription;

        @SerializedName("itemImage")
        @Expose
        @Nullable
        private String itemImage;

        @SerializedName("itemImage2")
        @Expose
        @Nullable
        private String itemImage2;

        @SerializedName("itemImage3")
        @Expose
        @Nullable
        private String itemImage3;

        @SerializedName("itemTitle")
        @Expose
        @Nullable
        private String itemTitle;

        @SerializedName("url")
        @Expose
        @Nullable
        private String url;

        public TopCountryData(@Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8) {
            this.itemTitle = r3;
            this.itemImage = r4;
            this.url = r5;
            this.itemDescription = r6;
            this.itemImage2 = r7;
            this.itemImage3 = r8;
        }

        public static /* synthetic */ TopCountryData copy$default(TopCountryData r3, String r4, String r5, String r6, String r7, String r8, String r9, int r10, Object r11) {
            if ((r10 & 1) == 0) goto L6;
            r4 = r3.itemTitle;
        L6:
            if ((r10 & 2) == 0) goto L9;
            r5 = r3.itemImage;
        L9:
            if ((r10 & 4) == 0) goto L12;
            r6 = r3.url;
        L12:
            if ((r10 & 8) == 0) goto L15;
            r7 = r3.itemDescription;
        L15:
            if ((r10 & 16) == 0) goto L18;
            r8 = r3.itemImage2;
        L18:
            if ((r10 & 32) == 0) goto L20;
            r9 = r3.itemImage3;
        L20:
            String r12 = r8;
            String r13 = r9;
            String r14 = r6;
            String r15 = r7;
            return r3.copy(r4, r5, r14, r15, r12, r13);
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
            return this.url;
        }

        @Nullable
        public final String component4() {
            return this.itemDescription;
        }

        @Nullable
        public final String component5() {
            return this.itemImage2;
        }

        @Nullable
        public final String component6() {
            return this.itemImage3;
        }

        @NotNull
        public final TopCountryData copy(@Nullable String r8, @Nullable String r9, @Nullable String r10, @Nullable String r11, @Nullable String r12, @Nullable String r13) {
            return new TopCountryData(r8, r9, r10, r11, r12, r13);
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
            if (Intrinsics.c(this.url, r6.url) == true) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.itemDescription, r6.itemDescription) == true) goto L21;
            return false;
        L21:
            if (Intrinsics.c(this.itemImage2, r6.itemImage2) == true) goto L24;
            return false;
        L24:
            if (Intrinsics.c(this.itemImage3, r6.itemImage3) == true) goto L26;
            return false;
        L26:
            return true;
        }

        @Nullable
        public final String getItemDescription() {
            return this.itemDescription;
        }

        @Nullable
        public final String getItemImage() {
            return this.itemImage;
        }

        @Nullable
        public final String getItemImage2() {
            return this.itemImage2;
        }

        @Nullable
        public final String getItemImage3() {
            return this.itemImage3;
        }

        @Nullable
        public final String getItemTitle() {
            return this.itemTitle;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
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
            String r10 = this.url;
            if (r10 != null) goto L13;
            int r11 = 0;
        L14:
            int r12 = (r9 + r11) * 31;
            String r13 = this.itemDescription;
            if (r13 != null) goto L17;
            int r14 = 0;
        L18:
            int r15 = (r12 + r14) * 31;
            String r16 = this.itemImage2;
            if (r16 != null) goto L21;
            int r17 = 0;
        L22:
            int r18 = (r15 + r17) * 31;
            String r19 = this.itemImage3;
            if (r19 == null) goto L27;
            r4 = r19.hashCode();
        L27:
            return r18 + r4;
        L21:
            r17 = r16.hashCode();
            goto L22
        L17:
            r14 = r13.hashCode();
            goto L18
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

        public final void setItemDescription(@Nullable String r3) {
            this.itemDescription = r3;
        }

        public final void setItemImage(@Nullable String r3) {
            this.itemImage = r3;
        }

        public final void setItemImage2(@Nullable String r3) {
            this.itemImage2 = r3;
        }

        public final void setItemImage3(@Nullable String r3) {
            this.itemImage3 = r3;
        }

        public final void setItemTitle(@Nullable String r3) {
            this.itemTitle = r3;
        }

        public final void setUrl(@Nullable String r3) {
            this.url = r3;
        }

        @NotNull
        public String toString() {
            return "TopCountryData(itemTitle=" + this.itemTitle + ", itemImage=" + this.itemImage + ", url=" + this.url + ", itemDescription=" + this.itemDescription + ", itemImage2=" + this.itemImage2 + ", itemImage3=" + this.itemImage3 + ")";
        }
    }

    public FestivalCardData(@Nullable String r3, @Nullable String r4, @Nullable String r5, @NotNull ArrayList<TopCountryData> r6) {
        Intrinsics.h(r6, "list");
        this.headerImg = r3;
        this.firstCard = r4;
        this.url = r5;
        this.list = r6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FestivalCardData copy$default(FestivalCardData r3, String r4, String r5, String r6, ArrayList r7, int r8, Object r9) {
        if ((r8 & 1) == 0) goto L6;
        r4 = r3.headerImg;
    L6:
        if ((r8 & 2) == 0) goto L9;
        r5 = r3.firstCard;
    L9:
        if ((r8 & 4) == 0) goto L12;
        r6 = r3.url;
    L12:
        if ((r8 & 8) == 0) goto L15;
        r7 = r3.list;
    L15:
        return r3.copy(r4, r5, r6, r7);
    }

    @Nullable
    public final String component1() {
        return this.headerImg;
    }

    @Nullable
    public final String component2() {
        return this.firstCard;
    }

    @Nullable
    public final String component3() {
        return this.url;
    }

    @NotNull
    public final ArrayList<TopCountryData> component4() {
        return this.list;
    }

    @NotNull
    public final FestivalCardData copy(@Nullable String r3, @Nullable String r4, @Nullable String r5, @NotNull ArrayList<TopCountryData> r6) {
        Intrinsics.h(r6, "list");
        return new FestivalCardData(r3, r4, r5, r6);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof FestivalCardData) == true) goto L8;
        return false;
    L8:
        FestivalCardData r6 = (FestivalCardData) r5;
        if (Intrinsics.c(this.headerImg, r6.headerImg) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.firstCard, r6.firstCard) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.url, r6.url) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.list, r6.list) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @Nullable
    public final String getFirstCard() {
        return this.firstCard;
    }

    @Nullable
    public final String getHeaderImg() {
        return this.headerImg;
    }

    @NotNull
    public final ArrayList<TopCountryData> getList() {
        return this.list;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String r3 = this.headerImg;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.firstCard;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.url;
        if (r10 == null) goto L15;
        r4 = r10.hashCode();
    L15:
        return ((r9 + r4) * 31) + this.list.hashCode();
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final void setFirstCard(@Nullable String r3) {
        this.firstCard = r3;
    }

    public final void setHeaderImg(@Nullable String r3) {
        this.headerImg = r3;
    }

    public final void setList(@NotNull ArrayList<TopCountryData> r3) {
        Intrinsics.h(r3, "<set-?>");
        this.list = r3;
    }

    public final void setUrl(@Nullable String r3) {
        this.url = r3;
    }

    @NotNull
    public String toString() {
        return "FestivalCardData(headerImg=" + this.headerImg + ", firstCard=" + this.firstCard + ", url=" + this.url + ", list=" + this.list + ")";
    }
}
