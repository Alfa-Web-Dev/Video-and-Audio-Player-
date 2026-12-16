package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
public class TransientReceiver extends AbstractReceiverValue {
    public TransientReceiver(KotlinType r3) {
        if (r3 != null) goto L4;
        c(0);
    L4:
        this(r3, null);
    }

    private static /* synthetic */ void c(int r4) {
        Object[] r3 = new Object[3];
        if (r4 == 2) goto L5;
        r3[0] = "type";
    L6:
        r3[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/TransientReceiver";
        if (r4 == 2) goto L9;
        r3[2] = "<init>";
    L11:
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", r3));
    L9:
        r3[2] = "replaceType";
        goto L11
    L5:
        r3[0] = "newType";
        goto L6
    }

    public String toString() {
        return "{Transient} : " + getType();
    }

    private TransientReceiver(KotlinType r3, ReceiverValue r4) {
        if (r3 != null) goto L4;
        c(1);
    L4:
        super(r3, r4);
    }
}
