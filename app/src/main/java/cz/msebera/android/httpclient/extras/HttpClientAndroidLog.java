package cz.msebera.android.httpclient.extras;

import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class HttpClientAndroidLog {
    private boolean debugEnabled;
    private boolean errorEnabled;
    private boolean infoEnabled;
    private String logTag;
    private boolean traceEnabled;
    private boolean warnEnabled;

    public HttpClientAndroidLog(Object r3) {
        this.logTag = r3.toString();
        this.debugEnabled = false;
        this.errorEnabled = false;
        this.traceEnabled = false;
        this.warnEnabled = false;
        this.infoEnabled = false;
    }

    public void debug(Object r3) {
        if (isDebugEnabled() == false) goto L6;
        Log.d(this.logTag, r3.toString());
        return;
    }

    public void enableDebug(boolean r3) {
        this.debugEnabled = r3;
    }

    public void enableError(boolean r3) {
        this.errorEnabled = r3;
    }

    public void enableInfo(boolean r3) {
        this.infoEnabled = r3;
    }

    public void enableTrace(boolean r3) {
        this.traceEnabled = r3;
    }

    public void enableWarn(boolean r3) {
        this.warnEnabled = r3;
    }

    public void error(Object r3) {
        if (isErrorEnabled() == false) goto L6;
        Log.e(this.logTag, r3.toString());
        return;
    }

    public void info(Object r3) {
        if (isInfoEnabled() == false) goto L6;
        Log.i(this.logTag, r3.toString());
        return;
    }

    public boolean isDebugEnabled() {
        return this.debugEnabled;
    }

    public boolean isErrorEnabled() {
        return this.errorEnabled;
    }

    public boolean isInfoEnabled() {
        return this.infoEnabled;
    }

    public boolean isTraceEnabled() {
        return this.traceEnabled;
    }

    public boolean isWarnEnabled() {
        return this.warnEnabled;
    }

    public void trace(Object r3) {
        if (isTraceEnabled() == false) goto L6;
        Log.i(this.logTag, r3.toString());
        return;
    }

    public void warn(Object r3) {
        if (isWarnEnabled() == false) goto L6;
        Log.w(this.logTag, r3.toString());
        return;
    }

    public void debug(Object r3, Throwable r4) {
        if (isDebugEnabled() == false) goto L6;
        Log.d(this.logTag, r3.toString(), r4);
        return;
    }

    public void error(Object r3, Throwable r4) {
        if (isErrorEnabled() == false) goto L6;
        Log.e(this.logTag, r3.toString(), r4);
        return;
    }

    public void info(Object r3, Throwable r4) {
        if (isInfoEnabled() == false) goto L6;
        Log.i(this.logTag, r3.toString(), r4);
        return;
    }

    public void trace(Object r3, Throwable r4) {
        if (isTraceEnabled() == false) goto L6;
        Log.i(this.logTag, r3.toString(), r4);
        return;
    }

    public void warn(Object r3, Throwable r4) {
        if (isWarnEnabled() == false) goto L6;
        Log.w(this.logTag, r3.toString(), r4);
        return;
    }
}
