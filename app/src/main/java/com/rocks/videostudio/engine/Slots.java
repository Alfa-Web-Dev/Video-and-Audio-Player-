package com.rocks.videostudio.engine;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/rocks/videostudio/engine/Slots;", "", "type", "Lcom/rocks/videostudio/engine/SlotType;", "min", "", "max", "<init>", "(Lcom/rocks/videostudio/engine/SlotType;II)V", "getType", "()Lcom/rocks/videostudio/engine/SlotType;", "getMin", "()I", "getMax", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Slots {
    private final int max;
    private final int min;

    @NotNull
    private final SlotType type;

    public Slots(@NotNull SlotType r3, int r4, int r5) {
        Intrinsics.h(r3, "type");
        this.type = r3;
        this.min = r4;
        this.max = r5;
    }

    public static /* synthetic */ Slots copy$default(Slots r3, SlotType r4, int r5, int r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r4 = r3.type;
    L6:
        if ((r7 & 2) == 0) goto L9;
        r5 = r3.min;
    L9:
        if ((r7 & 4) == 0) goto L12;
        r6 = r3.max;
    L12:
        return r3.copy(r4, r5, r6);
    }

    @NotNull
    public final SlotType component1() {
        return this.type;
    }

    public final int component2() {
        return this.min;
    }

    public final int component3() {
        return this.max;
    }

    @NotNull
    public final Slots copy(@NotNull SlotType r3, int r4, int r5) {
        Intrinsics.h(r3, "type");
        return new Slots(r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Slots) == true) goto L8;
        return false;
    L8:
        Slots r6 = (Slots) r5;
        if (this.type == r6.type) goto L12;
        return false;
    L12:
        if (this.min == r6.min) goto L15;
        return false;
    L15:
        if (this.max == r6.max) goto L17;
        return false;
    L17:
        return true;
    }

    public final int getMax() {
        return this.max;
    }

    public final int getMin() {
        return this.min;
    }

    @NotNull
    public final SlotType getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + Integer.hashCode(this.min)) * 31) + Integer.hashCode(this.max);
    }

    @NotNull
    public String toString() {
        return "Slots(type=" + this.type + ", min=" + this.min + ", max=" + this.max + ")";
    }
}
