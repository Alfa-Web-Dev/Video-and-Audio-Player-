package com.rocks.loader;

import android.content.Context;
import androidx.loader.content.AsyncTaskLoader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0014¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000e\u0010\fR\u0018\u0010\u0011\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/rocks/loader/WrappedAsyncTaskLoader;", "D", "Landroidx/loader/content/AsyncTaskLoader;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "data", "", "deliverResult", "(Ljava/lang/Object;)V", "onStartLoading", "()V", "onStopLoading", "onReset", "a", "Ljava/lang/Object;", "mData", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class WrappedAsyncTaskLoader<D> extends AsyncTaskLoader<D> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f61059a;

    public WrappedAsyncTaskLoader(Context r3) {
        Intrinsics.h(r3, "context");
        super(r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.loader.content.Loader
    public void deliverResult(Object r3) {
        if (isReset() == true) goto L6;
        this.f61059a = r3;
        super.deliverResult(r3);
        return;
    }

    @Override // androidx.loader.content.Loader
    protected void onReset() {
        super.onReset();
        onStopLoading();
        this.f61059a = null;
    }

    @Override // androidx.loader.content.Loader
    protected void onStartLoading() {
        super.onStartLoading();
        Object r3 = this.f61059a;
        if (r3 == null) goto L7;
        deliverResult(r3);
        return;
    L7:
        if (takeContentChanged() == false) goto L9;
    L12:
        forceLoad();
        return;
    L9:
        if (this.f61059a == null) goto L12;
    }

    @Override // androidx.loader.content.Loader
    protected void onStopLoading() {
        super.onStopLoading();
        cancelLoad();
    }
}
