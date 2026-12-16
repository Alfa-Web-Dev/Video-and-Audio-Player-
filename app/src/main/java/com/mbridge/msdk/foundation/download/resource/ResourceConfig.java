package com.mbridge.msdk.foundation.download.resource;

import com.mbridge.msdk.foundation.download.DownloadResourceType;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: loaded from: classes5.dex */
public class ResourceConfig {
    private long maxStorageSpace;
    private Map<String, Long> maxStorageSpacePerResourceType;
    private long maxStorageTime;
    private Map<String, Long> maxStorageTimePerResourceType;
    private Queue<ResourceStrategy> resourceStrategyQueue;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.download.resource.ResourceConfig$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {
        private long maxStorageSpace;
        private Map<String, Long> maxStorageSpacePerResourceType;
        private long maxStorageTime;
        private Map<String, Long> maxStorageTimePerResourceType;
        private Queue<ResourceStrategy> resourceStrategyQueue;

        public Builder() {
        }

        static /* synthetic */ long access$000(Builder r3) {
            return r3.maxStorageSpace;
        }

        static /* synthetic */ long access$100(Builder r3) {
            return r3.maxStorageTime;
        }

        static /* synthetic */ Map access$200(Builder r3) {
            return r3.maxStorageSpacePerResourceType;
        }

        static /* synthetic */ Map access$300(Builder r3) {
            return r3.maxStorageTimePerResourceType;
        }

        static /* synthetic */ Queue access$400(Builder r3) {
            return r3.resourceStrategyQueue;
        }

        public Builder addMaxStorageSpace(DownloadResourceType r3, long r4) {
            if (this.maxStorageSpacePerResourceType != null) goto L5;
            this.maxStorageSpacePerResourceType = new HashMap();
        L5:
            this.maxStorageSpacePerResourceType.put(r3.name(), Long.valueOf(r4));
            return this;
        }

        public Builder addMaxStorageTime(DownloadResourceType r3, long r4) {
            if (this.maxStorageTimePerResourceType != null) goto L5;
            this.maxStorageTimePerResourceType = new HashMap();
        L5:
            this.maxStorageTimePerResourceType.put(r3.name(), Long.valueOf(r4));
            return this;
        }

        public Builder addResourceStrategy(ResourceStrategy r3) {
            if (this.resourceStrategyQueue != null) goto L5;
            this.resourceStrategyQueue = new ArrayDeque();
        L5:
            this.resourceStrategyQueue.add(r3);
            return this;
        }

        public ResourceConfig build() {
            return new ResourceConfig(this, null);
        }

        public Builder setMaxStorageSpace(long r3) {
            this.maxStorageSpace = r3;
            return this;
        }

        public Builder setMaxStorageTime(long r3) {
            this.maxStorageTime = r3;
            return this;
        }
    }

    /* synthetic */ ResourceConfig(Builder r3, AnonymousClass1 r4) {
        this(r3);
    }

    public long getMaxStorageSpace() {
        return this.maxStorageSpace;
    }

    public Map<String, Long> getMaxStorageSpacePerResourceType() {
        return this.maxStorageSpacePerResourceType;
    }

    public long getMaxStorageTime() {
        return this.maxStorageTime;
    }

    public Map<String, Long> getMaxStorageTimePerResourceType() {
        return this.maxStorageTimePerResourceType;
    }

    public Queue<ResourceStrategy> getResourceStrategyQueue() {
        return this.resourceStrategyQueue;
    }

    private ResourceConfig(Builder r3) {
        this.maxStorageSpace = Builder.access$000(r3);
        this.maxStorageTime = Builder.access$100(r3);
        this.maxStorageSpacePerResourceType = Builder.access$200(r3);
        this.maxStorageTimePerResourceType = Builder.access$300(r3);
        this.resourceStrategyQueue = Builder.access$400(r3);
    }

    public long getMaxStorageSpace(DownloadResourceType r3) {
        Map<String, Long> r4 = this.maxStorageSpacePerResourceType;
        if (r4 != null) goto L5;
        return 0;
    L5:
        if (r4.containsKey(r3.name()) == true) goto L7;
        return 0;
    L7:
        return this.maxStorageSpacePerResourceType.get(r3.name()).longValue();
    }

    public long getMaxStorageTime(DownloadResourceType r3) {
        Map<String, Long> r4 = this.maxStorageTimePerResourceType;
        if (r4 != null) goto L5;
        return 0;
    L5:
        if (r4.containsKey(r3.name()) == true) goto L7;
        return 0;
    L7:
        return this.maxStorageTimePerResourceType.get(r3.name()).longValue();
    }
}
