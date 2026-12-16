package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DeclarationDescriptorNonRootImpl extends DeclarationDescriptorImpl implements DeclarationDescriptorNonRoot {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DeclarationDescriptor f87561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SourceElement f87562d;

    protected DeclarationDescriptorNonRootImpl(DeclarationDescriptor r3, Annotations r4, Name r5, SourceElement r6) {
        if (r3 != null) goto L4;
        l0(0);
    L4:
        if (r4 != null) goto L6;
        l0(1);
    L6:
        if (r5 != null) goto L8;
        l0(2);
    L8:
        if (r6 != null) goto L10;
        l0(3);
    L10:
        super(r4, r5);
        this.f87561c = r3;
        this.f87562d = r6;
    }

    private static /* synthetic */ void l0(int r9) {
        if (r9 == 4) goto L7;
        if (r9 == 5) goto L7;
        if (r9 == 6) goto L7;
        String r3 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
    L9:
        if (r9 == 4) goto L13;
        if (r9 == 5) goto L13;
        if (r9 == 6) goto L13;
        int r5 = 3;
    L14:
        Object[] r6 = new Object[r5];
        switch(r9) {
            case 1: goto L20;
            case 2: goto L19;
            case 3: goto L18;
            case 4: goto L17;
            case 5: goto L17;
            case 6: goto L17;
            default: goto L16;
        };
    L16:
        r6[0] = "containingDeclaration";
    L22:
        if (r9 == 4) goto L28;
        if (r9 == 5) goto L27;
        if (r9 == 6) goto L26;
        r6[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
    L29:
        if (r9 == 4) goto L33;
        if (r9 == 5) goto L33;
        if (r9 == 6) goto L33;
        r6[2] = "<init>";
    L33:
        String r4 = String.format(r3, r6);
        if (r9 == 4) goto L39;
        if (r9 == 5) goto L39;
        if (r9 == 6) goto L39;
        throw new IllegalArgumentException(r4);
    L39:
        throw new IllegalStateException(r4);
    L26:
        r6[1] = "getSource";
        goto L29
    L27:
        r6[1] = "getContainingDeclaration";
        goto L29
    L28:
        r6[1] = "getOriginal";
        goto L29
    L17:
        r6[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        goto L22
    L18:
        r6[0] = "source";
        goto L22
    L19:
        r6[0] = "name";
        goto L22
    L20:
        r6[0] = "annotations";
    L13:
        r5 = 2;
    L7:
        r3 = "@NotNull method %s.%s must not return null";
        goto L9
    }

    public DeclarationDescriptorWithSource C0() {
        DeclarationDescriptorWithSource r3 = (DeclarationDescriptorWithSource) super.a();
        if (r3 != null) goto L5;
        l0(4);
    L5:
        return r3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    public /* bridge */ /* synthetic */ DeclarationDescriptor a() {
        return C0();
    }

    public DeclarationDescriptor b() {
        DeclarationDescriptor r3 = this.f87561c;
        if (r3 != null) goto L5;
        l0(5);
    L5:
        return r3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        SourceElement r3 = this.f87562d;
        if (r3 != null) goto L5;
        l0(6);
    L5:
        return r3;
    }
}
