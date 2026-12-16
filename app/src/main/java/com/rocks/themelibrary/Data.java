package com.rocks.themelibrary;

import androidx.annotation.Keep;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jy\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0011\"\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011¨\u0006-"}, d2 = {"Lcom/rocks/themelibrary/Data;", "", "category", "", "designType", "playColor", "endColor", "headerImg", "item", "", "Lcom/rocks/themelibrary/Item;", "startColor", "commonVersion", "commonGameFile", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "getDesignType", "setDesignType", "(Ljava/lang/String;)V", "getPlayColor", "getEndColor", "getHeaderImg", "getItem", "()Ljava/util/List;", "getStartColor", "getCommonVersion", "getCommonGameFile", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Data {

    @Nullable
    private final String category;

    @Nullable
    private final String commonGameFile;

    @Nullable
    private final String commonVersion;

    @Nullable
    private String designType;

    @Nullable
    private final String endColor;

    @Nullable
    private final String headerImg;

    @Nullable
    private final List<Item> item;

    @Nullable
    private final String playColor;

    @NotNull
    private final String startColor;

    public Data(@Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable List<Item> r8, @NotNull String r9, @Nullable String r10, @Nullable String r11) {
        Intrinsics.h(r9, "startColor");
        this.category = r3;
        this.designType = r4;
        this.playColor = r5;
        this.endColor = r6;
        this.headerImg = r7;
        this.item = r8;
        this.startColor = r9;
        this.commonVersion = r10;
        this.commonGameFile = r11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Data copy$default(Data r3, String r4, String r5, String r6, String r7, String r8, List r9, String r10, String r11, String r12, int r13, Object r14) {
        if ((r13 & 1) == 0) goto L6;
        r4 = r3.category;
    L6:
        if ((r13 & 2) == 0) goto L9;
        r5 = r3.designType;
    L9:
        if ((r13 & 4) == 0) goto L12;
        r6 = r3.playColor;
    L12:
        if ((r13 & 8) == 0) goto L15;
        r7 = r3.endColor;
    L15:
        if ((r13 & 16) == 0) goto L18;
        r8 = r3.headerImg;
    L18:
        if ((r13 & 32) == 0) goto L21;
        r9 = r3.item;
    L21:
        if ((r13 & 64) == 0) goto L24;
        r10 = r3.startColor;
    L24:
        if ((r13 & 128) == 0) goto L27;
        r11 = r3.commonVersion;
    L27:
        if ((r13 & 256) == 0) goto L29;
        r12 = r3.commonGameFile;
    L29:
        String r15 = r11;
        String r16 = r12;
        List r17 = r9;
        String r18 = r10;
        String r19 = r7;
        String r20 = r8;
        String r21 = r6;
        String r22 = r4;
        return r3.copy(r22, r5, r21, r19, r20, r17, r18, r15, r16);
    }

    @Nullable
    public final String component1() {
        return this.category;
    }

    @Nullable
    public final String component2() {
        return this.designType;
    }

    @Nullable
    public final String component3() {
        return this.playColor;
    }

    @Nullable
    public final String component4() {
        return this.endColor;
    }

    @Nullable
    public final String component5() {
        return this.headerImg;
    }

    @Nullable
    public final List<Item> component6() {
        return this.item;
    }

    @NotNull
    public final String component7() {
        return this.startColor;
    }

    @Nullable
    public final String component8() {
        return this.commonVersion;
    }

    @Nullable
    public final String component9() {
        return this.commonGameFile;
    }

    @NotNull
    public final Data copy(@Nullable String r12, @Nullable String r13, @Nullable String r14, @Nullable String r15, @Nullable String r16, @Nullable List<Item> r17, @NotNull String r18, @Nullable String r19, @Nullable String r20) {
        Intrinsics.h(r18, "startColor");
        return new Data(r12, r13, r14, r15, r16, r17, r18, r19, r20);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Data) == true) goto L8;
        return false;
    L8:
        Data r6 = (Data) r5;
        if (Intrinsics.c(this.category, r6.category) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.designType, r6.designType) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.playColor, r6.playColor) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.endColor, r6.endColor) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.headerImg, r6.headerImg) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.item, r6.item) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.startColor, r6.startColor) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.commonVersion, r6.commonVersion) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.commonGameFile, r6.commonGameFile) == true) goto L35;
        return false;
    L35:
        return true;
    }

    @Nullable
    public final String getCategory() {
        return this.category;
    }

    @Nullable
    public final String getCommonGameFile() {
        return this.commonGameFile;
    }

    @Nullable
    public final String getCommonVersion() {
        return this.commonVersion;
    }

    @Nullable
    public final String getDesignType() {
        return this.designType;
    }

    @Nullable
    public final String getEndColor() {
        return this.endColor;
    }

    @Nullable
    public final String getHeaderImg() {
        return this.headerImg;
    }

    @Nullable
    public final List<Item> getItem() {
        return this.item;
    }

    @Nullable
    public final String getPlayColor() {
        return this.playColor;
    }

    @NotNull
    public final String getStartColor() {
        return this.startColor;
    }

    public int hashCode() {
        String r3 = this.category;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.designType;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.playColor;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        String r13 = this.endColor;
        if (r13 != null) goto L17;
        int r14 = 0;
    L18:
        int r15 = (r12 + r14) * 31;
        String r16 = this.headerImg;
        if (r16 != null) goto L21;
        int r17 = 0;
    L22:
        int r18 = (r15 + r17) * 31;
        List<Item> r19 = this.item;
        if (r19 != null) goto L25;
        int r20 = 0;
    L26:
        int r21 = (((r18 + r20) * 31) + this.startColor.hashCode()) * 31;
        String r22 = this.commonVersion;
        if (r22 != null) goto L29;
        int r23 = 0;
    L30:
        int r24 = (r21 + r23) * 31;
        String r25 = this.commonGameFile;
        if (r25 == null) goto L35;
        r4 = r25.hashCode();
    L35:
        return r24 + r4;
    L29:
        r23 = r22.hashCode();
        goto L30
    L25:
        r20 = r19.hashCode();
        goto L26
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

    public final void setDesignType(@Nullable String r3) {
        this.designType = r3;
    }

    @NotNull
    public String toString() {
        return "Data(category=" + this.category + ", designType=" + this.designType + ", playColor=" + this.playColor + ", endColor=" + this.endColor + ", headerImg=" + this.headerImg + ", item=" + this.item + ", startColor=" + this.startColor + ", commonVersion=" + this.commonVersion + ", commonGameFile=" + this.commonGameFile + ")";
    }
}
