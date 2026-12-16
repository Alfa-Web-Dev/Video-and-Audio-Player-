package io.ktor.events;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.internal.LockFreeLinkedListHead;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lio/ktor/events/EventDefinition;", "it", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "a", "(Lio/ktor/events/EventDefinition;)Lkotlinx/coroutines/internal/LockFreeLinkedListHead;"}, k = 3, mv = {1, 6, 0})
final class Events$subscribe$1 extends Lambda implements Function1<EventDefinition<?>, LockFreeLinkedListHead> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Events$subscribe$1 f83342i = null;

    static {
        f83342i = new Events$subscribe$1();
    }

    Events$subscribe$1() {
        super(1);
    }

    public final LockFreeLinkedListHead a(EventDefinition r3) {
        Intrinsics.h(r3, "it");
        return new LockFreeLinkedListHead();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        return a((EventDefinition) r3);
    }
}
