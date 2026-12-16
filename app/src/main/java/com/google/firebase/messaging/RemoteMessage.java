package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "RemoteMessageCreator")
@SafeParcelable.Reserved({1})
public final class RemoteMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RemoteMessage> CREATOR = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Bundle f44267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map f44268g;

    /* JADX INFO: renamed from: com.google.firebase.messaging.RemoteMessage$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface MessagePriority {
    }

    public static class Notification {
    }

    static {
        CREATOR = new RemoteMessageCreator();
    }

    public RemoteMessage(Bundle r3) {
        this.f44267f = r3;
    }

    public Map getData() {
        if (this.f44268g != null) goto L6;
        this.f44268g = Constants.MessagePayloadKeys.a(this.f44267f);
    L6:
        return this.f44268g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        RemoteMessageCreator.c(this, r3, r4);
    }
}
