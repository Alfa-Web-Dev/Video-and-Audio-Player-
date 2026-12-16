package com.unity3d.services.core.webview.bridge;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class WebViewCallback implements Parcelable {
    public static final Parcelable.Creator<WebViewCallback> CREATOR = null;
    private String _callbackId;
    private int _invocationId;
    private boolean _invoked;

    static {
        CREATOR = new AnonymousClass1();
    }

    public WebViewCallback(String r3, int r4) {
        this._callbackId = r3;
        this._invocationId = r4;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 45678;
    }

    public void error(Enum r3, Object... r4) {
        invoke(CallbackStatus.ERROR, r3, r4);
    }

    public String getCallbackId() {
        return this._callbackId;
    }

    public int getInvocationId() {
        return this._invocationId;
    }

    public void invoke(Object... r3) {
        invoke(CallbackStatus.OK, null, r3);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this._callbackId);
        r3.writeByte(this._invoked ? 1 : 0);
        r3.writeInt(this._invocationId);
    }

    private void invoke(CallbackStatus r3, Enum r4, Object... r5) {
        if (this._invoked == true) goto L11;
        String r6 = this._callbackId;
        if (r6 != null) goto L7;
        return;
    L7:
        if (r6.length() == 0) goto L13;
        this._invoked = true;
        ArrayList r7 = new ArrayList();
        r7.addAll(Arrays.asList(r5));
        r7.add(0, this._callbackId);
        return;
    L13:
        return;
    }

    public WebViewCallback(Parcel r3) {
        this._callbackId = r3.readString();
        if (r3.readByte() == 0) goto L5;
        boolean r4 = true;
    L6:
        this._invoked = r4;
        this._invocationId = r3.readInt();
        return;
    L5:
        r4 = false;
        goto L6
    }
}
