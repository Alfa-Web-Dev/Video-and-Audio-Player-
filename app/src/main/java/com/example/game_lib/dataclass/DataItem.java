package com.example.game_lib.dataclass;

import androidx.annotation.Keep;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/example/game_lib/dataclass/DataItem;", "", "imgIcon", "", "title", "url", "id", "zipFile", "version", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getImgIcon", "()Ljava/lang/String;", "getTitle", "getUrl", "getId", "getZipFile", "getVersion", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Game_lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DataItem {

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

    public DataItem(@Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8) {
        this.imgIcon = r3;
        this.title = r4;
        this.url = r5;
        this.id = r6;
        this.zipFile = r7;
        this.version = r8;
    }

    public static /* synthetic */ DataItem copy$default(DataItem r3, String r4, String r5, String r6, String r7, String r8, String r9, int r10, Object r11) {
        if ((r10 & 1) == 0) goto L6;
        r4 = r3.imgIcon;
    L6:
        if ((r10 & 2) == 0) goto L9;
        r5 = r3.title;
    L9:
        if ((r10 & 4) == 0) goto L12;
        r6 = r3.url;
    L12:
        if ((r10 & 8) == 0) goto L15;
        r7 = r3.id;
    L15:
        if ((r10 & 16) == 0) goto L18;
        r8 = r3.zipFile;
    L18:
        if ((r10 & 32) == 0) goto L20;
        r9 = r3.version;
    L20:
        String r12 = r8;
        String r13 = r9;
        String r14 = r6;
        String r15 = r7;
        return r3.copy(r4, r5, r14, r15, r12, r13);
    }

    @Nullable
    public final String component1() {
        return this.imgIcon;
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
        return this.id;
    }

    @Nullable
    public final String component5() {
        return this.zipFile;
    }

    @Nullable
    public final String component6() {
        return this.version;
    }

    @NotNull
    public final DataItem copy(@Nullable String r8, @Nullable String r9, @Nullable String r10, @Nullable String r11, @Nullable String r12, @Nullable String r13) {
        return new DataItem(r8, r9, r10, r11, r12, r13);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof DataItem) == true) goto L8;
        return false;
    L8:
        DataItem r6 = (DataItem) r5;
        if (Intrinsics.c(this.imgIcon, r6.imgIcon) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.title, r6.title) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.url, r6.url) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.id, r6.id) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.zipFile, r6.zipFile) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.version, r6.version) == true) goto L26;
        return false;
    L26:
        return true;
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
        String r13 = this.id;
        if (r13 != null) goto L17;
        int r14 = 0;
    L18:
        int r15 = (r12 + r14) * 31;
        String r16 = this.zipFile;
        if (r16 != null) goto L21;
        int r17 = 0;
    L22:
        int r18 = (r15 + r17) * 31;
        String r19 = this.version;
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

    @NotNull
    public String toString() {
        return "DataItem(imgIcon=" + this.imgIcon + ", title=" + this.title + ", url=" + this.url + ", id=" + this.id + ", zipFile=" + this.zipFile + ", version=" + this.version + ")";
    }
}
