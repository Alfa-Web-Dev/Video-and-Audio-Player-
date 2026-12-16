package io.ktor.utils.io.core;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B!\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\u000b¨\u0006\f"}, d2 = {"Lio/ktor/utils/io/core/InsufficientSpaceException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", PglCryptUtils.KEY_MESSAGE, "<init>", "(Ljava/lang/String;)V", "name", "", "size", "availableSpace", "(Ljava/lang/String;II)V", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class InsufficientSpaceException extends Exception {
    /* JADX WARN: Multi-variable type inference failed */
    public InsufficientSpaceException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public InsufficientSpaceException(String r3) {
        Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
        super(r3);
    }

    public /* synthetic */ InsufficientSpaceException(String r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L5;
        r3 = "Not enough free space";
    L5:
        this(r3);
    }

    public InsufficientSpaceException(String r3, int r4, int r5) {
        Intrinsics.h(r3, "name");
        this("Not enough free space to write " + r3 + " of " + r4 + " bytes, available " + r5 + " bytes.");
    }
}
