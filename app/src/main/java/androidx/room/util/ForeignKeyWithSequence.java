package androidx.room.util;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0000H\u0096\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u0012"}, d2 = {"Landroidx/room/util/ForeignKeyWithSequence;", "", "id", "", "sequence", TypedValues.TransitionType.S_FROM, "", TypedValues.TransitionType.S_TO, "<init>", "(IILjava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getSequence", "getFrom", "()Ljava/lang/String;", "getTo", "compareTo", "other", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class ForeignKeyWithSequence implements Comparable<ForeignKeyWithSequence> {

    @NotNull
    private final String from;
    private final int id;
    private final int sequence;

    @NotNull
    private final String to;

    public ForeignKeyWithSequence(int r3, int r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.h(r5, TypedValues.TransitionType.S_FROM);
        Intrinsics.h(r6, TypedValues.TransitionType.S_TO);
        this.id = r3;
        this.sequence = r4;
        this.from = r5;
        this.to = r6;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(ForeignKeyWithSequence r3) {
        return compareTo2(r3);
    }

    @NotNull
    public final String getFrom() {
        return this.from;
    }

    public final int getId() {
        return this.id;
    }

    public final int getSequence() {
        return this.sequence;
    }

    @NotNull
    public final String getTo() {
        return this.to;
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(@NotNull ForeignKeyWithSequence r3) {
        Intrinsics.h(r3, "other");
        int r4 = this.id - r3.id;
        if (r4 == 0) goto L5;
        return r4;
    L5:
        return this.sequence - r3.sequence;
    }
}
