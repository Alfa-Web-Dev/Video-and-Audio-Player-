package androidx.media3.exoplayer.video.spherical;

import android.opengl.GLES20;
import androidx.annotation.Nullable;
import androidx.media3.common.util.GlProgram;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Log;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes2.dex */
final class ProjectionRenderer {
    private static final String FRAGMENT_SHADER = "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n";
    private static final String TAG = "ProjectionRenderer";
    private static final float[] TEX_MATRIX_BOTTOM = null;
    private static final float[] TEX_MATRIX_LEFT = null;
    private static final float[] TEX_MATRIX_RIGHT = null;
    private static final float[] TEX_MATRIX_TOP = null;
    private static final float[] TEX_MATRIX_WHOLE = null;
    private static final String VERTEX_SHADER = "uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n";

    @Nullable
    private MeshData leftMeshData;
    private int mvpMatrixHandle;
    private int positionHandle;
    private GlProgram program;

    @Nullable
    private MeshData rightMeshData;
    private int stereoMode;
    private int texCoordsHandle;
    private int textureHandle;
    private int uTexMatrixHandle;

    private static class MeshData {
        private final int drawMode;
        private final FloatBuffer textureBuffer;
        private final FloatBuffer vertexBuffer;
        private final int vertexCount;

        public MeshData(Projection.SubMesh r3) {
            this.vertexCount = r3.getVertexCount();
            this.vertexBuffer = GlUtil.createBuffer(r3.vertices);
            this.textureBuffer = GlUtil.createBuffer(r3.textureCoords);
            int r4 = r3.mode;
            if (r4 != 1) goto L5;
            this.drawMode = 5;
            return;
        L5:
            if (r4 == 2) goto L8;
            this.drawMode = 4;
            return;
        L8:
            this.drawMode = 6;
        }

        static /* synthetic */ FloatBuffer access$000(MeshData r3) {
            return r3.vertexBuffer;
        }

        static /* synthetic */ FloatBuffer access$100(MeshData r3) {
            return r3.textureBuffer;
        }

        static /* synthetic */ int access$200(MeshData r3) {
            return r3.drawMode;
        }

        static /* synthetic */ int access$300(MeshData r3) {
            return r3.vertexCount;
        }
    }

    static {
        TEX_MATRIX_WHOLE = new float[]{1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
        TEX_MATRIX_TOP = new float[]{1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};
        TEX_MATRIX_BOTTOM = new float[]{1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};
        TEX_MATRIX_LEFT = new float[]{0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
        TEX_MATRIX_RIGHT = new float[]{0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};
    }

    ProjectionRenderer() {
    }

    public static boolean isSupported(Projection r4) {
        Projection.Mesh r3 = r4.leftMesh;
        Projection.Mesh r5 = r4.rightMesh;
        if (r3.getSubMeshCount() == 1) goto L5;
    L11:
        return false;
    L5:
        if (r3.getSubMesh(0).textureId != 0) goto L11;
        if (r5.getSubMeshCount() != 1) goto L11;
        if (r5.getSubMesh(0).textureId != 0) goto L11;
        return true;
    }

    public void draw(int r12, float[] r13, boolean r14) {
        if (r14 == false) goto L6;
        MeshData r3 = this.rightMeshData;
    L5:
        MeshData r4 = r3;
        if (r4 == null) goto L49;
        int r5 = this.stereoMode;
        if (r5 != 1) goto L15;
        if (r14 == false) goto L13;
        float[] r15 = TEX_MATRIX_BOTTOM;
    L20:
        GLES20.glUniformMatrix3fv(this.uTexMatrixHandle, 1, false, r15, 0);
        GLES20.glUniformMatrix4fv(this.mvpMatrixHandle, 1, false, r13, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, r12);
        GLES20.glUniform1i(this.textureHandle, 0);
        GlUtil.checkGlError();     // Catch: GlUtil.GlException -> L23
    L25:
        GLES20.glVertexAttribPointer(this.positionHandle, 3, 5126, false, 12, MeshData.access$000(r4));
        GlUtil.checkGlError();     // Catch: GlUtil.GlException -> L28
    L30:
        GLES20.glVertexAttribPointer(this.texCoordsHandle, 2, 5126, false, 8, MeshData.access$100(r4));
        GlUtil.checkGlError();     // Catch: GlUtil.GlException -> L33
    L35:
        GLES20.glDrawArrays(MeshData.access$200(r4), 0, MeshData.access$300(r4));
        GlUtil.checkGlError();     // Catch: GlUtil.GlException -> L38
        return;
    L38:
        e = move-exception;
        Log.e(TAG, "Failed to render", e);
        return;
    L33:
        e = move-exception;
        Log.e(TAG, "Failed to load texture data", e);
    L28:
        e = move-exception;
        Log.e(TAG, "Failed to load position data", e);
    L23:
        e = move-exception;
        Log.e(TAG, "Failed to bind uniforms", e);
        goto L25
    L13:
        r15 = TEX_MATRIX_TOP;
        goto L20
    L15:
        if (r5 != 2) goto L19;
        if (r14 == false) goto L18;
        r15 = TEX_MATRIX_RIGHT;
        goto L20
    L18:
        r15 = TEX_MATRIX_LEFT;
        goto L20
    L19:
        r15 = TEX_MATRIX_WHOLE;
        goto L20
    L49:
        return;
    L6:
        r3 = this.leftMeshData;
        goto L5
    }

    public void init() {
        GlProgram r3 = new GlProgram(VERTEX_SHADER, FRAGMENT_SHADER);     // Catch: GlUtil.GlException -> L4
        this.program = r3;     // Catch: GlUtil.GlException -> L4
        this.mvpMatrixHandle = r3.getUniformLocation("uMvpMatrix");     // Catch: GlUtil.GlException -> L4
        this.uTexMatrixHandle = this.program.getUniformLocation("uTexMatrix");     // Catch: GlUtil.GlException -> L4
        this.positionHandle = this.program.getAttributeArrayLocationAndEnable("aPosition");     // Catch: GlUtil.GlException -> L4
        this.texCoordsHandle = this.program.getAttributeArrayLocationAndEnable("aTexCoords");     // Catch: GlUtil.GlException -> L4
        this.textureHandle = this.program.getUniformLocation("uTexture");     // Catch: GlUtil.GlException -> L4
        return;
    L4:
        e = move-exception;
        Log.e(TAG, "Failed to initialize the program", e);
    }

    public void setProjection(Projection r4) {
        if (isSupported(r4) == true) goto L5;
        return;
    L5:
        this.stereoMode = r4.stereoMode;
        MeshData r3 = new MeshData(r4.leftMesh.getSubMesh(0));
        this.leftMeshData = r3;
        if (r4.singleMesh == true) goto L9;
        r3 = new MeshData(r4.rightMesh.getSubMesh(0));
    L9:
        this.rightMeshData = r3;
    }

    public void shutdown() {
        GlProgram r3 = this.program;
        if (r3 == null) goto L11;
        r3.delete();     // Catch: GlUtil.GlException -> L6
        return;
    L6:
        e = move-exception;
        Log.e(TAG, "Failed to delete the shader program", e);
        return;
    }
}
