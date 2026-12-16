package kotlin.reflect.jvm.internal.impl.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class Internal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f89452a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ByteBuffer f89453b = null;

    public interface EnumLite {
        int getNumber();
    }

    public interface EnumLiteMap<T extends EnumLite> {
        EnumLite findValueByNumber(int r3);
    }

    static {
        byte[] r3 = new byte[0];
        f89452a = r3;
        f89453b = ByteBuffer.wrap(r3);
    }

    public static boolean a(byte[] r3) {
        return Utf8.e(r3);
    }

    public static String b(byte[] r3) {
        return new String(r3, "UTF-8");
    L4:
        e = move-exception;
        throw new RuntimeException("UTF-8 not supported?", e);
    }
}
