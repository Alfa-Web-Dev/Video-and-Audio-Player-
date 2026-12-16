package kotlin.text;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension
public final class RegexKt$fromInt$1$1 implements Function1<Enum<Object>, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f90949a;

    /* JADX WARN: Multi-variable type inference failed */
    public final Boolean a(Enum r3) {
        FlagEnum r4 = (FlagEnum) r3;
        if ((this.f90949a & r4.d()) != r4.getValue()) goto L5;
        boolean r5 = true;
    L7:
        return Boolean.valueOf(r5);
    L5:
        r5 = false;
        goto L7
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        return a((Enum) r3);
    }
}
