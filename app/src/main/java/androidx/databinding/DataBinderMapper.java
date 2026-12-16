package androidx.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public abstract class DataBinderMapper {
    public DataBinderMapper() {
    }

    @NonNull
    public List<DataBinderMapper> collectDependencies() {
        return Collections.EMPTY_LIST;
    }

    public abstract String convertBrIdToString(int r3);

    public abstract ViewDataBinding getDataBinder(DataBindingComponent r3, View r4, int r5);

    public abstract ViewDataBinding getDataBinder(DataBindingComponent r3, View[] r4, int r5);

    public abstract int getLayoutId(String r3);
}
