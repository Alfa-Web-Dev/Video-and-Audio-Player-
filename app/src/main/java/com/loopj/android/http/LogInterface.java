package com.loopj.android.http;

/* JADX INFO: loaded from: classes5.dex */
public interface LogInterface {
    public static final int DEBUG = 3;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static final int VERBOSE = 2;
    public static final int WARN = 5;
    public static final int WTF = 8;

    void d(String r3, String r4);

    void d(String r3, String r4, Throwable r5);

    void e(String r3, String r4);

    void e(String r3, String r4, Throwable r5);

    int getLoggingLevel();

    void i(String r3, String r4);

    void i(String r3, String r4, Throwable r5);

    boolean isLoggingEnabled();

    void setLoggingEnabled(boolean r3);

    void setLoggingLevel(int r3);

    boolean shouldLog(int r3);

    void v(String r3, String r4);

    void v(String r3, String r4, Throwable r5);

    void w(String r3, String r4);

    void w(String r3, String r4, Throwable r5);

    void wtf(String r3, String r4);

    void wtf(String r3, String r4, Throwable r5);
}
