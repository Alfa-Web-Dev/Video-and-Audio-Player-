package androidx.work;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a>\u0010\u0000\u001a\u00020\u00012.\u0010\u0002\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00040\u0003\"\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004H\u0086\b¢\u0006\u0002\u0010\u0007\u001a!\u0010\b\u001a\u00020\t\"\n\b\u0000\u0010\n\u0018\u0001*\u00020\u0006*\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0005H\u0086\b¨\u0006\f"}, d2 = {"workDataOf", "Landroidx/work/Data;", "pairs", "", "Lkotlin/Pair;", "", "", "([Lkotlin/Pair;)Landroidx/work/Data;", "hasKeyWithValueOfType", "", "T", "key", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DataKt {
    public static final /* synthetic */ <T> boolean hasKeyWithValueOfType(Data r3, String r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "key");
        Intrinsics.n(4, "T");
        return r3.hasKeyWithValueOfType(r4, Object.class);
    }

    @NotNull
    public static final Data workDataOf(@NotNull Pair<String, ? extends Object>... r5) {
        Intrinsics.h(r5, "pairs");
        Data.Builder r3 = new Data.Builder();
        int r4 = r5.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        Pair<String, ? extends Object> r7 = r5[r6];
        r3.put((String) r7.j(), r7.k());
        r6 = r6 + 1;
        goto L3
    L5:
        Data r8 = r3.build();
        Intrinsics.g(r8, "dataBuilder.build()");
        return r8;
    }
}
