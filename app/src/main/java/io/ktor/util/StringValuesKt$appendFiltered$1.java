package io.ktor.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "name", "", "value", "", "a", "(Ljava/lang/String;Ljava/util/List;)V"}, k = 3, mv = {1, 6, 0})
final class StringValuesKt$appendFiltered$1 extends Lambda implements Function2<String, List<? extends String>, Unit> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ boolean f83939i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ StringValuesBuilder f83940j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ Function2 f83941k;

    public final void a(String r5, List r6) {
        Intrinsics.h(r5, "name");
        Intrinsics.h(r6, "value");
        List r3 = r6;
        ArrayList r4 = new ArrayList(r6.size());
        Function2 r7 = this.f83941k;
        Iterator r8 = r3.iterator();
    L4:
        if (r8.hasNext() == false) goto L9;
        Object r9 = r8.next();
        if (((Boolean) r7.invoke(r5, (String) r9)).booleanValue() == false) goto L4;
        r4.add(r9);
        goto L4
    L9:
        if (this.f83939i == false) goto L11;
    L14:
        this.f83940j.c(r5, r4);
        return;
    L11:
        if (r4.isEmpty() == false) goto L14;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object r3, Object r4) {
        a((String) r3, (List) r4);
        return Unit.f86163a;
    }
}
