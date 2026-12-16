package com.unity3d.services.core.device;

import android.content.Context;
import com.unity3d.services.core.properties.SdkProperties;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class StorageManager {
    private static final Map<StorageType, String> _storageFileMap = null;
    private static final List<Storage> _storages = null;

    public static final enum StorageType extends Enum<StorageType> {
        private static final /* synthetic */ StorageType[] $VALUES = null;
        public static final StorageType MEMORY = null;
        public static final StorageType PRIVATE = null;
        public static final StorageType PUBLIC = null;

        private static /* synthetic */ StorageType[] $values() {
            return new StorageType[]{PRIVATE, PUBLIC, MEMORY};
        }

        static {
            PRIVATE = new StorageType("PRIVATE", 0);
            PUBLIC = new StorageType("PUBLIC", 1);
            MEMORY = new StorageType("MEMORY", 2);
            $VALUES = $values();
        }

        private StorageType(String r3, int r4) {
            super(r3, r4);
        }

        public static StorageType valueOf(String r3) {
            return (StorageType) Enum.valueOf(StorageType.class, r3);
        }

        public static StorageType[] values() {
            return (StorageType[]) $VALUES.clone();
        }
    }

    static {
        _storageFileMap = Collections.synchronizedMap(new HashMap());
        _storages = Collections.synchronizedList(new ArrayList());
    }

    public StorageManager() {
    }

    public static synchronized void addStorageLocation(StorageType r3, String r4) {
        monitor-enter(StorageManager.class);
        Map<StorageType, String> r5 = _storageFileMap;     // Catch: Throwable -> L8
        if (r5.containsKey(r3) == true) goto L10;
        r5.put(r3, r4);     // Catch: Throwable -> L8
    L10:
        monitor-exit(StorageManager.class);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public static Storage getStorage(StorageType r4) {
        List<Storage> r3 = _storages;
        if (r3 == null) goto L18;
        monitor-enter(r3);
        Iterator<Storage> r5 = r3.iterator();     // Catch: Throwable -> L12
    L7:
        if (r5.hasNext() == false) goto L14;
        Storage r6 = r5.next();     // Catch: Throwable -> L12
        if (r6.getType().equals(r4) == false) goto L7;
        monitor-exit(r3);     // Catch: Throwable -> L12
        return r6;
    L14:
        monitor-exit(r3);     // Catch: Throwable -> L12
        return null;
    L12:
        th = move-exception;
        throw th;
    L18:
        return null;
    }

    public static boolean hasStorage(StorageType r3) {
        List<Storage> r4 = _storages;
        if (r4 == null) goto L19;
        monitor-enter(r4);
        Iterator<Storage> r5 = r4.iterator();     // Catch: Throwable -> L13
    L7:
        if (r5.hasNext() == false) goto L15;
        if (r5.next().getType().equals(r3) == false) goto L7;
        monitor-exit(r4);     // Catch: Throwable -> L13
        return true;
    L15:
        monitor-exit(r4);     // Catch: Throwable -> L13
        return false;
    L13:
        th = move-exception;
        throw th;
    L19:
        return false;
    }

    public static boolean init(Context r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        File r6 = r5.getFilesDir();
        if (r6 != null) goto L8;
        return false;
    L8:
        StorageType r3 = StorageType.PUBLIC;
        addStorageLocation(r3, r6 + "/" + SdkProperties.getLocalStorageFilePrefix() + "public-data.json");
        if (setupStorage(r3) == true) goto L11;
        return false;
    L11:
        StorageType r4 = StorageType.PRIVATE;
        addStorageLocation(r4, r6 + "/" + SdkProperties.getLocalStorageFilePrefix() + "private-data.json");
        if (setupStorage(r4) == true) goto L15;
        return false;
    L15:
        return setupStorage(StorageType.MEMORY);
    }

    public static void initStorage(StorageType r3) {
        if (hasStorage(r3) == false) goto L8;
        Storage r4 = getStorage(r3);
        if (r4 == null) goto L16;
        r4.initStorage();
        return;
    L16:
        return;
    L8:
        Map<StorageType, String> r5 = _storageFileMap;
        if (r5.containsKey(r3) == false) goto L13;
        Storage r6 = new Storage(r5.get(r3), r3);
        r6.initStorage();
        _storages.add(r6);
        return;
    L13:
        if (r3.equals(StorageType.MEMORY) == false) goto L17;
        InMemoryStorage r7 = new InMemoryStorage();
        r7.initStorage();
        _storages.add(r7);
        return;
    }

    public static synchronized void removeStorage(StorageType r3) {
        monitor-enter(StorageManager.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (getStorage(r3) == null) goto L9;
        _storages.remove(getStorage(r3));     // Catch: Throwable -> L7
    L9:
        Map<StorageType, String> r4 = _storageFileMap;     // Catch: Throwable -> L7
        if (r4 == null) goto L12;
        r4.remove(r3);     // Catch: Throwable -> L7
    L12:
        monitor-exit(StorageManager.class);
    }

    private static boolean setupStorage(StorageType r3) {
        if (hasStorage(r3) == true) goto L12;
        initStorage(r3);
        Storage r4 = getStorage(r3);
        if (r4 != null) goto L7;
    L9:
        if (r4 != null) goto L14;
        return false;
    L14:
        return true;
    L7:
        if (r4.storageFileExists() == true) goto L9;
        r4.writeStorage();
        goto L9
    L12:
        return true;
    }
}
