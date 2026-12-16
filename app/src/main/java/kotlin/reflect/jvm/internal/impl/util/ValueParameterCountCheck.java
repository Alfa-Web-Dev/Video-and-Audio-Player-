package kotlin.reflect.jvm.internal.impl.util;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ValueParameterCountCheck implements Check {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f90620a;

    public static final class AtLeast extends ValueParameterCountCheck {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f90621b;

        public AtLeast(int r3) {
            StringBuilder r4 = new StringBuilder();
            r4.append("must have at least ");
            r4.append(r3);
            r4.append(" value parameter");
            if (r3 <= 1) goto L5;
            String r5 = CmcdData.STREAMING_FORMAT_SS;
        L6:
            r4.append(r5);
            super(r4.toString(), null);
            this.f90621b = r3;
            return;
        L5:
            r5 = "";
            goto L6
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.Check
        public boolean b(FunctionDescriptor r3) {
            Intrinsics.h(r3, "functionDescriptor");
            if (r3.f().size() < this.f90621b) goto L6;
            return true;
        L6:
            return false;
        }
    }

    public static final class Equals extends ValueParameterCountCheck {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f90622b;

        public Equals(int r3) {
            super("must have exactly " + r3 + " value parameters", null);
            this.f90622b = r3;
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.Check
        public boolean b(FunctionDescriptor r3) {
            Intrinsics.h(r3, "functionDescriptor");
            if (r3.f().size() != this.f90622b) goto L6;
            return true;
        L6:
            return false;
        }
    }

    public static final class NoValueParameters extends ValueParameterCountCheck {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final NoValueParameters f90623b = null;

        static {
            f90623b = new NoValueParameters();
        }

        private NoValueParameters() {
            super("must have no value parameters", null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.Check
        public boolean b(FunctionDescriptor r3) {
            Intrinsics.h(r3, "functionDescriptor");
            return r3.f().isEmpty();
        }
    }

    public static final class SingleValueParameter extends ValueParameterCountCheck {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final SingleValueParameter f90624b = null;

        static {
            f90624b = new SingleValueParameter();
        }

        private SingleValueParameter() {
            super("must have a single value parameter", null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.Check
        public boolean b(FunctionDescriptor r3) {
            Intrinsics.h(r3, "functionDescriptor");
            if (r3.f().size() != 1) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public /* synthetic */ ValueParameterCountCheck(String r3, DefaultConstructorMarker r4) {
        this(r3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    public String a(FunctionDescriptor r3) {
        return Check.DefaultImpls.a(this, r3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    public String getDescription() {
        return this.f90620a;
    }

    private ValueParameterCountCheck(String r3) {
        this.f90620a = r3;
    }
}
