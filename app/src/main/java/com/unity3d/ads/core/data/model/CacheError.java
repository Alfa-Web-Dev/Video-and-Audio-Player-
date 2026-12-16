package com.unity3d.ads.core.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/unity3d/ads/core/data/model/CacheError;", "", "<init>", "(Ljava/lang/String;I)V", "FILE_IO_CREATE", "FILE_IO_ERROR", "FILE_NOT_FOUND", "FILE_ALREADY_CACHING", "NOT_CACHING", "JSON_ERROR", "NO_INTERNET", "MALFORMED_URL", "NETWORK_ERROR", "ILLEGAL_STATE", "INVALID_ARGUMENT", "UNSUPPORTED_ENCODING", "FILE_STATE_WRONG", "CACHE_DIRECTORY_NULL", "CACHE_DIRECTORY_TYPE_NULL", "CACHE_DIRECTORY_EXISTS", "CACHE_DIRECTORY_DOESNT_EXIST", "UNKNOWN_ERROR", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum CacheError extends Enum<CacheError> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ CacheError[] $VALUES = null;
    public static final CacheError CACHE_DIRECTORY_DOESNT_EXIST = null;
    public static final CacheError CACHE_DIRECTORY_EXISTS = null;
    public static final CacheError CACHE_DIRECTORY_NULL = null;
    public static final CacheError CACHE_DIRECTORY_TYPE_NULL = null;
    public static final CacheError FILE_ALREADY_CACHING = null;
    public static final CacheError FILE_IO_CREATE = null;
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

    private static final /* synthetic */ CacheError[] $values() {
        return new CacheError[]{FILE_IO_CREATE, FILE_IO_ERROR, FILE_NOT_FOUND, FILE_ALREADY_CACHING, NOT_CACHING, JSON_ERROR, NO_INTERNET, MALFORMED_URL, NETWORK_ERROR, ILLEGAL_STATE, INVALID_ARGUMENT, UNSUPPORTED_ENCODING, FILE_STATE_WRONG, CACHE_DIRECTORY_NULL, CACHE_DIRECTORY_TYPE_NULL, CACHE_DIRECTORY_EXISTS, CACHE_DIRECTORY_DOESNT_EXIST, UNKNOWN_ERROR};
    }

    static {
        FILE_IO_CREATE = new CacheError("FILE_IO_CREATE", 0);
        FILE_IO_ERROR = new CacheError("FILE_IO_ERROR", 1);
        FILE_NOT_FOUND = new CacheError("FILE_NOT_FOUND", 2);
        FILE_ALREADY_CACHING = new CacheError("FILE_ALREADY_CACHING", 3);
        NOT_CACHING = new CacheError("NOT_CACHING", 4);
        JSON_ERROR = new CacheError("JSON_ERROR", 5);
        NO_INTERNET = new CacheError("NO_INTERNET", 6);
        MALFORMED_URL = new CacheError("MALFORMED_URL", 7);
        NETWORK_ERROR = new CacheError("NETWORK_ERROR", 8);
        ILLEGAL_STATE = new CacheError("ILLEGAL_STATE", 9);
        INVALID_ARGUMENT = new CacheError("INVALID_ARGUMENT", 10);
        UNSUPPORTED_ENCODING = new CacheError("UNSUPPORTED_ENCODING", 11);
        FILE_STATE_WRONG = new CacheError("FILE_STATE_WRONG", 12);
        CACHE_DIRECTORY_NULL = new CacheError("CACHE_DIRECTORY_NULL", 13);
        CACHE_DIRECTORY_TYPE_NULL = new CacheError("CACHE_DIRECTORY_TYPE_NULL", 14);
        CACHE_DIRECTORY_EXISTS = new CacheError("CACHE_DIRECTORY_EXISTS", 15);
        CACHE_DIRECTORY_DOESNT_EXIST = new CacheError("CACHE_DIRECTORY_DOESNT_EXIST", 16);
        UNKNOWN_ERROR = new CacheError("UNKNOWN_ERROR", 17);
        CacheError[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private CacheError(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<CacheError> getEntries() {
        return $ENTRIES;
    }

    public static CacheError valueOf(String r3) {
        return (CacheError) Enum.valueOf(CacheError.class, r3);
    }

    public static CacheError[] values() {
        return (CacheError[]) $VALUES.clone();
    }
}
