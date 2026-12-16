package com.tiktok.appevents.edp;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes6.dex */
public class Sensig {
    public String regexList;
    public int version;

    public Sensig(int r3, String r4) {
        this.version = r3;
        this.regexList = r4;
        if (TextUtils.isEmpty(r4) == false) goto L6;
        this.regexList = EDPConfig.DEFAULT_SENSIG_FILTERING_REGEX_LIST;
        return;
    }

    public String getRegexList() {
        return this.regexList;
    }

    public int getVersion() {
        return this.version;
    }

    public void setRegexList(String r3) {
        this.regexList = r3;
    }

    public void setVersion(int r3) {
        this.version = r3;
    }
}
