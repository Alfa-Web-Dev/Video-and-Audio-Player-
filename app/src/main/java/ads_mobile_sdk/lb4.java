package ads_mobile_sdk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class lb4 implements zl1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Regex f9267c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final pc4 f9268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final iz0 f9269b;

    static {
        f9267c = new Regex(",(?=\\s*https?://)", RegexOption.f90950c);
    }

    public lb4(pc4 r3, iz0 r4) {
        Intrinsics.h(r3, "webViewProfileWrapper");
        Intrinsics.h(r4, "flags");
        this.f9268a = r3;
        this.f9269b = r4;
    }

    @Override // ads_mobile_sdk.zl1
    public final Object b(Map r5, Continuation r6) {
        iz0 r3 = this.f9269b;
        r3.getClass();
        Intrinsics.h("gads:webview_prefetch_resource_url_header", "key");
        Intrinsics.h("x-afma-creative-resource-urls", "defaultValue");
        List r7 = (List) r5.get((String) r3.a("gads:webview_prefetch_resource_url_header", "x-afma-creative-resource-urls", ys.f19318o));
        if (r7 == null) goto L5;
        ArrayList r4 = new ArrayList();
        Iterator r8 = r7.iterator();
    L8:
        if (r8.hasNext() == false) goto L10;
        String r9 = (String) r8.next();
        CollectionsKt.D(r4, f9267c.o(r9, 0));
        goto L8
    L10:
        ArrayList r10 = new ArrayList(CollectionsKt.y(r4, 10));
        Iterator r11 = r4.iterator();
    L12:
        if (r11.hasNext() == false) goto L14;
        r10.add(StringsKt.x1((String) r11.next()).toString());
        goto L12
    L14:
        ArrayList r12 = new ArrayList();
        Iterator r13 = r10.iterator();
    L16:
        if (r13.hasNext() == false) goto L21;
        Object r14 = r13.next();
        if (((String) r14).length() <= 0) goto L16;
        r12.add(r14);
        goto L16
    L21:
        if (r12.isEmpty() == true) goto L23;
        pc4 r15 = this.f9268a;
        r15.getClass();
        Object r16 = pc4.a(r15, r12, r6);
        if (r16 != IntrinsicsKt.g()) goto L28;
        return r16;
    L28:
        return Unit.f86163a;
    L23:
        return Unit.f86163a;
    L5:
        return Unit.f86163a;
    }
}
