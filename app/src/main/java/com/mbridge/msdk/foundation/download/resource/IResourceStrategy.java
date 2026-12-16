package com.mbridge.msdk.foundation.download.resource;

import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;

/* JADX INFO: loaded from: classes5.dex */
interface IResourceStrategy {
    String getResourceStrategyName();

    void processResource(MBResourceManager r3, IDatabaseHelper r4, ResourceConfig r5);
}
