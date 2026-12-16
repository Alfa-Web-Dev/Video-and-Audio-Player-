package com.mbridge.msdk.mbbid.common;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f54635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f54636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f54637c;

    public c(String r3, String r4) {
        this.f54635a = r3;
        this.f54636b = r4;
    }

    public String getmFloorPrice() {
        return this.f54637c;
    }

    public String getmPlacementId() {
        return this.f54635a;
    }

    public String getmUnitId() {
        return this.f54636b;
    }

    public void setmFloorPrice(String r3) {
        this.f54637c = r3;
    }

    public void setmPlacementId(String r3) {
        this.f54635a = r3;
    }

    public void setmUnitId(String r3) {
        this.f54636b = r3;
    }

    public c(String r3, String r4, String r5) {
        this.f54635a = r3;
        this.f54636b = r4;
        this.f54637c = r5;
    }
}
