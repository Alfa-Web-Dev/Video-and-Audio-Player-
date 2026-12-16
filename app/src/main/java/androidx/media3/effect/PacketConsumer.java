package androidx.media3.effect;

import androidx.media3.common.util.ExperimentalApi;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@ExperimentalApi
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0003\f\r\u000eJ\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H&J\u001c\u0010\u0007\u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H¦@¢\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\bH¦@¢\u0006\u0002\u0010\u000b¨\u0006\u000f"}, d2 = {"Landroidx/media3/effect/PacketConsumer;", "T", "", "tryQueuePacket", "", "packet", "Landroidx/media3/effect/PacketConsumer$Packet;", "queuePacket", "", "(Landroidx/media3/effect/PacketConsumer$Packet;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "release", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Packet", "Factory", "DefaultPacket", "lib-effect_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PacketConsumer<T> {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u0001HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0016\u0010\u0003\u001a\u00028\u0001X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Landroidx/media3/effect/PacketConsumer$DefaultPacket;", "T", "Landroidx/media3/effect/PacketConsumer$Packet;", HandleInvocationsFromAdViewer.KEY_PAYLOAD, "<init>", "(Ljava/lang/Object;)V", "getPayload", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Landroidx/media3/effect/PacketConsumer$DefaultPacket;", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "lib-effect_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class DefaultPacket<T> implements Packet<T> {
        private final T payload;

        public DefaultPacket(T r3) {
            this.payload = r3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DefaultPacket copy$default(DefaultPacket r3, Object r4, int r5, Object r6) {
            if ((r5 & 1) == 0) goto L6;
            r4 = r3.payload;
        L6:
            return r3.copy(r4);
        }

        public final T component1() {
            return this.payload;
        }

        @NotNull
        public final DefaultPacket<T> copy(T r3) {
            return new DefaultPacket(r3);
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof DefaultPacket) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.payload, ((DefaultPacket) r4).payload) == true) goto L11;
            return false;
        L11:
            return true;
        }

        @Override // androidx.media3.effect.PacketConsumer.Packet
        public T getPayload() {
            return this.payload;
        }

        public int hashCode() {
            T r3 = this.payload;
            if (r3 != null) goto L7;
            return 0;
        L7:
            return r3.hashCode();
        }

        @NotNull
        public String toString() {
            return "DefaultPacket(payload=" + this.payload + ')';
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u000e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004H&¨\u0006\u0005"}, d2 = {"Landroidx/media3/effect/PacketConsumer$Factory;", "T", "", "create", "Landroidx/media3/effect/PacketConsumer;", "lib-effect_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface Factory<T> {
        @NotNull
        PacketConsumer<T> create();
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\bf\u0018\u0000 \u0006*\u0004\b\u0001\u0010\u00012\u00020\u0002:\u0001\u0006R\u0012\u0010\u0003\u001a\u00028\u0001X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Landroidx/media3/effect/PacketConsumer$Packet;", "T", "", HandleInvocationsFromAdViewer.KEY_PAYLOAD, "getPayload", "()Ljava/lang/Object;", "Companion", "lib-effect_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface Packet<T> {

        @NotNull
        public static final Companion Companion = null;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0002\u0010\u00062\u0006\u0010\u0007\u001a\u0002H\u0006H\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Landroidx/media3/effect/PacketConsumer$Packet$Companion;", "", "<init>", "()V", "of", "Landroidx/media3/effect/PacketConsumer$Packet;", "T", HandleInvocationsFromAdViewer.KEY_PAYLOAD, "(Ljava/lang/Object;)Landroidx/media3/effect/PacketConsumer$Packet;", "lib-effect_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = null;

            static {
                $$INSTANCE = new Companion();
            }

            private Companion() {
            }

            @JvmStatic
            @NotNull
            public final <T> Packet<T> of(T r3) {
                return new DefaultPacket(r3);
            }
        }

        static {
            Companion = Companion.$$INSTANCE;
        }

        @JvmStatic
        @NotNull
        static <T> Packet<T> of(T r3) {
            return Companion.of(r3);
        }

        T getPayload();
    }

    @Nullable
    Object queuePacket(@NotNull Packet<T> r3, @NotNull Continuation<? super Unit> r4);

    @Nullable
    Object release(@NotNull Continuation<? super Unit> r3);

    boolean tryQueuePacket(@NotNull Packet<T> r3);
}
