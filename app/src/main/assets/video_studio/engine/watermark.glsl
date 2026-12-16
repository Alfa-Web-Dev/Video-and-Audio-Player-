// Burns the watermark bitmap (premultiplied alpha) into the bottom-right corner.
#ifdef GL_FRAGMENT_PRECISION_HIGH
precision highp float;
#else
precision mediump float;
#endif
uniform sampler2D uTexSampler;
uniform sampler2D uMarkTex;
uniform vec4 uMarkRect;   // x0, y0, width, height in output uv (y up)
uniform float uMarkAlpha;
varying vec2 vTexSamplingCoord;
void main() {
  vec2 uv = vTexSamplingCoord;
  vec4 c = texture2D(uTexSampler, uv);
  vec2 m = (uv - uMarkRect.xy) / uMarkRect.zw;
  if (m.x >= 0.0 && m.x <= 1.0 && m.y >= 0.0 && m.y <= 1.0) {
    vec4 w = texture2D(uMarkTex, vec2(m.x, 1.0 - m.y)) * uMarkAlpha;
    c.rgb = c.rgb * (1.0 - w.a) + w.rgb;
  }
  gl_FragColor = vec4(c.rgb, 1.0);
}
