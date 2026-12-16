package com.rocks.smartplaylist.data;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/rocks/smartplaylist/data/MediaFolder;", "", "path", "", "name", "itemCount", "", "lastModified", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJ)V", "getPath", "()Ljava/lang/String;", "getName", "getItemCount", "()I", "getLastModified", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "smart_playlist_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaFolder {
    private final int itemCount;
    private final long lastModified;

    @NotNull
    private final String name;

    @NotNull
    private final String path;

    public MediaFolder(@NotNull String r3, @NotNull String r4, int r5, long r6) {
        Intrinsics.h(r3, "path");
        Intrinsics.h(r4, "name");
        this.path = r3;
        this.name = r4;
        this.itemCount = r5;
        this.lastModified = r6;
    }

    public static /* synthetic */ MediaFolder copy$default(MediaFolder r3, String r4, String r5, int r6, long r7, int r8, Object r9) {
        if ((r8 & 1) == 0) goto L6;
        r4 = r3.path;
    L6:
        if ((r8 & 2) == 0) goto L9;
        r5 = r3.name;
    L9:
        if ((r8 & 4) == 0) goto L12;
        r6 = r3.itemCount;
    L12:
        if ((r8 & 8) == 0) goto L14;
        r7 = r3.lastModified;
    L14:
        long r10 = r7;
        int r11 = r6;
        String r12 = r4;
        return r3.copy(r12, r5, r11, r10);
    }

    @NotNull
    public final String component1() {
        return this.path;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.itemCount;
    }

    public final long component4() {
        return this.lastModified;
    }

    @NotNull
    public final MediaFolder copy(@NotNull String r8, @NotNull String r9, int r10, long r11) {
        Intrinsics.h(r8, "path");
        Intrinsics.h(r9, "name");
        return new MediaFolder(r8, r9, r10, r11);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof MediaFolder) == true) goto L8;
        return false;
    L8:
        MediaFolder r9 = (MediaFolder) r8;
        if (Intrinsics.c(this.path, r9.path) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.name, r9.name) == true) goto L15;
        return false;
    L15:
        if (this.itemCount == r9.itemCount) goto L18;
        return false;
    L18:
        if (this.lastModified == r9.lastModified) goto L20;
        return false;
    L20:
        return true;
    }

    public final int getItemCount() {
        return this.itemCount;
    }

    public final long getLastModified() {
        return this.lastModified;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getPath() {
        return this.path;
    }

    public int hashCode() {
        return (((((this.path.hashCode() * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.itemCount)) * 31) + Long.hashCode(this.lastModified);
    }

    @NotNull
    public String toString() {
        return "MediaFolder(path=" + this.path + ", name=" + this.name + ", itemCount=" + this.itemCount + ", lastModified=" + this.lastModified + ")";
    }
}
