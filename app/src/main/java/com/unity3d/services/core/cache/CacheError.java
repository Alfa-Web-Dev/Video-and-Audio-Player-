package com.unity3d.services.core.cache;

/* JADX INFO: loaded from: classes6.dex */
public final enum CacheError extends Enum<CacheError> {
    private static final /* synthetic */ CacheError[] $VALUES = null;
    public static final CacheError CACHE_DIRECTORY_DOESNT_EXIST = null;
    public static final CacheError CACHE_DIRECTORY_EXISTS = null;
    public static final CacheError CACHE_DIRECTORY_NULL = null;
    public static final CacheError CACHE_DIRECTORY_TYPE_NULL = null;
    public static final CacheError FILE_ALREADY_CACHING = null;
    public static final CacheError FILE_IO_ERROR = null;
    public static final CacheError FILE_NOT_FOUND = null;
    public static final CacheError FILE_STATE_WRONG = null;
    public static final CacheError ILLEGAL_STATE = null;
    public static final CacheError INVALID_ARGUMENT = null;
    public static final CacheError JSON_ERROR = null;
    public static final CacheError MALFORMED_URL = null;
    public static final CacheError NETWORK_ERROR = null;
    public static final CacheError NOT_CACHING = null;
    public static final CacheError NO_INTERNET = null;
    public static final CacheError UNKNOWN_ERROR = null;
    public static final CacheError UNSUPPORTED_ENCODING = null;

    private static /* synthetic */ CacheError[] $values() {
        return new CacheError[]{FILE_IO_ERROR, FILE_NOT_FOUND, FILE_ALREADY_CACHING, NOT_CACHING, JSON_ERROR, NO_INTERNET, MALFORMED_URL, NETWORK_ERROR, ILLEGAL_STATE, INVALID_ARGUMENT, UNSUPPORTED_ENCODING, FILE_STATE_WRONG, CACHE_DIRECTORY_NULL, CACHE_DIRECTORY_TYPE_NULL, CACHE_DIRECTORY_EXISTS, CACHE_DIRECTORY_DOESNT_EXIST, UNKNOWN_ERROR};
    }

    static {
        FILE_IO_ERROR = new CacheError("FILE_IO_ERROR", 0);
        FILE_NOT_FOUND = new CacheError("FILE_NOT_FOUND", 1);
        FILE_ALREADY_CACHING = new CacheError("FILE_ALREADY_CACHING", 2);
        NOT_CACHING = new CacheError("NOT_CACHING", 3);
        JSON_ERROR = new CacheError("JSON_ERROR", 4);
        NO_INTERNET = new CacheError("NO_INTERNET", 5);
        MALFORMED_URL = new CacheError("MALFORMED_URL", 6);
        NETWORK_ERROR = new CacheError("NETWORK_ERROR", 7);
        ILLEGAL_STATE = new CacheError("ILLEGAL_STATE", 8);
        INVALID_ARGUMENT = new CacheError("INVALID_ARGUMENT", 9);
        UNSUPPORTED_ENCODING = new CacheError("UNSUPPORTED_ENCODING", 10);
        FILE_STATE_WRONG = new CacheError("FILE_STATE_WRONG", 11);
        CACHE_DIRECTORY_NULL = new CacheError("CACHE_DIRECTORY_NULL", 12);
        CACHE_DIRECTORY_TYPE_NULL = new CacheError("CACHE_DIRECTORY_TYPE_NULL", 13);
        CACHE_DIRECTORY_EXISTS = new CacheError("CACHE_DIRECTORY_EXISTS", 14);
        CACHE_DIRECTORY_DOESNT_EXIST = new CacheError("CACHE_DIRECTORY_DOESNT_EXIST", 15);
        UNKNOWN_ERROR = new CacheError("UNKNOWN_ERROR", 16);
        $VALUES = $values();
    }

    private CacheError(String r3, int r4) {
        super(r3, r4);
    }

    public static CacheError valueOf(String r3) {
        return (CacheError) Enum.valueOf(CacheError.class, r3);
    }

    public static CacheError[] values() {
        return (CacheError[]) $VALUES.clone();
    }
}
