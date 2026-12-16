package com.rocks.videostudio.engine;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\f\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\n\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\n\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000e\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010%R\u0011\u0010\u0014\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0011\u0010'\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b'\u0010%R\u0011\u0010(\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b(\u0010%R\u0011\u0010)\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u0003018F¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/rocks/videostudio/engine/VideoTemplate;", "", "id", "", "durationSec", "", "slots", "Lcom/rocks/videostudio/engine/Slots;", "musicId", "texts", "", "tracks", "", "Lcom/rocks/videostudio/engine/Track;", "segmentTracks", "fx", "Lcom/rocks/videostudio/engine/FxRef;", "segmentFx", "isEffect", "", "editableTexts", "<init>", "(Ljava/lang/String;FLcom/rocks/videostudio/engine/Slots;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/util/List;ZZ)V", "getId", "()Ljava/lang/String;", "getDurationSec", "()F", "getSlots", "()Lcom/rocks/videostudio/engine/Slots;", "getMusicId", "getTexts", "()Ljava/util/List;", "getTracks", "()Ljava/util/Map;", "getSegmentTracks", "getFx", "getSegmentFx", "()Z", "getEditableTexts", "isPhoto", "isMixed", "durationMs", "", "getDurationMs", "()J", "segmentCount", "", "count", "effectIds", "", "getEffectIds", "()Ljava/util/Set;", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class VideoTemplate {
    private final float durationSec;
    private final boolean editableTexts;

    @NotNull
    private final List<FxRef> fx;

    @NotNull
    private final String id;
    private final boolean isEffect;

    @Nullable
    private final String musicId;

    @NotNull
    private final List<FxRef> segmentFx;

    @NotNull
    private final Map<String, Track> segmentTracks;

    @NotNull
    private final Slots slots;

    @NotNull
    private final List<String> texts;

    @NotNull
    private final Map<String, Track> tracks;

    public VideoTemplate(@NotNull String r3, float r4, @NotNull Slots r5, @Nullable String r6, @NotNull List<String> r7, @NotNull Map<String, Track> r8, @NotNull Map<String, Track> r9, @NotNull List<FxRef> r10, @NotNull List<FxRef> r11, boolean r12, boolean r13) {
        Intrinsics.h(r3, "id");
        Intrinsics.h(r5, "slots");
        Intrinsics.h(r7, "texts");
        Intrinsics.h(r8, "tracks");
        Intrinsics.h(r9, "segmentTracks");
        Intrinsics.h(r10, "fx");
        Intrinsics.h(r11, "segmentFx");
        this.id = r3;
        this.durationSec = r4;
        this.slots = r5;
        this.musicId = r6;
        this.texts = r7;
        this.tracks = r8;
        this.segmentTracks = r9;
        this.fx = r10;
        this.segmentFx = r11;
        this.isEffect = r12;
        this.editableTexts = r13;
    }

    public final long getDurationMs() {
        return (long) (this.durationSec * 1000);
    }

    public final float getDurationSec() {
        return this.durationSec;
    }

    public final boolean getEditableTexts() {
        return this.editableTexts;
    }

    @NotNull
    public final Set<String> getEffectIds() {
        List r3 = CollectionsKt.M0(this.fx, this.segmentFx);
        ArrayList r4 = new ArrayList(CollectionsKt.y(r3, 10));
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L7;
        r4.add(((FxRef) r5.next()).getId());
        goto L4
    L7:
        return CollectionsKt.o1(r4);
    }

    @NotNull
    public final List<FxRef> getFx() {
        return this.fx;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getMusicId() {
        return this.musicId;
    }

    @NotNull
    public final List<FxRef> getSegmentFx() {
        return this.segmentFx;
    }

    @NotNull
    public final Map<String, Track> getSegmentTracks() {
        return this.segmentTracks;
    }

    @NotNull
    public final Slots getSlots() {
        return this.slots;
    }

    @NotNull
    public final List<String> getTexts() {
        return this.texts;
    }

    @NotNull
    public final Map<String, Track> getTracks() {
        return this.tracks;
    }

    public final boolean isEffect() {
        return this.isEffect;
    }

    public final boolean isMixed() {
        if (this.slots.getType() != SlotType.MIXED) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean isPhoto() {
        if (this.slots.getType() != SlotType.PHOTO) goto L6;
        return true;
    L6:
        return false;
    }

    public final int segmentCount(int r3) {
        if (this.slots.getMax() > 1) goto L5;
        return 1;
    L5:
        return RangesKt.e(r3, 1);
    }

    public /* synthetic */ VideoTemplate(String r3, float r4, Slots r5, String r6, List r7, Map r8, Map r9, List r10, List r11, boolean r12, boolean r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 512) == 0) goto L6;
        r12 = false;
    L6:
        if ((r14 & 1024) == 0) goto L9;
        boolean r16 = false;
    L10:
        this(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r16);
        return;
    L9:
        r16 = r13;
        goto L10
    }
}
