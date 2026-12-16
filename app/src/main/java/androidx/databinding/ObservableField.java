package androidx.databinding;

import androidx.annotation.Nullable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableField<T> extends BaseObservableField implements Serializable {
    static final long serialVersionUID = 1;
    private T mValue;

    public ObservableField(T r3) {
        this.mValue = r3;
    }

    @Nullable
    public T get() {
        return this.mValue;
    }

    public void set(T r3) {
        if (r3 == this.mValue) goto L6;
        this.mValue = r3;
        notifyChange();
        return;
    }

    public ObservableField() {
    }

    public ObservableField(Observable... r3) {
        super(r3);
    }
}
