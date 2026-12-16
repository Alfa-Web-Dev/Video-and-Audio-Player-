package cz.msebera.android.httpclient.config;

import cz.msebera.android.httpclient.Consts;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.Args;
import java.nio.charset.Charset;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class ConnectionConfig implements Cloneable {
    public static final ConnectionConfig DEFAULT = null;
    private final int bufferSize;
    private final Charset charset;
    private final int fragmentSizeHint;
    private final CodingErrorAction malformedInputAction;
    private final MessageConstraints messageConstraints;
    private final CodingErrorAction unmappableInputAction;

    public static class Builder {
        private int bufferSize;
        private Charset charset;
        private int fragmentSizeHint;
        private CodingErrorAction malformedInputAction;
        private MessageConstraints messageConstraints;
        private CodingErrorAction unmappableInputAction;

        Builder() {
            this.fragmentSizeHint = -1;
        }

        public ConnectionConfig build() {
            Charset r3 = this.charset;
            if (r3 == null) goto L5;
        L9:
            Charset r4 = r3;
            int r5 = this.bufferSize;
            if (r5 <= 0) goto L12;
        L11:
            int r6 = r5;
            int r7 = this.fragmentSizeHint;
            if (r7 < 0) goto L16;
            int r8 = r7;
        L18:
            return new ConnectionConfig(r6, r8, r4, this.malformedInputAction, this.unmappableInputAction, this.messageConstraints);
        L16:
            r8 = r6;
            goto L18
        L12:
            r5 = 8192;
            goto L11
        L5:
            if (this.malformedInputAction == null) goto L7;
        L8:
            r3 = Consts.ASCII;
            goto L9
        L7:
            if (this.unmappableInputAction == null) goto L9;
            goto L8
        }

        public Builder setBufferSize(int r3) {
            this.bufferSize = r3;
            return this;
        }

        public Builder setCharset(Charset r3) {
            this.charset = r3;
            return this;
        }

        public Builder setFragmentSizeHint(int r3) {
            this.fragmentSizeHint = r3;
            return this;
        }

        public Builder setMalformedInputAction(CodingErrorAction r3) {
            this.malformedInputAction = r3;
            if (r3 != null) goto L5;
        L7:
            return this;
        L5:
            if (this.charset != null) goto L7;
            this.charset = Consts.ASCII;
            goto L7
        }

        public Builder setMessageConstraints(MessageConstraints r3) {
            this.messageConstraints = r3;
            return this;
        }

        public Builder setUnmappableInputAction(CodingErrorAction r3) {
            this.unmappableInputAction = r3;
            if (r3 != null) goto L5;
        L7:
            return this;
        L5:
            if (this.charset != null) goto L7;
            this.charset = Consts.ASCII;
            goto L7
        }
    }

    static {
        DEFAULT = new Builder().build();
    }

    ConnectionConfig(int r3, int r4, Charset r5, CodingErrorAction r6, CodingErrorAction r7, MessageConstraints r8) {
        this.bufferSize = r3;
        this.fragmentSizeHint = r4;
        this.charset = r5;
        this.malformedInputAction = r6;
        this.unmappableInputAction = r7;
        this.messageConstraints = r8;
    }

    public static Builder copy(ConnectionConfig r3) {
        Args.notNull(r3, "Connection config");
        return new Builder().setBufferSize(r3.getBufferSize()).setCharset(r3.getCharset()).setFragmentSizeHint(r3.getFragmentSizeHint()).setMalformedInputAction(r3.getMalformedInputAction()).setUnmappableInputAction(r3.getUnmappableInputAction()).setMessageConstraints(r3.getMessageConstraints());
    }

    public static Builder custom() {
        return new Builder();
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    protected /* bridge */ /* synthetic */ Object m332clone() throws CloneNotSupportedException {
        return clone();
    }

    public int getBufferSize() {
        return this.bufferSize;
    }

    public Charset getCharset() {
        return this.charset;
    }

    public int getFragmentSizeHint() {
        return this.fragmentSizeHint;
    }

    public CodingErrorAction getMalformedInputAction() {
        return this.malformedInputAction;
    }

    public MessageConstraints getMessageConstraints() {
        return this.messageConstraints;
    }

    public CodingErrorAction getUnmappableInputAction() {
        return this.unmappableInputAction;
    }

    public String toString() {
        return "[bufferSize=" + this.bufferSize + ", fragmentSizeHint=" + this.fragmentSizeHint + ", charset=" + this.charset + ", malformedInputAction=" + this.malformedInputAction + ", unmappableInputAction=" + this.unmappableInputAction + ", messageConstraints=" + this.messageConstraints + "]";
    }

    protected ConnectionConfig clone() throws CloneNotSupportedException {
        return (ConnectionConfig) super.clone();
    }
}
