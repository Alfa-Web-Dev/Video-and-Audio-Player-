package com.google.android.gms.fido.fido2.api.common;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final enum RSAAlgorithm extends Enum<RSAAlgorithm> implements Algorithm {

    @NonNull
    @Deprecated
    public static final RSAAlgorithm LEGACY_RS1 = null;

    @NonNull
    public static final RSAAlgorithm PS256 = null;

    @NonNull
    public static final RSAAlgorithm PS384 = null;

    @NonNull
    public static final RSAAlgorithm PS512 = null;

    @NonNull
    public static final RSAAlgorithm RS1 = null;

    @NonNull
    public static final RSAAlgorithm RS256 = null;

    @NonNull
    public static final RSAAlgorithm RS384 = null;

    @NonNull
    public static final RSAAlgorithm RS512 = null;
    private static final /* synthetic */ RSAAlgorithm[] zza = null;
    private final int zzb;

    static {
        RSAAlgorithm r3 = new RSAAlgorithm("RS256", 0, -257);
        RS256 = r3;
        RSAAlgorithm r4 = new RSAAlgorithm("RS384", 1, -258);
        RS384 = r4;
        RSAAlgorithm r5 = new RSAAlgorithm("RS512", 2, -259);
        RS512 = r5;
        RSAAlgorithm r6 = new RSAAlgorithm("LEGACY_RS1", 3, -262);
        LEGACY_RS1 = r6;
        RSAAlgorithm r7 = new RSAAlgorithm("PS256", 4, -37);
        PS256 = r7;
        RSAAlgorithm r8 = new RSAAlgorithm("PS384", 5, -38);
        PS384 = r8;
        RSAAlgorithm r9 = new RSAAlgorithm("PS512", 6, -39);
        PS512 = r9;
        RSAAlgorithm r10 = new RSAAlgorithm("RS1", 7, -65535);
        RS1 = r10;
        zza = new RSAAlgorithm[]{r3, r4, r5, r6, r7, r8, r9, r10};
    }

    private RSAAlgorithm(String r3, int r4, int r5) {
        super(r3, r4);
        this.zzb = r5;
    }

    @NonNull
    public static RSAAlgorithm valueOf(@NonNull String r3) {
        return (RSAAlgorithm) Enum.valueOf(RSAAlgorithm.class, r3);
    }

    @NonNull
    public static RSAAlgorithm[] values() {
        return (RSAAlgorithm[]) zza.clone();
    }

    @Override // com.google.android.gms.fido.fido2.api.common.Algorithm
    public int getAlgoValue() {
        return this.zzb;
    }
}
