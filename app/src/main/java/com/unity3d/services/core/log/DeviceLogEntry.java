package com.unity3d.services.core.log;

/* JADX INFO: loaded from: classes6.dex */
class DeviceLogEntry {
    private DeviceLogLevel _logLevel;
    private String _originalMessage;
    private StackTraceElement _stackTraceElement;

    public DeviceLogEntry(DeviceLogLevel r3, String r4, StackTraceElement r5) {
        this._logLevel = r3;
        this._originalMessage = r4;
        this._stackTraceElement = r5;
    }

    public DeviceLogLevel getLogLevel() {
        return this._logLevel;
    }

    public String getParsedMessage() {
        String r3 = this._originalMessage;
        StackTraceElement r4 = this._stackTraceElement;
        if (r4 == null) goto L5;
        String r5 = r4.getClassName();
        String r6 = this._stackTraceElement.getMethodName();
        int r7 = this._stackTraceElement.getLineNumber();
    L6:
        if (r3 != null) goto L8;
    L10:
        if (r3 != null) goto L13;
        r3 = "";
    L13:
        return r5 + "." + r6 + "()" + (" (line:" + r7 + ")") + r3;
    L8:
        if (r3.isEmpty() == true) goto L10;
        r3 = " :: " + r3;
        goto L10
    L5:
        r5 = "UnknownClass";
        r6 = "unknownMethod";
        r7 = -1;
        goto L6
    }
}
