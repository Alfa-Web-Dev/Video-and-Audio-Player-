package kotlinx.serialization.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.SerializationException;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0006\u001a%\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\b\u001a\u00020\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00022\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "subClassName", "Lkotlin/reflect/KClass;", "baseClass", "", "a", "(Ljava/lang/String;Lkotlin/reflect/KClass;)Ljava/lang/Void;", "subClass", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;)Ljava/lang/Void;", "kotlinx-serialization-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AbstractPolymorphicSerializerKt {
    public static final Void a(String r4, KClass r5) {
        Intrinsics.h(r5, "baseClass");
        String r3 = "in the polymorphic scope of '" + r5.r() + '\'';
        if (r4 != null) goto L5;
        String r6 = "Class discriminator was missing and no default serializers were registered " + r3 + '.';
    L7:
        throw new SerializationException(r6);
    L5:
        r6 = "Serializer for subclass '" + r4 + "' is not found " + r3 + ".\nCheck if class with serial name '" + r4 + "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '" + r4 + "' has to be '@Serializable', and the base class '" + r5.r() + "' has to be sealed and '@Serializable'.";
        goto L7
    }

    public static final Void b(KClass r3, KClass r4) {
        Intrinsics.h(r3, "subClass");
        Intrinsics.h(r4, "baseClass");
        String r5 = r3.r();
        if (r5 != null) goto L5;
        r5 = String.valueOf(r3);
    L5:
        a(r5, r4);
        throw new KotlinNothingValueException();
    }
}
