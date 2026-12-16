package kotlin.reflect.jvm.internal.impl.util;

import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes7.dex */
public final class Checks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Name f90556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Regex f90557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Collection f90558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function1 f90559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Check[] f90560e;

    private Checks(Name r3, Regex r4, Collection r5, Function1 r6, Check... r7) {
        this.f90556a = r3;
        this.f90557b = r4;
        this.f90558c = r5;
        this.f90559d = r6;
        this.f90560e = r7;
    }

    public final CheckResult a(FunctionDescriptor r5) {
        Intrinsics.h(r5, "functionDescriptor");
        Check[] r3 = this.f90560e;
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L9;
        String r7 = r3[r6].a(r5);
        if (r7 != null) goto L7;
        r6 = r6 + 1;
        goto L3
    L7:
        return new CheckResult.IllegalSignature(r7);
    L9:
        String r8 = (String) this.f90559d.invoke(r5);
        if (r8 == null) goto L14;
        return new CheckResult.IllegalSignature(r8);
    L14:
        return CheckResult.SuccessCheck.f90555b;
    }

    public final boolean b(FunctionDescriptor r4) {
        Intrinsics.h(r4, "functionDescriptor");
        if (this.f90556a == null) goto L8;
        if (Intrinsics.c(r4.getName(), this.f90556a) == true) goto L8;
        return false;
    L8:
        if (this.f90557b == null) goto L12;
        String r3 = r4.getName().d();
        Intrinsics.g(r3, "functionDescriptor.name.asString()");
        if (this.f90557b.k(r3) == true) goto L12;
        return false;
    L12:
        Collection r5 = this.f90558c;
        if (r5 != null) goto L15;
        return true;
    L15:
        if (r5.contains(r4.getName()) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public /* synthetic */ Checks(Name r3, Check[] r4, Function1 r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 4) == 0) goto L5;
        r5 = AnonymousClass2.f90561i;
    L5:
        this(r3, r4, r5);
    }

    public Checks(Name r7, Check[] r8, Function1 r9) {
        Intrinsics.h(r7, "name");
        Intrinsics.h(r8, "checks");
        Intrinsics.h(r9, "additionalChecks");
        this(r7, null, null, r9, (Check[]) Arrays.copyOf(r8, r8.length));
    }

    public /* synthetic */ Checks(Regex r3, Check[] r4, Function1 r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 4) == 0) goto L5;
        r5 = AnonymousClass3.f90562i;
    L5:
        this(r3, r4, r5);
    }

    public Checks(Regex r7, Check[] r8, Function1 r9) {
        Intrinsics.h(r7, "regex");
        Intrinsics.h(r8, "checks");
        Intrinsics.h(r9, "additionalChecks");
        this(null, r7, null, r9, (Check[]) Arrays.copyOf(r8, r8.length));
    }

    public /* synthetic */ Checks(Collection r3, Check[] r4, Function1 r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 4) == 0) goto L5;
        r5 = AnonymousClass4.f90563i;
    L5:
        this(r3, r4, r5);
    }

    public Checks(Collection r7, Check[] r8, Function1 r9) {
        Intrinsics.h(r7, "nameList");
        Intrinsics.h(r8, "checks");
        Intrinsics.h(r9, "additionalChecks");
        this(null, null, r7, r9, (Check[]) Arrays.copyOf(r8, r8.length));
    }
}
