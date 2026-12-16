package io.ktor.util.reflect;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a/\u0010\b\u001a\u00020\u00072\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u00012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\r\u001a\u00020\f*\u00020\n2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\r\u0010\u000e*\n\u0010\u000f\"\u00020\u00002\u00020\u0000¨\u0006\u0010"}, d2 = {"Ljava/lang/reflect/Type;", "Lio/ktor/util/reflect/Type;", "reifiedType", "Lkotlin/reflect/KClass;", "kClass", "Lkotlin/reflect/KType;", "kType", "Lio/ktor/util/reflect/TypeInfo;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/reflect/Type;Lkotlin/reflect/KClass;Lkotlin/reflect/KType;)Lio/ktor/util/reflect/TypeInfo;", "", "type", "", "a", "(Ljava/lang/Object;Lkotlin/reflect/KClass;)Z", "Type", "ktor-utils"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class TypeInfoJvmKt {
    public static final boolean a(Object r3, KClass r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "type");
        return JvmClassMappingKt.b(r4).isInstance(r3);
    }

    public static final TypeInfo b(Type r3, KClass r4, KType r5) {
        Intrinsics.h(r3, "reifiedType");
        Intrinsics.h(r4, "kClass");
        return new TypeInfo(r4, r3, r5);
    }
}
