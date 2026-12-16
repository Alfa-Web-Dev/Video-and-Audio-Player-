package androidx.databinding.library.baseAdapters;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP = null;

    private static class InnerBrLookup {
        static final SparseArray<String> sKeys = null;

        static {
            SparseArray<String> r3 = new SparseArray(1);
            sKeys = r3;
            r3.put(0, "_all");
        }

        private InnerBrLookup() {
        }
    }

    private static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> sKeys = null;

        static {
            sKeys = new HashMap(0);
        }

        private InnerLayoutIdLookup() {
        }
    }

    static {
        INTERNAL_LAYOUT_ID_LOOKUP = new SparseIntArray(0);
    }

    public DataBinderMapperImpl() {
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        return new ArrayList(0);
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int r3) {
        return InnerBrLookup.sKeys.get(r3);
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent r3, View r4, int r5) {
        if (INTERNAL_LAYOUT_ID_LOOKUP.get(r5) > 0) goto L5;
        return null;
    L5:
        if (r4.getTag() == null) goto L8;
        return null;
    L8:
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String r3) {
        if (r3 != null) goto L5;
        return 0;
    L5:
        Integer r4 = InnerLayoutIdLookup.sKeys.get(r3);
        if (r4 != null) goto L9;
        return 0;
    L9:
        return r4.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent r3, View[] r4, int r5) {
        if (r4 != null) goto L5;
    L14:
        return null;
    L5:
        if (r4.length == 0) goto L14;
        if (INTERNAL_LAYOUT_ID_LOOKUP.get(r5) <= 0) goto L14;
        if (r4[0].getTag() != null) goto L14;
        throw new RuntimeException("view must have a tag");
    }
}
