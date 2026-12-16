package androidx.media3.exoplayer.video.spherical;

import com.google.common.base.Preconditions;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
final class Projection {
    public static final int DRAW_MODE_TRIANGLES = 0;
    public static final int DRAW_MODE_TRIANGLES_FAN = 2;
    public static final int DRAW_MODE_TRIANGLES_STRIP = 1;
    public static final int POSITION_COORDS_PER_VERTEX = 3;
    public static final int TEXTURE_COORDS_PER_VERTEX = 2;
    public final Mesh leftMesh;
    public final Mesh rightMesh;
    public final boolean singleMesh;
    public final int stereoMode;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface DrawMode {
    }

    public static final class Mesh {
        private final SubMesh[] subMeshes;

        public Mesh(SubMesh... r3) {
            this.subMeshes = r3;
        }

        public SubMesh getSubMesh(int r3) {
            return this.subMeshes[r3];
        }

        public int getSubMeshCount() {
            return this.subMeshes.length;
        }
    }

    public static final class SubMesh {
        public static final int VIDEO_TEXTURE_ID = 0;
        public final int mode;
        public final float[] textureCoords;
        public final int textureId;
        public final float[] vertices;

        public SubMesh(int r7, float[] r8, float[] r9, int r10) {
            this.textureId = r7;
            if ((((long) r8.length) * 2) != (((long) r9.length) * 3)) goto L5;
            boolean r11 = true;
        L6:
            Preconditions.d(r11);
            this.vertices = r8;
            this.textureCoords = r9;
            this.mode = r10;
            return;
        L5:
            r11 = false;
            goto L6
        }

        public int getVertexCount() {
            return this.vertices.length / 3;
        }
    }

    public Projection(Mesh r3, int r4) {
        this(r3, r3, r4);
    }

    public static Projection createEquirectangular(int r6) {
        return createEquirectangular(50.0f, 36, 72, 180.0f, 360.0f, r6);
    }

    public Projection(Mesh r3, Mesh r4, int r5) {
        this.leftMesh = r3;
        this.rightMesh = r4;
        this.stereoMode = r5;
        if (r3 != r4) goto L5;
        boolean r6 = true;
    L6:
        this.singleMesh = r6;
        return;
    L5:
        r6 = false;
        goto L6
    }

    public static Projection createEquirectangular(float r31, int r32, int r33, float r34, float r35, int r36) {
        int r3 = r32;
        if (r31 <= 0.0f) goto L5;
        boolean r6 = true;
    L6:
        Preconditions.d(r6);
        if (r3 < 1) goto L9;
        boolean r7 = true;
    L10:
        Preconditions.d(r7);
        if (r33 < 1) goto L13;
        boolean r8 = true;
    L14:
        Preconditions.d(r8);
        if (r34 > 0.0f) goto L17;
    L19:
        boolean r9 = false;
    L20:
        Preconditions.d(r9);
        if (r35 > 0.0f) goto L23;
    L25:
        boolean r5 = false;
    L26:
        Preconditions.d(r5);
        float r4 = (float) Math.toRadians(r34);
        float r10 = (float) Math.toRadians(r35);
        float r11 = r4 / r3;
        float r12 = r10 / r33;
        int r13 = r33 + 1;
        int r14 = ((r13 * 2) + 2) * r3;
        float[] r15 = new float[r14 * 3];
        float[] r16 = new float[r14 * 2];
        int r17 = 0;
        int r18 = 0;
        int r19 = 0;
    L27:
        if (r17 >= r3) goto L48;
        float r110 = r4 / 2.0f;
        float r20 = (r17 * r11) - r110;
        int r21 = r17 + 1;
        float r111 = (r21 * r11) - r110;
        int r22 = 0;
    L29:
        if (r22 >= r13) goto L46;
        float r112 = r4;
        float r37 = r10;
        int r23 = 0;
        int r24 = 2;
    L31:
        if (r23 >= r24) goto L45;
        if (r23 != 0) goto L35;
        float r25 = r20;
    L34:
        float r113 = r11;
        float r26 = r22 * r12;
        float r27 = r12;
        float r28 = r20;
        double r29 = r31;
        double r30 = (r26 + 3.1415927f) - (r37 / 2.0f);
        double r38 = r25;
        r15[r18] = -((float) (Math.cos(r38) * (Math.sin(r30) * r29)));
        r15[r18 + 1] = (float) (r29 * Math.sin(r38));
        int r39 = r18 + 3;
        r15[r18 + 2] = (float) ((r29 * Math.cos(r30)) * Math.cos(r38));
        r16[r19] = r26 / r37;
        int r40 = r19 + 2;
        r16[r19 + 1] = ((r17 + r23) * r113) / r112;
        if (r22 != 0) goto L39;
        if (r23 != 0) goto L39;
    L42:
        System.arraycopy(r15, r18, r15, r39, 3);
        r18 = r18 + 6;
        int r41 = 2;
        System.arraycopy(r16, r19, r16, r40, 2);
        r19 = r19 + 4;
    L44:
        r23 = r23 + 1;
        r24 = r41;
        r11 = r113;
        r12 = r27;
        r20 = r28;
    L39:
        if (r22 == r33) goto L41;
    L43:
        r41 = 2;
        r18 = r39;
        r19 = r40;
        goto L44
    L41:
        if (r23 != 1) goto L43;
    L35:
        r25 = r111;
        goto L34
    L45:
        r22 = r22 + 1;
        r10 = r37;
        r4 = r112;
        r11 = r11;
        goto L29
    L46:
        r3 = r32;
        r17 = r21;
        goto L27
    L48:
        return new Projection(new Mesh(new SubMesh[]{new SubMesh(0, r15, r16, 1)}), r36);
    L23:
        if (r35 > 360.0f) goto L25;
        r5 = true;
        goto L26
    L17:
        if (r34 > 180.0f) goto L19;
        r9 = true;
        goto L20
    L13:
        r8 = false;
        goto L14
    L9:
        r7 = false;
        goto L10
    L5:
        r6 = false;
        goto L6
    }
}
