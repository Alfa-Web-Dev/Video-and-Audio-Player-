package com.unity3d.services.core.device;

/* JADX INFO: loaded from: classes6.dex */
public final enum StorageError extends Enum<StorageError> {
    private static final /* synthetic */ StorageError[] $VALUES = null;
    public static final StorageError COULDNT_CLEAR_STORAGE = null;
    public static final StorageError COULDNT_DELETE_VALUE = null;
    public static final StorageError COULDNT_GET_STORAGE = null;
    public static final StorageError COULDNT_GET_VALUE = null;
    public static final StorageError COULDNT_SET_VALUE = null;
    public static final StorageError COULDNT_WRITE_STORAGE_TO_CACHE = null;

    private static /* synthetic */ StorageError[] $values() {
        return new StorageError[]{COULDNT_SET_VALUE, COULDNT_GET_VALUE, COULDNT_WRITE_STORAGE_TO_CACHE, COULDNT_CLEAR_STORAGE, COULDNT_GET_STORAGE, COULDNT_DELETE_VALUE};
    }

    static {
        COULDNT_SET_VALUE = new StorageError("COULDNT_SET_VALUE", 0);
        COULDNT_GET_VALUE = new StorageError("COULDNT_GET_VALUE", 1);
        COULDNT_WRITE_STORAGE_TO_CACHE = new StorageError("COULDNT_WRITE_STORAGE_TO_CACHE", 2);
        COULDNT_CLEAR_STORAGE = new StorageError("COULDNT_CLEAR_STORAGE", 3);
        COULDNT_GET_STORAGE = new StorageError("COULDNT_GET_STORAGE", 4);
        COULDNT_DELETE_VALUE = new StorageError("COULDNT_DELETE_VALUE", 5);
        $VALUES = $values();
    }

    private StorageError(String r3, int r4) {
        super(r3, r4);
    }

    public static StorageError valueOf(String r3) {
        return (StorageError) Enum.valueOf(StorageError.class, r3);
    }

    public static StorageError[] values() {
        return (StorageError[]) $VALUES.clone();
    }
}
