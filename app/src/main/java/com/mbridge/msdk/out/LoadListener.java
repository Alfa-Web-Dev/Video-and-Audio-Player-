package com.mbridge.msdk.out;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class LoadListener implements Serializable {
    private static final long serialVersionUID = 1;

    public LoadListener() {
    }

    public abstract void onLoadFaild(String r3);

    public abstract void onLoadSucceed();
}
