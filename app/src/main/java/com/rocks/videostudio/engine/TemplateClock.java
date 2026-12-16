package com.rocks.videostudio.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003J\u000e\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/rocks/videostudio/engine/TemplateClock;", "", "offsetUs", "", "durationUs", "<init>", "(JJ)V", "clipLocal", "", "Ljava/lang/Boolean;", "seconds", "", "presentationTimeUs", "micros", "Companion", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class TemplateClock {

    @NotNull
    public static final Companion Companion = null;
    private static final long OFFSET_THRESHOLD_US = 500000000000L;
    public static final long RENDERER_OFFSET_US = 1000000000000L;

    @Nullable
    private volatile Boolean clipLocal;
    private final long durationUs;
    private final long offsetUs;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/rocks/videostudio/engine/TemplateClock$Companion;", "", "<init>", "()V", "RENDERER_OFFSET_US", "", "OFFSET_THRESHOLD_US", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public TemplateClock(long r3, long r4) {
        this.offsetUs = r3;
        this.durationUs = r4;
    }

    public final long micros(long r7) {
        if (r7 < OFFSET_THRESHOLD_US) goto L6;
        r7 = r7 - 1000000000000L;
    L6:
        if (this.offsetUs <= 0) goto L17;
        Boolean r3 = this.clipLocal;
        if (r3 == null) goto L11;
        boolean r4 = r3.booleanValue();
    L15:
        if (r4 == false) goto L17;
        r7 = r7 + this.offsetUs;
        goto L17
    L11:
        if ((((long) 100000) + r7) >= this.offsetUs) goto L13;
        r4 = true;
    L14:
        this.clipLocal = Boolean.valueOf(r4);
        goto L15
    L13:
        r4 = false;
    L17:
        long r5 = this.durationUs;
        if (r5 > 0) goto L20;
        return r7;
    L20:
        return Math.floorMod(r7, r5);
    }

    public final float seconds(long r3) {
        return micros(r3) / 1000000.0f;
    }
}
