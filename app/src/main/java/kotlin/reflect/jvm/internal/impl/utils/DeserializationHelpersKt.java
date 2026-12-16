package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration;

/* JADX INFO: loaded from: classes7.dex */
public final class DeserializationHelpersKt {
    public static final JvmMetadataVersion a(DeserializationConfiguration r3) {
        Intrinsics.h(r3, "<this>");
        BinaryVersion r4 = r3.a();
        if ((r4 instanceof JvmMetadataVersion) == false) goto L5;
        JvmMetadataVersion r5 = (JvmMetadataVersion) r4;
    L6:
        if (r5 == null) goto L8;
        return r5;
    L8:
        return JvmMetadataVersion.f89269i;
    L5:
        r5 = null;
        goto L6
    }
}
