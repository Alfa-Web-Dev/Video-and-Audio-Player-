package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
final class zzlc extends zzlg {
    private final int zzc;

    zzlc(byte[] r3, int r4, int r5) {
        super(r3);
        zzlh.zzj(0, r5, r3.length);
        this.zzc = r5;
    }

    @Override // com.google.android.gms.internal.measurement.zzlg, com.google.android.gms.internal.measurement.zzlh
    public final byte zza(int r6) {
        int r3 = this.zzc;
        if (((r3 - (r6 + 1)) | r6) >= 0) goto L10;
        if (r6 >= 0) goto L7;
        StringBuilder r4 = new StringBuilder(String.valueOf(r6).length() + 11);
        r4.append("Index < 0: ");
        r4.append(r6);
        throw new ArrayIndexOutOfBoundsException(r4.toString());
    L7:
        int r5 = String.valueOf(r6).length();
        StringBuilder r7 = new StringBuilder((r5 + 18) + String.valueOf(r3).length());
        r7.append("Index > length: ");
        r7.append(r6);
        r7.append(", ");
        r7.append(r3);
        throw new ArrayIndexOutOfBoundsException(r7.toString());
    L10:
        return this.zza[r6];
    }

    @Override // com.google.android.gms.internal.measurement.zzlg, com.google.android.gms.internal.measurement.zzlh
    final byte zzb(int r3) {
        return this.zza[r3];
    }

    @Override // com.google.android.gms.internal.measurement.zzlg, com.google.android.gms.internal.measurement.zzlh
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzlg
    protected final int zzd() {
        return 0;
    }
}
