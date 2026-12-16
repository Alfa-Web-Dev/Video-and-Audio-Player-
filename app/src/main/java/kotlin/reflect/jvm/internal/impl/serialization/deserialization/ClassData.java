package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;

/* JADX INFO: loaded from: classes7.dex */
public final class ClassData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NameResolver f89900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ProtoBuf.Class f89901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final BinaryVersion f89902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SourceElement f89903d;

    public ClassData(NameResolver r3, ProtoBuf.Class r4, BinaryVersion r5, SourceElement r6) {
        Intrinsics.h(r3, "nameResolver");
        Intrinsics.h(r4, "classProto");
        Intrinsics.h(r5, "metadataVersion");
        Intrinsics.h(r6, "sourceElement");
        this.f89900a = r3;
        this.f89901b = r4;
        this.f89902c = r5;
        this.f89903d = r6;
    }

    public final NameResolver a() {
        return this.f89900a;
    }

    public final ProtoBuf.Class b() {
        return this.f89901b;
    }

    public final BinaryVersion c() {
        return this.f89902c;
    }

    public final SourceElement d() {
        return this.f89903d;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ClassData) == true) goto L8;
        return false;
    L8:
        ClassData r6 = (ClassData) r5;
        if (Intrinsics.c(this.f89900a, r6.f89900a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f89901b, r6.f89901b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f89902c, r6.f89902c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f89903d, r6.f89903d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((this.f89900a.hashCode() * 31) + this.f89901b.hashCode()) * 31) + this.f89902c.hashCode()) * 31) + this.f89903d.hashCode();
    }

    public String toString() {
        return "ClassData(nameResolver=" + this.f89900a + ", classProto=" + this.f89901b + ", metadataVersion=" + this.f89902c + ", sourceElement=" + this.f89903d + ')';
    }
}
