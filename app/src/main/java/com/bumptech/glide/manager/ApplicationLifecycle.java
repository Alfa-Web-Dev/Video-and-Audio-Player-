package com.bumptech.glide.manager;

/* JADX INFO: loaded from: classes2.dex */
class ApplicationLifecycle implements Lifecycle {
    ApplicationLifecycle() {
    }

    @Override // com.bumptech.glide.manager.Lifecycle
    public void a(LifecycleListener r3) {
    }

    @Override // com.bumptech.glide.manager.Lifecycle
    public void b(LifecycleListener r3) {
        r3.onStart();
    }
}
