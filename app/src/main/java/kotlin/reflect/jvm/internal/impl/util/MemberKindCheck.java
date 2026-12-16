package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;

/* JADX INFO: loaded from: classes7.dex */
public abstract class MemberKindCheck implements Check {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f90567a;

    public static final class Member extends MemberKindCheck {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Member f90568b = null;

        static {
            f90568b = new Member();
        }

        private Member() {
            super("must be a member function", null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.Check
        public boolean b(FunctionDescriptor r3) {
            Intrinsics.h(r3, "functionDescriptor");
            if (r3.Z() == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    public static final class MemberOrExtension extends MemberKindCheck {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final MemberOrExtension f90569b = null;

        static {
            f90569b = new MemberOrExtension();
        }

        private MemberOrExtension() {
            super("must be a member or an extension function", null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.Check
        public boolean b(FunctionDescriptor r3) {
            Intrinsics.h(r3, "functionDescriptor");
            if (r3.Z() == null) goto L5;
            return true;
        L5:
            if (r3.c0() != null) goto L11;
            return false;
        L11:
            return true;
        }
    }

    public /* synthetic */ MemberKindCheck(String r3, DefaultConstructorMarker r4) {
        this(r3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    public String a(FunctionDescriptor r3) {
        return Check.DefaultImpls.a(this, r3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    public String getDescription() {
        return this.f90567a;
    }

    private MemberKindCheck(String r3) {
        this.f90567a = r3;
    }
}
