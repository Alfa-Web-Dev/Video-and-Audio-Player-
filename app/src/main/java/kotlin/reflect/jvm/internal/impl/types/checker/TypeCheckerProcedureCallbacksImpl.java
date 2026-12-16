package kotlin.reflect.jvm.internal.impl.types.checker;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

/* JADX INFO: loaded from: classes7.dex */
class TypeCheckerProcedureCallbacksImpl implements TypeCheckingProcedureCallbacks {
    TypeCheckerProcedureCallbacksImpl() {
    }

    private static /* synthetic */ void b(int r3) {
        Object[] r4 = new Object[3];
        switch(r3) {
            case 1: goto L10;
            case 2: goto L9;
            case 3: goto L4;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L7;
            case 7: goto L9;
            case 8: goto L6;
            case 9: goto L5;
            case 10: goto L8;
            case 11: goto L7;
            default: goto L4;
        };
    L4:
        r4[0] = "a";
    L11:
        r4[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckerProcedureCallbacksImpl";
        switch(r3) {
            case 3: goto L17;
            case 4: goto L17;
            case 5: goto L16;
            case 6: goto L16;
            case 7: goto L16;
            case 8: goto L15;
            case 9: goto L15;
            case 10: goto L14;
            case 11: goto L14;
            default: goto L13;
        };
    L13:
        r4[2] = "assertEqualTypes";
    L19:
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", r4));
    L14:
        r4[2] = "noCorrespondingSupertype";
        goto L19
    L15:
        r4[2] = "capture";
        goto L19
    L16:
        r4[2] = "assertSubtype";
        goto L19
    L17:
        r4[2] = "assertEqualTypeConstructors";
        goto L19
    L5:
        r4[0] = "typeProjection";
        goto L11
    L6:
        r4[0] = "type";
        goto L11
    L7:
        r4[0] = "supertype";
        goto L11
    L8:
        r4[0] = "subtype";
        goto L11
    L9:
        r4[0] = "typeCheckingProcedure";
        goto L11
    L10:
        r4[0] = DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B;
        goto L11
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeCheckingProcedureCallbacks
    public boolean a(TypeConstructor r3, TypeConstructor r4) {
        if (r3 != null) goto L4;
        b(3);
    L4:
        if (r4 != null) goto L7;
        b(4);
    L7:
        return r3.equals(r4);
    }
}
