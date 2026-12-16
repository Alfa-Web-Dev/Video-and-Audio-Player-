package com.tiktok.appevents;

/* JADX INFO: loaded from: classes6.dex */
public class ErrorData {
    public static final int TT_DDL_CODE_HTTP_ERROR = -2;
    public static final int TT_DDL_CODE_NOT_INIT = -1;
    public static final String TT_DDL_MSG_HTTP_ERROR = "HTTP error";
    public static final String TT_DDL_MSG_NOT_INIT = "SDK not initialized";
    private int code;
    private String msg;

    public ErrorData(int r3, String r4) {
        this.code = r3;
        this.msg = r4;
    }

    public int getCode() {
        return this.code;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setCode(int r3) {
        this.code = r3;
    }

    public void setMsg(String r3) {
        this.msg = r3;
    }
}
