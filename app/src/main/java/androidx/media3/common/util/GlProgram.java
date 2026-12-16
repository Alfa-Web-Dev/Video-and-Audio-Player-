package androidx.media3.common.util;

import android.content.Context;
import android.opengl.GLES20;
import androidx.annotation.Nullable;
import androidx.media3.common.C;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.nio.Buffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class GlProgram {
    private static final int GL_SAMPLER_EXTERNAL_2D_Y2Y_EXT = 35815;
    private final Map<String, Attribute> attributeByName;
    private final Attribute[] attributes;
    private boolean externalTexturesRequireNearestSampling;
    private final int programId;
    private final Map<String, Uniform> uniformByName;
    private final Uniform[] uniforms;

    private static final class Attribute {

        @Nullable
        private Buffer buffer;
        private final int location;
        public final String name;
        private int size;

        private Attribute(String r3, int r4) {
            this.name = r3;
            this.location = r4;
        }

        public static Attribute create(int r12, int r13) {
            int[] r3 = new int[1];
            GLES20.glGetProgramiv(r12, 35722, r3, 0);
            int r4 = r3[0];
            byte[] r9 = new byte[r4];
            GLES20.glGetActiveAttrib(r12, r13, r4, new int[1], 0, new int[1], 0, new int[1], 0, r9, 0);
            String r5 = new String(r9, 0, GlProgram.access$000(r9));
            return new Attribute(r5, GlProgram.access$100(r12, r5));
        }

        public void bind() throws GlUtil.GlException {
            Buffer r6 = (Buffer) Preconditions.u(this.buffer, "call setBuffer before bind");
            GLES20.glBindBuffer(34962, 0);
            GLES20.glVertexAttribPointer(this.location, this.size, 5126, false, 0, r6);
            GLES20.glEnableVertexAttribArray(this.location);
            GlUtil.checkGlError();
        }

        public void setBuffer(float[] r3, int r4) {
            this.buffer = GlUtil.createBuffer(r3);
            this.size = r4;
        }
    }

    private static final class Uniform {
        private final float[] floatValue;
        private final int[] intValue;
        private final int location;
        public final String name;
        private int texIdValue;
        private int texMinFilter;
        private int texUnitIndex;
        private final int type;

        private Uniform(String r3, int r4, int r5) {
            this.name = r3;
            this.location = r4;
            this.type = r5;
            this.floatValue = new float[16];
            this.intValue = new int[4];
            this.texMinFilter = C.TEXTURE_MIN_FILTER_LINEAR;
        }

        public static Uniform create(int r12, int r13) {
            int[] r3 = new int[1];
            GLES20.glGetProgramiv(r12, 35719, r3, 0);
            int[] r7 = new int[1];
            int r4 = r3[0];
            byte[] r9 = new byte[r4];
            GLES20.glGetActiveUniform(r12, r13, r4, new int[1], 0, new int[1], 0, r7, 0, r9, 0);
            String r5 = new String(r9, 0, GlProgram.access$000(r9));
            return new Uniform(r5, GlProgram.access$200(r12, r5), r7[0]);
        }

        public void bind(boolean r6) throws GlUtil.GlException {
            int r3 = this.type;
            if (r3 != 5124) goto L5;
            GLES20.glUniform1iv(this.location, 1, this.intValue, 0);
            GlUtil.checkGlError();
            return;
        L5:
            if (r3 != 5126) goto L7;
            GLES20.glUniform1fv(this.location, 1, this.floatValue, 0);
            GlUtil.checkGlError();
            return;
        L7:
            if (r3 == 35678) goto L33;
            if (r3 == GlProgram.GL_SAMPLER_EXTERNAL_2D_Y2Y_EXT) goto L33;
            if (r3 == 36198) goto L33;
            switch(r3) {
                case 35664: goto L30;
                case 35665: goto L28;
                case 35666: goto L26;
                case 35667: goto L24;
                case 35668: goto L22;
                case 35669: goto L20;
                default: goto L13;
            };
        L13:
            switch(r3) {
                case 35675: goto L18;
                case 35676: goto L16;
                default: goto L15;
            };
        L16:
            GLES20.glUniformMatrix4fv(this.location, 1, false, this.floatValue, 0);
            GlUtil.checkGlError();
            return;
        L18:
            GLES20.glUniformMatrix3fv(this.location, 1, false, this.floatValue, 0);
            GlUtil.checkGlError();
            return;
        L15:
            throw new IllegalStateException("Unexpected uniform type: " + this.type);
        L20:
            GLES20.glUniform4iv(this.location, 1, this.intValue, 0);
            GlUtil.checkGlError();
            return;
        L22:
            GLES20.glUniform3iv(this.location, 1, this.intValue, 0);
            GlUtil.checkGlError();
            return;
        L24:
            GLES20.glUniform2iv(this.location, 1, this.intValue, 0);
            GlUtil.checkGlError();
            return;
        L26:
            GLES20.glUniform4fv(this.location, 1, this.floatValue, 0);
            GlUtil.checkGlError();
            return;
        L28:
            GLES20.glUniform3fv(this.location, 1, this.floatValue, 0);
            GlUtil.checkGlError();
            return;
        L30:
            GLES20.glUniform2fv(this.location, 1, this.floatValue, 0);
            GlUtil.checkGlError();
            return;
        L33:
            if (this.texIdValue == 0) goto L53;
            GLES20.glActiveTexture(this.texUnitIndex + 33984);
            GlUtil.checkGlError();
            int r4 = this.type;
            if (r4 != 35678) goto L37;
            int r5 = 3553;
        L38:
            int r7 = this.texIdValue;
            if (r4 == 35678) goto L43;
            if (r6 == false) goto L43;
            int r8 = 9728;
        L44:
            GlUtil.bindTexture(r5, r7, r8);
            if (this.type == 35678) goto L47;
        L50:
            GLES20.glUniform1i(this.location, this.texUnitIndex);
            GlUtil.checkGlError();
            return;
        L47:
            if (this.texMinFilter != 9987) goto L49;
            GLES20.glGenerateMipmap(3553);
            GlUtil.checkGlError();
        L49:
            GLES20.glTexParameteri(3553, 10241, this.texMinFilter);
            GlUtil.checkGlError();
        L43:
            r8 = C.TEXTURE_MIN_FILTER_LINEAR;
            goto L44
        L37:
            r5 = 36197;
            goto L38
        L53:
            throw new IllegalStateException("No call to setSamplerTexId() before bind.");
        }

        public void setFloat(float r3) {
            this.floatValue[0] = r3;
        }

        public void setFloats(float[] r4) {
            System.arraycopy(r4, 0, this.floatValue, 0, r4.length);
        }

        public void setInt(int r3) {
            this.intValue[0] = r3;
        }

        public void setInts(int[] r4) {
            System.arraycopy(r4, 0, this.intValue, 0, r4.length);
        }

        public void setSamplerTexId(int r3, int r4) {
            this.texIdValue = r3;
            this.texUnitIndex = r4;
        }

        public void setTexMinFilter(int r3) {
            this.texMinFilter = r3;
        }
    }

    public GlProgram(Context r3, String r4, String r5) throws IOException, GlUtil.GlException {
        this(Util.loadAsset(r3, r4), Util.loadAsset(r3, r5));
    }

    static /* synthetic */ int access$000(byte[] r3) {
        return getCStringLength(r3);
    }

    static /* synthetic */ int access$100(int r3, String r4) {
        return getAttributeLocation(r3, r4);
    }

    static /* synthetic */ int access$200(int r3, String r4) {
        return getUniformLocation(r3, r4);
    }

    private static void addShader(int r3, int r4, String r5) throws GlUtil.GlException {
        int r6 = GLES20.glCreateShader(r4);
        GLES20.glShaderSource(r6, r5);
        GLES20.glCompileShader(r6);
        boolean r7 = false;
        int[] r8 = {0};
        GLES20.glGetShaderiv(r6, 35713, r8, 0);
        if (r8[0] != 1) goto L5;
        r7 = true;
    L5:
        GlUtil.checkGlException(r7, GLES20.glGetShaderInfoLog(r6) + ", source: \n" + r5);
        GLES20.glAttachShader(r3, r6);
        GLES20.glDeleteShader(r6);
        GlUtil.checkGlError();
    }

    private static int getAttributeLocation(int r3, String r4) {
        return GLES20.glGetAttribLocation(r3, r4);
    }

    private static int getCStringLength(byte[] r3) {
        int r4 = 0;
    L4:
        if (r4 >= r3.length) goto L10;
        if (r3[r4] == 0) goto L7;
        r4 = r4 + 1;
        goto L4
    L7:
        return r4;
    L10:
        return r3.length;
    }

    private static int getUniformLocation(int r3, String r4) {
        return GLES20.glGetUniformLocation(r3, r4);
    }

    public void bindAttributesAndUniforms() throws GlUtil.GlException {
        Attribute[] r3 = this.attributes;
        int r4 = r3.length;
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        r3[r6].bind();
        r6 = r6 + 1;
        goto L3
    L5:
        Uniform[] r7 = this.uniforms;
        int r8 = r7.length;
    L6:
        if (r5 >= r8) goto L8;
        r7[r5].bind(this.externalTexturesRequireNearestSampling);
        r5 = r5 + 1;
        goto L6
    }

    public void delete() throws GlUtil.GlException {
        GLES20.glDeleteProgram(this.programId);
        GlUtil.checkGlError();
    }

    public int getAttributeArrayLocationAndEnable(String r3) throws GlUtil.GlException {
        int r4 = getAttributeLocation(r3);
        GLES20.glEnableVertexAttribArray(r4);
        GlUtil.checkGlError();
        return r4;
    }

    public void setBufferAttribute(String r3, float[] r4, int r5) {
        ((Attribute) Preconditions.t(this.attributeByName.get(r3))).setBuffer(r4, r5);
    }

    public void setExternalTexturesRequireNearestSampling(boolean r3) {
        this.externalTexturesRequireNearestSampling = r3;
    }

    public void setFloatUniform(String r3, float r4) {
        ((Uniform) Preconditions.t(this.uniformByName.get(r3))).setFloat(r4);
    }

    public void setFloatsUniform(String r3, float[] r4) {
        ((Uniform) Preconditions.t(this.uniformByName.get(r3))).setFloats(r4);
    }

    public void setFloatsUniformIfPresent(String r3, float[] r4) {
        Uniform r5 = this.uniformByName.get(r3);
        if (r5 != null) goto L5;
        return;
    L5:
        r5.setFloats(r4);
    }

    public void setIntUniform(String r3, int r4) {
        ((Uniform) Preconditions.t(this.uniformByName.get(r3))).setInt(r4);
    }

    public void setIntsUniform(String r3, int[] r4) {
        ((Uniform) Preconditions.t(this.uniformByName.get(r3))).setInts(r4);
    }

    public void setSamplerTexIdUniform(String r3, int r4, int r5) {
        ((Uniform) Preconditions.t(this.uniformByName.get(r3))).setSamplerTexId(r4, r5);
    }

    public void use() throws GlUtil.GlException {
        GLES20.glUseProgram(this.programId);
        GlUtil.checkGlError();
    }

    private int getAttributeLocation(String r3) {
        return getAttributeLocation(this.programId, r3);
    }

    public int getUniformLocation(String r3) {
        return getUniformLocation(this.programId, r3);
    }

    public void setSamplerTexIdUniform(String r3, int r4, int r5, int r6) {
        Uniform r7 = (Uniform) Preconditions.t(this.uniformByName.get(r3));
        r7.setSamplerTexId(r4, r5);
        r7.setTexMinFilter(r6);
    }

    public GlProgram(String r6, String r7) throws GlUtil.GlException {
        int r3 = GLES20.glCreateProgram();
        this.programId = r3;
        GlUtil.checkGlError();
        addShader(r3, 35633, r6);
        addShader(r3, 35632, r7);
        GLES20.glLinkProgram(r3);
        int[] r8 = {0};
        GLES20.glGetProgramiv(r3, 35714, r8, 0);
        if (r8[0] != 1) goto L5;
        boolean r9 = true;
    L6:
        GlUtil.checkGlException(r9, "Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(r3));
        GLES20.glUseProgram(r3);
        this.attributeByName = new HashMap();
        int[] r10 = new int[1];
        GLES20.glGetProgramiv(r3, 35721, r10, 0);
        this.attributes = new Attribute[r10[0]];
        int r4 = 0;
    L8:
        if (r4 >= r10[0]) goto L10;
        Attribute r5 = Attribute.create(this.programId, r4);
        this.attributes[r4] = r5;
        this.attributeByName.put(r5.name, r5);
        r4 = r4 + 1;
        goto L8
    L10:
        this.uniformByName = new HashMap();
        int[] r11 = new int[1];
        GLES20.glGetProgramiv(this.programId, 35718, r11, 0);
        this.uniforms = new Uniform[r11[0]];
        int r12 = 0;
    L12:
        if (r12 >= r11[0]) goto L14;
        Uniform r13 = Uniform.create(this.programId, r12);
        this.uniforms[r12] = r13;
        this.uniformByName.put(r13.name, r13);
        r12 = r12 + 1;
        goto L12
    L14:
        GlUtil.checkGlError();
        return;
    L5:
        r9 = false;
        goto L6
    }
}
