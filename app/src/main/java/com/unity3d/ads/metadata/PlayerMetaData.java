package com.unity3d.ads.metadata;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class PlayerMetaData extends MetaData {
    public static final String KEY_SERVER_ID = "server_id";

    @Deprecated
    public PlayerMetaData(Context r3) {
        super(r3);
        setCategory("player");
    }

    @Deprecated
    public void setServerId(String r3) {
        set(KEY_SERVER_ID, r3);
    }
}
