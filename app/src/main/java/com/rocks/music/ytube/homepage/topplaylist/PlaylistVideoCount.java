package com.rocks.music.ytube.homepage.topplaylist;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.RandomKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/rocks/music/ytube/homepage/topplaylist/PlaylistVideoCount;", "", "<init>", "()V", "MIN", "", "MAX_EXCLUSIVE", "of", "playlistId", "", "fallbackKey", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class PlaylistVideoCount {

    @NotNull
    public static final PlaylistVideoCount INSTANCE = null;
    private static final int MAX_EXCLUSIVE = 29;
    private static final int MIN = 15;

    static {
        INSTANCE = new PlaylistVideoCount();
    }

    private PlaylistVideoCount() {
    }

    public static /* synthetic */ int of$default(PlaylistVideoCount r3, String r4, String r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = null;
    L6:
        return r3.of(r4, r5);
    }

    public final int of(@Nullable String r4, @Nullable String r5) {
        String r3 = null;
        if (r4 != null) goto L5;
    L9:
        if (r5 != null) goto L11;
    L15:
        if (r3 != null) goto L17;
        return 15;
    L17:
        r4 = r3;
    L19:
        return RandomKt.a(r4.hashCode()).q(15, 29);
    L11:
        if (r5.length() > 0) goto L14;
        r5 = null;
    L14:
        r3 = r5;
        goto L15
    L5:
        if (r4.length() > 0) goto L8;
        r4 = null;
    L8:
        if (r4 != null) goto L19;
        goto L9
    }
}
