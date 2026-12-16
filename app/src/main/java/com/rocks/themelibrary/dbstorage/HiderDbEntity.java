package com.rocks.themelibrary.dbstorage;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Entity
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/rocks/themelibrary/dbstorage/HiderDbEntity;", "", "id", "", "oldPath", "", "newPath", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "getId", "()J", "getOldPath", "()Ljava/lang/String;", "setOldPath", "(Ljava/lang/String;)V", "getNewPath", "setNewPath", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HiderDbEntity {

    @PrimaryKey
    private final long id;

    @Nullable
    private String newPath;

    @Nullable
    private String oldPath;

    public HiderDbEntity(long r3, @Nullable String r4, @Nullable String r5) {
        this.id = r3;
        this.oldPath = r4;
        this.newPath = r5;
    }

    public static /* synthetic */ HiderDbEntity copy$default(HiderDbEntity r3, long r4, String r5, String r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r4 = r3.id;
    L6:
        if ((r7 & 2) == 0) goto L9;
        r5 = r3.oldPath;
    L9:
        if ((r7 & 4) == 0) goto L12;
        r6 = r3.newPath;
    L12:
        return r3.copy(r4, r5, r6);
    }

    public final long component1() {
        return this.id;
    }

    @Nullable
    public final String component2() {
        return this.oldPath;
    }

    @Nullable
    public final String component3() {
        return this.newPath;
    }

    @NotNull
    public final HiderDbEntity copy(long r3, @Nullable String r4, @Nullable String r5) {
        return new HiderDbEntity(r3, r4, r5);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof HiderDbEntity) == true) goto L8;
        return false;
    L8:
        HiderDbEntity r9 = (HiderDbEntity) r8;
        if (this.id == r9.id) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.oldPath, r9.oldPath) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.newPath, r9.newPath) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final long getId() {
        return this.id;
    }

    @Nullable
    public final String getNewPath() {
        return this.newPath;
    }

    @Nullable
    public final String getOldPath() {
        return this.oldPath;
    }

    public int hashCode() {
        int r3 = Long.hashCode(this.id) * 31;
        String r4 = this.oldPath;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.newPath;
        if (r8 == null) goto L11;
        r5 = r8.hashCode();
    L11:
        return r7 + r5;
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final void setNewPath(@Nullable String r3) {
        this.newPath = r3;
    }

    public final void setOldPath(@Nullable String r3) {
        this.oldPath = r3;
    }

    @NotNull
    public String toString() {
        return "HiderDbEntity(id=" + this.id + ", oldPath=" + this.oldPath + ", newPath=" + this.newPath + ")";
    }
}
