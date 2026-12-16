package com.rocks.themelibrary.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001(B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JE\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006)"}, d2 = {"Lcom/rocks/themelibrary/model/PremiumThresholdModal;", "Ljava/io/Serializable;", "crop", "Lcom/rocks/themelibrary/model/PremiumThresholdModal$ItemModal;", "lyrics", "filter_duplicate", "cut_video", "fingerprint_in_vl", "mp3converter", "<init>", "(Lcom/rocks/themelibrary/model/PremiumThresholdModal$ItemModal;Lcom/rocks/themelibrary/model/PremiumThresholdModal$ItemModal;Lcom/rocks/themelibrary/model/PremiumThresholdModal$ItemModal;Lcom/rocks/themelibrary/model/PremiumThresholdModal$ItemModal;Lcom/rocks/themelibrary/model/PremiumThresholdModal$ItemModal;Lcom/rocks/themelibrary/model/PremiumThresholdModal$ItemModal;)V", "getCrop", "()Lcom/rocks/themelibrary/model/PremiumThresholdModal$ItemModal;", "setCrop", "(Lcom/rocks/themelibrary/model/PremiumThresholdModal$ItemModal;)V", "getLyrics", "setLyrics", "getFilter_duplicate", "setFilter_duplicate", "getCut_video", "setCut_video", "getFingerprint_in_vl", "setFingerprint_in_vl", "getMp3converter", "setMp3converter", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "ItemModal", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PremiumThresholdModal implements Serializable {

    @SerializedName("crop")
    @Expose
    @NotNull
    private ItemModal crop;

    @SerializedName("cut_video")
    @Expose
    @NotNull
    private ItemModal cut_video;

    @SerializedName("filter_duplicate")
    @Expose
    @NotNull
    private ItemModal filter_duplicate;

    @SerializedName("fingerprint_in_vl")
    @Expose
    @NotNull
    private ItemModal fingerprint_in_vl;

    @SerializedName("lyrics")
    @Expose
    @NotNull
    private ItemModal lyrics;

    @SerializedName("mp3_converter")
    @Expose
    @NotNull
    private ItemModal mp3converter;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/rocks/themelibrary/model/PremiumThresholdModal$ItemModal;", "Ljava/io/Serializable;", "threshold", "", "ad_type", "coins", "opt_option", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getThreshold", "()Ljava/lang/String;", "setThreshold", "(Ljava/lang/String;)V", "getAd_type", "setAd_type", "getCoins", "setCoins", "getOpt_option", "setOpt_option", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ItemModal implements Serializable {

        @SerializedName("ad_type")
        @Expose
        @Nullable
        private String ad_type;

        @SerializedName("coins")
        @Expose
        @Nullable
        private String coins;

        @SerializedName("opt_option")
        @Expose
        @Nullable
        private String opt_option;

        @SerializedName("threshold")
        @Expose
        @Nullable
        private String threshold;

        public ItemModal(@Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable String r6) {
            this.threshold = r3;
            this.ad_type = r4;
            this.coins = r5;
            this.opt_option = r6;
        }

        public static /* synthetic */ ItemModal copy$default(ItemModal r3, String r4, String r5, String r6, String r7, int r8, Object r9) {
            if ((r8 & 1) == 0) goto L6;
            r4 = r3.threshold;
        L6:
            if ((r8 & 2) == 0) goto L9;
            r5 = r3.ad_type;
        L9:
            if ((r8 & 4) == 0) goto L12;
            r6 = r3.coins;
        L12:
            if ((r8 & 8) == 0) goto L15;
            r7 = r3.opt_option;
        L15:
            return r3.copy(r4, r5, r6, r7);
        }

        @Nullable
        public final String component1() {
            return this.threshold;
        }

        @Nullable
        public final String component2() {
            return this.ad_type;
        }

        @Nullable
        public final String component3() {
            return this.coins;
        }

        @Nullable
        public final String component4() {
            return this.opt_option;
        }

        @NotNull
        public final ItemModal copy(@Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable String r6) {
            return new ItemModal(r3, r4, r5, r6);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof ItemModal) == true) goto L8;
            return false;
        L8:
            ItemModal r6 = (ItemModal) r5;
            if (Intrinsics.c(this.threshold, r6.threshold) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.ad_type, r6.ad_type) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.coins, r6.coins) == true) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.opt_option, r6.opt_option) == true) goto L20;
            return false;
        L20:
            return true;
        }

        @Nullable
        public final String getAd_type() {
            return this.ad_type;
        }

        @Nullable
        public final String getCoins() {
            return this.coins;
        }

        @Nullable
        public final String getOpt_option() {
            return this.opt_option;
        }

        @Nullable
        public final String getThreshold() {
            return this.threshold;
        }

        public int hashCode() {
            String r3 = this.threshold;
            int r4 = 0;
            if (r3 != null) goto L5;
            int r5 = 0;
        L6:
            int r6 = r5 * 31;
            String r7 = this.ad_type;
            if (r7 != null) goto L9;
            int r8 = 0;
        L10:
            int r9 = (r6 + r8) * 31;
            String r10 = this.coins;
            if (r10 != null) goto L13;
            int r11 = 0;
        L14:
            int r12 = (r9 + r11) * 31;
            String r13 = this.opt_option;
            if (r13 == null) goto L19;
            r4 = r13.hashCode();
        L19:
            return r12 + r4;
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

        public final void setAd_type(@Nullable String r3) {
            this.ad_type = r3;
        }

        public final void setCoins(@Nullable String r3) {
            this.coins = r3;
        }

        public final void setOpt_option(@Nullable String r3) {
            this.opt_option = r3;
        }

        public final void setThreshold(@Nullable String r3) {
            this.threshold = r3;
        }

        @NotNull
        public String toString() {
            return "ItemModal(threshold=" + this.threshold + ", ad_type=" + this.ad_type + ", coins=" + this.coins + ", opt_option=" + this.opt_option + ")";
        }
    }

    public PremiumThresholdModal(@NotNull ItemModal r3, @NotNull ItemModal r4, @NotNull ItemModal r5, @NotNull ItemModal r6, @NotNull ItemModal r7, @NotNull ItemModal r8) {
        Intrinsics.h(r3, "crop");
        Intrinsics.h(r4, "lyrics");
        Intrinsics.h(r5, "filter_duplicate");
        Intrinsics.h(r6, "cut_video");
        Intrinsics.h(r7, "fingerprint_in_vl");
        Intrinsics.h(r8, "mp3converter");
        this.crop = r3;
        this.lyrics = r4;
        this.filter_duplicate = r5;
        this.cut_video = r6;
        this.fingerprint_in_vl = r7;
        this.mp3converter = r8;
    }

    public static /* synthetic */ PremiumThresholdModal copy$default(PremiumThresholdModal r3, ItemModal r4, ItemModal r5, ItemModal r6, ItemModal r7, ItemModal r8, ItemModal r9, int r10, Object r11) {
        if ((r10 & 1) == 0) goto L6;
        r4 = r3.crop;
    L6:
        if ((r10 & 2) == 0) goto L9;
        r5 = r3.lyrics;
    L9:
        if ((r10 & 4) == 0) goto L12;
        r6 = r3.filter_duplicate;
    L12:
        if ((r10 & 8) == 0) goto L15;
        r7 = r3.cut_video;
    L15:
        if ((r10 & 16) == 0) goto L18;
        r8 = r3.fingerprint_in_vl;
    L18:
        if ((r10 & 32) == 0) goto L20;
        r9 = r3.mp3converter;
    L20:
        ItemModal r12 = r8;
        ItemModal r13 = r9;
        ItemModal r14 = r6;
        ItemModal r15 = r7;
        return r3.copy(r4, r5, r14, r15, r12, r13);
    }

    @NotNull
    public final ItemModal component1() {
        return this.crop;
    }

    @NotNull
    public final ItemModal component2() {
        return this.lyrics;
    }

    @NotNull
    public final ItemModal component3() {
        return this.filter_duplicate;
    }

    @NotNull
    public final ItemModal component4() {
        return this.cut_video;
    }

    @NotNull
    public final ItemModal component5() {
        return this.fingerprint_in_vl;
    }

    @NotNull
    public final ItemModal component6() {
        return this.mp3converter;
    }

    @NotNull
    public final PremiumThresholdModal copy(@NotNull ItemModal r9, @NotNull ItemModal r10, @NotNull ItemModal r11, @NotNull ItemModal r12, @NotNull ItemModal r13, @NotNull ItemModal r14) {
        Intrinsics.h(r9, "crop");
        Intrinsics.h(r10, "lyrics");
        Intrinsics.h(r11, "filter_duplicate");
        Intrinsics.h(r12, "cut_video");
        Intrinsics.h(r13, "fingerprint_in_vl");
        Intrinsics.h(r14, "mp3converter");
        return new PremiumThresholdModal(r9, r10, r11, r12, r13, r14);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof PremiumThresholdModal) == true) goto L8;
        return false;
    L8:
        PremiumThresholdModal r6 = (PremiumThresholdModal) r5;
        if (Intrinsics.c(this.crop, r6.crop) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.lyrics, r6.lyrics) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.filter_duplicate, r6.filter_duplicate) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.cut_video, r6.cut_video) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.fingerprint_in_vl, r6.fingerprint_in_vl) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.mp3converter, r6.mp3converter) == true) goto L26;
        return false;
    L26:
        return true;
    }

    @NotNull
    public final ItemModal getCrop() {
        return this.crop;
    }

    @NotNull
    public final ItemModal getCut_video() {
        return this.cut_video;
    }

    @NotNull
    public final ItemModal getFilter_duplicate() {
        return this.filter_duplicate;
    }

    @NotNull
    public final ItemModal getFingerprint_in_vl() {
        return this.fingerprint_in_vl;
    }

    @NotNull
    public final ItemModal getLyrics() {
        return this.lyrics;
    }

    @NotNull
    public final ItemModal getMp3converter() {
        return this.mp3converter;
    }

    public int hashCode() {
        return (((((((((this.crop.hashCode() * 31) + this.lyrics.hashCode()) * 31) + this.filter_duplicate.hashCode()) * 31) + this.cut_video.hashCode()) * 31) + this.fingerprint_in_vl.hashCode()) * 31) + this.mp3converter.hashCode();
    }

    public final void setCrop(@NotNull ItemModal r3) {
        Intrinsics.h(r3, "<set-?>");
        this.crop = r3;
    }

    public final void setCut_video(@NotNull ItemModal r3) {
        Intrinsics.h(r3, "<set-?>");
        this.cut_video = r3;
    }

    public final void setFilter_duplicate(@NotNull ItemModal r3) {
        Intrinsics.h(r3, "<set-?>");
        this.filter_duplicate = r3;
    }

    public final void setFingerprint_in_vl(@NotNull ItemModal r3) {
        Intrinsics.h(r3, "<set-?>");
        this.fingerprint_in_vl = r3;
    }

    public final void setLyrics(@NotNull ItemModal r3) {
        Intrinsics.h(r3, "<set-?>");
        this.lyrics = r3;
    }

    public final void setMp3converter(@NotNull ItemModal r3) {
        Intrinsics.h(r3, "<set-?>");
        this.mp3converter = r3;
    }

    @NotNull
    public String toString() {
        return "PremiumThresholdModal(crop=" + this.crop + ", lyrics=" + this.lyrics + ", filter_duplicate=" + this.filter_duplicate + ", cut_video=" + this.cut_video + ", fingerprint_in_vl=" + this.fingerprint_in_vl + ", mp3converter=" + this.mp3converter + ")";
    }
}
