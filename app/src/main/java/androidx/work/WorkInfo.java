package androidx.work;

import androidx.annotation.IntRange;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.RendererCapabilities;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 12\u00020\u0001:\u0003123B\u0081\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0016\u001a\u00020\r¢\u0006\u0002\u0010\u0017J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010/\u001a\u00020\rH\u0016J\b\u00100\u001a\u00020\bH\u0016R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0015\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0013\u0010\f\u001a\u00020\r8\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0016\u001a\u00020\r8\u0007¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u00064"}, d2 = {"Landroidx/work/WorkInfo;", "", "id", "Ljava/util/UUID;", "state", "Landroidx/work/WorkInfo$State;", "tags", "", "", "outputData", "Landroidx/work/Data;", "progress", "runAttemptCount", "", "generation", "constraints", "Landroidx/work/Constraints;", "initialDelayMillis", "", "periodicityInfo", "Landroidx/work/WorkInfo$PeriodicityInfo;", "nextScheduleTimeMillis", "stopReason", "(Ljava/util/UUID;Landroidx/work/WorkInfo$State;Ljava/util/Set;Landroidx/work/Data;Landroidx/work/Data;IILandroidx/work/Constraints;JLandroidx/work/WorkInfo$PeriodicityInfo;JI)V", "getConstraints", "()Landroidx/work/Constraints;", "getGeneration", "()I", "getId", "()Ljava/util/UUID;", "getInitialDelayMillis", "()J", "getNextScheduleTimeMillis", "getOutputData", "()Landroidx/work/Data;", "getPeriodicityInfo", "()Landroidx/work/WorkInfo$PeriodicityInfo;", "getProgress", "getRunAttemptCount", "getState", "()Landroidx/work/WorkInfo$State;", "getStopReason", "getTags", "()Ljava/util/Set;", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "PeriodicityInfo", "State", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WorkInfo {

    @NotNull
    public static final Companion Companion = null;
    public static final int STOP_REASON_APP_STANDBY = 12;
    public static final int STOP_REASON_BACKGROUND_RESTRICTION = 11;
    public static final int STOP_REASON_CANCELLED_BY_APP = 1;
    public static final int STOP_REASON_CONSTRAINT_BATTERY_NOT_LOW = 5;
    public static final int STOP_REASON_CONSTRAINT_CHARGING = 6;
    public static final int STOP_REASON_CONSTRAINT_CONNECTIVITY = 7;
    public static final int STOP_REASON_CONSTRAINT_DEVICE_IDLE = 8;
    public static final int STOP_REASON_CONSTRAINT_STORAGE_NOT_LOW = 9;
    public static final int STOP_REASON_DEVICE_STATE = 4;
    public static final int STOP_REASON_ESTIMATED_APP_LAUNCH_TIME_CHANGED = 15;
    public static final int STOP_REASON_NOT_STOPPED = -256;
    public static final int STOP_REASON_PREEMPT = 2;
    public static final int STOP_REASON_QUOTA = 10;
    public static final int STOP_REASON_SYSTEM_PROCESSING = 14;
    public static final int STOP_REASON_TIMEOUT = 3;
    public static final int STOP_REASON_UNKNOWN = -512;
    public static final int STOP_REASON_USER = 13;

    @NotNull
    private final Constraints constraints;
    private final int generation;

    @NotNull
    private final UUID id;
    private final long initialDelayMillis;
    private final long nextScheduleTimeMillis;

    @NotNull
    private final Data outputData;

    @Nullable
    private final PeriodicityInfo periodicityInfo;

    @NotNull
    private final Data progress;
    private final int runAttemptCount;

    @NotNull
    private final State state;
    private final int stopReason;

    @NotNull
    private final Set<String> tags;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Landroidx/work/WorkInfo$Companion;", "", "()V", "STOP_REASON_APP_STANDBY", "", "STOP_REASON_BACKGROUND_RESTRICTION", "STOP_REASON_CANCELLED_BY_APP", "STOP_REASON_CONSTRAINT_BATTERY_NOT_LOW", "STOP_REASON_CONSTRAINT_CHARGING", "STOP_REASON_CONSTRAINT_CONNECTIVITY", "STOP_REASON_CONSTRAINT_DEVICE_IDLE", "STOP_REASON_CONSTRAINT_STORAGE_NOT_LOW", "STOP_REASON_DEVICE_STATE", "STOP_REASON_ESTIMATED_APP_LAUNCH_TIME_CHANGED", "STOP_REASON_NOT_STOPPED", "STOP_REASON_PREEMPT", "STOP_REASON_QUOTA", "STOP_REASON_SYSTEM_PROCESSING", "STOP_REASON_TIMEOUT", "STOP_REASON_UNKNOWN", "STOP_REASON_USER", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0010"}, d2 = {"Landroidx/work/WorkInfo$PeriodicityInfo;", "", "repeatIntervalMillis", "", "flexIntervalMillis", "(JJ)V", "getFlexIntervalMillis", "()J", "getRepeatIntervalMillis", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class PeriodicityInfo {
        private final long flexIntervalMillis;
        private final long repeatIntervalMillis;

        public PeriodicityInfo(long r3, long r4) {
            this.repeatIntervalMillis = r3;
            this.flexIntervalMillis = r4;
        }

        public boolean equals(@Nullable Object r7) {
            if (this != r7) goto L6;
            return true;
        L6:
            if (r7 != null) goto L8;
        L15:
            return false;
        L8:
            if (Intrinsics.c(PeriodicityInfo.class, r7.getClass()) == false) goto L15;
            PeriodicityInfo r8 = (PeriodicityInfo) r7;
            if (r8.repeatIntervalMillis != this.repeatIntervalMillis) goto L15;
            if (r8.flexIntervalMillis != this.flexIntervalMillis) goto L15;
            return true;
        }

        public final long getFlexIntervalMillis() {
            return this.flexIntervalMillis;
        }

        public final long getRepeatIntervalMillis() {
            return this.repeatIntervalMillis;
        }

        public int hashCode() {
            return (Long.hashCode(this.repeatIntervalMillis) * 31) + Long.hashCode(this.flexIntervalMillis);
        }

        @NotNull
        public String toString() {
            return "PeriodicityInfo{repeatIntervalMillis=" + this.repeatIntervalMillis + ", flexIntervalMillis=" + this.flexIntervalMillis + '}';
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Landroidx/work/WorkInfo$State;", "", "(Ljava/lang/String;I)V", "isFinished", "", "()Z", "ENQUEUED", "RUNNING", "SUCCEEDED", "FAILED", "BLOCKED", "CANCELLED", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State BLOCKED = null;
        public static final State CANCELLED = null;
        public static final State ENQUEUED = null;
        public static final State FAILED = null;
        public static final State RUNNING = null;
        public static final State SUCCEEDED = null;

        private static final /* synthetic */ State[] $values() {
            return new State[]{ENQUEUED, RUNNING, SUCCEEDED, FAILED, BLOCKED, CANCELLED};
        }

        static {
            ENQUEUED = new State("ENQUEUED", 0);
            RUNNING = new State("RUNNING", 1);
            SUCCEEDED = new State("SUCCEEDED", 2);
            FAILED = new State("FAILED", 3);
            BLOCKED = new State("BLOCKED", 4);
            CANCELLED = new State("CANCELLED", 5);
            $VALUES = $values();
        }

        private State(String r3, int r4) {
            super(r3, r4);
        }

        public static State valueOf(String r3) {
            return (State) Enum.valueOf(State.class, r3);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        public final boolean isFinished() {
            if (this != SUCCEEDED) goto L5;
            return true;
        L5:
            if (this != FAILED) goto L7;
            return true;
        L7:
            if (this == CANCELLED) goto L14;
            return false;
        L14:
            return true;
        }
    }

    static {
        Companion = new Companion(null);
    }

    @JvmOverloads
    public WorkInfo(@NotNull UUID r19, @NotNull State r20, @NotNull Set<String> r21) {
        Intrinsics.h(r19, "id");
        Intrinsics.h(r20, "state");
        Intrinsics.h(r21, "tags");
        Data r5 = null;
        Data r6 = null;
        int r7 = 0;
        int r8 = 0;
        Constraints r9 = null;
        long r10 = 0;
        PeriodicityInfo r12 = null;
        long r13 = 0;
        int r15 = 0;
        this(r19, r20, r21, r5, r6, r7, r8, r9, r10, r12, r13, r15, 4088, null);
    }

    public boolean equals(@Nullable Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if (r6 != null) goto L8;
    L45:
        return false;
    L8:
        if (Intrinsics.c(WorkInfo.class, r6.getClass()) == false) goto L45;
        WorkInfo r7 = (WorkInfo) r6;
        if (this.runAttemptCount == r7.runAttemptCount) goto L14;
        return false;
    L14:
        if (this.generation == r7.generation) goto L17;
        return false;
    L17:
        if (Intrinsics.c(this.id, r7.id) == true) goto L20;
        return false;
    L20:
        if (this.state == r7.state) goto L23;
        return false;
    L23:
        if (Intrinsics.c(this.outputData, r7.outputData) == true) goto L26;
        return false;
    L26:
        if (Intrinsics.c(this.constraints, r7.constraints) == true) goto L29;
        return false;
    L29:
        if (this.initialDelayMillis == r7.initialDelayMillis) goto L32;
        return false;
    L32:
        if (Intrinsics.c(this.periodicityInfo, r7.periodicityInfo) == true) goto L35;
        return false;
    L35:
        if (this.nextScheduleTimeMillis == r7.nextScheduleTimeMillis) goto L38;
        return false;
    L38:
        if (this.stopReason == r7.stopReason) goto L41;
        return false;
    L41:
        if (Intrinsics.c(this.tags, r7.tags) == true) goto L44;
        return false;
    L44:
        return Intrinsics.c(this.progress, r7.progress);
    }

    @NotNull
    public final Constraints getConstraints() {
        return this.constraints;
    }

    public final int getGeneration() {
        return this.generation;
    }

    @NotNull
    public final UUID getId() {
        return this.id;
    }

    public final long getInitialDelayMillis() {
        return this.initialDelayMillis;
    }

    public final long getNextScheduleTimeMillis() {
        return this.nextScheduleTimeMillis;
    }

    @NotNull
    public final Data getOutputData() {
        return this.outputData;
    }

    @Nullable
    public final PeriodicityInfo getPeriodicityInfo() {
        return this.periodicityInfo;
    }

    @NotNull
    public final Data getProgress() {
        return this.progress;
    }

    @IntRange(from = 0)
    public final int getRunAttemptCount() {
        return this.runAttemptCount;
    }

    @NotNull
    public final State getState() {
        return this.state;
    }

    @RequiresApi(31)
    public final int getStopReason() {
        return this.stopReason;
    }

    @NotNull
    public final Set<String> getTags() {
        return this.tags;
    }

    public int hashCode() {
        int r3 = ((((((((((((((((this.id.hashCode() * 31) + this.state.hashCode()) * 31) + this.outputData.hashCode()) * 31) + this.tags.hashCode()) * 31) + this.progress.hashCode()) * 31) + this.runAttemptCount) * 31) + this.generation) * 31) + this.constraints.hashCode()) * 31) + Long.hashCode(this.initialDelayMillis)) * 31;
        PeriodicityInfo r4 = this.periodicityInfo;
        if (r4 == null) goto L5;
        int r5 = r4.hashCode();
    L7:
        return ((((r3 + r5) * 31) + Long.hashCode(this.nextScheduleTimeMillis)) * 31) + Integer.hashCode(this.stopReason);
    L5:
        r5 = 0;
        goto L7
    }

    @NotNull
    public String toString() {
        return "WorkInfo{id='" + this.id + "', state=" + this.state + ", outputData=" + this.outputData + ", tags=" + this.tags + ", progress=" + this.progress + ", runAttemptCount=" + this.runAttemptCount + ", generation=" + this.generation + ", constraints=" + this.constraints + ", initialDelayMillis=" + this.initialDelayMillis + ", periodicityInfo=" + this.periodicityInfo + ", nextScheduleTimeMillis=" + this.nextScheduleTimeMillis + "}, stopReason=" + this.stopReason;
    }

    @JvmOverloads
    public WorkInfo(@NotNull UUID r19, @NotNull State r20, @NotNull Set<String> r21, @NotNull Data r22) {
        Intrinsics.h(r19, "id");
        Intrinsics.h(r20, "state");
        Intrinsics.h(r21, "tags");
        Intrinsics.h(r22, "outputData");
        Data r6 = null;
        int r7 = 0;
        int r8 = 0;
        Constraints r9 = null;
        long r10 = 0;
        PeriodicityInfo r12 = null;
        long r13 = 0;
        int r15 = 0;
        this(r19, r20, r21, r22, r6, r7, r8, r9, r10, r12, r13, r15, 4080, null);
    }

    @JvmOverloads
    public WorkInfo(@NotNull UUID r19, @NotNull State r20, @NotNull Set<String> r21, @NotNull Data r22, @NotNull Data r23) {
        Intrinsics.h(r19, "id");
        Intrinsics.h(r20, "state");
        Intrinsics.h(r21, "tags");
        Intrinsics.h(r22, "outputData");
        Intrinsics.h(r23, "progress");
        int r7 = 0;
        int r8 = 0;
        Constraints r9 = null;
        long r10 = 0;
        PeriodicityInfo r12 = null;
        long r13 = 0;
        int r15 = 0;
        this(r19, r20, r21, r22, r23, r7, r8, r9, r10, r12, r13, r15, 4064, null);
    }

    @JvmOverloads
    public WorkInfo(@NotNull UUID r19, @NotNull State r20, @NotNull Set<String> r21, @NotNull Data r22, @NotNull Data r23, int r24) {
        Intrinsics.h(r19, "id");
        Intrinsics.h(r20, "state");
        Intrinsics.h(r21, "tags");
        Intrinsics.h(r22, "outputData");
        Intrinsics.h(r23, "progress");
        int r8 = 0;
        Constraints r9 = null;
        long r10 = 0;
        PeriodicityInfo r12 = null;
        long r13 = 0;
        int r15 = 0;
        this(r19, r20, r21, r22, r23, r24, r8, r9, r10, r12, r13, r15, 4032, null);
    }

    @JvmOverloads
    public WorkInfo(@NotNull UUID r19, @NotNull State r20, @NotNull Set<String> r21, @NotNull Data r22, @NotNull Data r23, int r24, int r25) {
        Intrinsics.h(r19, "id");
        Intrinsics.h(r20, "state");
        Intrinsics.h(r21, "tags");
        Intrinsics.h(r22, "outputData");
        Intrinsics.h(r23, "progress");
        Constraints r9 = null;
        long r10 = 0;
        PeriodicityInfo r12 = null;
        long r13 = 0;
        int r15 = 0;
        this(r19, r20, r21, r22, r23, r24, r25, r9, r10, r12, r13, r15, 3968, null);
    }

    @JvmOverloads
    public WorkInfo(@NotNull UUID r19, @NotNull State r20, @NotNull Set<String> r21, @NotNull Data r22, @NotNull Data r23, int r24, int r25, @NotNull Constraints r26) {
        Intrinsics.h(r19, "id");
        Intrinsics.h(r20, "state");
        Intrinsics.h(r21, "tags");
        Intrinsics.h(r22, "outputData");
        Intrinsics.h(r23, "progress");
        Intrinsics.h(r26, "constraints");
        long r10 = 0;
        PeriodicityInfo r12 = null;
        long r13 = 0;
        int r15 = 0;
        this(r19, r20, r21, r22, r23, r24, r25, r26, r10, r12, r13, r15, 3840, null);
    }

    @JvmOverloads
    public WorkInfo(@NotNull UUID r19, @NotNull State r20, @NotNull Set<String> r21, @NotNull Data r22, @NotNull Data r23, int r24, int r25, @NotNull Constraints r26, long r27) {
        Intrinsics.h(r19, "id");
        Intrinsics.h(r20, "state");
        Intrinsics.h(r21, "tags");
        Intrinsics.h(r22, "outputData");
        Intrinsics.h(r23, "progress");
        Intrinsics.h(r26, "constraints");
        PeriodicityInfo r12 = null;
        long r13 = 0;
        int r15 = 0;
        this(r19, r20, r21, r22, r23, r24, r25, r26, r27, r12, r13, r15, RendererCapabilities.AUDIO_OFFLOAD_SUPPORT_MASK, null);
    }

    @JvmOverloads
    public WorkInfo(@NotNull UUID r19, @NotNull State r20, @NotNull Set<String> r21, @NotNull Data r22, @NotNull Data r23, int r24, int r25, @NotNull Constraints r26, long r27, @Nullable PeriodicityInfo r29) {
        Intrinsics.h(r19, "id");
        Intrinsics.h(r20, "state");
        Intrinsics.h(r21, "tags");
        Intrinsics.h(r22, "outputData");
        Intrinsics.h(r23, "progress");
        Intrinsics.h(r26, "constraints");
        long r13 = 0;
        int r15 = 0;
        this(r19, r20, r21, r22, r23, r24, r25, r26, r27, r29, r13, r15, 3072, null);
    }

    @JvmOverloads
    public WorkInfo(@NotNull UUID r19, @NotNull State r20, @NotNull Set<String> r21, @NotNull Data r22, @NotNull Data r23, int r24, int r25, @NotNull Constraints r26, long r27, @Nullable PeriodicityInfo r29, long r30) {
        Intrinsics.h(r19, "id");
        Intrinsics.h(r20, "state");
        Intrinsics.h(r21, "tags");
        Intrinsics.h(r22, "outputData");
        Intrinsics.h(r23, "progress");
        Intrinsics.h(r26, "constraints");
        int r15 = 0;
        this(r19, r20, r21, r22, r23, r24, r25, r26, r27, r29, r30, r15, 2048, null);
    }

    @JvmOverloads
    public WorkInfo(@NotNull UUID r3, @NotNull State r4, @NotNull Set<String> r5, @NotNull Data r6, @NotNull Data r7, int r8, int r9, @NotNull Constraints r10, long r11, @Nullable PeriodicityInfo r12, long r13, int r15) {
        Intrinsics.h(r3, "id");
        Intrinsics.h(r4, "state");
        Intrinsics.h(r5, "tags");
        Intrinsics.h(r6, "outputData");
        Intrinsics.h(r7, "progress");
        Intrinsics.h(r10, "constraints");
        this.id = r3;
        this.state = r4;
        this.tags = r5;
        this.outputData = r6;
        this.progress = r7;
        this.runAttemptCount = r8;
        this.generation = r9;
        this.constraints = r10;
        this.initialDelayMillis = r11;
        this.periodicityInfo = r12;
        this.nextScheduleTimeMillis = r13;
        this.stopReason = r15;
    }

    public /* synthetic */ WorkInfo(UUID r19, State r20, Set r21, Data r22, Data r23, int r24, int r25, Constraints r26, long r27, PeriodicityInfo r29, long r30, int r32, int r33, DefaultConstructorMarker r34) {
        if ((r33 & 8) == 0) goto L5;
        Data r3 = Data.EMPTY;
        Intrinsics.g(r3, "EMPTY");
        Data r7 = r3;
    L7:
        if ((r33 & 16) == 0) goto L9;
        Data r4 = Data.EMPTY;
        Intrinsics.g(r4, "EMPTY");
        Data r8 = r4;
    L11:
        if ((r33 & 32) == 0) goto L13;
        int r9 = 0;
    L15:
        if ((r33 & 64) == 0) goto L17;
        int r10 = 0;
    L19:
        if ((r33 & 128) == 0) goto L21;
        Constraints r11 = Constraints.NONE;
    L23:
        if ((r33 & 256) == 0) goto L25;
        long r12 = 0;
    L27:
        if ((r33 & 512) == 0) goto L29;
        PeriodicityInfo r14 = null;
    L31:
        if ((r33 & 1024) == 0) goto L33;
        long r15 = Long.MAX_VALUE;
    L35:
        if ((r33 & 2048) == 0) goto L38;
        int r17 = -256;
    L39:
        this(r19, r20, r21, r7, r8, r9, r10, r11, r12, r14, r15, r17);
        return;
    L38:
        r17 = r32;
        goto L39
    L33:
        r15 = r30;
        goto L35
    L29:
        r14 = r29;
        goto L31
    L25:
        r12 = r27;
        goto L27
    L21:
        r11 = r26;
        goto L23
    L17:
        r10 = r25;
        goto L19
    L13:
        r9 = r24;
        goto L15
    L9:
        r8 = r23;
        goto L11
    L5:
        r7 = r22;
        goto L7
    }
}
