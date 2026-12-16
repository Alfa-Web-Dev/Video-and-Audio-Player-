package com.rocks.music;

import androidx.recyclerview.widget.DiffUtil;
import com.malmstein.fenster.model.VideoFolderinfo;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class VideoFolderDiffCallBack extends DiffUtil.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f61918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f61919b;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areContentsTheSame(int r3, int r4) {
        VideoFolderinfo r5 = (VideoFolderinfo) this.f61918a.get(r3);
        VideoFolderinfo r6 = (VideoFolderinfo) this.f61919b.get(r4);
        return r5.folderPath.equals(r6.folderPath);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areItemsTheSame(int r3, int r4) {
        if (((VideoFolderinfo) this.f61918a.get(r3)).hashCode() != ((VideoFolderinfo) this.f61919b.get(r4)).hashCode()) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getNewListSize() {
        return this.f61919b.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getOldListSize() {
        return this.f61918a.size();
    }
}
