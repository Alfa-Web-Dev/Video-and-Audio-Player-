// Quarter-resolution box downsample: 4 bilinear taps = average of a 4x4 block of input pixels.
#ifdef GL_FRAGMENT_PRECISION_HIGH
precision highp float;
#else
precision mediump float;
#endif
uniform sampler2D uTexSampler;
uniform vec2 uTexel;   // 1 / input size
varying vec2 vTexSamplingCoord;

void main() {
  vec2 uv = vTexSamplingCoord;
  vec3 c = texture2D(uTexSampler, uv + uTexel * vec2(-1.0, -1.0)).rgb
         + texture2D(uTexSampler, uv + uTexel * vec2( 1.0, -1.0)).rgb
         + texture2D(uTexSampler, uv + uTexel * vec2(-1.0,  1.0)).rgb
         + texture2D(uTexSampler, uv + uTexel * vec2( 1.0,  1.0)).rgb;
  gl_FragColor = vec4(c * 0.25, 1.0);
}
