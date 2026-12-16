package com.rocks.photosgallery.photo;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PhotoListRecyclerAdapter f73041a;

    public /* synthetic */ y(PhotoListRecyclerAdapter r3) {
        this.f73041a = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f73041a.notifyDataSetChanged();
    }
}
