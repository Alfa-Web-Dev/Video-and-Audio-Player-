package org.slf4j.helpers;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.slf4j.IMarkerFactory;

/* JADX INFO: loaded from: classes4.dex */
public class BasicMarkerFactory implements IMarkerFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentMap f99701a;

    public BasicMarkerFactory() {
        this.f99701a = new ConcurrentHashMap();
    }
}
