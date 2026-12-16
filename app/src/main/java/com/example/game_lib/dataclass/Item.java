package com.example.game_lib.dataclass;

import androidx.annotation.Keep;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006%"}, d2 = {"Lcom/example/game_lib/dataclass/Item;", "", "id", "", "zipFile", "version", "imgIcon", "title", "url", "playIcon", "cardColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getZipFile", "getVersion", "getImgIcon", "getTitle", "getUrl", "getPlayIcon", "getCardColor", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Game_lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Item {

    @Nullable
    private final String cardColor;

    @Nullable
    private final String id;

    @Nullable
    private final String imgIcon;

    @Nullable
    private final String playIcon;

    @Nullable
    private final String title;

    @Nullable
    private final String url;

    @Nullable
    private final String version;

    @Nullable
    private final String zipFile;

    public Item(@Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable String r9, @Nullable String r10) {
        this.id = r3;
        this.zipFile = r4;
        this.version = r5;
        this.imgIcon = r6;
        this.title = r7;
        this.url = r8;
        this.playIcon = r9;
        this.cardColor = r10;
    }

    public static /* synthetic */ Item copy$default(Item r3, String r4, String r5, String r6, String r7, String r8, String r9, String r10, String r11, int r12, Object r13) {
        if ((r12 & 1) == 0) goto L6;
        r4 = r3.id;
    L6:
        if ((r12 & 2) == 0) goto L9;
        r5 = r3.zipFile;
    L9:
        if ((r12 & 4) == 0) goto L12;
        r6 = r3.version;
    L12:
        if ((r12 & 8) == 0) goto L15;
        r7 = r3.imgIcon;
    L15:
        if ((r12 & 16) == 0) goto L18;
        r8 = r3.title;
    L18:
        if ((r12 & 32) == 0) goto L21;
        r9 = r3.url;
    L21:
        if ((r12 & 64) == 0) goto L24;
        r10 = r3.playIcon;
    L24:
        if ((r12 & 128) == 0) goto L26;
        r11 = r3.cardColor;
    L26:
        String r14 = r10;
        String r15 = r11;
        String r16 = r8;
        String r17 = r9;
        String r18 = r6;
        String r19 = r7;
        return r3.copy(r4, r5, r18, r19, r16, r17, r14, r15);
    }

    @Nullable
    public final String component1() {
        return this.id;
    }

    @Nullable
    public final String component2() {
        return this.zipFile;
    }

    @Nullable
    public final String component3() {
        return this.version;
    }

    @Nullable
    public final String component4() {
        return this.imgIcon;
    }

    @Nullable
    public final String component5() {
        return this.title;
    }

    @Nullable
    public final String component6() {
        return this.url;
    }

    @Nullable
    public final String component7() {
        return this.playIcon;
    }

    @Nullable
    public final String component8() {
        return this.cardColor;
    }

    @NotNull
    public final Item copy(@Nullable String r10, @Nullable String r11, @Nullable String r12, @Nullable String r13, @Nullable String r14, @Nullable String r15, @Nullable String r16, @Nullable String r17) {
        return new Item(r10, r11, r12, r13, r14, r15, r16, r17);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Item) == true) goto L8;
        return false;
    L8:
        Item r6 = (Item) r5;
        if (Intrinsics.c(this.id, r6.id) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.zipFile, r6.zipFile) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.version, r6.version) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.imgIcon, r6.imgIcon) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.title, r6.title) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.url, r6.url) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.playIcon, r6.playIcon) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.cardColor, r6.cardColor) == true) goto L32;
        return false;
    L32:
        return true;
    }

    @Nullable
    public final String getCardColor() {
        return this.cardColor;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getImgIcon() {
        return this.imgIcon;
    }

    @Nullable
    public final String getPlayIcon() {
        return this.playIcon;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    public final String getVersion() {
        return this.version;
    }

    @Nullable
    public final String getZipFile() {
        return this.zipFile;
    }

    public int hashCode() {
        String r3 = this.id;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.zipFile;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.version;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        String r13 = this.imgIcon;
        if (r13 != null) goto L17;
        int r14 = 0;
    L18:
        int r15 = (r12 + r14) * 31;
        String r16 = this.title;
        if (r16 != null) goto L21;
        int r17 = 0;
    L22:
        int r18 = (r15 + r17) * 31;
        String r19 = this.url;
        if (r19 != null) goto L25;
        int r20 = 0;
    L26:
        int r21 = (r18 + r20) * 31;
        String r22 = this.playIcon;
        if (r22 != null) goto L29;
        int r23 = 0;
    L30:
        int r24 = (r21 + r23) * 31;
        String r25 = this.cardColor;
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

    @NotNull
    public String toString() {
        return "Item(id=" + this.id + ", zipFile=" + this.zipFile + ", version=" + this.version + ", imgIcon=" + this.imgIcon + ", title=" + this.title + ", url=" + this.url + ", playIcon=" + this.playIcon + ", cardColor=" + this.cardColor + ")";
    }

    public /* synthetic */ Item(String r11, String r12, String r13, String r14, String r15, String r16, String r17, String r18, int r19, DefaultConstructorMarker r20) {
        if ((r19 & 128) == 0) goto L6;
        String r9 = null;
    L7:
        this(r11, r12, r13, r14, r15, r16, r17, r9);
        return;
    L6:
        r9 = r18;
        goto L7
    }
}
