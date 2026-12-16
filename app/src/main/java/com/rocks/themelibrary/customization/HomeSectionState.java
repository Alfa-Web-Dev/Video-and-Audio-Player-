package com.rocks.themelibrary.customization;

import androidx.annotation.Keep;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/rocks/themelibrary/customization/HomeSectionState;", "", "id", "Lcom/rocks/themelibrary/customization/HomeSectionId;", "enabled", "", "<init>", "(Lcom/rocks/themelibrary/customization/HomeSectionId;Z)V", "getId", "()Lcom/rocks/themelibrary/customization/HomeSectionId;", "getEnabled", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HomeSectionState {
    private final boolean enabled;

    @NotNull
    private final HomeSectionId id;

    public HomeSectionState(@NotNull HomeSectionId r3, boolean r4) {
        Intrinsics.h(r3, "id");
        this.id = r3;
        this.enabled = r4;
    }

    public static /* synthetic */ HomeSectionState copy$default(HomeSectionState r3, HomeSectionId r4, boolean r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r4 = r3.id;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r5 = r3.enabled;
    L9:
        return r3.copy(r4, r5);
    }

    @NotNull
    public final HomeSectionId component1() {
        return this.id;
    }

    public final boolean component2() {
        return this.enabled;
    }

    @NotNull
    public final HomeSectionState copy(@NotNull HomeSectionId r3, boolean r4) {
        Intrinsics.h(r3, "id");
        return new HomeSectionState(r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof HomeSectionState) == true) goto L8;
        return false;
    L8:
        HomeSectionState r6 = (HomeSectionState) r5;
        if (this.id == r6.id) goto L12;
        return false;
    L12:
        if (this.enabled == r6.enabled) goto L14;
        return false;
    L14:
        return true;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final HomeSectionId getId() {
        return this.id;
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + Boolean.hashCode(this.enabled);
    }

    @NotNull
    public String toString() {
        return "HomeSectionState(id=" + this.id + ", enabled=" + this.enabled + ")";
    }
}
