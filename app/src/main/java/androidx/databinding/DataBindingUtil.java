package androidx.databinding;

import android.R;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class DataBindingUtil {
    private static DataBindingComponent sDefaultComponent;
    private static DataBinderMapper sMapper;

    static {
        sMapper = new DataBinderMapperImpl();
        sDefaultComponent = null;
    }

    private DataBindingUtil() {
    }

    @Nullable
    public static <T extends ViewDataBinding> T bind(@NonNull View r3) {
        return (T) bind(r3, sDefaultComponent);
    }

    private static <T extends ViewDataBinding> T bindToAddedViews(DataBindingComponent r4, ViewGroup r5, int r6, int r7) {
        int r3 = r5.getChildCount();
        int r8 = r3 - r6;
        if (r8 == 1) goto L5;
        View[] r9 = new View[r8];
        int r10 = 0;
    L7:
        if (r10 >= r8) goto L10;
        r9[r10] = r5.getChildAt(r10 + r6);
        r10 = r10 + 1;
        goto L7
    L10:
        return (T) bind(r4, r9, r7);
    L5:
        return (T) bind(r4, r5.getChildAt(r3 - 1), r7);
    }

    @Nullable
    public static String convertBrIdToString(int r3) {
        return sMapper.convertBrIdToString(r3);
    }

    @Nullable
    public static <T extends ViewDataBinding> T findBinding(@NonNull View r7) {
    L3:
        if (r7 == null) goto L27;
        T r3 = (T) ViewDataBinding.getBinding(r7);
        if (r3 != null) goto L6;
        Object r4 = r7.getTag();
        if ((r4 instanceof String) == false) goto L23;
        String r5 = (String) r4;
        if (r5.startsWith("layout") == false) goto L23;
        if (r5.endsWith("_0") == false) goto L23;
        char r6 = r5.charAt(6);
        int r8 = r5.indexOf(47, 7);
        if (r6 != '/') goto L18;
        if (r8 != (-1)) goto L23;
    L22:
        return null;
    L18:
        if (r6 != '-') goto L23;
        if (r8 == (-1)) goto L23;
        if (r5.indexOf(47, r8 + 1) == (-1)) goto L22;
    L23:
        Object r9 = r7.getParent();
        if ((r9 instanceof View) == true) goto L25;
        r7 = null;
        goto L3
    L25:
        r7 = (View) r9;
        goto L3
    L6:
        return r3;
    L27:
        return null;
    }

    @Nullable
    public static <T extends ViewDataBinding> T getBinding(@NonNull View r3) {
        return (T) ViewDataBinding.getBinding(r3);
    }

    @Nullable
    public static DataBindingComponent getDefaultComponent() {
        return sDefaultComponent;
    }

    public static <T extends ViewDataBinding> T inflate(@NonNull LayoutInflater r3, int r4, @Nullable ViewGroup r5, boolean r6) {
        return (T) inflate(r3, r4, r5, r6, sDefaultComponent);
    }

    public static <T extends ViewDataBinding> T setContentView(@NonNull Activity r3, int r4) {
        return (T) setContentView(r3, r4, sDefaultComponent);
    }

    public static void setDefaultComponent(@Nullable DataBindingComponent r3) {
        sDefaultComponent = r3;
    }

    @Nullable
    public static <T extends ViewDataBinding> T bind(@NonNull View r3, DataBindingComponent r4) {
        T r5 = (T) getBinding(r3);
        if (r5 == null) goto L5;
        return r5;
    L5:
        Object r6 = r3.getTag();
        if ((r6 instanceof String) == false) goto L14;
        int r7 = sMapper.getLayoutId((String) r6);
        if (r7 == 0) goto L12;
        return (T) sMapper.getDataBinder(r4, r3, r7);
    L12:
        throw new IllegalArgumentException("View is not a binding layout. Tag: " + r6);
    L14:
        throw new IllegalArgumentException("View is not a binding layout");
    }

    public static <T extends ViewDataBinding> T inflate(@NonNull LayoutInflater r3, int r4, @Nullable ViewGroup r5, boolean r6, @Nullable DataBindingComponent r7) {
        int r8 = 0;
        if (r5 == null) goto L6;
        if (r6 == false) goto L6;
        boolean r9 = true;
    L7:
        if (r9 == false) goto L9;
        r8 = r5.getChildCount();
    L9:
        View r10 = r3.inflate(r4, r5, r6);
        if (r9 == false) goto L14;
        return (T) bindToAddedViews(r7, r5, r8, r4);
    L14:
        return (T) bind(r7, r10, r4);
    L6:
        r9 = false;
        goto L7
    }

    public static <T extends ViewDataBinding> T setContentView(@NonNull Activity r3, int r4, @Nullable DataBindingComponent r5) {
        r3.setContentView(r4);
        return (T) bindToAddedViews(r5, (ViewGroup) r3.getWindow().getDecorView().findViewById(R.id.content), 0, r4);
    }

    static <T extends ViewDataBinding> T bind(DataBindingComponent r3, View[] r4, int r5) {
        return (T) sMapper.getDataBinder(r3, r4, r5);
    }

    static <T extends ViewDataBinding> T bind(DataBindingComponent r3, View r4, int r5) {
        return (T) sMapper.getDataBinder(r3, r4, r5);
    }
}
