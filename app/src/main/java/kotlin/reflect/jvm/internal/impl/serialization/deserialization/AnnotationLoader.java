package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;

/* JADX INFO: loaded from: classes7.dex */
public interface AnnotationLoader<A> {
    List a(ProtoContainer r3, MessageLite r4, AnnotatedCallableKind r5, int r6, ProtoBuf.ValueParameter r7);

    List b(ProtoContainer.Class r3);

    List c(ProtoContainer r3, ProtoBuf.EnumEntry r4);

    List d(ProtoBuf.TypeParameter r3, NameResolver r4);

    List f(ProtoContainer r3, ProtoBuf.Property r4);

    List g(ProtoContainer r3, MessageLite r4, AnnotatedCallableKind r5);

    List h(ProtoBuf.Type r3, NameResolver r4);

    List i(ProtoContainer r3, MessageLite r4, AnnotatedCallableKind r5);

    List k(ProtoContainer r3, ProtoBuf.Property r4);
}
