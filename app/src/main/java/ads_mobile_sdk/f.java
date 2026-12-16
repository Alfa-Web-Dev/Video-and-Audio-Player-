package ads_mobile_sdk;

import ads_mobile_sdk.f;
import ads_mobile_sdk.f.a;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public abstract class f<MessageType extends f<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements g02 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient int f4197a;

    public static abstract class a<MessageType extends f<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements g02.a {
        public a() {
        }

        public static <T> void a(Iterable<T> r3, List<? super T> r4) {
            rk1.a(r3);
            if ((r3 instanceof wy2) == false) goto L6;
            r4.addAll((Collection) r3);
            return;
        L6:
            c(r3, r4);
        }

        private static void b(List r3, int r4) {
            String r5 = "Element at index " + (r3.size() - r4) + " is null.";
            int r6 = r3.size() - 1;
        L3:
            if (r6 < r4) goto L6;
            r3.remove(r6);
            r6 = r6 - 1;
            goto L3
        L6:
            throw new NullPointerException(r5);
        }

        private static void c(Iterable r4, List r5) {
            if ((r4 instanceof Collection) == false) goto L10;
            int r3 = ((Collection) r4).size();
            if ((r5 instanceof ArrayList) == false) goto L8;
            ((ArrayList) r5).ensureCapacity(r5.size() + r3);
            goto L10
        L8:
            if ((r5 instanceof l03) == false) goto L10;
            ((l03) r5).e(r5.size() + r3);
        L10:
            int r6 = r5.size();
            if ((r4 instanceof List) == true) goto L13;
        L20:
            Iterator r7 = r4.iterator();
        L22:
            if (r7.hasNext() == false) goto L34;
            Object r8 = r7.next();
            if (r8 != null) goto L26;
            b(r5, r6);
        L26:
            r5.add(r8);
            goto L22
        L34:
            return;
        L13:
            if ((r4 instanceof RandomAccess) == false) goto L20;
            List r9 = (List) r4;
            int r10 = r9.size();
            int r11 = 0;
        L15:
            if (r11 >= r10) goto L27;
            Object r12 = r9.get(r11);
            if (r12 != null) goto L19;
            b(r5, r6);
        L19:
            r5.add(r12);
            r11 = r11 + 1;
            goto L15
        }

        public static f64 a(g02 r3) {
            return new f64(r3);
        }
    }

    public f() {
        this.f4197a = 0;
    }

    public static <T> void a(Iterable<T> r3, List<? super T> r4) {
        a.a(r3, r4);
    }

    public abstract int a(mi3 r3);

    public f64 b() {
        return new f64(this);
    }

    public byte[] c() {
        int r3 = getSerializedSize();     // Catch: IOException -> L6
        if (r3 == 0) goto L5;
        byte[] r4 = new byte[r3];     // Catch: IOException -> L6
        e00 r5 = e00.b(r4);     // Catch: IOException -> L6
        a(r5);     // Catch: IOException -> L6
        r5.a();     // Catch: IOException -> L6
        return r4;
    L5:
        return rk1.f13845a;
    L6:
        e = move-exception;
        throw new RuntimeException(a("byte array"), e);
    }

    @Override // ads_mobile_sdk.g02
    public void writeTo(OutputStream r3) throws IOException {
        e00 r4 = e00.a(r3, e00.e(getSerializedSize()));
        a(r4);
        r4.b();
    }

    private String a(String r4) {
        return "Serializing " + getClass().getName() + " to a " + r4 + " threw an IOException (should never happen).";
    }
}
