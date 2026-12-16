package com.example.game_lib;

import androidx.annotation.Keep;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0081\u0001\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006+"}, d2 = {"Lcom/example/game_lib/GameDialogData;", "", "imgIcon", "", "title", "url", "bannerIcon", "id", "zipFile", "version", "commonVersion", "commonGameFile", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getImgIcon", "()Ljava/lang/String;", "getTitle", "getUrl", "getBannerIcon", "getId", "getZipFile", "getVersion", "getCommonVersion", "getCommonGameFile", "getDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Game_lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GameDialogData {

    @Nullable
    private final String bannerIcon;

    @Nullable
    private final String commonGameFile;

    @Nullable
    private final String commonVersion;

    @Nullable
    private final String description;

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

    @Nullable
    private final String zipFile;

    public GameDialogData(@Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable String r9, @Nullable String r10, @Nullable String r11, @Nullable String r12) {
        this.imgIcon = r3;
        this.title = r4;
        this.url = r5;
        this.bannerIcon = r6;
        this.id = r7;
        this.zipFile = r8;
        this.version = r9;
        this.commonVersion = r10;
        this.commonGameFile = r11;
        this.description = r12;
    }

    public static /* synthetic */ GameDialogData copy$default(GameDialogData r3, String r4, String r5, String r6, String r7, String r8, String r9, String r10, String r11, String r12, String r13, int r14, Object r15) {
        if ((r14 & 1) == 0) goto L6;
        r4 = r3.imgIcon;
    L6:
        if ((r14 & 2) == 0) goto L9;
        r5 = r3.title;
    L9:
        if ((r14 & 4) == 0) goto L12;
        r6 = r3.url;
    L12:
        if ((r14 & 8) == 0) goto L15;
        r7 = r3.bannerIcon;
    L15:
        if ((r14 & 16) == 0) goto L18;
        r8 = r3.id;
    L18:
        if ((r14 & 32) == 0) goto L21;
        r9 = r3.zipFile;
    L21:
        if ((r14 & 64) == 0) goto L24;
        r10 = r3.version;
    L24:
        if ((r14 & 128) == 0) goto L27;
        r11 = r3.commonVersion;
    L27:
        if ((r14 & 256) == 0) goto L30;
        r12 = r3.commonGameFile;
    L30:
        if ((r14 & 512) == 0) goto L32;
        r13 = r3.description;
    L32:
        String r16 = r12;
        String r17 = r13;
        String r18 = r10;
        String r19 = r11;
        String r20 = r8;
        String r21 = r9;
        String r22 = r6;
        String r23 = r7;
        return r3.copy(r4, r5, r22, r23, r20, r21, r18, r19, r16, r17);
    }

    @Nullable
    public final String component1() {
        return this.imgIcon;
    }

    @Nullable
    public final String component10() {
        return this.description;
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
    public final GameDialogData copy(@Nullable String r12, @Nullable String r13, @Nullable String r14, @Nullable String r15, @Nullable String r16, @Nullable String r17, @Nullable String r18, @Nullable String r19, @Nullable String r20, @Nullable String r21) {
        return new GameDialogData(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameDialogData) == true) goto L8;
        return false;
    L8:
        GameDialogData r6 = (GameDialogData) r5;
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
        if (Intrinsics.c(this.description, r6.description) == true) goto L38;
        return false;
    L38:
        return true;
    }

    @Nullable
    public final String getBannerIcon() {
        return this.bannerIcon;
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
    public final String getDescription() {
        return this.description;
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
        String r31 = this.description;
        if (r31 == null) goto L43;
        r4 = r31.hashCode();
    L43:
        return r30 + r4;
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
        return "GameDialogData(imgIcon=" + this.imgIcon + ", title=" + this.title + ", url=" + this.url + ", bannerIcon=" + this.bannerIcon + ", id=" + this.id + ", zipFile=" + this.zipFile + ", version=" + this.version + ", commonVersion=" + this.commonVersion + ", commonGameFile=" + this.commonGameFile + ", description=" + this.description + ")";
    }

    public /* synthetic */ GameDialogData(String r13, String r14, String r15, String r16, String r17, String r18, String r19, String r20, String r21, String r22, int r23, DefaultConstructorMarker r24) {
        if ((r23 & 512) == 0) goto L6;
        String r11 = null;
    L7:
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r11);
        return;
    L6:
        r11 = r22;
        goto L7
    }
}
