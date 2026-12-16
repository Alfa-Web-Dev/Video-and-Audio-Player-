package com.mbridge.msdk.playercommon.exoplayer2.text.webvtt;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;

/* JADX INFO: loaded from: classes5.dex */
public final class WebvttCue extends Cue {
    public final long endTime;
    public final long startTime;

    /* JADX INFO: renamed from: com.mbridge.msdk.playercommon.exoplayer2.text.webvtt.WebvttCue$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$android$text$Layout$Alignment = null;

        static {
            int[] r3 = new int[Layout.Alignment.values().length];
            $SwitchMap$android$text$Layout$Alignment = r3;
            r3[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            $SwitchMap$android$text$Layout$Alignment[Layout.Alignment.ALIGN_CENTER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$android$text$Layout$Alignment[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public static class Builder {
        private static final String TAG = "WebvttCueBuilder";
        private long endTime;
        private float line;
        private int lineAnchor;
        private int lineType;
        private float position;
        private int positionAnchor;
        private long startTime;
        private SpannableStringBuilder text;
        private Layout.Alignment textAlignment;
        private float width;

        public Builder() {
            reset();
        }

        private Builder derivePositionAnchorFromAlignment() {
            Layout.Alignment r3 = this.textAlignment;
            if (r3 != null) goto L6;
            this.positionAnchor = Integer.MIN_VALUE;
            return this;
        L6:
            int r4 = AnonymousClass1.$SwitchMap$android$text$Layout$Alignment[r3.ordinal()];
            if (r4 != 1) goto L9;
            this.positionAnchor = 0;
            return this;
        L9:
            if (r4 != 2) goto L11;
            this.positionAnchor = 1;
            return this;
        L11:
            if (r4 == 3) goto L14;
            Log.w(TAG, "Unrecognized alignment: " + this.textAlignment);
            this.positionAnchor = 0;
            return this;
        L14:
            this.positionAnchor = 2;
            return this;
        }

        public WebvttCue build() {
            if (this.position == Float.MIN_VALUE) goto L8;
            if (this.positionAnchor != Integer.MIN_VALUE) goto L8;
            derivePositionAnchorFromAlignment();
        L8:
            return new WebvttCue(this.startTime, this.endTime, this.text, this.textAlignment, this.line, this.lineType, this.lineAnchor, this.position, this.positionAnchor, this.width);
        }

        public void reset() {
            this.startTime = 0;
            this.endTime = 0;
            this.text = null;
            this.textAlignment = null;
            this.line = Float.MIN_VALUE;
            this.lineType = Integer.MIN_VALUE;
            this.lineAnchor = Integer.MIN_VALUE;
            this.position = Float.MIN_VALUE;
            this.positionAnchor = Integer.MIN_VALUE;
            this.width = Float.MIN_VALUE;
        }

        public Builder setEndTime(long r3) {
            this.endTime = r3;
            return this;
        }

        public Builder setLine(float r3) {
            this.line = r3;
            return this;
        }

        public Builder setLineAnchor(int r3) {
            this.lineAnchor = r3;
            return this;
        }

        public Builder setLineType(int r3) {
            this.lineType = r3;
            return this;
        }

        public Builder setPosition(float r3) {
            this.position = r3;
            return this;
        }

        public Builder setPositionAnchor(int r3) {
            this.positionAnchor = r3;
            return this;
        }

        public Builder setStartTime(long r3) {
            this.startTime = r3;
            return this;
        }

        public Builder setText(SpannableStringBuilder r3) {
            this.text = r3;
            return this;
        }

        public Builder setTextAlignment(Layout.Alignment r3) {
            this.textAlignment = r3;
            return this;
        }

        public Builder setWidth(float r3) {
            this.width = r3;
            return this;
        }
    }

    public WebvttCue(CharSequence r7) {
        this(0, 0, r7);
    }

    public boolean isNormalCue() {
        if (this.line == Float.MIN_VALUE) goto L5;
        return false;
    L5:
        if (this.position != Float.MIN_VALUE) goto L10;
        return true;
    L10:
        return false;
    }

    public WebvttCue(long r14, long r16, CharSequence r18) {
        this(r14, r16, r18, null, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE);
    }

    public WebvttCue(long r10, long r12, CharSequence r14, Layout.Alignment r15, float r16, int r17, int r18, float r19, int r20, float r21) {
        super(r14, r15, r16, r17, r18, r19, r20, r21);
        this.startTime = r10;
        this.endTime = r12;
    }
}
