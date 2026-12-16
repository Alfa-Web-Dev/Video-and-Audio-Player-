package com.unity3d.ads.metadata;

import android.content.Context;
import com.unity3d.services.core.device.StorageManager;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class MediationMetaData extends MetaData {
    public static final String KEY_MISSED_IMPRESSION_ORDINAL = "missedImpressionOrdinal";
    public static final String KEY_NAME = "name";
    public static final String KEY_ORDINAL = "ordinal";
    public static final String KEY_VERSION = "version";

    @Deprecated
    public MediationMetaData(Context r3) {
        super(r3);
        setCategory("mediation");
    }

    @Override // com.unity3d.ads.metadata.MetaData
    public StorageManager.StorageType getStorageType() {
        return StorageManager.StorageType.MEMORY;
    }

    public void setMissedImpressionOrdinal(int r3) {
        set(KEY_MISSED_IMPRESSION_ORDINAL, Integer.valueOf(r3));
    }

    @Deprecated
    public void setName(String r3) {
        set("name", r3);
    }

    public void setOrdinal(int r3) {
        set(KEY_ORDINAL, Integer.valueOf(r3));
    }

    @Deprecated
    public void setVersion(String r3) {
        set("version", r3);
    }
}
