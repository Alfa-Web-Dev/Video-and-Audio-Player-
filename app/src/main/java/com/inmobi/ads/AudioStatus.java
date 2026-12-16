package com.inmobi.ads;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/inmobi/ads/AudioStatus;", "", "<init>", "(Ljava/lang/String;I)V", "PLAYING", "PAUSED", "COMPLETED", "Companion", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum AudioStatus extends Enum<AudioStatus> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ AudioStatus[] $VALUES = null;
    public static final AudioStatus COMPLETED = null;

    @NotNull
    public static final Companion Companion = null;
    public static final AudioStatus PAUSED = null;
    public static final AudioStatus PLAYING = null;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0003H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/inmobi/ads/AudioStatus$Companion;", "", "Lcom/inmobi/ads/AudioStatus;", "", "<init>", "()V", "value", TypedValues.TransitionType.S_FROM, "(I)Lcom/inmobi/ads/AudioStatus;", "item", TypedValues.TransitionType.S_TO, "(Lcom/inmobi/ads/AudioStatus;)Ljava/lang/Integer;", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public /* bridge */ /* synthetic */ Object from(Object r3) {
            return from(((Number) r3).intValue());
        }

        public /* bridge */ /* synthetic */ Object to(Object r3) {
            return to((AudioStatus) r3);
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public AudioStatus from(int r3) {
            if (r3 == 0) goto L10;
            if (r3 == 1) goto L8;
            return AudioStatus.COMPLETED;
        L8:
            return AudioStatus.PAUSED;
        L10:
            return AudioStatus.PLAYING;
        }

        @JvmStatic
        @NotNull
        public Integer to(@NotNull AudioStatus r3) {
            Intrinsics.h(r3, "item");
            return Integer.valueOf(r3.ordinal());
        }
    }

    private static final /* synthetic */ AudioStatus[] $values() {
        return new AudioStatus[]{PLAYING, PAUSED, COMPLETED};
    }

    static {
        PLAYING = new AudioStatus("PLAYING", 0);
        PAUSED = new AudioStatus("PAUSED", 1);
        COMPLETED = new AudioStatus("COMPLETED", 2);
        AudioStatus[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
        Companion = new Companion(null);
    }

    private AudioStatus(String r3, int r4) {
        super(r3, r4);
    }

    @JvmStatic
    @NotNull
    public static AudioStatus from(int r3) {
        return Companion.from(r3);
    }

    @NotNull
    public static EnumEntries<AudioStatus> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static int to(@NotNull AudioStatus r3) {
        return Companion.to(r3).intValue();
    }

    public static AudioStatus valueOf(String r3) {
        return (AudioStatus) Enum.valueOf(AudioStatus.class, r3);
    }

    public static AudioStatus[] values() {
        return (AudioStatus[]) $VALUES.clone();
    }
}
