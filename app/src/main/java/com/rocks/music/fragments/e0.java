package com.rocks.music.fragments;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VideoFolderRecyclerViewAdapter f64644a;

    public /* synthetic */ e0(VideoFolderRecyclerViewAdapter r3) {
        this.f64644a = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f64644a.notifyDataSetChanged();
    }
}
