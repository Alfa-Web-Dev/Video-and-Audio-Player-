package com.rareprob.core_pulgin.core.base.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\u0005R\u001a\u0010\f\u001a\u00020\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/rareprob/core_pulgin/core/base/data/AppData;", "", "viewType", "", "<init>", "(I)V", "getViewType", "()I", "setViewType", "sortOrder", "getSortOrder", "setSortOrder", "data", "getData", "()Ljava/lang/Object;", "setData", "(Ljava/lang/Object;)V", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class AppData {

    @NotNull
    private Object data;
    private int sortOrder;
    private int viewType;

    public AppData(int r3) {
        this.viewType = r3;
        this.data = new Object();
    }

    @NotNull
    public final Object getData() {
        return this.data;
    }

    public final int getSortOrder() {
        return this.sortOrder;
    }

    public int getViewType() {
        return this.viewType;
    }

    public final void setData(@NotNull Object r3) {
        Intrinsics.h(r3, "<set-?>");
        this.data = r3;
    }

    public final void setSortOrder(int r3) {
        this.sortOrder = r3;
    }

    public void setViewType(int r3) {
        this.viewType = r3;
    }

    public /* synthetic */ AppData(int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L5;
        r3 = 0;
    L5:
        this(r3);
    }
}
