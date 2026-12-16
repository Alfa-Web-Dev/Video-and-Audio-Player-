package com.mbridge.msdk.foundation.controller.authoritycontroller;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f53443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f53444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f53445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f53446d;

    public a() {
    }

    protected void a(int r3) {
        this.f53443a = r3;
        this.f53444b = r3;
        this.f53445c = r3;
    }

    public void authDeviceIdStatus(int r3) {
        this.f53444b = r3;
    }

    public void authGenDataStatus(int r3) {
        this.f53443a = r3;
    }

    public void authOtherDataStatus(int r3) {
        this.f53446d = r3;
    }

    public void authSerialIdStatus(int r3) {
        this.f53445c = r3;
    }

    public int getAuthDeviceIdStatus() {
        return this.f53444b;
    }

    public int getAuthGenDataStatus() {
        return this.f53443a;
    }

    public int getAuthSerialIdStatus() {
        return this.f53445c;
    }

    public int getOtherDataStatus() {
        return this.f53446d;
    }

    public int getStatusByKey(String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L33;
        r4.getClass();
        byte r3 = -1;
        switch(r4.hashCode()) {
            case -1262204598: goto L20;
            case -663505496: goto L16;
            case 1026848797: goto L12;
            case 1564683028: goto L8;
            default: goto L23;
        };
    L23:
        switch(r3) {
            case 0: goto L32;
            case 1: goto L30;
            case 2: goto L28;
            case 3: goto L26;
            default: goto L33;
        };
    L26:
        return this.f53446d;
    L28:
        return this.f53443a;
    L30:
        return this.f53444b;
    L32:
        return this.f53445c;
    L8:
        if (r4.equals(MBridgeConstans.AUTHORITY_OTHER) == false) goto L23;
        r3 = 3;
        goto L23
    L12:
        if (r4.equals(MBridgeConstans.AUTHORITY_GENERAL_DATA) == false) goto L23;
        r3 = 2;
        goto L23
    L16:
        if (r4.equals(MBridgeConstans.AUTHORITY_DEVICE_ID) == false) goto L23;
        r3 = 1;
        goto L23
    L20:
        if (r4.equals(MBridgeConstans.AUTHORITY_SERIAL_ID) == false) goto L23;
        r3 = 0;
    L33:
        return 1;
    }
}
