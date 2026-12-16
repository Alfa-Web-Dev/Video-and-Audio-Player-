package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002J\u0010\u0010\u0004\u001a\u00020\u0003H¦B¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00028\u0000H¦\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlinx/coroutines/channels/ChannelIterator;", ExifInterface.LONGITUDE_EAST, "", "", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "next", "()Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ChannelIterator<E> {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object a(ChannelIterator r4, Continuation r5) {
            if ((r5 instanceof ChannelIterator$next0$1) == false) goto L7;
            ChannelIterator$next0$1 r3 = (ChannelIterator$next0$1) r5;
            int r6 = r3.f91322v;
            if ((r6 & Integer.MIN_VALUE) == 0) goto L7;
            r3.f91322v = r6 - Integer.MIN_VALUE;
        L8:
            Object r7 = r3.f91321u;
            Object r8 = IntrinsicsKt.g();
            int r9 = r3.f91322v;
            if (r9 == 0) goto L14;
            if (r9 != 1) goto L13;
            r4 = (ChannelIterator) r3.f91320t;
            ResultKt.b(r7);
        L18:
            if (((Boolean) r7).booleanValue() == false) goto L22;
            return r4.next();
        L22:
            throw new ClosedReceiveChannelException("Channel was closed");
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            ResultKt.b(r7);
            r3.f91320t = r4;
            r3.f91322v = 1;
            r7 = r4.a(r3);
            if (r7 != r8) goto L18;
            return r8;
        L7:
            r3 = new ChannelIterator$next0$1(r5);
            goto L8
        }
    }

    Object a(Continuation r3);

    Object next();
}
