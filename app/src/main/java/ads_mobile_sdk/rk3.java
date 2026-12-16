package ads_mobile_sdk;

import com.google.common.base.Splitter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class rk3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final iz0 f13853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final qe3 f13854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f13855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile String f13856d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f13857e;

    public rk3(iz0 r3, qe3 r4) {
        Intrinsics.h(r3, "flags");
        Intrinsics.h(r4, "selectionState");
        this.f13853a = r3;
        this.f13854b = r4;
        this.f13855c = new Object();
    }

    public final String a() {
        ej3 r3 = this.f13853a.f7446s;
        r3.getClass();
        Intrinsics.h("gads:sdk_core_constants:experiment_id", "key");
        Intrinsics.h("", "defaultValue");
        String r4 = (String) r3.a("gads:sdk_core_constants:experiment_id", "", ys.f19318o);
        return a(r4);
    L5:
        th = move-exception;
        Splitter r5 = j21.f7516a;
        j21.c("Failed to apply the session JS engine study arm, reporting experiment IDs as is.", th);
        return r4;
    }

    public final ArrayList b() {
        List r3 = StringsKt.Z0(a(), new String[]{","}, false, 0, 6, null);
        ArrayList r4 = new ArrayList();
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        Long r6 = StringsKt.A((String) r5.next());
        if (r6 == null) goto L4;
        r4.add(r6);
        goto L4
    L8:
        return r4;
    }

    public final void a(boolean r6) {
    L11:
        th = move-exception;
        j21.c("Failed to lock the JS engine study arm.", th);
        return;
    L3:
        if (this.f13857e == true) goto L34;
        Object r3 = this.f13855c;     // Catch: Throwable -> L11
        monitor-enter(r3);     // Catch: Throwable -> L11
    L24:
        th = move-exception;
        throw th;     // Catch: Throwable -> L11
    L8:
        if (this.f13857e == false) goto L29;
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L29:
        ej3 r4 = this.f13853a.f7446s;     // Catch: Throwable -> L18
        r4.getClass();     // Catch: Throwable -> L18
        Intrinsics.h("gads:jse:session_eid", "key");     // Catch: Throwable -> L18
        Intrinsics.h("", "defaultValue");     // Catch: Throwable -> L18
        String r5 = StringsKt.x1((String) r4.a("gads:jse:session_eid", "", ys.f19318o)).toString();     // Catch: Throwable -> L18
        if (r6 == false) goto L20;
        if (r5.length() <= 0) goto L20;
    L21:
        this.f13856d = r5;     // Catch: Throwable -> L24
        this.f13857e = true;     // Catch: Throwable -> L24
        Unit r7 = Unit.f86163a;     // Catch: Throwable -> L24
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L20:
        r5 = null;
    L18:
        th = move-exception;
        j21.c("Failed to read the JS engine study arm, reporting no arm.", th);     // Catch: Throwable -> L24
        goto L20
    }

    public final String a(String r13) {
        ej3 r3 = this.f13853a.f7446s;
        r3.getClass();
        Intrinsics.h("gads:jse:session_eid", "key");
        Intrinsics.h("", "defaultValue");
        String r4 = StringsKt.x1((String) r3.a("gads:jse:session_eid", "", ys.f19318o)).toString();
        if (this.f13857e == false) goto L5;
    L11:
        String r5 = this.f13856d;
        if (r4.length() != 0) goto L16;
        if (r5 != null) goto L16;
        return r13;
    L16:
        if (r13.length() != 0) goto L18;
        List r6 = CollectionsKt.n();
        String r7 = r13;
    L20:
        if (Intrinsics.c(r4, r5) == false) goto L33;
        if ((r6 instanceof Collection) == true) goto L24;
    L26:
        Iterator r14 = r6.iterator();
    L28:
        if (r14.hasNext() == false) goto L33;
        if (Intrinsics.c(StringsKt.x1((String) r14.next()).toString(), r5) == false) goto L28;
        return r7;
    L24:
        if (r6.isEmpty() == false) goto L26;
    L33:
        if (r4.length() <= 0) goto L41;
        ArrayList r15 = new ArrayList();
        Iterator r8 = r6.iterator();
    L36:
        if (r8.hasNext() == false) goto L40;
        Object r9 = r8.next();
        if (Intrinsics.c(StringsKt.x1((String) r9).toString(), r4) == true) goto L36;
        r15.add(r9);
        goto L36
    L40:
        r6 = r15;
    L41:
        if (r5 == null) goto L55;
        if ((r6 instanceof Collection) == true) goto L45;
    L47:
        Iterator r16 = r6.iterator();
    L49:
        if (r16.hasNext() == false) goto L53;
        if (Intrinsics.c(StringsKt.x1((String) r16.next()).toString(), r5) == false) goto L49;
    L53:
        r6 = CollectionsKt.N0(r6, r5);
        goto L55
    L45:
        if (r6.isEmpty() == false) goto L47;
    L55:
        return CollectionsKt.B0(r6, ",", null, null, 0, null, null, 62, null);
    L18:
        r7 = r13;
        r6 = StringsKt.Z0(r7, new String[]{","}, false, 0, 6, null);
        goto L20
    L5:
        if (r4.length() > 0) goto L7;
    L9:
        boolean r10 = false;
    L10:
        a(r10);
        goto L11
    L7:
        if (this.f13854b.a() == false) goto L9;
        r10 = true;
        goto L10
    }
}
