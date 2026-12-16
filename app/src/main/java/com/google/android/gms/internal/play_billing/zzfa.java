package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.zzez;
import com.google.android.gms.internal.play_billing.zzfa;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzfa<MessageType extends zzfa<MessageType, BuilderType>, BuilderType extends zzez<MessageType, BuilderType>> implements zzhr {
    protected transient int zza;

    public zzfa() {
        this.zza = 0;
    }

    protected static void zzk(Iterable r4, List r5) {
        int r3 = ((Collection) r4).size();
        if ((r5 instanceof ArrayList) == false) goto L6;
        ((ArrayList) r5).ensureCapacity(r5.size() + r3);
    L8:
        int r6 = r5.size();
        List r7 = (List) r4;
        int r8 = r7.size();
        int r9 = 0;
    L9:
        if (r9 >= r8) goto L19;
        Object r10 = r7.get(r9);
        if (r10 == null) goto L12;
        r5.add(r10);
        r9 = r9 + 1;
        goto L9
    L12:
        String r11 = "Element at index " + (r5.size() - r6) + " is null.";
        int r12 = r5.size();
    L13:
        r12 = r12 - 1;
        if (r12 < r6) goto L17;
        r5.remove(r12);
        goto L13
    L17:
        throw new NullPointerException(r11);
    L19:
        return;
    L6:
        if ((r5 instanceof zzhz) == false) goto L8;
        ((zzhz) r5).zzf(r5.size() + r3);
        goto L8
    }

    public final byte[] zzQ() {
        int r3 = zzn();     // Catch: IOException -> L4
        byte[] r4 = new byte[r3];     // Catch: IOException -> L4
        zzfu r5 = new zzfu(r4, 0, r3);     // Catch: IOException -> L4
        zzD(r5);     // Catch: IOException -> L4
        r5.zzA();     // Catch: IOException -> L4
        return r4;
    L4:
        e = move-exception;
        throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
    }

    int zzi(zzib r3) {
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhr
    public final zzfp zzj() {
        int r3 = zzn();     // Catch: IOException -> L4
        zzfp r4 = zzfp.zza;     // Catch: IOException -> L4
        byte[] r5 = new byte[r3];     // Catch: IOException -> L4
        zzfu r6 = new zzfu(r5, 0, r3);     // Catch: IOException -> L4
        zzD(r6);     // Catch: IOException -> L4
        return zzfl.zza(r6, r5);
    L4:
        e = move-exception;
        throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e);
    }
}
