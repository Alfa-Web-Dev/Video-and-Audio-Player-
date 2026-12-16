package com.google.firebase.messaging;

import android.text.TextUtils;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.Objects;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
final class TopicOperation {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f44294d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f44295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f44296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f44297c;

    static {
        f44294d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");
    }

    private TopicOperation(String r3, String r4) {
        this.f44295a = d(r4, r3);
        this.f44296b = r3;
        this.f44297c = r3 + "!" + r4;
    }

    static TopicOperation a(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return null;
    L5:
        String[] r4 = r3.split("!", -1);
        if (r4.length == 2) goto L9;
        return null;
    L9:
        return new TopicOperation(r4[0], r4[1]);
    }

    private static String d(String r3, String r4) {
        if (r3 != null) goto L4;
    L6:
        if (r3 == null) goto L11;
        if (f44294d.matcher(r3).matches() == false) goto L11;
        return r3;
    L11:
        throw new IllegalArgumentException(String.format("Invalid topic name: %s does not match the allowed format %s.", new Object[]{r3, "[a-zA-Z0-9-_.~%]{1,900}"}));
    L4:
        if (r3.startsWith("/topics/") == false) goto L6;
        Log.w("FirebaseMessaging", String.format("Format /topics/topic-name is deprecated. Only 'topic-name' should be used in %s.", new Object[]{r4}));
        r3 = r3.substring(8);
        goto L6
    }

    public static TopicOperation f(String r3) {
        return new TopicOperation(ExifInterface.LATITUDE_SOUTH, r3);
    }

    public String b() {
        return this.f44296b;
    }

    public String c() {
        return this.f44295a;
    }

    public String e() {
        return this.f44297c;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof TopicOperation) == true) goto L5;
        return false;
    L5:
        TopicOperation r5 = (TopicOperation) r4;
        if (this.f44295a.equals(r5.f44295a) == true) goto L8;
    L11:
        return false;
    L8:
        if (this.f44296b.equals(r5.f44296b) == false) goto L11;
        return true;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.f44296b, this.f44295a});
    }
}
