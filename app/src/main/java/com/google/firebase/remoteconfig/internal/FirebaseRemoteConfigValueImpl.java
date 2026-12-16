package com.google.firebase.remoteconfig.internal;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigValue;

/* JADX INFO: loaded from: classes4.dex */
public class FirebaseRemoteConfigValueImpl implements FirebaseRemoteConfigValue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f44623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f44624b;

    FirebaseRemoteConfigValueImpl(String r3, int r4) {
        this.f44623a = r3;
        this.f44624b = r4;
    }

    private String d() {
        return c().trim();
    }

    private void e() {
        if (this.f44623a == null) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Value is null, and cannot be converted to the desired type.");
    }

    @Override // com.google.firebase.remoteconfig.FirebaseRemoteConfigValue
    public long a() {
        if (this.f44624b != 0) goto L6;
        return 0;
    L6:
        String r3 = d();
        return Long.valueOf(r3).longValue();
    L9:
        e = move-exception;
        throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", new Object[]{r3, "long"}), e);
    }

    @Override // com.google.firebase.remoteconfig.FirebaseRemoteConfigValue
    public boolean b() {
        if (this.f44624b != 0) goto L5;
        return false;
    L5:
        String r3 = d();
        if (ConfigGetParameterHandler.f44562f.matcher(r3).matches() == false) goto L10;
        return true;
    L10:
        if (ConfigGetParameterHandler.f44563g.matcher(r3).matches() == false) goto L13;
        return false;
    L13:
        throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", new Object[]{r3, TypedValues.Custom.S_BOOLEAN}));
    }

    public String c() {
        if (this.f44624b != 0) goto L6;
        return "";
    L6:
        e();
        return this.f44623a;
    }

    @Override // com.google.firebase.remoteconfig.FirebaseRemoteConfigValue
    public int getSource() {
        return this.f44624b;
    }
}
