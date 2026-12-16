package org.slf4j;

import org.slf4j.helpers.BasicMarkerFactory;
import org.slf4j.helpers.Util;
import org.slf4j.impl.StaticMarkerBinder;

/* JADX INFO: loaded from: classes4.dex */
public class MarkerFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static IMarkerFactory f99674a;

    static {
        f99674a = a();     // Catch: Exception -> L4 NoClassDefFoundError -> L6
        return;
    L4:
        e = move-exception;
        Util.d("Unexpected failure while binding MarkerFactory", e);
        return;
    L6:
        f99674a = new BasicMarkerFactory();
    }

    private static IMarkerFactory a() {
        return StaticMarkerBinder.getSingleton().getMarkerFactory();
    L5:
        return StaticMarkerBinder.SINGLETON.getMarkerFactory();
    }
}
