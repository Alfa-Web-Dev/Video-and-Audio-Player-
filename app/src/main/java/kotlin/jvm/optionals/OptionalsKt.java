package kotlin.jvm.optionals;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Optional;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a%\u0010\u0003\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a.\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\f\u0012\b\b\u0001\u0012\u0004\b\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00028\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b9¨\u0006\b"}, d2 = {"", "T", "Ljava/util/Optional;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/Optional;)Ljava/lang/Object;", "defaultValue", "a", "(Ljava/util/Optional;Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-stdlib-jdk8"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OptionalsKt {
    public static final Object a(Optional r3, Object r4) {
        Intrinsics.h(r3, "<this>");
        if (r3.isPresent() == true) goto L5;
        return r4;
    L5:
        return r3.get();
    }

    public static final Object b(Optional r3) {
        Intrinsics.h(r3, "<this>");
        return r3.orElse(null);
    }
}
