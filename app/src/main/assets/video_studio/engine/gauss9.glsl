// Separable 9-tap gaussian (sigma ~ 2 taps). uDir = step between taps in uv (one direction).
#ifdef GL_FRAGMENT_PRECISION_HIGH
precision highp float;
#else
precision mediump float;
#endif
uniform sampler2D uTexSampler;
uniform vec2 uDir;
varying vec2 vTexSamplingCoord;

void main() {
  vec2 uv = vTexSamplingCoord;
  vec3 c = texture2D(uTexSampler, uv).rgb * 0.2270;
  c += (texture2D(uTexSampler, uv + uDir).rgb + texture2D(uTexSampler, uv - uDir).rgb) * 0.1946;
  c += (texture2D(uTexSampler, uv + 2.0 * uDir).rgb + texture2D(uTexSampler, uv - 2.0 * uDir).rgb) * 0.1216;
  c += (texture2D(uTexSampler, uv + 3.0 * uDir).rgb + texture2D(uTexSampler, uv - 3.0 * uDir).rgb) * 0.0541;
  c += (texture2D(uTexSampler, uv + 4.0 * uDir).rgb + texture2D(uTexSampler, uv - 4.0 * uDir).rgb) * 0.0162;
  gl_FragColor = vec4(c, 1.0);
}
