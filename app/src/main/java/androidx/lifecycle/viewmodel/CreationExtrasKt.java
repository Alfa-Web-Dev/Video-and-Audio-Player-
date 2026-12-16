package androidx.lifecycle.viewmodel;

import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u001a\u0019\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0086\u0002\u001a\u0015\u0010\u0005\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0086\u0002\u001a\u0015\u0010\b\u001a\u00020\t*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0086\u0002¨\u0006\n"}, d2 = {"contains", "", "Landroidx/lifecycle/viewmodel/CreationExtras;", "key", "Landroidx/lifecycle/viewmodel/CreationExtras$Key;", "plus", "Landroidx/lifecycle/viewmodel/MutableCreationExtras;", "creationExtras", "plusAssign", "", "lifecycle-viewmodel_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CreationExtrasKt {
    public static final boolean contains(@NotNull CreationExtras r3, @NotNull CreationExtras.Key<?> r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "key");
        return r3.getExtras$lifecycle_viewmodel_release().containsKey(r4);
    }

    @NotNull
    public static final MutableCreationExtras plus(@NotNull CreationExtras r3, @NotNull CreationExtras r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "creationExtras");
        return new MutableCreationExtras(MapsKt.r(r3.getExtras$lifecycle_viewmodel_release(), r4.getExtras$lifecycle_viewmodel_release()));
    }

    public static final void plusAssign(@NotNull MutableCreationExtras r3, @NotNull CreationExtras r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "creationExtras");
        r3.getExtras$lifecycle_viewmodel_release().putAll(r4.getExtras$lifecycle_viewmodel_release());
    }
}
