package tv.danmaku.ijk.media.player;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes8.dex */
public final class IjkTimedText {
    private Rect mTextBounds;
    private String mTextChars;

    public IjkTimedText(Rect r3, String r4) {
        this.mTextBounds = r3;
        this.mTextChars = r4;
    }

    public Rect getBounds() {
        return this.mTextBounds;
    }

    public String getText() {
        return this.mTextChars;
    }
}
