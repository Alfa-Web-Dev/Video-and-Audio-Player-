package com.mbridge.msdk.foundation.download;

import android.os.Handler;
import com.mbridge.msdk.foundation.download.database.IDatabaseOpenHelper;
import com.mbridge.msdk.foundation.download.utils.ILogger;
import com.mbridge.msdk.foundation.download.utils.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class MBDownloadConfig {
    private Handler databaseHandler;
    private IDatabaseOpenHelper databaseHelper;
    private long defaultConnectTimeout;
    private long defaultPingInterval;
    private long defaultReadTimeout;
    private long defaultWriteTimeout;
    private ILogger logger;
    private int maxRequests;
    private int maxRequestsPerHost;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.download.MBDownloadConfig$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private Handler databaseHandler;
        private IDatabaseOpenHelper databaseHelper;
        private String databaseName;
        private int databaseVersion;
        private long defaultConnectTimeout;
        private long defaultPingInterval;
        private long defaultReadTimeout;
        private long defaultWriteTimeout;
        private ILogger logger;
        private int maxRequests;
        private int maxRequestsPerHost;
        private String tableName;

        public Builder() {
            this(null);
        }

        static /* synthetic */ IDatabaseOpenHelper access$000(Builder r3) {
            return r3.databaseHelper;
        }

        static /* synthetic */ ILogger access$100(Builder r3) {
            return r3.logger;
        }

        static /* synthetic */ Handler access$200(Builder r3) {
            return r3.databaseHandler;
        }

        static /* synthetic */ long access$300(Builder r3) {
            return r3.defaultConnectTimeout;
        }

        static /* synthetic */ long access$400(Builder r3) {
            return r3.defaultReadTimeout;
        }

        static /* synthetic */ long access$500(Builder r3) {
            return r3.defaultWriteTimeout;
        }

        static /* synthetic */ int access$600(Builder r3) {
            return r3.maxRequests;
        }

        static /* synthetic */ int access$700(Builder r3) {
            return r3.maxRequestsPerHost;
        }

        static /* synthetic */ long access$800(Builder r3) {
            return r3.defaultPingInterval;
        }

        public MBDownloadConfig build() {
            return new MBDownloadConfig(this, null);
        }

        public Builder setDatabaseHandler(Handler r3) {
            this.databaseHandler = r3;
            return this;
        }

        public Builder setDatabaseOpenHelper(IDatabaseOpenHelper r3) {
            this.databaseHelper = r3;
            return this;
        }

        public Builder setDefaultConnectTimeout(long r3) {
            this.defaultConnectTimeout = r3;
            return this;
        }

        public Builder setDefaultPingInterval(long r3) {
            this.defaultPingInterval = r3;
            return this;
        }

        public Builder setDefaultReadTimeout(long r3) {
            this.defaultReadTimeout = r3;
            return this;
        }

        public Builder setDefaultWriteTimeout(long r3) {
            this.defaultWriteTimeout = r3;
            return this;
        }

        public Builder setLogger(ILogger r3) {
            this.logger = r3;
            return this;
        }

        public Builder setMaxRequests(int r3) {
            this.maxRequests = r3;
            return this;
        }

        public Builder setMaxRequestsPerHost(int r3) {
            this.maxRequestsPerHost = r3;
            return this;
        }

        public Builder(MBDownloadConfig r5) {
            this.databaseName = "";
            this.databaseVersion = -1;
            this.defaultConnectTimeout = 20000;
            this.defaultPingInterval = 10;
            this.defaultReadTimeout = 20000;
            this.defaultWriteTimeout = 20000;
            this.logger = new AnonymousClass1(this);
            this.maxRequests = 64;
            this.maxRequestsPerHost = 20;
            this.tableName = Command.DEFAULT_DATABASE_TABLE_NAME;
            if (Objects.isNotNull(r5) == false) goto L6;
            this.databaseHandler = r5.getDatabaseHandler();
            this.logger = r5.getLogger();
            this.defaultReadTimeout = r5.getDefaultReadTimeout();
            this.defaultConnectTimeout = r5.getDefaultConnectTimeout();
            this.maxRequests = r5.getMaxRequests();
            this.defaultWriteTimeout = r5.getDefaultWriteTimeout();
            this.maxRequests = r5.getMaxRequests();
            this.maxRequestsPerHost = r5.getMaxRequestsPerHost();
            this.defaultPingInterval = r5.getDefaultPingInterval();
            return;
        }
    }

    /* synthetic */ MBDownloadConfig(Builder r3, AnonymousClass1 r4) {
        this(r3);
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public Handler getDatabaseHandler() {
        return this.databaseHandler;
    }

    public IDatabaseOpenHelper getDatabaseHelper() {
        return this.databaseHelper;
    }

    public long getDefaultConnectTimeout() {
        return this.defaultConnectTimeout;
    }

    public long getDefaultPingInterval() {
        return this.defaultPingInterval;
    }

    public long getDefaultReadTimeout() {
        return this.defaultReadTimeout;
    }

    public long getDefaultWriteTimeout() {
        return this.defaultWriteTimeout;
    }

    public ILogger getLogger() {
        return this.logger;
    }

    public int getMaxRequests() {
        return this.maxRequests;
    }

    public int getMaxRequestsPerHost() {
        return this.maxRequestsPerHost;
    }

    private MBDownloadConfig(Builder r3) {
        this.databaseHelper = Builder.access$000(r3);
        this.logger = Builder.access$100(r3);
        this.databaseHandler = Builder.access$200(r3);
        this.defaultConnectTimeout = Builder.access$300(r3);
        this.defaultReadTimeout = Builder.access$400(r3);
        this.defaultWriteTimeout = Builder.access$500(r3);
        this.maxRequests = Builder.access$600(r3);
        this.maxRequestsPerHost = Builder.access$700(r3);
        this.defaultPingInterval = Builder.access$800(r3);
    }

    public static Builder newBuilder(MBDownloadConfig r3) {
        return new Builder(r3);
    }
}
