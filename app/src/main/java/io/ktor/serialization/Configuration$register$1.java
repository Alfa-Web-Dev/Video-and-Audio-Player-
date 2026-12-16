package io.ktor.serialization;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lio/ktor/serialization/ContentConverter;", "T", "", "a", "(Lio/ktor/serialization/ContentConverter;)V"}, k = 3, mv = {1, 6, 0})
final class Configuration$register$1 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Configuration$register$1 f83806i = null;

    static {
        f83806i = new Configuration$register$1();
    }

    Configuration$register$1() {
        super(1);
    }

    public final void a(ContentConverter r3) {
        Intrinsics.h(r3, "$this$null");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        a((ContentConverter) r3);
        return Unit.f86163a;
    }
}
