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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R$\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/example/game_lib/dataclass/GameDataClass;", "", "data", "", "Lcom/example/game_lib/dataclass/Data;", "<init>", "(Ljava/util/List;)V", "getData", "()Ljava/util/List;", "setData", "component1", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "Game_lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GameDataClass {

    @Nullable
    private List<Data> data;

    public GameDataClass(@Nullable List<Data> r3) {
        this.data = r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GameDataClass copy$default(GameDataClass r3, List r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = r3.data;
    L6:
        return r3.copy(r4);
    }

    @Nullable
    public final List<Data> component1() {
        return this.data;
    }

    @NotNull
    public final GameDataClass copy(@Nullable List<Data> r3) {
        return new GameDataClass(r3);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof GameDataClass) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.data, ((GameDataClass) r4).data) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Nullable
    public final List<Data> getData() {
        return this.data;
    }

    public int hashCode() {
        List<Data> r3 = this.data;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.hashCode();
    }

    public final void setData(@Nullable List<Data> r3) {
        this.data = r3;
    }

    @NotNull
    public String toString() {
        return "GameDataClass(data=" + this.data + ")";
    }
}
