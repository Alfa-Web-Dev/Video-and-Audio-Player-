package kotlinx.serialization;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\u001f\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lkotlinx/serialization/MissingFieldException;", "Lkotlinx/serialization/SerializationException;", "", "", "missingFields", PglCryptUtils.KEY_MESSAGE, "", "cause", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Throwable;)V", "serialName", "(Ljava/util/List;Ljava/lang/String;)V", "a", "Ljava/util/List;", "d", "()Ljava/util/List;", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@ExperimentalSerializationApi
public final class MissingFieldException extends SerializationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f92899a;

    public MissingFieldException(List r3, String r4, Throwable r5) {
        Intrinsics.h(r3, "missingFields");
        super(r4, r5);
        this.f92899a = r3;
    }

    public final List d() {
        return this.f92899a;
    }

    public MissingFieldException(List r3, String r4) {
        Intrinsics.h(r3, "missingFields");
        Intrinsics.h(r4, "serialName");
        if (r3.size() != 1) goto L5;
        String r5 = "Field '" + ((String) r3.get(0)) + "' is required for type with serial name '" + r4 + "', but it was missing";
    L6:
        this(r3, r5, null);
        return;
    L5:
        r5 = "Fields " + r3 + " are required for type with serial name '" + r4 + "', but they were missing";
        goto L6
    }
}
