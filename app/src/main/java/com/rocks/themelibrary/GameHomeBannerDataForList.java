package com.rocks.themelibrary;

import androidx.annotation.Keep;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u000eHÆ\u0003J\u008b\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u000eHÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006/"}, d2 = {"Lcom/rocks/themelibrary/GameHomeBannerDataForList;", "", "imgIcon", "", "title", "url", "bannerIcon", "id", "zipFile", "version", "commonVersion", "commonGameFile", "bannerType", "viewType", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getImgIcon", "()Ljava/lang/String;", "getTitle", "getUrl", "getBannerIcon", "getId", "getZipFile", "getVersion", "getCommonVersion", "getCommonGameFile", "getBannerType", "getViewType", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GameHomeBannerDataForList {

    @Nullable
    private final String bannerIcon;

    @Nullable
    private final String bannerType;

    @Nullable
    private final String commonGameFile;

    @Nullable
    private final String commonVersion;

    @Nullable
    private final String id;

    @Nullable
    private final String imgIcon;

    @Nullable
    private final String title;

    @Nullable
    private final String url;

    @Nullable
    private final String version;
    private final int viewType;

    @Nullable
    private final String zipFile;

    public GameHomeBannerDataForList(@Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable String r9, @Nullable String r10, @Nullable String r11, @Nullable String r12, int r13) {
        this.imgIcon = r3;
        this.title = r4;
        this.url = r5;
        this.bannerIcon = r6;
        this.id = r7;
        this.zipFile = r8;
        this.version = r9;
        this.commonVersion = r10;
        this.commonGameFile = r11;
        this.bannerType = r12;
        this.viewType = r13;
    }

    public static /* synthetic */ GameHomeBannerDataForList copy$default(GameHomeBannerDataForList r3, String r4, String r5, String r6, String r7, String r8, String r9, String r10, String r11, String r12, String r13, int r14, int r15, Object r16) {
        if ((r15 & 1) == 0) goto L6;
        r4 = r3.imgIcon;
    L6:
        if ((r15 & 2) == 0) goto L9;
        r5 = r3.title;
    L9:
        if ((r15 & 4) == 0) goto L12;
        r6 = r3.url;
    L12:
        if ((r15 & 8) == 0) goto L15;
        r7 = r3.bannerIcon;
    L15:
        if ((r15 & 16) == 0) goto L18;
        r8 = r3.id;
    L18:
        if ((r15 & 32) == 0) goto L21;
        r9 = r3.zipFile;
    L21:
        if ((r15 & 64) == 0) goto L24;
        r10 = r3.version;
    L24:
        if ((r15 & 128) == 0) goto L27;
        r11 = r3.commonVersion;
    L27:
        if ((r15 & 256) == 0) goto L30;
        r12 = r3.commonGameFile;
    L30:
        if ((r15 & 512) == 0) goto L33;
        r13 = r3.bannerType;
    L33:
        if ((r15 & 1024) == 0) goto L35;
        r14 = r3.viewType;
    L35:
        String r17 = r13;
        int r18 = r14;
        String r19 = r11;
        String r110 = r12;
        String r20 = r9;
        String r21 = r10;
        String r22 = r7;
        String r23 = r8;
        String r24 = r6;
        String r25 = r4;
        return r3.copy(r25, r5, r24, r22, r23, r20, r21, r19, r110, r17, r18);
    }

    @Nullable
    public final String component1() {
        return this.imgIcon;
    }

    @Nullable
    public final String component10() {
        return this.bannerType;
    }

    public final int component11() {
        return this.viewType;
    }

    @Nullable
    public final String component2() {
        return this.title;
    }

    @Nullable
    public final String component3() {
        return this.url;
    }

    @Nullable
    public final String component4() {
        return this.bannerIcon;
    }

    @Nullable
    public final String component5() {
        return this.id;
    }

    @Nullable
    public final String component6() {
        return this.zipFile;
    }

    @Nullable
    public final String component7() {
        return this.version;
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
    public final GameHomeBannerDataForList copy(@Nullable String r13, @Nullable String r14, @Nullable String r15, @Nullable String r16, @Nullable String r17, @Nullable String r18, @Nullable String r19, @Nullable String r20, @Nullable String r21, @Nullable String r22, int r23) {
        return new GameHomeBannerDataForList(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameHomeBannerDataForList) == true) goto L8;
        return false;
    L8:
        GameHomeBannerDataForList r6 = (GameHomeBannerDataForList) r5;
        if (Intrinsics.c(this.imgIcon, r6.imgIcon) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.title, r6.title) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.url, r6.url) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.bannerIcon, r6.bannerIcon) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.id, r6.id) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.zipFile, r6.zipFile) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.version, r6.version) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.commonVersion, r6.commonVersion) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.commonGameFile, r6.commonGameFile) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.bannerType, r6.bannerType) == true) goto L39;
        return false;
    L39:
        if (this.viewType == r6.viewType) goto L41;
        return false;
    L41:
        return true;
    }

    @Nullable
    public final String getBannerIcon() {
        return this.bannerIcon;
    }

    @Nullable
    public final String getBannerType() {
        return this.bannerType;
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
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getImgIcon() {
        return this.imgIcon;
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

    public final int getViewType() {
        return this.viewType;
    }

    @Nullable
    public final String getZipFile() {
        return this.zipFile;
    }

    public int hashCode() {
        String r3 = this.imgIcon;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.title;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.url;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        String r13 = this.bannerIcon;
        if (r13 != null) goto L17;
        int r14 = 0;
    L18:
        int r15 = (r12 + r14) * 31;
        String r16 = this.id;
        if (r16 != null) goto L21;
        int r17 = 0;
    L22:
        int r18 = (r15 + r17) * 31;
        String r19 = this.zipFile;
        if (r19 != null) goto L25;
        int r20 = 0;
    L26:
        int r21 = (r18 + r20) * 31;
        String r22 = this.version;
        if (r22 != null) goto L29;
        int r23 = 0;
    L30:
        int r24 = (r21 + r23) * 31;
        String r25 = this.commonVersion;
        if (r25 != null) goto L33;
        int r26 = 0;
    L34:
        int r27 = (r24 + r26) * 31;
        String r28 = this.commonGameFile;
        if (r28 != null) goto L37;
        int r29 = 0;
    L38:
        int r30 = (r27 + r29) * 31;
        String r31 = this.bannerType;
        if (r31 == null) goto L43;
        r4 = r31.hashCode();
    L43:
        return ((r30 + r4) * 31) + Integer.hashCode(this.viewType);
    L37:
        r29 = r28.hashCode();
        goto L38
    L33:
        r26 = r25.hashCode();
        goto L34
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
        return "GameHomeBannerDataForList(imgIcon=" + this.imgIcon + ", title=" + this.title + ", url=" + this.url + ", bannerIcon=" + this.bannerIcon + ", id=" + this.id + ", zipFile=" + this.zipFile + ", version=" + this.version + ", commonVersion=" + this.commonVersion + ", commonGameFile=" + this.commonGameFile + ", bannerType=" + this.bannerType + ", viewType=" + this.viewType + ")";
    }
}
