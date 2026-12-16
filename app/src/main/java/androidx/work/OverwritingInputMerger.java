package androidx.work;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0016¨\u0006\u0007"}, d2 = {"Landroidx/work/OverwritingInputMerger;", "Landroidx/work/InputMerger;", "()V", "merge", "Landroidx/work/Data;", "inputs", "", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OverwritingInputMerger extends InputMerger {
    public OverwritingInputMerger() {
    }

    @Override // androidx.work.InputMerger
    @NotNull
    public Data merge(@NotNull List<Data> r5) {
        Intrinsics.h(r5, "inputs");
        Data.Builder r3 = new Data.Builder();
        LinkedHashMap r4 = new LinkedHashMap();
        Iterator<Data> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        Map<String, Object> r7 = r6.next().getKeyValueMap();
        Intrinsics.g(r7, "input.keyValueMap");
        r4.putAll(r7);
        goto L4
    L6:
        r3.putAll(r4);
        Data r8 = r3.build();
        Intrinsics.g(r8, "output.build()");
        return r8;
    }
}
