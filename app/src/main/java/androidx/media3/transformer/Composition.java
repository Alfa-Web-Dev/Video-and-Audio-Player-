package androidx.media3.transformer;

import androidx.media3.common.VideoCompositorSettings;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class Composition {
    public static final int HDR_MODE_EXPERIMENTAL_FORCE_INTERPRET_HDR_AS_SDR = 3;
    public static final int HDR_MODE_KEEP_HDR = 0;
    public static final int HDR_MODE_TONE_MAP_HDR_TO_SDR_USING_MEDIACODEC = 1;
    public static final int HDR_MODE_TONE_MAP_HDR_TO_SDR_USING_OPEN_GL = 2;
    public final Effects effects;

    @Deprecated
    public final boolean forceAudioTrack;
    public final int hdrMode;
    public final boolean retainHdrFromUltraHdrImage;
    public final ImmutableList<EditedMediaItemSequence> sequences;
    public final boolean transmuxAudio;
    public final boolean transmuxVideo;
    public final VideoCompositorSettings videoCompositorSettings;

    /* JADX INFO: renamed from: androidx.media3.transformer.Composition$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private Effects effects;
        private boolean forceAudioTrack;
        private int hdrMode;
        private boolean retainHdrFromUltraHdrImage;
        private ImmutableList<EditedMediaItemSequence> sequences;
        private boolean transmuxAudio;
        private boolean transmuxVideo;
        private VideoCompositorSettings videoCompositorSettings;

        /* synthetic */ Builder(Composition r3, AnonymousClass1 r4) {
            this(r3);
        }

        public Composition build() {
            if (this.forceAudioTrack == false) goto L13;
            ImmutableList.Builder r3 = new ImmutableList.Builder();
            int r4 = 0;
        L6:
            if (r4 >= this.sequences.size()) goto L11;
            EditedMediaItemSequence r5 = this.sequences.get(r4);
            ImmutableSet.Builder r6 = new ImmutableSet.Builder();
            r6.k(r5.trackTypes);
            if (r5.trackTypes.contains(1) == true) goto L10;
            r6.i(1);
        L10:
            r3.i(new EditedMediaItemSequence.Builder(r6.n()).addItems(r5.editedMediaItems).setIsLooping(r5.isLooping).build());
            r4 = r4 + 1;
            goto L6
        L11:
            ImmutableList r7 = r3.m();
        L12:
            ImmutableList r8 = r7;
            VideoCompositorSettings r9 = this.videoCompositorSettings;
            Effects r10 = this.effects;
            boolean r11 = this.forceAudioTrack;
            boolean r12 = this.transmuxAudio;
            boolean r13 = this.transmuxVideo;
            int r14 = this.hdrMode;
            if (this.retainHdrFromUltraHdrImage == false) goto L18;
            if (r14 != 0) goto L18;
            boolean r15 = true;
        L20:
            return new Composition(r8, r9, r10, r11, r12, r13, r14, r15, null);
        L18:
            r15 = false;
            goto L20
        L13:
            r7 = this.sequences;
            goto L12
        }

        @CanIgnoreReturnValue
        @Deprecated
        public Builder experimentalSetForceAudioTrack(boolean r3) {
            this.forceAudioTrack = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder experimentalSetRetainHdrFromUltraHdrImage(boolean r3) {
            this.retainHdrFromUltraHdrImage = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setEffects(Effects r3) {
            this.effects = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setHdrMode(int r3) {
            this.hdrMode = r3;
            return this;
        }

        @CanIgnoreReturnValue
        Builder setSequences(List<EditedMediaItemSequence> r3) {
            Preconditions.e(!r3.isEmpty(), "The composition must contain at least one EditedMediaItemSequence.");
            this.sequences = ImmutableList.y(r3);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setTransmuxAudio(boolean r3) {
            this.transmuxAudio = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setTransmuxVideo(boolean r3) {
            this.transmuxVideo = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setVideoCompositorSettings(VideoCompositorSettings r3) {
            this.videoCompositorSettings = r3;
            return this;
        }

        public Builder(EditedMediaItemSequence r3, EditedMediaItemSequence... r4) {
            this(new ImmutableList.Builder().i(r3).j(r4).m());
        }

        public Builder(List<EditedMediaItemSequence> r3) {
            Preconditions.e(!r3.isEmpty(), "The composition must contain at least one EditedMediaItemSequence.");
            this.sequences = ImmutableList.y(r3);
            this.videoCompositorSettings = VideoCompositorSettings.DEFAULT;
            this.effects = Effects.EMPTY;
        }

        private Builder(Composition r3) {
            this.sequences = r3.sequences;
            this.videoCompositorSettings = r3.videoCompositorSettings;
            this.effects = r3.effects;
            this.forceAudioTrack = r3.forceAudioTrack;
            this.transmuxAudio = r3.transmuxAudio;
            this.transmuxVideo = r3.transmuxVideo;
            this.hdrMode = r3.hdrMode;
            this.retainHdrFromUltraHdrImage = r3.retainHdrFromUltraHdrImage;
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface HdrMode {
    }

    /* synthetic */ Composition(List r3, VideoCompositorSettings r4, Effects r5, boolean r6, boolean r7, boolean r8, int r9, boolean r10, AnonymousClass1 r11) {
        this(r3, r4, r5, r6, r7, r8, r9, r10);
    }

    private static boolean hasNonLoopingSequence(List<EditedMediaItemSequence> r3) {
        Iterator<EditedMediaItemSequence> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        if (r4.next().isLooping == true) goto L4;
        return true;
    L9:
        return false;
    }

    Builder buildUpon() {
        return new Builder(this, null);
    }

    boolean hasGaps() {
        int r3 = 0;
    L4:
        if (r3 >= this.sequences.size()) goto L10;
        if (this.sequences.get(r3).hasGaps() == true) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }

    JSONObject toJsonObject() {
        JSONObject r3 = new JSONObject();
        JSONArray r4 = new JSONArray();     // Catch: JSONException -> L7
        int r5 = 0;
    L5:
        if (r5 >= this.sequences.size()) goto L9;
        r4.put(this.sequences.get(r5).toJsonObject());     // Catch: JSONException -> L7
        r5 = r5 + 1;     // Catch: JSONException -> L7
        goto L5
    L9:
        r3.put("sequences", r4);     // Catch: JSONException -> L7
        r3.put("effects", this.effects.toJsonObject());     // Catch: JSONException -> L7
        r3.put("transmuxAudio", this.transmuxAudio);     // Catch: JSONException -> L7
        r3.put("transmuxVideo", this.transmuxVideo);     // Catch: JSONException -> L7
        r3.put("hdrMode", this.hdrMode);     // Catch: JSONException -> L7
        r3.put("retainHdrFromUltraHdrImage", this.retainHdrFromUltraHdrImage);     // Catch: JSONException -> L7
        return r3;
    L7:
        e = move-exception;
        Log.w("Composition", "JSON conversion failed.", e);
        return new JSONObject();
    }

    public String toString() {
        return toJsonObject().toString();
    }

    private Composition(List<EditedMediaItemSequence> r3, VideoCompositorSettings r4, Effects r5, boolean r6, boolean r7, boolean r8, int r9, boolean r10) {
        if (r7 == false) goto L7;
        if (r6 == false) goto L7;
        boolean r11 = false;
    L8:
        Preconditions.e(r11, "Audio transmuxing and audio track forcing are not allowed together.");
        Preconditions.e(hasNonLoopingSequence(r3), "Composition must have at least one non-looping sequence.");
        this.sequences = ImmutableList.y(r3);
        this.videoCompositorSettings = r4;
        this.effects = r5;
        this.transmuxAudio = r7;
        this.transmuxVideo = r8;
        this.forceAudioTrack = r6;
        this.hdrMode = r9;
        this.retainHdrFromUltraHdrImage = r10;
        return;
    L7:
        r11 = true;
        goto L8
    }
}
