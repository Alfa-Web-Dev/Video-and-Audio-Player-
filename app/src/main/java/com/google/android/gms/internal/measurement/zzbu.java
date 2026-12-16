package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
final class zzbu extends zzca {
    private final String zzc;
    private final int zzd;
    private final int zze;

    /* synthetic */ zzbu(String r3, boolean r4, int r5, zzbr r6, zzbs r7, int r8, byte[] r9) {
        this.zzc = r3;
        this.zzd = r5;
        this.zze = r8;
    }

    public final boolean equals(Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof zzca) == false) goto L18;
        zzca r7 = (zzca) r6;
        if (this.zzc.equals(r7.zza()) == false) goto L18;
        r7.zzb();
        int r3 = this.zzd;
        int r4 = r7.zze();
        if (r3 == 0) goto L17;
        if (r3 != r4) goto L18;
        r7.zzc();
        r7.zzd();
        int r5 = this.zze;
        int r8 = r7.zzf();
        if (r5 == 0) goto L16;
        if (r8 != 1) goto L18;
        return true;
    L16:
        throw null;
    L17:
        throw null;
    L18:
        return false;
    }

    public final int hashCode() {
        int r3 = this.zzc.hashCode() ^ 1000003;
        int r4 = this.zzd;
        if (r4 == 0) goto L9;
        int r5 = (((r3 * 1000003) ^ 1237) * 1000003) ^ r4;
        if (this.zze != 0) goto L7;
        throw null;
    L7:
        return (r5 * 583896283) ^ 1;
    L9:
        throw null;
    }

    public final String toString() {
        int r3 = this.zzd;
        String r4 = "null";
        if (r3 != 1) goto L5;
        String r5 = "ALL_CHECKS";
    L16:
        if (this.zze != 1) goto L19;
        r4 = "READ_AND_WRITE";
    L19:
        String r6 = this.zzc;
        StringBuilder r7 = new StringBuilder(((((String.valueOf(r6).length() + 73) + r5.length()) + 91) + r4.length()) + 1);
        r7.append("FileComplianceOptions{fileOwner=");
        r7.append(r6);
        r7.append(", hasDifferentDmaOwner=false, fileChecks=");
        r7.append(r5);
        r7.append(", dataForwardingNotAllowedResolver=null, multipleProductIdGroupsResolver=null, filePurpose=");
        r7.append(r4);
        r7.append("}");
        return r7.toString();
    L5:
        if (r3 != 2) goto L7;
        r5 = "SKIP_COMPLIANCE_CHECK";
        goto L16
    L7:
        if (r3 != 3) goto L9;
        r5 = "SKIP_SECURITY_CHECK";
        goto L16
    L9:
        if (r3 == 4) goto L11;
        r5 = "null";
        goto L16
    L11:
        r5 = "NO_CHECKS";
        goto L16
    }

    @Override // com.google.android.gms.internal.measurement.zzca
    public final String zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzca
    public final boolean zzb() {
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzca
    public final zzbr zzc() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.zzca
    public final zzbs zzd() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.zzca
    public final int zze() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.measurement.zzca
    public final int zzf() {
        return this.zze;
    }
}
