package io.ktor.util;

import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
@InternalAPI
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/util/AlwaysFailNonceManager;", "Lio/ktor/util/NonceManager;", "<init>", "()V", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AlwaysFailNonceManager implements NonceManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AlwaysFailNonceManager f83807a = null;

    static {
        f83807a = new AlwaysFailNonceManager();
    }

    private AlwaysFailNonceManager() {
    }
}
