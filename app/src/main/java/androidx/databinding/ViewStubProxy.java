package androidx.databinding;

import android.view.View;
import android.view.ViewStub;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class ViewStubProxy {
    private ViewDataBinding mContainingBinding;
    private ViewStub.OnInflateListener mOnInflateListener;
    private ViewStub.OnInflateListener mProxyListener;
    private View mRoot;
    private ViewDataBinding mViewDataBinding;
    private ViewStub mViewStub;

    public ViewStubProxy(@NonNull ViewStub r3) {
        ViewStub.OnInflateListener r4 = new AnonymousClass1(this);
        this.mProxyListener = r4;
        this.mViewStub = r3;
        r3.setOnInflateListener(r4);
    }

    static /* synthetic */ View access$002(ViewStubProxy r3, View r4) {
        r3.mRoot = r4;
        return r4;
    }

    static /* synthetic */ ViewDataBinding access$102(ViewStubProxy r3, ViewDataBinding r4) {
        r3.mViewDataBinding = r4;
        return r4;
    }

    static /* synthetic */ ViewDataBinding access$200(ViewStubProxy r3) {
        return r3.mContainingBinding;
    }

    static /* synthetic */ ViewStub access$302(ViewStubProxy r3, ViewStub r4) {
        r3.mViewStub = r4;
        return r4;
    }

    static /* synthetic */ ViewStub.OnInflateListener access$400(ViewStubProxy r3) {
        return r3.mOnInflateListener;
    }

    static /* synthetic */ ViewStub.OnInflateListener access$402(ViewStubProxy r3, ViewStub.OnInflateListener r4) {
        r3.mOnInflateListener = r4;
        return r4;
    }

    @Nullable
    public ViewDataBinding getBinding() {
        return this.mViewDataBinding;
    }

    public View getRoot() {
        return this.mRoot;
    }

    @Nullable
    public ViewStub getViewStub() {
        return this.mViewStub;
    }

    public boolean isInflated() {
        if (this.mRoot == null) goto L6;
        return true;
    L6:
        return false;
    }

    public void setContainingBinding(@NonNull ViewDataBinding r3) {
        this.mContainingBinding = r3;
    }

    public void setOnInflateListener(@Nullable ViewStub.OnInflateListener r3) {
        if (this.mViewStub == null) goto L6;
        this.mOnInflateListener = r3;
        return;
    }
}
