package androidx.media3.common;

import android.os.Bundle;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.media3.common.text.Cue;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public interface Player {

    @Deprecated
    public static final int COMMAND_ADJUST_DEVICE_VOLUME = 26;
    public static final int COMMAND_ADJUST_DEVICE_VOLUME_WITH_FLAGS = 34;
    public static final int COMMAND_CHANGE_MEDIA_ITEMS = 20;
    public static final int COMMAND_GET_AUDIO_ATTRIBUTES = 21;
    public static final int COMMAND_GET_CURRENT_MEDIA_ITEM = 16;
    public static final int COMMAND_GET_DEVICE_VOLUME = 23;

    @Deprecated
    public static final int COMMAND_GET_MEDIA_ITEMS_METADATA = 18;
    public static final int COMMAND_GET_METADATA = 18;
    public static final int COMMAND_GET_TEXT = 28;
    public static final int COMMAND_GET_TIMELINE = 17;
    public static final int COMMAND_GET_TRACKS = 30;
    public static final int COMMAND_GET_VOLUME = 22;
    public static final int COMMAND_INVALID = -1;
    public static final int COMMAND_PLAY_PAUSE = 1;
    public static final int COMMAND_PREPARE = 2;
    public static final int COMMAND_RELEASE = 32;
    public static final int COMMAND_SEEK_BACK = 11;
    public static final int COMMAND_SEEK_FORWARD = 12;
    public static final int COMMAND_SEEK_IN_CURRENT_MEDIA_ITEM = 5;

    @UnstableApi
    @Deprecated
    public static final int COMMAND_SEEK_IN_CURRENT_WINDOW = 5;
    public static final int COMMAND_SEEK_TO_DEFAULT_POSITION = 4;
    public static final int COMMAND_SEEK_TO_MEDIA_ITEM = 10;
    public static final int COMMAND_SEEK_TO_NEXT = 9;
    public static final int COMMAND_SEEK_TO_NEXT_MEDIA_ITEM = 8;

    @UnstableApi
    @Deprecated
    public static final int COMMAND_SEEK_TO_NEXT_WINDOW = 8;
    public static final int COMMAND_SEEK_TO_PREVIOUS = 7;
    public static final int COMMAND_SEEK_TO_PREVIOUS_MEDIA_ITEM = 6;

    @UnstableApi
    @Deprecated
    public static final int COMMAND_SEEK_TO_PREVIOUS_WINDOW = 6;

    @UnstableApi
    @Deprecated
    public static final int COMMAND_SEEK_TO_WINDOW = 10;
    public static final int COMMAND_SET_AUDIO_ATTRIBUTES = 35;

    @Deprecated
    public static final int COMMAND_SET_DEVICE_VOLUME = 25;
    public static final int COMMAND_SET_DEVICE_VOLUME_WITH_FLAGS = 33;
    public static final int COMMAND_SET_MEDIA_ITEM = 31;

    @Deprecated
    public static final int COMMAND_SET_MEDIA_ITEMS_METADATA = 19;
    public static final int COMMAND_SET_PLAYLIST_METADATA = 19;
    public static final int COMMAND_SET_REPEAT_MODE = 15;
    public static final int COMMAND_SET_SHUFFLE_MODE = 14;
    public static final int COMMAND_SET_SPEED_AND_PITCH = 13;
    public static final int COMMAND_SET_TRACK_SELECTION_PARAMETERS = 29;
    public static final int COMMAND_SET_VIDEO_SURFACE = 27;
    public static final int COMMAND_SET_VOLUME = 24;
    public static final int COMMAND_STOP = 3;
    public static final int DISCONTINUITY_REASON_AUTO_TRANSITION = 0;
    public static final int DISCONTINUITY_REASON_INTERNAL = 5;
    public static final int DISCONTINUITY_REASON_REMOVE = 4;
    public static final int DISCONTINUITY_REASON_SEEK = 1;
    public static final int DISCONTINUITY_REASON_SEEK_ADJUSTMENT = 2;
    public static final int DISCONTINUITY_REASON_SILENCE_SKIP = 6;
    public static final int DISCONTINUITY_REASON_SKIP = 3;
    public static final int EVENT_AUDIO_ATTRIBUTES_CHANGED = 20;
    public static final int EVENT_AUDIO_SESSION_ID = 21;
    public static final int EVENT_AVAILABLE_COMMANDS_CHANGED = 13;
    public static final int EVENT_CUES = 27;
    public static final int EVENT_DEVICE_INFO_CHANGED = 29;
    public static final int EVENT_DEVICE_VOLUME_CHANGED = 30;
    public static final int EVENT_IS_LOADING_CHANGED = 3;
    public static final int EVENT_IS_PLAYING_CHANGED = 7;
    public static final int EVENT_MAX_SEEK_TO_PREVIOUS_POSITION_CHANGED = 18;
    public static final int EVENT_MEDIA_ITEM_TRANSITION = 1;
    public static final int EVENT_MEDIA_METADATA_CHANGED = 14;
    public static final int EVENT_METADATA = 28;
    public static final int EVENT_PLAYBACK_PARAMETERS_CHANGED = 12;
    public static final int EVENT_PLAYBACK_STATE_CHANGED = 4;
    public static final int EVENT_PLAYBACK_SUPPRESSION_REASON_CHANGED = 6;
    public static final int EVENT_PLAYER_ERROR = 10;
    public static final int EVENT_PLAYLIST_METADATA_CHANGED = 15;
    public static final int EVENT_PLAY_WHEN_READY_CHANGED = 5;
    public static final int EVENT_POSITION_DISCONTINUITY = 11;
    public static final int EVENT_RENDERED_FIRST_FRAME = 26;
    public static final int EVENT_REPEAT_MODE_CHANGED = 8;
    public static final int EVENT_SEEK_BACK_INCREMENT_CHANGED = 16;
    public static final int EVENT_SEEK_FORWARD_INCREMENT_CHANGED = 17;
    public static final int EVENT_SHUFFLE_MODE_ENABLED_CHANGED = 9;
    public static final int EVENT_SKIP_SILENCE_ENABLED_CHANGED = 23;
    public static final int EVENT_SURFACE_SIZE_CHANGED = 24;
    public static final int EVENT_TIMELINE_CHANGED = 0;
    public static final int EVENT_TRACKS_CHANGED = 2;
    public static final int EVENT_TRACK_SELECTION_PARAMETERS_CHANGED = 19;
    public static final int EVENT_VIDEO_SIZE_CHANGED = 25;
    public static final int EVENT_VOLUME_CHANGED = 22;
    public static final int MEDIA_ITEM_TRANSITION_REASON_AUTO = 1;
    public static final int MEDIA_ITEM_TRANSITION_REASON_PLAYLIST_CHANGED = 3;
    public static final int MEDIA_ITEM_TRANSITION_REASON_REPEAT = 0;
    public static final int MEDIA_ITEM_TRANSITION_REASON_SEEK = 2;
    public static final int PLAYBACK_SUPPRESSION_REASON_NONE = 0;
    public static final int PLAYBACK_SUPPRESSION_REASON_SCRUBBING = 4;
    public static final int PLAYBACK_SUPPRESSION_REASON_TRANSIENT_AUDIO_FOCUS_LOSS = 1;
    public static final int PLAYBACK_SUPPRESSION_REASON_UNSUITABLE_AUDIO_OUTPUT = 3;

    @Deprecated
    public static final int PLAYBACK_SUPPRESSION_REASON_UNSUITABLE_AUDIO_ROUTE = 2;
    public static final int PLAY_WHEN_READY_CHANGE_REASON_AUDIO_BECOMING_NOISY = 3;
    public static final int PLAY_WHEN_READY_CHANGE_REASON_AUDIO_FOCUS_LOSS = 2;
    public static final int PLAY_WHEN_READY_CHANGE_REASON_END_OF_MEDIA_ITEM = 5;
    public static final int PLAY_WHEN_READY_CHANGE_REASON_REMOTE = 4;
    public static final int PLAY_WHEN_READY_CHANGE_REASON_SUPPRESSED_TOO_LONG = 6;
    public static final int PLAY_WHEN_READY_CHANGE_REASON_USER_REQUEST = 1;
    public static final int REPEAT_MODE_ALL = 2;
    public static final int REPEAT_MODE_OFF = 0;
    public static final int REPEAT_MODE_ONE = 1;
    public static final int STATE_BUFFERING = 2;
    public static final int STATE_ENDED = 4;
    public static final int STATE_IDLE = 1;
    public static final int STATE_READY = 3;
    public static final int TIMELINE_CHANGE_REASON_PLAYLIST_CHANGED = 0;
    public static final int TIMELINE_CHANGE_REASON_SOURCE_UPDATE = 1;

    /* JADX INFO: renamed from: androidx.media3.common.Player$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Command {
    }

    public static final class Commands {
        public static final Commands EMPTY = null;
        private static final String FIELD_COMMANDS = null;
        private final FlagSet flags;

        @UnstableApi
        public static final class Builder {
            private static final int[] SUPPORTED_COMMANDS = null;
            private final FlagSet.Builder flagsBuilder;

            static {
                SUPPORTED_COMMANDS = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 33, 26, 34, 35, 27, 28, 29, 30, 32};
            }

            /* synthetic */ Builder(Commands r3, AnonymousClass1 r4) {
                this(r3);
            }

            @CanIgnoreReturnValue
            public Builder add(int r3) {
                this.flagsBuilder.add(r3);
                return this;
            }

            @CanIgnoreReturnValue
            public Builder addAll(int... r3) {
                this.flagsBuilder.addAll(r3);
                return this;
            }

            @CanIgnoreReturnValue
            public Builder addAllCommands() {
                this.flagsBuilder.addAll(SUPPORTED_COMMANDS);
                return this;
            }

            @CanIgnoreReturnValue
            public Builder addIf(int r3, boolean r4) {
                this.flagsBuilder.addIf(r3, r4);
                return this;
            }

            public Commands build() {
                return new Commands(this.flagsBuilder.build(), null);
            }

            @CanIgnoreReturnValue
            public Builder remove(int r3) {
                this.flagsBuilder.remove(r3);
                return this;
            }

            @CanIgnoreReturnValue
            public Builder removeAll(int... r3) {
                this.flagsBuilder.removeAll(r3);
                return this;
            }

            @CanIgnoreReturnValue
            public Builder removeIf(int r3, boolean r4) {
                this.flagsBuilder.removeIf(r3, r4);
                return this;
            }

            public Builder() {
                this.flagsBuilder = new FlagSet.Builder();
            }

            @CanIgnoreReturnValue
            public Builder addAll(Commands r3) {
                this.flagsBuilder.addAll(Commands.access$000(r3));
                return this;
            }

            private Builder(Commands r3) {
                FlagSet.Builder r4 = new FlagSet.Builder();
                this.flagsBuilder = r4;
                r4.addAll(Commands.access$000(r3));
            }
        }

        static {
            EMPTY = new Builder().build();
            FIELD_COMMANDS = Util.intToStringMaxRadix(0);
        }

        /* synthetic */ Commands(FlagSet r3, AnonymousClass1 r4) {
            this(r3);
        }

        static /* synthetic */ FlagSet access$000(Commands r3) {
            return r3.flags;
        }

        @UnstableApi
        public static Commands fromBundle(Bundle r3) {
            ArrayList<Integer> r4 = r3.getIntegerArrayList(FIELD_COMMANDS);
            if (r4 == null) goto L5;
            Builder r5 = new Builder();
            int r6 = 0;
        L8:
            if (r6 >= r4.size()) goto L11;
            r5.add(r4.get(r6).intValue());
            r6 = r6 + 1;
            goto L8
        L11:
            return r5.build();
        L5:
            return EMPTY;
        }

        @UnstableApi
        public Builder buildUpon() {
            return new Builder(this, null);
        }

        public boolean contains(int r3) {
            return this.flags.contains(r3);
        }

        public boolean containsAny(int... r3) {
            return this.flags.containsAny(r3);
        }

        public boolean equals(@Nullable Object r3) {
            if (this != r3) goto L6;
            return true;
        L6:
            if ((r3 instanceof Commands) == true) goto L10;
            return false;
        L10:
            return this.flags.equals(((Commands) r3).flags);
        }

        public int get(int r3) {
            return this.flags.get(r3);
        }

        public int hashCode() {
            return this.flags.hashCode();
        }

        public int size() {
            return this.flags.size();
        }

        @UnstableApi
        public Bundle toBundle() {
            Bundle r3 = new Bundle();
            ArrayList<Integer> r4 = new ArrayList();
            int r5 = 0;
        L4:
            if (r5 >= this.flags.size()) goto L6;
            r4.add(Integer.valueOf(this.flags.get(r5)));
            r5 = r5 + 1;
            goto L4
        L6:
            r3.putIntegerArrayList(FIELD_COMMANDS, r4);
            return r3;
        }

        private Commands(FlagSet r3) {
            this.flags = r3;
        }
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface DiscontinuityReason {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Event {
    }

    public static final class Events {
        private final FlagSet flags;

        @UnstableApi
        public Events(FlagSet r3) {
            this.flags = r3;
        }

        public boolean contains(int r3) {
            return this.flags.contains(r3);
        }

        public boolean containsAny(int... r3) {
            return this.flags.containsAny(r3);
        }

        public boolean equals(@Nullable Object r3) {
            if (this != r3) goto L6;
            return true;
        L6:
            if ((r3 instanceof Events) == true) goto L10;
            return false;
        L10:
            return this.flags.equals(((Events) r3).flags);
        }

        public int get(int r3) {
            return this.flags.get(r3);
        }

        public int hashCode() {
            return this.flags.hashCode();
        }

        public int size() {
            return this.flags.size();
        }

        public boolean containsAny(Events r3) {
            return this.flags.containsAny(r3.flags);
        }
    }

    public interface Listener {
        default void onAudioAttributesChanged(AudioAttributes r3) {
        }

        @UnstableApi
        default void onAudioSessionIdChanged(int r3) {
        }

        default void onAvailableCommandsChanged(Commands r3) {
        }

        default void onCues(CueGroup r3) {
        }

        default void onDeviceInfoChanged(DeviceInfo r3) {
        }

        default void onDeviceVolumeChanged(int r3, boolean r4) {
        }

        default void onEvents(Player r3, Events r4) {
        }

        default void onIsLoadingChanged(boolean r3) {
        }

        default void onIsPlayingChanged(boolean r3) {
        }

        @UnstableApi
        @Deprecated
        default void onLoadingChanged(boolean r3) {
        }

        default void onMaxSeekToPreviousPositionChanged(long r3) {
        }

        default void onMediaItemTransition(@Nullable MediaItem r3, int r4) {
        }

        default void onMediaMetadataChanged(MediaMetadata r3) {
        }

        @UnstableApi
        default void onMetadata(Metadata r3) {
        }

        default void onPlayWhenReadyChanged(boolean r3, int r4) {
        }

        default void onPlaybackParametersChanged(PlaybackParameters r3) {
        }

        default void onPlaybackStateChanged(int r3) {
        }

        default void onPlaybackSuppressionReasonChanged(int r3) {
        }

        default void onPlayerError(PlaybackException r3) {
        }

        default void onPlayerErrorChanged(@Nullable PlaybackException r3) {
        }

        @UnstableApi
        @Deprecated
        default void onPlayerStateChanged(boolean r3, int r4) {
        }

        default void onPlaylistMetadataChanged(MediaMetadata r3) {
        }

        @UnstableApi
        @Deprecated
        default void onPositionDiscontinuity(int r3) {
        }

        default void onRenderedFirstFrame() {
        }

        default void onRepeatModeChanged(int r3) {
        }

        default void onSeekBackIncrementChanged(long r3) {
        }

        default void onSeekForwardIncrementChanged(long r3) {
        }

        default void onShuffleModeEnabledChanged(boolean r3) {
        }

        default void onSkipSilenceEnabledChanged(boolean r3) {
        }

        default void onSurfaceSizeChanged(int r3, int r4) {
        }

        default void onTimelineChanged(Timeline r3, int r4) {
        }

        default void onTrackSelectionParametersChanged(TrackSelectionParameters r3) {
        }

        default void onTracksChanged(Tracks r3) {
        }

        default void onVideoSizeChanged(VideoSize r3) {
        }

        default void onVolumeChanged(float r3) {
        }

        @UnstableApi
        @Deprecated
        default void onCues(List<Cue> r3) {
        }

        default void onPositionDiscontinuity(PositionInfo r3, PositionInfo r4, int r5) {
        }
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MediaItemTransitionReason {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PlayWhenReadyChangeReason {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PlaybackSuppressionReason {
    }

    public static final class PositionInfo {
        private static final String FIELD_AD_GROUP_INDEX = null;
        private static final String FIELD_AD_INDEX_IN_AD_GROUP = null;

        @VisibleForTesting
        static final String FIELD_CONTENT_POSITION_MS = null;
        private static final String FIELD_MEDIA_ITEM = null;

        @VisibleForTesting
        static final String FIELD_MEDIA_ITEM_INDEX = null;

        @VisibleForTesting
        static final String FIELD_PERIOD_INDEX = null;

        @VisibleForTesting
        static final String FIELD_POSITION_MS = null;
        public final int adGroupIndex;
        public final int adIndexInAdGroup;
        public final long contentPositionMs;

        @Nullable
        @UnstableApi
        public final MediaItem mediaItem;
        public final int mediaItemIndex;
        public final int periodIndex;

        @Nullable
        public final Object periodUid;
        public final long positionMs;

        @UnstableApi
        @Deprecated
        public final int windowIndex;

        @Nullable
        public final Object windowUid;

        static {
            FIELD_MEDIA_ITEM_INDEX = Util.intToStringMaxRadix(0);
            FIELD_MEDIA_ITEM = Util.intToStringMaxRadix(1);
            FIELD_PERIOD_INDEX = Util.intToStringMaxRadix(2);
            FIELD_POSITION_MS = Util.intToStringMaxRadix(3);
            FIELD_CONTENT_POSITION_MS = Util.intToStringMaxRadix(4);
            FIELD_AD_GROUP_INDEX = Util.intToStringMaxRadix(5);
            FIELD_AD_INDEX_IN_AD_GROUP = Util.intToStringMaxRadix(6);
        }

        @UnstableApi
        @Deprecated
        public PositionInfo(@Nullable Object r13, int r14, @Nullable Object r15, int r16, long r17, long r19, int r21, int r22) {
            this(r13, r14, MediaItem.EMPTY, r15, r16, r17, r19, r21, r22);
        }

        @UnstableApi
        public static PositionInfo fromBundle(Bundle r14) {
            int r4 = Math.max(0, r14.getInt(FIELD_MEDIA_ITEM_INDEX, 0));
            Bundle r3 = r14.getBundle(FIELD_MEDIA_ITEM);
            if (r3 != null) goto L6;
            MediaItem r5 = null;
        L5:
            MediaItem r6 = r5;
            return new PositionInfo(null, r4, r6, null, Math.max(0, r14.getInt(FIELD_PERIOD_INDEX, 0)), r14.getLong(FIELD_POSITION_MS, 0), r14.getLong(FIELD_CONTENT_POSITION_MS, 0), r14.getInt(FIELD_AD_GROUP_INDEX, -1), r14.getInt(FIELD_AD_INDEX_IN_AD_GROUP, -1));
        L6:
            r5 = MediaItem.fromBundle(r3);
            goto L5
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if (r5 != null) goto L8;
        L17:
            return false;
        L8:
            if (PositionInfo.class != r5.getClass()) goto L17;
            PositionInfo r6 = (PositionInfo) r5;
            if (equalsForBundling(r6) == false) goto L17;
            if (Objects.equals(this.windowUid, r6.windowUid) == false) goto L17;
            if (Objects.equals(this.periodUid, r6.periodUid) == false) goto L17;
            return true;
        }

        @UnstableApi
        public boolean equalsForBundling(PositionInfo r5) {
            if (this.mediaItemIndex == r5.mediaItemIndex) goto L5;
            return false;
        L5:
            if (this.periodIndex == r5.periodIndex) goto L7;
            return false;
        L7:
            if (this.positionMs == r5.positionMs) goto L9;
            return false;
        L9:
            if (this.contentPositionMs == r5.contentPositionMs) goto L11;
            return false;
        L11:
            if (this.adGroupIndex == r5.adGroupIndex) goto L13;
            return false;
        L13:
            if (this.adIndexInAdGroup == r5.adIndexInAdGroup) goto L15;
            return false;
        L15:
            if (Objects.equals(this.mediaItem, r5.mediaItem) == false) goto L25;
            return true;
        L25:
            return false;
        }

        @UnstableApi
        public PositionInfo filterByAvailableCommands(boolean r15, boolean r16) {
            if (r15 == false) goto L5;
            if (r16 == false) goto L5;
            return this;
        L5:
            Object r3 = this.windowUid;
            int r4 = 0;
            if (r16 == false) goto L8;
            int r5 = this.mediaItemIndex;
        L9:
            if (r15 == false) goto L11;
            MediaItem r6 = this.mediaItem;
        L12:
            Object r7 = this.periodUid;
            if (r16 == false) goto L15;
            r4 = this.periodIndex;
        L15:
            long r8 = 0;
            if (r15 == false) goto L18;
            long r9 = this.positionMs;
        L19:
            if (r15 == false) goto L21;
            r8 = this.contentPositionMs;
        L21:
            int r10 = -1;
            if (r15 == false) goto L24;
            int r11 = this.adGroupIndex;
        L25:
            if (r15 == false) goto L28;
            r10 = this.adIndexInAdGroup;
        L28:
            return new PositionInfo(r3, r5, r6, r7, r4, r9, r8, r11, r10);
        L24:
            r11 = -1;
            goto L25
        L18:
            r9 = 0;
            goto L19
        L11:
            r6 = null;
            goto L12
        L8:
            r5 = 0;
            goto L9
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.windowUid, Integer.valueOf(this.mediaItemIndex), this.mediaItem, this.periodUid, Integer.valueOf(this.periodIndex), Long.valueOf(this.positionMs), Long.valueOf(this.contentPositionMs), Integer.valueOf(this.adGroupIndex), Integer.valueOf(this.adIndexInAdGroup)});
        }

        @UnstableApi
        public Bundle toBundle(int r8) {
            Bundle r3 = new Bundle();
            if (r8 >= 3) goto L5;
        L6:
            r3.putInt(FIELD_MEDIA_ITEM_INDEX, this.mediaItemIndex);
        L7:
            MediaItem r4 = this.mediaItem;
            if (r4 == null) goto L10;
            r3.putBundle(FIELD_MEDIA_ITEM, r4.toBundle());
        L10:
            if (r8 >= 3) goto L12;
        L13:
            r3.putInt(FIELD_PERIOD_INDEX, this.periodIndex);
        L15:
            if (r8 >= 3) goto L17;
        L18:
            r3.putLong(FIELD_POSITION_MS, this.positionMs);
        L19:
            if (r8 >= 3) goto L21;
        L22:
            r3.putLong(FIELD_CONTENT_POSITION_MS, this.contentPositionMs);
        L23:
            int r9 = this.adGroupIndex;
            if (r9 == (-1)) goto L26;
            r3.putInt(FIELD_AD_GROUP_INDEX, r9);
        L26:
            int r10 = this.adIndexInAdGroup;
            if (r10 == (-1)) goto L29;
            r3.putInt(FIELD_AD_INDEX_IN_AD_GROUP, r10);
        L29:
            return r3;
        L21:
            if (this.contentPositionMs == 0) goto L23;
        L17:
            if (this.positionMs == 0) goto L19;
        L12:
            if (this.periodIndex == 0) goto L15;
        L5:
            if (this.mediaItemIndex == 0) goto L7;
            goto L6
        }

        public String toString() {
            String r3 = "mediaItem=" + this.mediaItemIndex + ", period=" + this.periodIndex + ", pos=" + this.positionMs;
            if (this.adGroupIndex != (-1)) goto L6;
            return r3;
        L6:
            return r3 + ", contentPos=" + this.contentPositionMs + ", adGroup=" + this.adGroupIndex + ", ad=" + this.adIndexInAdGroup;
        }

        @UnstableApi
        public PositionInfo(@Nullable Object r4, int r5, @Nullable MediaItem r6, @Nullable Object r7, int r8, long r9, long r11, int r13, int r14) {
            boolean r3 = false;
            if (r5 < 0) goto L5;
            boolean r10 = true;
        L6:
            Preconditions.d(r10);
            if (r8 < 0) goto L9;
            r3 = true;
        L9:
            Preconditions.d(r3);
            this.windowUid = r4;
            this.windowIndex = r5;
            this.mediaItemIndex = r5;
            this.mediaItem = r6;
            this.periodUid = r7;
            this.periodIndex = r8;
            this.positionMs = r9;
            this.contentPositionMs = r11;
            this.adGroupIndex = r13;
            this.adIndexInAdGroup = r14;
            return;
        L5:
            r10 = false;
            goto L6
        }

        @UnstableApi
        @Deprecated
        public Bundle toBundle() {
            return toBundle(Integer.MAX_VALUE);
        }
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface RepeatMode {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface TimelineChangeReason {
    }

    void addListener(Listener r3);

    void addMediaItem(int r3, MediaItem r4);

    void addMediaItem(MediaItem r3);

    void addMediaItems(int r3, List<MediaItem> r4);

    void addMediaItems(List<MediaItem> r3);

    boolean canAdvertiseSession();

    void clearMediaItems();

    void clearVideoSurface();

    void clearVideoSurface(@Nullable Surface r3);

    void clearVideoSurfaceHolder(@Nullable SurfaceHolder r3);

    void clearVideoSurfaceView(@Nullable SurfaceView r3);

    void clearVideoTextureView(@Nullable TextureView r3);

    @Deprecated
    void decreaseDeviceVolume();

    void decreaseDeviceVolume(int r3);

    Looper getApplicationLooper();

    AudioAttributes getAudioAttributes();

    @UnstableApi
    default int getAudioSessionId() {
        return 0;
    }

    Commands getAvailableCommands();

    @IntRange(from = 0, to = 100)
    int getBufferedPercentage();

    long getBufferedPosition();

    long getContentBufferedPosition();

    long getContentDuration();

    long getContentPosition();

    int getCurrentAdGroupIndex();

    int getCurrentAdIndexInAdGroup();

    CueGroup getCurrentCues();

    long getCurrentLiveOffset();

    @Nullable
    @UnstableApi
    Object getCurrentManifest();

    @Nullable
    MediaItem getCurrentMediaItem();

    int getCurrentMediaItemIndex();

    int getCurrentPeriodIndex();

    long getCurrentPosition();

    Timeline getCurrentTimeline();

    Tracks getCurrentTracks();

    @UnstableApi
    @Deprecated
    int getCurrentWindowIndex();

    DeviceInfo getDeviceInfo();

    @IntRange(from = 0)
    int getDeviceVolume();

    long getDuration();

    long getMaxSeekToPreviousPosition();

    MediaItem getMediaItemAt(int r3);

    int getMediaItemCount();

    MediaMetadata getMediaMetadata();

    int getNextMediaItemIndex();

    @UnstableApi
    @Deprecated
    int getNextWindowIndex();

    boolean getPlayWhenReady();

    PlaybackParameters getPlaybackParameters();

    int getPlaybackState();

    int getPlaybackSuppressionReason();

    @Nullable
    PlaybackException getPlayerError();

    MediaMetadata getPlaylistMetadata();

    int getPreviousMediaItemIndex();

    @UnstableApi
    @Deprecated
    int getPreviousWindowIndex();

    int getRepeatMode();

    long getSeekBackIncrement();

    long getSeekForwardIncrement();

    boolean getShuffleModeEnabled();

    @UnstableApi
    Size getSurfaceSize();

    long getTotalBufferedDuration();

    TrackSelectionParameters getTrackSelectionParameters();

    VideoSize getVideoSize();

    @FloatRange(from = 0.0d, to = 1.0d)
    float getVolume();

    boolean hasNextMediaItem();

    boolean hasPreviousMediaItem();

    @Deprecated
    void increaseDeviceVolume();

    void increaseDeviceVolume(int r3);

    boolean isCommandAvailable(int r3);

    boolean isCurrentMediaItemDynamic();

    boolean isCurrentMediaItemLive();

    boolean isCurrentMediaItemSeekable();

    @UnstableApi
    @Deprecated
    boolean isCurrentWindowDynamic();

    @UnstableApi
    @Deprecated
    boolean isCurrentWindowLive();

    @UnstableApi
    @Deprecated
    boolean isCurrentWindowSeekable();

    boolean isDeviceMuted();

    boolean isLoading();

    boolean isPlaying();

    boolean isPlayingAd();

    void moveMediaItem(int r3, int r4);

    void moveMediaItems(int r3, int r4, int r5);

    @UnstableApi
    void mute();

    void pause();

    void play();

    void prepare();

    void release();

    void removeListener(Listener r3);

    void removeMediaItem(int r3);

    void removeMediaItems(int r3, int r4);

    void replaceMediaItem(int r3, MediaItem r4);

    void replaceMediaItems(int r3, int r4, List<MediaItem> r5);

    void seekBack();

    void seekForward();

    void seekTo(int r3, long r4);

    void seekTo(long r3);

    void seekToDefaultPosition();

    void seekToDefaultPosition(int r3);

    void seekToNext();

    void seekToNextMediaItem();

    void seekToPrevious();

    void seekToPreviousMediaItem();

    void setAudioAttributes(AudioAttributes r3, boolean r4);

    @Deprecated
    void setDeviceMuted(boolean r3);

    void setDeviceMuted(boolean r3, int r4);

    @Deprecated
    void setDeviceVolume(@IntRange(from = 0) int r3);

    void setDeviceVolume(@IntRange(from = 0) int r3, int r4);

    void setMediaItem(MediaItem r3);

    void setMediaItem(MediaItem r3, long r4);

    void setMediaItem(MediaItem r3, boolean r4);

    void setMediaItems(List<MediaItem> r3);

    void setMediaItems(List<MediaItem> r3, int r4, long r5);

    void setMediaItems(List<MediaItem> r3, boolean r4);

    void setPlayWhenReady(boolean r3);

    void setPlaybackParameters(PlaybackParameters r3);

    void setPlaybackSpeed(@FloatRange(from = 0.0d, fromInclusive = false) float r3);

    void setPlaylistMetadata(MediaMetadata r3);

    void setRepeatMode(int r3);

    void setShuffleModeEnabled(boolean r3);

    void setTrackSelectionParameters(TrackSelectionParameters r3);

    void setVideoSurface(@Nullable Surface r3);

    void setVideoSurfaceHolder(@Nullable SurfaceHolder r3);

    void setVideoSurfaceView(@Nullable SurfaceView r3);

    void setVideoTextureView(@Nullable TextureView r3);

    void setVolume(@FloatRange(from = 0.0d, to = 1.0d) float r3);

    void stop();

    @UnstableApi
    void unmute();
}
