package com.google.api.client.util.store;

import com.google.api.client.util.Maps;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractDataStoreFactory implements DataStoreFactory {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f35622c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Lock f35623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f35624b;

    static {
        f35622c = Pattern.compile("\\w{1,30}");
    }

    public AbstractDataStoreFactory() {
        this.f35623a = new ReentrantLock();
        this.f35624b = Maps.a();
    }
}
