package androidx.databinding.adapters;

import android.view.ViewStub;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;
import androidx.databinding.Untaggable;
import androidx.databinding.ViewStubProxy;

/* JADX INFO: loaded from: classes.dex */
@BindingMethods({@BindingMethod(attribute = "android:layout", method = "setLayoutResource", type = ViewStub.class)})
@Untaggable({"android.view.ViewStub"})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ViewStubBindingAdapter {
    public ViewStubBindingAdapter() {
    }

    @BindingAdapter({"android:onInflate"})
    public static void setOnInflateListener(ViewStubProxy r3, ViewStub.OnInflateListener r4) {
        r3.setOnInflateListener(r4);
    }
}
