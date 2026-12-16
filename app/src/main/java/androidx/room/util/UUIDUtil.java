package androidx.room.util;

import androidx.annotation.RestrictTo;
import java.nio.ByteBuffer;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0001¨\u0006\u0006"}, d2 = {"convertByteToUUID", "Ljava/util/UUID;", "bytes", "", "convertUUIDToByte", "uuid", "room-runtime_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
@JvmName
public final class UUIDUtil {
    @NotNull
    public static final UUID convertByteToUUID(@NotNull byte[] r4) {
        Intrinsics.h(r4, "bytes");
        ByteBuffer r5 = ByteBuffer.wrap(r4);
        return new UUID(r5.getLong(), r5.getLong());
    }

    @NotNull
    public static final byte[] convertUUIDToByte(@NotNull UUID r3) {
        Intrinsics.h(r3, "uuid");
        ByteBuffer r4 = ByteBuffer.wrap(new byte[16]);
        r4.putLong(r3.getMostSignificantBits());
        r4.putLong(r3.getLeastSignificantBits());
        byte[] r5 = r4.array();
        Intrinsics.g(r5, "array(...)");
        return r5;
    }
}
