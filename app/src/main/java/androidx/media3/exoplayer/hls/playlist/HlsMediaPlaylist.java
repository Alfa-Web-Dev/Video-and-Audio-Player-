package androidx.media3.exoplayer.hls.playlist;

import ads_mobile_sdk.xj4;
import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class HlsMediaPlaylist extends HlsPlaylist {
    public static final int PLAYLIST_TYPE_EVENT = 2;
    public static final int PLAYLIST_TYPE_UNKNOWN = 0;
    public static final int PLAYLIST_TYPE_VOD = 1;
    public final int discontinuitySequence;
    public final long durationUs;
    public final boolean hasDiscontinuitySequence;
    public final boolean hasEndTag;
    public final boolean hasPositiveStartOffset;
    public final boolean hasProgramDateTime;
    public final ImmutableList<Interstitial> interstitials;
    public final long mediaSequence;
    public final long partTargetDurationUs;
    public final int playlistType;
    public final boolean preciseStart;

    @Nullable
    public final DrmInitData protectionSchemes;
    public final Map<Uri, RenditionReport> renditionReports;
    public final List<Segment> segments;
    public final ServerControl serverControl;
    public final long startOffsetUs;
    public final long startTimeUs;
    public final long targetDurationUs;
    public final List<Part> trailingParts;
    public final int version;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class ClientDefinedAttribute {
        public static final int TYPE_DOUBLE = 2;
        public static final int TYPE_HEX_TEXT = 1;
        public static final int TYPE_TEXT = 0;
        private final double doubleValue;
        public final String name;

        @Nullable
        private final String textValue;
        public final int type;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Type {
        }

        public ClientDefinedAttribute(String r3, double r4) {
            this.name = r3;
            this.type = 2;
            this.doubleValue = r4;
            this.textValue = null;
        }

        static /* synthetic */ String access$100(ClientDefinedAttribute r3) {
            return r3.textValue;
        }

        static /* synthetic */ double access$200(ClientDefinedAttribute r3) {
            return r3.doubleValue;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof ClientDefinedAttribute) == true) goto L8;
            return false;
        L8:
            ClientDefinedAttribute r9 = (ClientDefinedAttribute) r8;
            if (this.type == r9.type) goto L11;
        L17:
            return false;
        L11:
            if (Double.compare(this.doubleValue, r9.doubleValue) != 0) goto L17;
            if (Objects.equals(this.name, r9.name) == false) goto L17;
            if (Objects.equals(this.textValue, r9.textValue) == false) goto L17;
            return true;
        }

        public double getDoubleValue() {
            if (this.type != 2) goto L5;
            boolean r3 = true;
        L6:
            Preconditions.z(r3);
            return this.doubleValue;
        L5:
            r3 = false;
            goto L6
        }

        public String getTextValue() {
            if (this.type == 2) goto L5;
            boolean r3 = true;
        L6:
            Preconditions.z(r3);
            return (String) Preconditions.t(this.textValue);
        L5:
            r3 = false;
            goto L6
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.name, Integer.valueOf(this.type), Double.valueOf(this.doubleValue), this.textValue});
        }

        public ClientDefinedAttribute(String r3, String r4, int r5) {
            boolean r6 = true;
            if (r5 == 1) goto L5;
        L10:
            Preconditions.z(r6);
            this.name = r3;
            this.type = r5;
            this.textValue = r4;
            this.doubleValue = 0.0d;
            return;
        L5:
            if (r4.startsWith("0x") == true) goto L10;
            if (r4.startsWith("0X") == true) goto L10;
            r6 = false;
            goto L10
        }
    }

    public static final class Interstitial {
        public static final String CUE_TRIGGER_ONCE = "ONCE";
        public static final String CUE_TRIGGER_POST = "POST";
        public static final String CUE_TRIGGER_PRE = "PRE";
        public static final String NAVIGATION_RESTRICTION_JUMP = "JUMP";
        public static final String NAVIGATION_RESTRICTION_SKIP = "SKIP";
        public static final String SNAP_TYPE_IN = "IN";
        public static final String SNAP_TYPE_OUT = "OUT";
        public static final String TIMELINE_OCCUPIES_POINT = "POINT";
        public static final String TIMELINE_OCCUPIES_RANGE = "RANGE";
        public static final String TIMELINE_STYLE_HIGHLIGHT = "HIGHLIGHT";
        public static final String TIMELINE_STYLE_PRIMARY = "PRIMARY";

        @Nullable
        public final Uri assetListUri;

        @Nullable
        public final Uri assetUri;
        public final ImmutableList<ClientDefinedAttribute> clientDefinedAttributes;
        public final boolean contentMayVary;
        public final List<String> cue;
        public final long durationUs;
        public final long endDateUnixUs;
        public final boolean endOnNext;
        public final String id;
        public final long plannedDurationUs;
        public final long playoutLimitUs;
        public final ImmutableList<String> restrictions;
        public final long resumeOffsetUs;
        public final long skipControlDurationUs;

        @Nullable
        public final String skipControlLabelId;
        public final long skipControlOffsetUs;
        public final ImmutableList<String> snapTypes;
        public final long startDateUnixUs;
        public final String timelineOccupies;
        public final String timelineStyle;

        public static final class Builder {
            private Uri assetListUri;
            private Uri assetUri;
            private final Map<String, ClientDefinedAttribute> clientDefinedAttributes;
            private Boolean contentMayVary;
            private List<String> cue;
            private long durationUs;
            private long endDateUnixUs;
            private boolean endOnNext;
            private final String id;
            private long plannedDurationUs;
            private long playoutLimitUs;
            private List<String> restrictions;
            private long resumeOffsetUs;
            private long skipControlDurationUs;

            @Nullable
            private String skipControlLabelId;
            private long skipControlOffsetUs;
            private List<String> snapTypes;
            private long startDateUnixUs;
            private String timelineOccupies;
            private String timelineStyle;

            public Builder(String r3) {
                this.id = r3;
                this.clientDefinedAttributes = new HashMap();
                this.startDateUnixUs = -9223372036854775807L;
                this.endDateUnixUs = -9223372036854775807L;
                this.durationUs = -9223372036854775807L;
                this.plannedDurationUs = -9223372036854775807L;
                this.cue = new ArrayList();
                this.resumeOffsetUs = -9223372036854775807L;
                this.playoutLimitUs = -9223372036854775807L;
                this.snapTypes = new ArrayList();
                this.restrictions = new ArrayList();
                this.skipControlOffsetUs = -9223372036854775807L;
                this.skipControlDurationUs = -9223372036854775807L;
            }

            @Nullable
            public Interstitial build() {
                Uri r4 = this.assetListUri;
                if (r4 == null) goto L5;
            L6:
                if (r4 != null) goto L8;
                return null;
            L8:
                if (this.assetUri != null) goto L31;
            L9:
                long r5 = this.startDateUnixUs;
                if (r5 == (-9223372036854775807L)) goto L32;
                String r3 = this.id;
                Uri r6 = this.assetUri;
                long r7 = this.endDateUnixUs;
                long r9 = this.durationUs;
                long r11 = this.plannedDurationUs;
                List<String> r13 = this.cue;
                boolean r14 = this.endOnNext;
                long r8 = this.resumeOffsetUs;
                long r10 = this.playoutLimitUs;
                List<String> r12 = this.snapTypes;
                List<String> r15 = this.restrictions;
                ArrayList r16 = new ArrayList(this.clientDefinedAttributes.values());
                Boolean r17 = this.contentMayVary;
                if (r17 != null) goto L14;
            L18:
                boolean r18 = true;
            L19:
                String r19 = this.timelineOccupies;
                if (r19 == null) goto L22;
            L21:
                String r24 = r19;
                String r20 = this.timelineStyle;
                if (r20 == null) goto L26;
            L25:
                String r26 = r20;
                boolean r25 = r18;
                return new Interstitial(r3, r6, r4, r5, r7, r9, r11, r13, r14, r8, r10, r12, r15, r16, r25, r24, r26, this.skipControlOffsetUs, this.skipControlDurationUs, this.skipControlLabelId);
            L26:
                r20 = Interstitial.TIMELINE_STYLE_HIGHLIGHT;
                goto L25
            L22:
                r19 = Interstitial.TIMELINE_OCCUPIES_POINT;
                goto L21
            L14:
                if (r17.booleanValue() == true) goto L18;
                r18 = false;
                goto L19
            L32:
                return null;
            L31:
                return null;
            L5:
                if (this.assetUri != null) goto L9;
                goto L6
            }

            @CanIgnoreReturnValue
            public Builder setAssetListUri(@Nullable Uri r4) {
                if (r4 != null) goto L4;
                return this;
            L4:
                Uri r3 = this.assetListUri;
                if (r3 == null) goto L7;
                Preconditions.n(r3.equals(r4), "Can't change assetListUri from %s to %s", this.assetListUri, r4);
            L7:
                this.assetListUri = r4;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setAssetUri(@Nullable Uri r4) {
                if (r4 != null) goto L4;
                return this;
            L4:
                Uri r3 = this.assetUri;
                if (r3 == null) goto L7;
                Preconditions.n(r3.equals(r4), "Can't change assetUri from %s to %s", this.assetUri, r4);
            L7:
                this.assetUri = r4;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setClientDefinedAttributes(List<ClientDefinedAttribute> r10) {
                if (r10.isEmpty() == true) goto L12;
                int r3 = 0;
            L7:
                if (r3 >= r10.size()) goto L12;
                ClientDefinedAttribute r4 = r10.get(r3);
                String r5 = r4.name;
                ClientDefinedAttribute r6 = this.clientDefinedAttributes.get(r5);
                if (r6 == null) goto L11;
                Preconditions.q(r6.equals(r4), "Can't change %s from %s %s to %s %s", new Object[]{r5, ClientDefinedAttribute.access$100(r6), Double.valueOf(ClientDefinedAttribute.access$200(r6)), ClientDefinedAttribute.access$100(r4), Double.valueOf(ClientDefinedAttribute.access$200(r4))});
            L11:
                this.clientDefinedAttributes.put(r5, r4);
                r3 = r3 + 1;
            L12:
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setContentMayVary(@Nullable Boolean r4) {
                if (r4 != null) goto L4;
                return this;
            L4:
                Boolean r3 = this.contentMayVary;
                if (r3 == null) goto L7;
                Preconditions.n(r3.equals(r4), "Can't change contentMayVary from %s to %s", this.contentMayVary, r4);
            L7:
                this.contentMayVary = r4;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setCue(List<String> r5) {
                if (r5.isEmpty() == false) goto L6;
                return this;
            L6:
                if (this.cue.isEmpty() == true) goto L8;
                Preconditions.e(this.cue.equals(r5), "Can't change cue from " + xj4.a(", ", this.cue) + " to " + xj4.a(", ", r5));
            L8:
                this.cue = r5;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setDurationUs(long r10) {
                if (r10 != (-9223372036854775807L)) goto L5;
                return this;
            L5:
                long r5 = this.durationUs;
                if (r5 != (-9223372036854775807L)) goto L8;
                long r7 = r10;
            L14:
                this.durationUs = r7;
                return this;
            L8:
                if (r5 != r10) goto L11;
                boolean r3 = true;
            L12:
                r7 = r10;
                Preconditions.j(r3, "Can't change durationUs from %s to %s", r5, r7);
                goto L14
            L11:
                r3 = false;
                goto L12
            }

            @CanIgnoreReturnValue
            public Builder setEndDateUnixUs(long r10) {
                if (r10 != (-9223372036854775807L)) goto L5;
                return this;
            L5:
                long r5 = this.endDateUnixUs;
                if (r5 != (-9223372036854775807L)) goto L8;
                long r7 = r10;
            L14:
                this.endDateUnixUs = r7;
                return this;
            L8:
                if (r5 != r10) goto L11;
                boolean r3 = true;
            L12:
                r7 = r10;
                Preconditions.j(r3, "Can't change endDateUnixUs from %s to %s", r5, r7);
                goto L14
            L11:
                r3 = false;
                goto L12
            }

            @CanIgnoreReturnValue
            public Builder setEndOnNext(boolean r3) {
                if (r3 == true) goto L4;
                return this;
            L4:
                this.endOnNext = true;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setPlannedDurationUs(long r10) {
                if (r10 != (-9223372036854775807L)) goto L5;
                return this;
            L5:
                long r5 = this.plannedDurationUs;
                if (r5 != (-9223372036854775807L)) goto L8;
                long r7 = r10;
            L14:
                this.plannedDurationUs = r7;
                return this;
            L8:
                if (r5 != r10) goto L11;
                boolean r3 = true;
            L12:
                r7 = r10;
                Preconditions.j(r3, "Can't change plannedDurationUs from %s to %s", r5, r7);
                goto L14
            L11:
                r3 = false;
                goto L12
            }

            @CanIgnoreReturnValue
            public Builder setPlayoutLimitUs(long r10) {
                if (r10 != (-9223372036854775807L)) goto L5;
                return this;
            L5:
                long r5 = this.playoutLimitUs;
                if (r5 != (-9223372036854775807L)) goto L8;
                long r7 = r10;
            L14:
                this.playoutLimitUs = r7;
                return this;
            L8:
                if (r5 != r10) goto L11;
                boolean r3 = true;
            L12:
                r7 = r10;
                Preconditions.j(r3, "Can't change playoutLimitUs from %s to %s", r5, r7);
                goto L14
            L11:
                r3 = false;
                goto L12
            }

            @CanIgnoreReturnValue
            public Builder setRestrictions(List<String> r5) {
                if (r5.isEmpty() == false) goto L6;
                return this;
            L6:
                if (this.restrictions.isEmpty() == true) goto L8;
                Preconditions.e(this.restrictions.equals(r5), "Can't change restrictions from " + xj4.a(", ", this.restrictions) + " to " + xj4.a(", ", r5));
            L8:
                this.restrictions = r5;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setResumeOffsetUs(long r10) {
                if (r10 != (-9223372036854775807L)) goto L5;
                return this;
            L5:
                long r5 = this.resumeOffsetUs;
                if (r5 != (-9223372036854775807L)) goto L8;
                long r7 = r10;
            L14:
                this.resumeOffsetUs = r7;
                return this;
            L8:
                if (r5 != r10) goto L11;
                boolean r3 = true;
            L12:
                r7 = r10;
                Preconditions.j(r3, "Can't change resumeOffsetUs from %s to %s", r5, r7);
                goto L14
            L11:
                r3 = false;
                goto L12
            }

            @CanIgnoreReturnValue
            public Builder setSkipControlDurationUs(long r10) {
                if (r10 != (-9223372036854775807L)) goto L5;
                return this;
            L5:
                long r5 = this.skipControlDurationUs;
                if (r5 != (-9223372036854775807L)) goto L8;
                long r7 = r10;
            L14:
                this.skipControlDurationUs = r7;
                return this;
            L8:
                if (r5 != r10) goto L11;
                boolean r3 = true;
            L12:
                r7 = r10;
                Preconditions.j(r3, "Can't change skipControlDurationUs from %s to %s", r5, r7);
                goto L14
            L11:
                r3 = false;
                goto L12
            }

            @CanIgnoreReturnValue
            public Builder setSkipControlLabelId(@Nullable String r4) {
                if (r4 != null) goto L4;
                return this;
            L4:
                String r3 = this.skipControlLabelId;
                if (r3 == null) goto L7;
                Preconditions.n(r3.equals(r4), "Can't change skipControlLabelId from %s to %s", this.skipControlLabelId, r4);
            L7:
                this.skipControlLabelId = r4;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setSkipControlOffsetUs(long r10) {
                if (r10 != (-9223372036854775807L)) goto L5;
                return this;
            L5:
                long r5 = this.skipControlOffsetUs;
                if (r5 != (-9223372036854775807L)) goto L8;
                long r7 = r10;
            L14:
                this.skipControlOffsetUs = r7;
                return this;
            L8:
                if (r5 != r10) goto L11;
                boolean r3 = true;
            L12:
                r7 = r10;
                Preconditions.j(r3, "Can't change skipControlOffsetUs from %s to %s", r5, r7);
                goto L14
            L11:
                r3 = false;
                goto L12
            }

            @CanIgnoreReturnValue
            public Builder setSnapTypes(List<String> r5) {
                if (r5.isEmpty() == false) goto L6;
                return this;
            L6:
                if (this.snapTypes.isEmpty() == true) goto L8;
                Preconditions.e(this.snapTypes.equals(r5), "Can't change snapTypes from " + xj4.a(", ", this.snapTypes) + " to " + xj4.a(", ", r5));
            L8:
                this.snapTypes = r5;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setStartDateUnixUs(long r10) {
                if (r10 != (-9223372036854775807L)) goto L5;
                return this;
            L5:
                long r5 = this.startDateUnixUs;
                if (r5 != (-9223372036854775807L)) goto L8;
                long r7 = r10;
            L14:
                this.startDateUnixUs = r7;
                return this;
            L8:
                if (r5 != r10) goto L11;
                boolean r3 = true;
            L12:
                r7 = r10;
                Preconditions.j(r3, "Can't change startDateUnixUs from %s to %s", r5, r7);
                goto L14
            L11:
                r3 = false;
                goto L12
            }

            @CanIgnoreReturnValue
            public Builder setTimelineOccupies(@Nullable String r4) {
                if (r4 != null) goto L4;
                return this;
            L4:
                String r3 = this.timelineOccupies;
                if (r3 == null) goto L7;
                Preconditions.n(r3.equals(r4), "Can't change timelineOccupies from %s to %s", this.timelineOccupies, r4);
            L7:
                this.timelineOccupies = r4;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setTimelineStyle(@Nullable String r4) {
                if (r4 != null) goto L4;
                return this;
            L4:
                String r3 = this.timelineStyle;
                if (r3 == null) goto L7;
                Preconditions.n(r3.equals(r4), "Can't change timelineStyle from %s to %s", this.timelineStyle, r4);
            L7:
                this.timelineStyle = r4;
                return this;
            }
        }

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface CueTriggerType {
        }

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface NavigationRestriction {
        }

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface SnapType {
        }

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface TimelineOccupiesType {
        }

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface TimelineStyleType {
        }

        public Interstitial(String r3, @Nullable Uri r4, @Nullable Uri r5, long r6, long r7, long r9, long r11, List<String> r13, boolean r14, long r15, long r17, List<String> r19, List<String> r20, List<ClientDefinedAttribute> r21, boolean r22, String r23, String r24, long r25, long r27, @Nullable String r29) {
            if (r4 == null) goto L5;
            if (r5 == null) goto L5;
        L8:
            boolean r8 = false;
        L10:
            Preconditions.d(r8);
            this.id = r3;
            this.assetUri = r4;
            this.assetListUri = r5;
            this.startDateUnixUs = r6;
            this.endDateUnixUs = r7;
            this.durationUs = r9;
            this.plannedDurationUs = r11;
            this.cue = r13;
            this.endOnNext = r14;
            this.resumeOffsetUs = r15;
            this.playoutLimitUs = r17;
            this.snapTypes = ImmutableList.y(r19);
            this.restrictions = ImmutableList.y(r20);
            this.clientDefinedAttributes = ImmutableList.W(new c(), r21);
            this.contentMayVary = r22;
            this.timelineOccupies = r23;
            this.timelineStyle = r24;
            this.skipControlOffsetUs = r25;
            this.skipControlDurationUs = r27;
            this.skipControlLabelId = r29;
            return;
        L5:
            if (r4 != null) goto L9;
            if (r5 == null) goto L8;
        L9:
            r8 = true;
            goto L10
        }

        public static /* synthetic */ int a(ClientDefinedAttribute r3, ClientDefinedAttribute r4) {
            return r3.name.compareTo(r4.name);
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof Interstitial) == true) goto L8;
            return false;
        L8:
            Interstitial r9 = (Interstitial) r8;
            if (this.startDateUnixUs == r9.startDateUnixUs) goto L11;
        L49:
            return false;
        L11:
            if (this.endDateUnixUs != r9.endDateUnixUs) goto L49;
            if (this.durationUs != r9.durationUs) goto L49;
            if (this.plannedDurationUs != r9.plannedDurationUs) goto L49;
            if (this.endOnNext != r9.endOnNext) goto L49;
            if (this.resumeOffsetUs != r9.resumeOffsetUs) goto L49;
            if (this.playoutLimitUs != r9.playoutLimitUs) goto L49;
            if (this.contentMayVary != r9.contentMayVary) goto L49;
            if (this.skipControlOffsetUs != r9.skipControlOffsetUs) goto L49;
            if (this.skipControlDurationUs != r9.skipControlDurationUs) goto L49;
            if (Objects.equals(this.id, r9.id) == false) goto L49;
            if (Objects.equals(this.assetUri, r9.assetUri) == false) goto L49;
            if (Objects.equals(this.assetListUri, r9.assetListUri) == false) goto L49;
            if (Objects.equals(this.cue, r9.cue) == false) goto L49;
            if (Objects.equals(this.snapTypes, r9.snapTypes) == false) goto L49;
            if (Objects.equals(this.restrictions, r9.restrictions) == false) goto L49;
            if (Objects.equals(this.clientDefinedAttributes, r9.clientDefinedAttributes) == false) goto L49;
            if (Objects.equals(this.timelineOccupies, r9.timelineOccupies) == false) goto L49;
            if (Objects.equals(this.timelineStyle, r9.timelineStyle) == false) goto L49;
            if (Objects.equals(this.skipControlLabelId, r9.skipControlLabelId) == false) goto L49;
            return true;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.id, this.assetUri, this.assetListUri, Long.valueOf(this.startDateUnixUs), Long.valueOf(this.endDateUnixUs), Long.valueOf(this.durationUs), Long.valueOf(this.plannedDurationUs), this.cue, Boolean.valueOf(this.endOnNext), Long.valueOf(this.resumeOffsetUs), Long.valueOf(this.playoutLimitUs), this.snapTypes, this.restrictions, this.clientDefinedAttributes, Boolean.valueOf(this.contentMayVary), this.timelineOccupies, this.timelineStyle, Long.valueOf(this.skipControlOffsetUs), Long.valueOf(this.skipControlDurationUs), this.skipControlLabelId});
        }
    }

    public static final class Part extends SegmentBase {
        public final boolean isIndependent;
        public final boolean isPreload;

        public Part(String r18, @Nullable Segment r19, long r20, int r22, long r23, @Nullable DrmInitData r25, @Nullable String r26, @Nullable String r27, long r28, long r30, boolean r32, boolean r33, boolean r34) {
            super(r18, r19, r20, r22, r23, r25, r26, r27, r28, r30, r32, null);
            this.isIndependent = r33;
            this.isPreload = r34;
        }

        public Part copyWith(long r20, int r22) {
            return new Part(this.url, this.initializationSegment, this.durationUs, r22, r20, this.drmInitData, this.fullSegmentEncryptionKeyUri, this.encryptionIV, this.byteRangeOffset, this.byteRangeLength, this.hasGapTag, this.isIndependent, this.isPreload);
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PlaylistType {
    }

    public static final class RenditionReport {
        public final long lastMediaSequence;
        public final int lastPartIndex;
        public final Uri playlistUri;

        public RenditionReport(Uri r3, long r4, int r5) {
            this.playlistUri = r3;
            this.lastMediaSequence = r4;
            this.lastPartIndex = r5;
        }
    }

    public static final class Segment extends SegmentBase {
        public final List<Part> parts;
        public final String title;

        public Segment(String r19, long r20, long r22, @Nullable String r24, @Nullable String r25) {
            this(r19, null, "", 0, -1, -9223372036854775807L, null, r24, r25, r20, r22, false, ImmutableList.F());
        }

        public Segment copyWith(long r20, int r22) {
            ArrayList r3 = new ArrayList();
            int r4 = 0;
            long r5 = r20;
        L4:
            if (r4 >= this.parts.size()) goto L7;
            Part r6 = this.parts.get(r4);
            r3.add(r6.copyWith(r5, r22));
            r5 = r5 + r6.durationUs;
            r4 = r4 + 1;
            goto L4
        L7:
            return new Segment(this.url, this.initializationSegment, this.title, this.durationUs, r22, r20, this.drmInitData, this.fullSegmentEncryptionKeyUri, this.encryptionIV, this.byteRangeOffset, this.byteRangeLength, this.hasGapTag, r3);
        }

        public Segment(String r18, @Nullable Segment r19, String r20, long r21, int r23, long r24, @Nullable DrmInitData r26, @Nullable String r27, @Nullable String r28, long r29, long r31, boolean r33, List<Part> r34) {
            super(r18, r19, r21, r23, r24, r26, r27, r28, r29, r31, r33, null);
            this.title = r20;
            this.parts = ImmutableList.y(r34);
        }
    }

    public static class SegmentBase implements Comparable<Long> {
        public final long byteRangeLength;
        public final long byteRangeOffset;

        @Nullable
        public final DrmInitData drmInitData;
        public final long durationUs;

        @Nullable
        public final String encryptionIV;

        @Nullable
        public final String fullSegmentEncryptionKeyUri;
        public final boolean hasGapTag;

        @Nullable
        public final Segment initializationSegment;
        public final int relativeDiscontinuitySequence;
        public final long relativeStartTimeUs;
        public final String url;

        /* synthetic */ SegmentBase(String r3, Segment r4, long r5, int r6, long r7, DrmInitData r8, String r9, String r10, long r11, long r13, boolean r15, AnonymousClass1 r16) {
            this(r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r15);
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Long r3) {
            return compareTo2(r3);
        }

        private SegmentBase(String r3, @Nullable Segment r4, long r5, int r6, long r7, @Nullable DrmInitData r8, @Nullable String r9, @Nullable String r10, long r11, long r13, boolean r15) {
            this.url = r3;
            this.initializationSegment = r4;
            this.durationUs = r5;
            this.relativeDiscontinuitySequence = r6;
            this.relativeStartTimeUs = r7;
            this.drmInitData = r8;
            this.fullSegmentEncryptionKeyUri = r9;
            this.encryptionIV = r10;
            this.byteRangeOffset = r11;
            this.byteRangeLength = r13;
            this.hasGapTag = r15;
        }

        /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
        public int compareTo2(Long r5) {
            if (this.relativeStartTimeUs <= r5.longValue()) goto L7;
            return 1;
        L7:
            if (this.relativeStartTimeUs >= r5.longValue()) goto L10;
            return -1;
        L10:
            return 0;
        }
    }

    public static final class ServerControl {
        public final boolean canBlockReload;
        public final boolean canSkipDateRanges;
        public final long holdBackUs;
        public final long partHoldBackUs;
        public final long skipUntilUs;

        public ServerControl(long r3, boolean r4, long r5, long r6, boolean r8) {
            this.skipUntilUs = r3;
            this.canSkipDateRanges = r4;
            this.holdBackUs = r5;
            this.partHoldBackUs = r6;
            this.canBlockReload = r8;
        }
    }

    public HlsMediaPlaylist(int r5, String r6, List<String> r7, long r8, boolean r10, long r11, boolean r13, int r14, long r15, int r17, long r18, long r20, boolean r22, boolean r23, boolean r24, @Nullable DrmInitData r25, List<Segment> r26, List<Part> r27, ServerControl r28, Map<Uri, RenditionReport> r29, List<Interstitial> r30) {
        super(r6, r7, r22);
        this.playlistType = r5;
        this.startTimeUs = r11;
        this.preciseStart = r10;
        this.hasDiscontinuitySequence = r13;
        this.discontinuitySequence = r14;
        this.mediaSequence = r15;
        this.version = r17;
        this.targetDurationUs = r18;
        this.partTargetDurationUs = r20;
        this.hasEndTag = r23;
        this.hasProgramDateTime = r24;
        this.protectionSchemes = r25;
        this.segments = ImmutableList.y(r26);
        this.trailingParts = ImmutableList.y(r27);
        this.renditionReports = ImmutableMap.j(r29);
        this.interstitials = ImmutableList.y(r30);
        if (r27.isEmpty() == true) goto L6;
        Part r9 = (Part) Iterables.j(r27);
        this.durationUs = r9.relativeStartTimeUs + r9.durationUs;
    L9:
        long r3 = -9223372036854775807L;
        if (r8 != (-9223372036854775807L)) goto L13;
    L16:
        this.startOffsetUs = r3;
        if (r8 < 0) goto L19;
        boolean r12 = true;
    L20:
        this.hasPositiveStartOffset = r12;
        this.serverControl = r28;
        return;
    L19:
        r12 = false;
        goto L20
    L13:
        if (r8 < 0) goto L15;
        r3 = Math.min(this.durationUs, r8);
        goto L16
    L15:
        r3 = Math.max(0, this.durationUs + r8);
        goto L16
    L6:
        if (r26.isEmpty() == true) goto L8;
        Segment r16 = (Segment) Iterables.j(r26);
        this.durationUs = r16.relativeStartTimeUs + r16.durationUs;
        goto L9
    L8:
        this.durationUs = 0;
        goto L9
    }

    @Override // androidx.media3.exoplayer.offline.FilterableManifest
    public HlsPlaylist copy(List<StreamKey> r3) {
        return this;
    }

    public HlsMediaPlaylist copyWith(long r29, int r31) {
        return new HlsMediaPlaylist(this.playlistType, this.baseUri, this.tags, this.startOffsetUs, this.preciseStart, r29, true, r31, this.mediaSequence, this.version, this.targetDurationUs, this.partTargetDurationUs, this.hasIndependentSegments, this.hasEndTag, this.hasProgramDateTime, this.protectionSchemes, this.segments, this.trailingParts, this.serverControl, this.renditionReports, this.interstitials);
    }

    public HlsMediaPlaylist copyWithEndTag() {
        if (this.hasEndTag == false) goto L6;
        return this;
    L6:
        return new HlsMediaPlaylist(this.playlistType, this.baseUri, this.tags, this.startOffsetUs, this.preciseStart, this.startTimeUs, this.hasDiscontinuitySequence, this.discontinuitySequence, this.mediaSequence, this.version, this.targetDurationUs, this.partTargetDurationUs, this.hasIndependentSegments, true, this.hasProgramDateTime, this.protectionSchemes, this.segments, this.trailingParts, this.serverControl, this.renditionReports, this.interstitials);
    }

    public long getEndTimeUs() {
        return this.startTimeUs + this.durationUs;
    }

    public boolean isNewerThan(@Nullable HlsMediaPlaylist r7) {
        if (r7 == null) goto L24;
        long r3 = this.mediaSequence;
        long r4 = r7.mediaSequence;
        if (r3 > r4) goto L24;
        if (r3 >= r4) goto L10;
        return false;
    L10:
        int r5 = this.segments.size() - r7.segments.size();
        if (r5 == 0) goto L15;
        if (r5 <= 0) goto L14;
        return true;
    L14:
        return false;
    L15:
        int r6 = this.trailingParts.size();
        int r8 = r7.trailingParts.size();
        if (r6 > r8) goto L24;
        if (r6 == r8) goto L19;
    L23:
        return false;
    L19:
        if (this.hasEndTag == false) goto L23;
        if (r7.hasEndTag == true) goto L23;
    L24:
        return true;
    }

    @Override // androidx.media3.exoplayer.offline.FilterableManifest
    /* JADX INFO: renamed from: copy, reason: avoid collision after fix types in other method */
    public /* bridge */ /* synthetic */ HlsPlaylist copy2(List r3) {
        return copy(r3);
    }
}
