package com.simplemobiletools.filemanager.pro;

import androidx.recyclerview.widget.DiffUtil;
import com.simplemobiletools.filemanager.pro.models.ListItem;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ListItemDiffCallback extends DiffUtil.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f78874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f78875b;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areContentsTheSame(int r3, int r4) {
        ListItem r5 = (ListItem) this.f78874a.get(r3);
        ListItem r6 = (ListItem) this.f78875b.get(r4);
        return r5.J().equals(r6.J());
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areItemsTheSame(int r3, int r4) {
        if (((ListItem) this.f78874a.get(r3)).hashCode() != ((ListItem) this.f78875b.get(r4)).hashCode()) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getNewListSize() {
        return this.f78875b.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getOldListSize() {
        return this.f78874a.size();
    }
}
