package com.tiktok.appevents;

/* JADX INFO: loaded from: classes6.dex */
public class ReferrerInfo {
    private String googleInstallReferrer;
    private long gpReferrerClickTs;
    private long gpReferrerInstallTs;

    public ReferrerInfo(String r3, long r4, long r5) {
        this.googleInstallReferrer = r3;
        this.gpReferrerInstallTs = r4;
        this.gpReferrerClickTs = r5;
    }

    public String getGoogleInstallReferrer() {
        return this.googleInstallReferrer;
    }

    public long getGpReferrerClickTs() {
        return this.gpReferrerClickTs;
    }

    public long getGpReferrerInstallTs() {
        return this.gpReferrerInstallTs;
    }

    public void setGoogleInstallReferrer(String r3) {
        this.googleInstallReferrer = r3;
    }

    public void setGpReferrerClickTs(long r3) {
        this.gpReferrerClickTs = r3;
    }

    public void setGpReferrerInstallTs(long r3) {
        this.gpReferrerInstallTs = r3;
    }
}
