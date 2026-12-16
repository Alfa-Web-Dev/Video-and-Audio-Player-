package cz.msebera.android.httpclient.config;

import cz.msebera.android.httpclient.util.Args;

/* JADX INFO: loaded from: classes6.dex */
public class MessageConstraints implements Cloneable {
    public static final MessageConstraints DEFAULT = null;
    private final int maxHeaderCount;
    private final int maxLineLength;

    public static class Builder {
        private int maxHeaderCount;
        private int maxLineLength;

        Builder() {
            this.maxLineLength = -1;
            this.maxHeaderCount = -1;
        }

        public MessageConstraints build() {
            return new MessageConstraints(this.maxLineLength, this.maxHeaderCount);
        }

        public Builder setMaxHeaderCount(int r3) {
            this.maxHeaderCount = r3;
            return this;
        }

        public Builder setMaxLineLength(int r3) {
            this.maxLineLength = r3;
            return this;
        }
    }

    static {
        DEFAULT = new Builder().build();
    }

    MessageConstraints(int r3, int r4) {
        this.maxLineLength = r3;
        this.maxHeaderCount = r4;
    }

    public static Builder copy(MessageConstraints r3) {
        Args.notNull(r3, "Message constraints");
        return new Builder().setMaxHeaderCount(r3.getMaxHeaderCount()).setMaxLineLength(r3.getMaxLineLength());
    }

    public static Builder custom() {
        return new Builder();
    }

    public static MessageConstraints lineLen(int r3) {
        return new MessageConstraints(Args.notNegative(r3, "Max line length"), -1);
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    protected /* bridge */ /* synthetic */ Object m333clone() throws CloneNotSupportedException {
        return clone();
    }

    public int getMaxHeaderCount() {
        return this.maxHeaderCount;
    }

    public int getMaxLineLength() {
        return this.maxLineLength;
    }

    public String toString() {
        return "[maxLineLength=" + this.maxLineLength + ", maxHeaderCount=" + this.maxHeaderCount + "]";
    }

    protected MessageConstraints clone() throws CloneNotSupportedException {
        return (MessageConstraints) super.clone();
    }
}
