package androidx.databinding;

/* JADX INFO: loaded from: classes.dex */
abstract class BaseObservableField extends BaseObservable {

    class DependencyCallback extends Observable.OnPropertyChangedCallback {
        final /* synthetic */ BaseObservableField this$0;

        DependencyCallback(BaseObservableField r3) {
            this.this$0 = r3;
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable r3, int r4) {
            this.this$0.notifyChange();
        }
    }

    public BaseObservableField() {
    }

    public BaseObservableField(Observable... r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.length == 0) goto L12;
        DependencyCallback r3 = new DependencyCallback(this);
        int r5 = 0;
    L8:
        if (r5 >= r4.length) goto L13;
        r4[r5].addOnPropertyChangedCallback(r3);
        r5 = r5 + 1;
        goto L8
    L13:
        return;
    }
}
