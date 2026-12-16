package com.rocks.music.models;

import androidx.recyclerview.widget.DiffUtil;
import com.malmstein.fenster.model.VideoFileInfo;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class VideoDiffCallBack extends DiffUtil.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f65943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f65944b;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areContentsTheSame(int r3, int r4) {
        VideoFileInfo r5 = (VideoFileInfo) this.f65943a.get(r3);
        VideoFileInfo r6 = (VideoFileInfo) this.f65944b.get(r4);
        return r5.file_path.equals(r6.file_path);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areItemsTheSame(int r3, int r4) {
        if (((VideoFileInfo) this.f65943a.get(r3)).hashCode() != ((VideoFileInfo) this.f65944b.get(r4)).hashCode()) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getNewListSize() {
        return this.f65944b.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getOldListSize() {
        return this.f65943a.size();
    }
}
