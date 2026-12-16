package com.tiktok.appevents;

import android.content.Context;
import com.facebook.appevents.UserDataStore;
import com.tiktok.util.DecryptUtil;
import com.tiktok.util.JSON;
import com.tiktok.util.TTUtil;
import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class TTUserInfo implements Cloneable, Serializable {
    static final String TAG = "TTUserInfo";
    public static final TTUserInfo sharedInstance = null;
    String anonymousId;
    String email;
    String externalId;
    String externalUserName;
    transient boolean isIdentified;
    String phoneNumber;

    static {
        sharedInstance = new TTUserInfo();
    }

    public TTUserInfo() {
        this.isIdentified = false;
    }

    public static void reset(Context r3, boolean r4) {
        TTUserInfo r5 = sharedInstance;
        r5.anonymousId = TTUtil.getOrGenAnoId(r3, r4);
        r5.externalId = null;
        r5.externalUserName = null;
        r5.phoneNumber = null;
        r5.email = null;
        r5.isIdentified = false;
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m270clone() throws CloneNotSupportedException {
        return clone();
    }

    public boolean isIdentified() {
        return this.isIdentified;
    }

    public void setEmail(String r3) {
        if (DecryptUtil.isSHA256(r3) == false) goto L6;
        this.email = r3;
        return;
    L6:
        this.email = DecryptUtil.toSha256(r3);
    }

    public void setExternalId(String r3) {
        if (DecryptUtil.isSHA256(r3) == false) goto L6;
        this.externalId = r3;
        return;
    L6:
        this.externalId = DecryptUtil.toSha256(r3);
    }

    public void setExternalUserName(String r3) {
        if (DecryptUtil.isSHA256(r3) == false) goto L6;
        this.externalUserName = r3;
        return;
    L6:
        this.externalUserName = DecryptUtil.toSha256(r3);
    }

    public void setIdentified() {
        this.isIdentified = true;
    }

    public void setPhoneNumber(String r3) {
        if (DecryptUtil.isSHA256(r3) == false) goto L6;
        this.phoneNumber = r3;
        return;
    L6:
        this.phoneNumber = DecryptUtil.toSha256(r3);
    }

    public JSONObject toJsonObject() {
        JSONObject r3 = JSON.build();
        String r4 = this.externalId;     // Catch: Throwable -> L6
        if (r4 == null) goto L8;
        JSON.putObject(r3, UserDataStore.EXTERNAL_ID, r4);     // Catch: Throwable -> L6
    L8:
        String r5 = this.externalUserName;     // Catch: Throwable -> L6
        if (r5 == null) goto L11;
        JSON.putObject(r3, "external_username", r5);     // Catch: Throwable -> L6
    L11:
        String r6 = this.phoneNumber;     // Catch: Throwable -> L6
        if (r6 == null) goto L14;
        JSON.putObject(r3, "phone_number", r6);     // Catch: Throwable -> L6
    L14:
        String r7 = this.email;     // Catch: Throwable -> L6
        if (r7 == null) goto L17;
        JSON.putObject(r3, "email", r7);     // Catch: Throwable -> L6
    L17:
        return r3;
    L6:
        th = move-exception;
        TTCrashHandler.handleCrash(TAG, th, 2);
        return r3;
    }

    public TTUserInfo clone() {
        return (TTUserInfo) super.clone();
    L5:
        return new TTUserInfo();
    }
}
