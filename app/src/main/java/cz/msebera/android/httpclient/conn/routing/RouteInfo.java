package cz.msebera.android.httpclient.conn.routing;

import cz.msebera.android.httpclient.HttpHost;
import java.net.InetAddress;

/* JADX INFO: loaded from: classes6.dex */
public interface RouteInfo {

    public static final enum LayerType extends Enum<LayerType> {
        private static final /* synthetic */ LayerType[] $VALUES = null;
        public static final LayerType LAYERED = null;
        public static final LayerType PLAIN = null;

        static {
            LayerType r3 = new LayerType("PLAIN", 0);
            PLAIN = r3;
            LayerType r4 = new LayerType("LAYERED", 1);
            LAYERED = r4;
            $VALUES = new LayerType[]{r3, r4};
        }

        private LayerType(String r3, int r4) {
            super(r3, r4);
        }

        public static LayerType valueOf(String r3) {
            return (LayerType) Enum.valueOf(LayerType.class, r3);
        }

        public static LayerType[] values() {
            return (LayerType[]) $VALUES.clone();
        }
    }

    public static final enum TunnelType extends Enum<TunnelType> {
        private static final /* synthetic */ TunnelType[] $VALUES = null;
        public static final TunnelType PLAIN = null;
        public static final TunnelType TUNNELLED = null;

        static {
            TunnelType r3 = new TunnelType("PLAIN", 0);
            PLAIN = r3;
            TunnelType r4 = new TunnelType("TUNNELLED", 1);
            TUNNELLED = r4;
            $VALUES = new TunnelType[]{r3, r4};
        }

        private TunnelType(String r3, int r4) {
            super(r3, r4);
        }

        public static TunnelType valueOf(String r3) {
            return (TunnelType) Enum.valueOf(TunnelType.class, r3);
        }

        public static TunnelType[] values() {
            return (TunnelType[]) $VALUES.clone();
        }
    }

    int getHopCount();

    HttpHost getHopTarget(int r3);

    LayerType getLayerType();

    InetAddress getLocalAddress();

    HttpHost getProxyHost();

    HttpHost getTargetHost();

    TunnelType getTunnelType();

    boolean isLayered();

    boolean isSecure();

    boolean isTunnelled();
}
