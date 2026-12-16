package com.rocks.videostudio.engine;

import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000f"}, d2 = {"Lcom/rocks/videostudio/engine/Ease;", "", "<init>", "(Ljava/lang/String;I)V", "LINEAR", HlsMediaPlaylist.Interstitial.SNAP_TYPE_IN, HlsMediaPlaylist.Interstitial.SNAP_TYPE_OUT, "INOUT", "OUT_BACK", "OUT_ELASTIC", "STEP", "apply", "", "u", "Companion", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum Ease extends Enum<Ease> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ Ease[] $VALUES = null;

    @NotNull
    public static final Companion Companion = null;
    public static final Ease IN = null;
    public static final Ease INOUT = null;
    public static final Ease LINEAR = null;
    public static final Ease OUT = null;
    public static final Ease OUT_BACK = null;
    public static final Ease OUT_ELASTIC = null;
    public static final Ease STEP = null;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/rocks/videostudio/engine/Ease$Companion;", "", "<init>", "()V", "parse", "Lcom/rocks/videostudio/engine/Ease;", CmcdData.STREAMING_FORMAT_SS, "", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        @NotNull
        public final Ease parse(@Nullable String r3) {
            if (r3 == null) goto L44;
            switch(r3.hashCode()) {
                case -1107504811: goto L38;
                case -1102672091: goto L35;
                case -1056086105: goto L30;
                case 0: goto L27;
                case 3365: goto L22;
                case 110414: goto L17;
                case 3540684: goto L12;
                case 100357129: goto L7;
                default: goto L40;
            };
        L7:
            if (r3.equals("inout") == false) goto L40;
            return Ease.INOUT;
        L12:
            if (r3.equals("step") == false) goto L40;
            return Ease.STEP;
        L17:
            if (r3.equals("out") == false) goto L40;
            return Ease.OUT;
        L22:
            if (r3.equals("in") == false) goto L40;
            return Ease.IN;
        L27:
            if (r3.equals("") == true) goto L44;
        L30:
            if (r3.equals("outElastic") == false) goto L40;
            return Ease.OUT_ELASTIC;
        L35:
            if (r3.equals("linear") == true) goto L44;
        L38:
            if (r3.equals("outBack") == false) goto L40;
            return Ease.OUT_BACK;
        L40:
            return Ease.LINEAR;
        L44:
            return Ease.LINEAR;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r3 = new int[Ease.values().length];
            r3[Ease.LINEAR.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L21:
            r3[Ease.STEP.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L31:
            r3[Ease.IN.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
        L23:
            r3[Ease.OUT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L15
        L25:
            r3[Ease.INOUT.ordinal()] = 5;     // Catch: NoSuchFieldError -> L16
        L19:
            r3[Ease.OUT_BACK.ordinal()] = 6;     // Catch: NoSuchFieldError -> L17
        L27:
            r3[Ease.OUT_ELASTIC.ordinal()] = 7;     // Catch: NoSuchFieldError -> L18
        L10:
            $EnumSwitchMapping$0 = r3;
        }
    }

    private static final /* synthetic */ Ease[] $values() {
        return new Ease[]{LINEAR, IN, OUT, INOUT, OUT_BACK, OUT_ELASTIC, STEP};
    }

    static {
        LINEAR = new Ease("LINEAR", 0);
        IN = new Ease(HlsMediaPlaylist.Interstitial.SNAP_TYPE_IN, 1);
        OUT = new Ease(HlsMediaPlaylist.Interstitial.SNAP_TYPE_OUT, 2);
        INOUT = new Ease("INOUT", 3);
        OUT_BACK = new Ease("OUT_BACK", 4);
        OUT_ELASTIC = new Ease("OUT_ELASTIC", 5);
        STEP = new Ease("STEP", 6);
        Ease[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
        Companion = new Companion(null);
    }

    private Ease(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<Ease> getEntries() {
        return $ENTRIES;
    }

    public static Ease valueOf(String r3) {
        return (Ease) Enum.valueOf(Ease.class, r3);
    }

    public static Ease[] values() {
        return (Ease[]) $VALUES.clone();
    }

    public final float apply(float r7) {
        switch(WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1: goto L26;
            case 2: goto L26;
            case 3: goto L25;
            case 4: goto L23;
            case 5: goto L17;
            case 6: goto L14;
            case 7: goto L7;
            default: goto L5;
        };
    L14:
        double r4 = r7 - 1.0f;
        return ((2.70158f * ((float) Math.pow(r4, 3))) + 1.0f) + (((float) Math.pow(r4, 2)) * 1.70158f);
    L23:
        float r8 = (float) Math.pow(1.0f - r7, 3);
    L22:
        return 1.0f - r8;
    L26:
        return r7;
    L5:
        throw new NoWhenBranchMatchedException();
    L7:
        if (r7 > 0.0f) goto L10;
        return 0.0f;
    L10:
        if (r7 < 1.0f) goto L13;
        return 1.0f;
    L13:
        return (((float) Math.pow(2.0f, (-10.0f) * r7)) * ((float) Math.sin(((r7 * 10.0f) - 0.75f) * 2.0943952f))) + 1.0f;
    L17:
        if (r7 < 0.5f) goto L19;
        r8 = ((float) Math.pow((r7 * (-2.0f)) + 2.0f, 3)) / 2.0f;
        goto L22
    L19:
        return ((4.0f * r7) * r7) * r7;
    L25:
        return (r7 * r7) * r7;
    }
}
