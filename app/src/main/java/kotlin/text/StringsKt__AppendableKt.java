package kotlin.text;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a;\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"T", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "element", "Lkotlin/Function1;", "", "transform", "", "a", "(Ljava/lang/Appendable;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/text/StringsKt")
class StringsKt__AppendableKt {
    public static void a(Appendable r3, Object r4, Function1 r5) {
        Intrinsics.h(r3, "<this>");
        if (r5 == null) goto L6;
        r3.append((CharSequence) r5.invoke(r4));
        return;
    L6:
        if (r4 != null) goto L8;
        boolean r6 = true;
    L9:
        if (r6 == false) goto L13;
        r3.append((CharSequence) r4);
        return;
    L13:
        if ((r4 instanceof Character) == false) goto L16;
        r3.append(((Character) r4).charValue());
        return;
    L16:
        r3.append(r4.toString());
        return;
    L8:
        r6 = r4 instanceof CharSequence;
        goto L9
    }
}
