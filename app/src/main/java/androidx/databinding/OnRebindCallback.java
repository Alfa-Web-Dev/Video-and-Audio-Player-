package androidx.databinding;

import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes.dex */
public abstract class OnRebindCallback<T extends ViewDataBinding> {
    public OnRebindCallback() {
    }

    public void onBound(T r3) {
    }

    public void onCanceled(T r3) {
    }

    public boolean onPreBind(T r3) {
        return true;
    }
}
