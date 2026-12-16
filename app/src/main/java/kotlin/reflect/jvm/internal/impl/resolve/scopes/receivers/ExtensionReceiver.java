package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
public class ExtensionReceiver extends AbstractReceiverValue implements ImplicitReceiver {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CallableDescriptor f89862c;

    public ExtensionReceiver(CallableDescriptor r3, KotlinType r4, ReceiverValue r5) {
        if (r3 != null) goto L4;
        c(0);
    L4:
        if (r4 != null) goto L6;
        c(1);
    L6:
        super(r4, r5);
        this.f89862c = r3;
    }

    private static /* synthetic */ void c(int r8) {
        if (r8 == 2) goto L5;
        String r3 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
    L7:
        if (r8 == 2) goto L9;
        int r4 = 3;
    L10:
        Object[] r5 = new Object[r4];
        if (r8 == 1) goto L17;
        if (r8 == 2) goto L16;
        if (r8 == 3) goto L15;
        r5[0] = "callableDescriptor";
    L18:
        if (r8 == 2) goto L20;
        r5[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver";
    L21:
        if (r8 == 2) goto L25;
        if (r8 == 3) goto L24;
        r5[2] = "<init>";
        goto L25
    L24:
        r5[2] = "replaceType";
    L25:
        String r6 = String.format(r3, r5);
        if (r8 == 2) goto L29;
        throw new IllegalArgumentException(r6);
    L29:
        throw new IllegalStateException(r6);
    L20:
        r5[1] = "getDeclarationDescriptor";
        goto L21
    L15:
        r5[0] = "newType";
        goto L18
    L16:
        r5[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver";
        goto L18
    L17:
        r5[0] = "receiverType";
        goto L18
    L9:
        r4 = 2;
        goto L10
    L5:
        r3 = "@NotNull method %s.%s must not return null";
        goto L7
    }

    public String toString() {
        return getType() + ": Ext {" + this.f89862c + "}";
    }
}
