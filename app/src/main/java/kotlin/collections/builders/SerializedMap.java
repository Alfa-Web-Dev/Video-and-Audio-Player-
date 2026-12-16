package kotlin.collections.builders;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.Externalizable;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lkotlin/collections/builders/SerializedMap;", "Ljava/io/Externalizable;", "", "map", "<init>", "(Ljava/util/Map;)V", "()V", "", "readResolve", "()Ljava/lang/Object;", "Ljava/io/ObjectOutput;", "output", "", "writeExternal", "(Ljava/io/ObjectOutput;)V", "Ljava/io/ObjectInput;", "input", "readExternal", "(Ljava/io/ObjectInput;)V", "a", "Ljava/util/Map;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class SerializedMap implements Externalizable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f86338b = null;
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map f86339a;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lkotlin/collections/builders/SerializedMap$Companion;", "", "<init>", "()V", "serialVersionUID", "", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f86338b = new Companion(null);
    }

    public SerializedMap(Map r3) {
        Intrinsics.h(r3, "map");
        this.f86339a = r3;
    }

    private final Object readResolve() {
        return this.f86339a;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput r6) {
        Intrinsics.h(r6, "input");
        byte r3 = r6.readByte();
        if (r3 != 0) goto L14;
        int r4 = r6.readInt();
        if (r4 < 0) goto L12;
        Map r5 = MapsKt.d(r4);
        int r7 = 0;
    L7:
        if (r7 >= r4) goto L9;
        r5.put(r6.readObject(), r6.readObject());
        r7 = r7 + 1;
        goto L7
    L9:
        this.f86339a = MapsKt.b(r5);
        return;
    L12:
        throw new InvalidObjectException("Illegal size value: " + r4 + '.');
    L14:
        throw new InvalidObjectException("Unsupported flags value: " + r3);
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput r4) {
        Intrinsics.h(r4, "output");
        r4.writeByte(0);
        r4.writeInt(this.f86339a.size());
        Iterator r3 = this.f86339a.entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        Map.Entry r5 = (Map.Entry) r3.next();
        r4.writeObject(r5.getKey());
        r4.writeObject(r5.getValue());
        goto L4
    }

    public SerializedMap() {
        this(MapsKt.j());
    }
}
