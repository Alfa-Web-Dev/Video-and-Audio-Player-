package cz.msebera.android.httpclient.config;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.Args;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class SocketConfig implements Cloneable {
    public static final SocketConfig DEFAULT = null;
    private final int backlogSize;
    private final int rcvBufSize;
    private final int sndBufSize;
    private final boolean soKeepAlive;
    private final int soLinger;
    private final boolean soReuseAddress;
    private final int soTimeout;
    private final boolean tcpNoDelay;

    public static class Builder {
        private int backlogSize;
        private int rcvBufSize;
        private int sndBufSize;
        private boolean soKeepAlive;
        private int soLinger;
        private boolean soReuseAddress;
        private int soTimeout;
        private boolean tcpNoDelay;

        Builder() {
            this.soLinger = -1;
            this.tcpNoDelay = true;
        }

        public SocketConfig build() {
            return new SocketConfig(this.soTimeout, this.soReuseAddress, this.soLinger, this.soKeepAlive, this.tcpNoDelay, this.sndBufSize, this.rcvBufSize, this.backlogSize);
        }

        public Builder setBacklogSize(int r3) {
            this.backlogSize = r3;
            return this;
        }

        public Builder setRcvBufSize(int r3) {
            this.rcvBufSize = r3;
            return this;
        }

        public Builder setSndBufSize(int r3) {
            this.sndBufSize = r3;
            return this;
        }

        public Builder setSoKeepAlive(boolean r3) {
            this.soKeepAlive = r3;
            return this;
        }

        public Builder setSoLinger(int r3) {
            this.soLinger = r3;
            return this;
        }

        public Builder setSoReuseAddress(boolean r3) {
            this.soReuseAddress = r3;
            return this;
        }

        public Builder setSoTimeout(int r3) {
            this.soTimeout = r3;
            return this;
        }

        public Builder setTcpNoDelay(boolean r3) {
            this.tcpNoDelay = r3;
            return this;
        }
    }

    static {
        DEFAULT = new Builder().build();
    }

    SocketConfig(int r3, boolean r4, int r5, boolean r6, boolean r7, int r8, int r9, int r10) {
        this.soTimeout = r3;
        this.soReuseAddress = r4;
        this.soLinger = r5;
        this.soKeepAlive = r6;
        this.tcpNoDelay = r7;
        this.sndBufSize = r8;
        this.rcvBufSize = r9;
        this.backlogSize = r10;
    }

    public static Builder copy(SocketConfig r3) {
        Args.notNull(r3, "Socket config");
        return new Builder().setSoTimeout(r3.getSoTimeout()).setSoReuseAddress(r3.isSoReuseAddress()).setSoLinger(r3.getSoLinger()).setSoKeepAlive(r3.isSoKeepAlive()).setTcpNoDelay(r3.isTcpNoDelay()).setSndBufSize(r3.getSndBufSize()).setRcvBufSize(r3.getRcvBufSize()).setBacklogSize(r3.getBacklogSize());
    }

    public static Builder custom() {
        return new Builder();
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    protected /* bridge */ /* synthetic */ Object m334clone() throws CloneNotSupportedException {
        return clone();
    }

    public int getBacklogSize() {
        return this.backlogSize;
    }

    public int getRcvBufSize() {
        return this.rcvBufSize;
    }

    public int getSndBufSize() {
        return this.sndBufSize;
    }

    public int getSoLinger() {
        return this.soLinger;
    }

    public int getSoTimeout() {
        return this.soTimeout;
    }

    public boolean isSoKeepAlive() {
        return this.soKeepAlive;
    }

    public boolean isSoReuseAddress() {
        return this.soReuseAddress;
    }

    public boolean isTcpNoDelay() {
        return this.tcpNoDelay;
    }

    public String toString() {
        return "[soTimeout=" + this.soTimeout + ", soReuseAddress=" + this.soReuseAddress + ", soLinger=" + this.soLinger + ", soKeepAlive=" + this.soKeepAlive + ", tcpNoDelay=" + this.tcpNoDelay + ", sndBufSize=" + this.sndBufSize + ", rcvBufSize=" + this.rcvBufSize + ", backlogSize=" + this.backlogSize + "]";
    }

    protected SocketConfig clone() throws CloneNotSupportedException {
        return (SocketConfig) super.clone();
    }
}
