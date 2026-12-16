package io.ktor.http;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0})
final class RangesSpecifier$isValid$1 extends Lambda implements Function1<String, Boolean> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final RangesSpecifier$isValid$1 f83644i = null;

    static {
        f83644i = new RangesSpecifier$isValid$1();
    }

    RangesSpecifier$isValid$1() {
        super(1);
    }

    public final Boolean a(String r3) {
        Intrinsics.h(r3, "it");
        return Boolean.valueOf(Intrinsics.c(r3, RangeUnits.f83638b.h()));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        return a((String) r3);
    }
}
