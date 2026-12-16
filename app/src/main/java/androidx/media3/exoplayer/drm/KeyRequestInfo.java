package androidx.media3.exoplayer.drm;

import androidx.annotation.Nullable;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.source.LoadEventInfo;
import com.google.common.collect.ImmutableList;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.List;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class KeyRequestInfo {
    public final ImmutableList<LoadEventInfo> loadInfos;

    @Nullable
    public final ImmutableList<DrmInitData.SchemeData> schemeDatas;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.KeyRequestInfo$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private final ImmutableList.Builder<LoadEventInfo> loadEventInfos;
        private ImmutableList<DrmInitData.SchemeData> schemeDatas;

        public Builder() {
            this.loadEventInfos = ImmutableList.u();
        }

        static /* synthetic */ ImmutableList.Builder access$100(Builder r3) {
            return r3.loadEventInfos;
        }

        static /* synthetic */ ImmutableList access$200(Builder r3) {
            return r3.schemeDatas;
        }

        @CanIgnoreReturnValue
        public Builder addLoadInfo(LoadEventInfo r3) {
            this.loadEventInfos.i(r3);
            return this;
        }

        @SideEffectFree
        public KeyRequestInfo build() {
            return new KeyRequestInfo(this, null);
        }

        @CanIgnoreReturnValue
        public Builder setSchemeDatas(List<DrmInitData.SchemeData> r3) {
            this.schemeDatas = ImmutableList.y(r3);
            return this;
        }
    }

    /* synthetic */ KeyRequestInfo(Builder r3, AnonymousClass1 r4) {
        this(r3);
    }

    private KeyRequestInfo(Builder r3) {
        this.loadInfos = Builder.access$100(r3).m();
        this.schemeDatas = Builder.access$200(r3);
    }
}
