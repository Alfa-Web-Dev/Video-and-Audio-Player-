package com.rocks.adapter;

import android.database.Cursor;
import android.widget.Filter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0005¨\u0006\u0018"}, d2 = {"Lcom/rocks/adapter/CursorFilter;", "Landroid/widget/Filter;", "Lcom/rocks/adapter/CursorFilterClient;", "mClient", "<init>", "(Lcom/rocks/adapter/CursorFilterClient;)V", "", "resultValue", "", "convertResultToString", "(Ljava/lang/Object;)Ljava/lang/CharSequence;", "constraint", "Landroid/widget/Filter$FilterResults;", "performFiltering", "(Ljava/lang/CharSequence;)Landroid/widget/Filter$FilterResults;", "results", "", "publishResults", "(Ljava/lang/CharSequence;Landroid/widget/Filter$FilterResults;)V", "a", "Lcom/rocks/adapter/CursorFilterClient;", "getMClient", "()Lcom/rocks/adapter/CursorFilterClient;", "setMClient", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CursorFilter extends Filter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CursorFilterClient f60383a;

    public CursorFilter(CursorFilterClient r3) {
        Intrinsics.h(r3, "mClient");
        this.f60383a = r3;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object r3) {
        return this.f60383a.convertToString((Cursor) r3);
    }

    @Override // android.widget.Filter
    protected Filter.FilterResults performFiltering(CharSequence r3) {
        Cursor r4 = this.f60383a.runQueryOnBackgroundThread(r3);
        Filter.FilterResults r5 = new Filter.FilterResults();
        if (r4 == null) goto L6;
        r5.count = r4.getCount();
        r5.values = r4;
        return r5;
    L6:
        r5.count = 0;
        r5.values = null;
        return r5;
    }

    @Override // android.widget.Filter
    protected void publishResults(CharSequence r3, Filter.FilterResults r4) {
        Intrinsics.h(r4, "results");
        Cursor r5 = this.f60383a.getCursor();
        Object r6 = r4.values;
        if (r6 == null) goto L7;
        if (r6 == r5) goto L8;
        CursorFilterClient r7 = this.f60383a;
        Intrinsics.f(r6, "null cannot be cast to non-null type android.database.Cursor");
        r7.changeCursor((Cursor) r6);
        return;
    L8:
        return;
    }
}
