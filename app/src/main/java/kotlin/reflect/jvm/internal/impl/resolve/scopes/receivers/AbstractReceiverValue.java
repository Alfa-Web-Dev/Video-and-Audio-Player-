package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractReceiverValue implements ReceiverValue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final KotlinType f89856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReceiverValue f89857b;

    public AbstractReceiverValue(KotlinType r3, ReceiverValue r4) {
        if (r3 != null) goto L4;
        c(0);
    L4:
        this.f89856a = r3;
        if (r4 != null) goto L8;
        r4 = this;
    L8:
        this.f89857b = r4;
    }

    private static /* synthetic */ void c(int r7) {
        if (r7 == 1) goto L6;
        if (r7 == 2) goto L6;
        String r3 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
    L7:
        if (r7 == 1) goto L10;
        if (r7 == 2) goto L10;
        int r4 = 3;
    L11:
        Object[] r5 = new Object[r4];
        if (r7 == 1) goto L15;
        if (r7 == 2) goto L15;
        r5[0] = "receiverType";
    L16:
        if (r7 == 1) goto L20;
        if (r7 == 2) goto L19;
        r5[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
    L21:
        if (r7 == 1) goto L24;
        if (r7 == 2) goto L24;
        r5[2] = "<init>";
    L24:
        String r6 = String.format(r3, r5);
        if (r7 == 1) goto L29;
        if (r7 == 2) goto L29;
        throw new IllegalArgumentException(r6);
    L29:
        throw new IllegalStateException(r6);
    L19:
        r5[1] = "getOriginal";
        goto L21
    L20:
        r5[1] = "getType";
    L15:
        r5[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
    L10:
        r4 = 2;
    L6:
        r3 = "@NotNull method %s.%s must not return null";
        goto L7
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue
    public KotlinType getType() {
        KotlinType r3 = this.f89856a;
        if (r3 != null) goto L5;
        c(1);
    L5:
        return r3;
    }
}
