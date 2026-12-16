package dagger.hilt.android.lifecycle;

import androidx.lifecycle.ViewModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "factory", "Landroidx/lifecycle/ViewModel;", "a", "(Ljava/lang/Object;)Landroidx/lifecycle/ViewModel;"}, k = 3, mv = {2, 1, 0})
final class HiltViewModelExtensions$addCreationCallback$1$1 extends Lambda implements Function1<Object, ViewModel> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ Function1 f81598i;

    public final ViewModel a(Object r3) {
        return (ViewModel) this.f81598i.invoke(r3);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        return a(r3);
    }
}
