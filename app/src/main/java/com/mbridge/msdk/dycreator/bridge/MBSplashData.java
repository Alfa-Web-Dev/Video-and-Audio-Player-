package com.mbridge.msdk.dycreator.bridge;

import com.mbridge.msdk.dycreator.viewdata.base.a;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes5.dex */
public class MBSplashData implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DyOption f53190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f53191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f53192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f53193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f53194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CampaignEx f53195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f53196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f53197h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f53198i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f53199j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f53200k;

    public MBSplashData(DyOption r3) {
        this.f53200k = 0;
        this.f53190a = r3;
        this.f53195f = r3.getCampaignEx();
    }

    public String getAdClickText() {
        return this.f53192c;
    }

    public String getAppInfo() {
        return this.f53191b;
    }

    @Override // com.mbridge.msdk.dycreator.viewdata.base.a
    public CampaignEx getBindData() {
        return this.f53195f;
    }

    public int getClickType() {
        return this.f53200k;
    }

    public String getCountDownText() {
        return this.f53193d;
    }

    public DyOption getDyOption() {
        return this.f53190a;
    }

    @Override // com.mbridge.msdk.dycreator.viewdata.base.a
    public DyOption getEffectData() {
        return this.f53190a;
    }

    public int getLogoImage() {
        return this.f53197h;
    }

    public String getLogoText() {
        return this.f53194e;
    }

    public int getNoticeImage() {
        return this.f53196g;
    }

    public float getxInScreen() {
        return this.f53198i;
    }

    public float getyInScreen() {
        return this.f53199j;
    }

    public void setAdClickText(String r3) {
        this.f53192c = r3;
    }

    public void setAppInfo(String r3) {
        this.f53191b = r3;
    }

    public void setClickType(int r3) {
        this.f53200k = r3;
    }

    public void setCountDownText(String r3) {
        this.f53193d = r3;
    }

    public void setLogoImage(int r3) {
        this.f53197h = r3;
    }

    public void setLogoText(String r3) {
        this.f53194e = r3;
    }

    public void setNoticeImage(int r3) {
        this.f53196g = r3;
    }

    public void setxInScreen(float r3) {
        this.f53198i = r3;
    }

    public void setyInScreen(float r3) {
        this.f53199j = r3;
    }
}
