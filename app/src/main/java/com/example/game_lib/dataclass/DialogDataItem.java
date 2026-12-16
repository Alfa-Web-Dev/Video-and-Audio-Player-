package com.example.game_lib.dataclass;

import androidx.annotation.Keep;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/example/game_lib/dataclass/DialogDataItem;", "", "item", "", "Lcom/example/game_lib/dataclass/DataItem;", "<init>", "(Ljava/util/List;)V", "getItem", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "Game_lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DialogDataItem {

    @Nullable
    private final List<DataItem> item;

    public DialogDataItem(@Nullable List<DataItem> r3) {
        this.item = r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DialogDataItem copy$default(DialogDataItem r3, List r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = r3.item;
    L6:
        return r3.copy(r4);
    }

    @Nullable
    public final List<DataItem> component1() {
        return this.item;
    }

    @NotNull
    public final DialogDataItem copy(@Nullable List<DataItem> r3) {
        return new DialogDataItem(r3);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof DialogDataItem) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.item, ((DialogDataItem) r4).item) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Nullable
    public final List<DataItem> getItem() {
        return this.item;
    }

    public int hashCode() {
        List<DataItem> r3 = this.item;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.hashCode();
    }

    @NotNull
    public String toString() {
        return "DialogDataItem(item=" + this.item + ")";
    }
}
