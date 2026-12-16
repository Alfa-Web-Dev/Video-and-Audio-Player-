package androidx.datastore.preferences.protobuf;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class RuntimeVersion {
    public static final RuntimeDomain DOMAIN = null;
    public static final int MAJOR = 4;
    public static final int MINOR = 28;
    public static final RuntimeDomain OSS_DOMAIN = null;
    public static final int OSS_MAJOR = 4;
    public static final int OSS_MINOR = 28;
    public static final int OSS_PATCH = 2;
    public static final String OSS_SUFFIX = "";
    public static final int PATCH = 2;
    public static final String SUFFIX = "";
    private static final String VERSION_STRING = null;
    private static final Logger logger = null;

    public static final class ProtobufRuntimeVersionException extends RuntimeException {
        public ProtobufRuntimeVersionException(String r3) {
            super(r3);
        }
    }

    public static final enum RuntimeDomain extends java.lang.Enum<RuntimeDomain> {
        private static final /* synthetic */ RuntimeDomain[] $VALUES = null;
        public static final RuntimeDomain GOOGLE_INTERNAL = null;
        public static final RuntimeDomain PUBLIC = null;

        static {
            RuntimeDomain r3 = new RuntimeDomain("GOOGLE_INTERNAL", 0);
            GOOGLE_INTERNAL = r3;
            RuntimeDomain r4 = new RuntimeDomain("PUBLIC", 1);
            PUBLIC = r4;
            $VALUES = new RuntimeDomain[]{r3, r4};
        }

        private RuntimeDomain(String r3, int r4) {
            super(r3, r4);
        }

        public static RuntimeDomain valueOf(String r3) {
            return (RuntimeDomain) java.lang.Enum.valueOf(RuntimeDomain.class, r3);
        }

        public static RuntimeDomain[] values() {
            return (RuntimeDomain[]) $VALUES.clone();
        }
    }

    static {
        RuntimeDomain r3 = RuntimeDomain.PUBLIC;
        OSS_DOMAIN = r3;
        DOMAIN = r3;
        VERSION_STRING = versionString(4, 28, 2, "");
        logger = Logger.getLogger(RuntimeVersion.class.getName());
    }

    private RuntimeVersion() {
    }

    private static boolean checkDisabled() {
        String r3 = System.getenv("TEMORARILY_DISABLE_PROTOBUF_VERSION_CHECK");
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.equals("true") == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static void validateProtobufGencodeVersion(RuntimeDomain r3, int r4, int r5, int r6, String r7, String r8) {
        if (checkDisabled() == false) goto L5;
        return;
    L5:
        validateProtobufGencodeVersionImpl(r3, r4, r5, r6, r7, r8);
    }

    private static void validateProtobufGencodeVersionImpl(RuntimeDomain r3, int r4, int r5, int r6, String r7, String r8) {
        if (checkDisabled() == true) goto L37;
        String r9 = versionString(r4, r5, r6, r7);
        if (r4 < 0) goto L36;
        if (r5 < 0) goto L36;
        if (r6 < 0) goto L36;
        RuntimeDomain r10 = DOMAIN;
        if (r3 != r10) goto L34;
        if (r4 == 4) goto L19;
        if (r4 != 3) goto L17;
        logger.warning(String.format(" Protobuf gencode version %s is exactly one major version older than the runtime version %s at %s. Please update the gencode to avoid compatibility violations in the next runtime release.", new Object[]{r9, VERSION_STRING, r8}));
        goto L19
    L17:
        throw new ProtobufRuntimeVersionException(String.format("Detected mismatched Protobuf Gencode/Runtime major versions when loading %s: gencode %s, runtime %s. Same major version is required.", new Object[]{r8, r9, VERSION_STRING}));
    L19:
        if (28 < r5) goto L32;
        if (r5 != 28) goto L23;
        if (2 < r6) goto L32;
    L23:
        if (28 > r5) goto L25;
        if (2 > r6) goto L25;
    L27:
        if (r7.equals("") == false) goto L30;
        return;
    L30:
        throw new ProtobufRuntimeVersionException(String.format("Detected mismatched Protobuf Gencode/Runtime version suffixes when loading %s: gencode %s, runtime %s. Version suffixes must be the same.", new Object[]{r8, r9, VERSION_STRING}));
    L25:
        logger.warning(String.format(" Protobuf gencode version %s is older than the runtime version %s at %s. Please avoid checked-in Protobuf gencode that can be obsolete.", new Object[]{r9, VERSION_STRING, r8}));
    L32:
        throw new ProtobufRuntimeVersionException(String.format("Detected incompatible Protobuf Gencode/Runtime versions when loading %s: gencode %s, runtime %s. Runtime version cannot be older than the linked gencode version.", new Object[]{r8, r9, VERSION_STRING}));
    L34:
        throw new ProtobufRuntimeVersionException(String.format("Detected mismatched Protobuf Gencode/Runtime domains when loading %s: gencode %s, runtime %s. Cross-domain usage of Protobuf is not supported.", new Object[]{r8, r3, r10}));
    L36:
        throw new ProtobufRuntimeVersionException("Invalid gencode version: " + r9);
    }

    private static String versionString(int r3, int r4, int r5, String r6) {
        return String.format("%d.%d.%d%s", new Object[]{Integer.valueOf(r3), Integer.valueOf(r4), Integer.valueOf(r5), r6});
    }
}
