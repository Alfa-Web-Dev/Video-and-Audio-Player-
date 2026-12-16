package org.apache.http.impl.conn.tsccm;

import org.apache.http.annotation.NotThreadSafe;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class WaitingThreadAborter {
    private boolean aborted;
    private WaitingThread waitingThread;

    public WaitingThreadAborter() {
    }

    public void abort() {
        this.aborted = true;
        WaitingThread r3 = this.waitingThread;
        if (r3 == null) goto L6;
        r3.interrupt();
        return;
    }

    public void setWaitingThread(WaitingThread r3) {
        this.waitingThread = r3;
        if (this.aborted == false) goto L6;
        r3.interrupt();
        return;
    }
}
