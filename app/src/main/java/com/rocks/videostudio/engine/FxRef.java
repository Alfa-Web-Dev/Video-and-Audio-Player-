package com.rocks.videostudio.engine;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/rocks/videostudio/engine/FxRef;", "", "id", "", TypedValues.TransitionType.S_FROM, "", TypedValues.TransitionType.S_TO, "<init>", "(Ljava/lang/String;FF)V", "getId", "()Ljava/lang/String;", "getFrom", "()F", "getTo", "isActive", "", "t", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FxRef {
    private final float from;

    @NotNull
    private final String id;
    private final float to;

    public FxRef(@NotNull String r3, float r4, float r5) {
        Intrinsics.h(r3, "id");
        this.id = r3;
        this.from = r4;
        this.to = r5;
    }

    public static /* synthetic */ FxRef copy$default(FxRef r3, String r4, float r5, float r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r4 = r3.id;
    L6:
        if ((r7 & 2) == 0) goto L9;
        r5 = r3.from;
    L9:
        if ((r7 & 4) == 0) goto L12;
        r6 = r3.to;
    L12:
        return r3.copy(r4, r5, r6);
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    public final float component2() {
        return this.from;
    }

    public final float component3() {
        return this.to;
    }

    @NotNull
    public final FxRef copy(@NotNull String r3, float r4, float r5) {
        Intrinsics.h(r3, "id");
        return new FxRef(r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof FxRef) == true) goto L8;
        return false;
    L8:
        FxRef r6 = (FxRef) r5;
        if (Intrinsics.c(this.id, r6.id) == true) goto L12;
        return false;
    L12:
        if (Float.compare(this.from, r6.from) == 0) goto L15;
        return false;
    L15:
        if (Float.compare(this.to, r6.to) == 0) goto L17;
        return false;
    L17:
        return true;
    }

    public final float getFrom() {
        return this.from;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final float getTo() {
        return this.to;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + Float.hashCode(this.from)) * 31) + Float.hashCode(this.to);
    }

    public final boolean isActive(float r3) {
        if (r3 >= this.from) goto L5;
        return false;
    L5:
        if (r3 >= this.to) goto L10;
        return true;
    L10:
        return false;
    }

    @NotNull
    public String toString() {
        return "FxRef(id=" + this.id + ", from=" + this.from + ", to=" + this.to + ")";
    }
}
