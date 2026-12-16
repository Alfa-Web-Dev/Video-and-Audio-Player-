// TEMPLATE COMPOSITOR — one pass that draws a whole PLAYit-style template frame:
//   1. background: the clip, cover-fitted, optionally blurred (pre-blurred texture), dimmed, zoomed
//   2. up to 4 "cards": a clip/photo on a 3D-transformed rounded rectangle (perspective camera),
//      inside a text mask (e.g. "3", "2", "1") with a stroke, or solid text (titles)
//      Video templates: every card samples the clip. Photo templates: each card has its own photo
//      texture (uCardTex0..3), so a carousel / grid / stack can show different photos at once.
//   3. flash (white), fade (black), vignette
// Every value comes from the keyframe timeline evaluated in Kotlin (TemplateTimeline) each frame.
//
// Coordinates: screen space s, height -1..1, width -A..A (A = output width / height).
// Card size: scale 1 + aspect A = exactly full screen.
#ifdef GL_FRAGMENT_PRECISION_HIGH
precision highp float;
#else
precision mediump float;
#endif

uniform sampler2D uTexSampler;   // background source: current clip frame, or the bg photo (sharp)
uniform sampler2D uBlurTex;      // same frame, quarter resolution, gaussian blurred
uniform sampler2D uTextTex;      // text atlas: N square cells stacked vertically (white on transparent)
uniform sampler2D uCardTex0;     // per-card source (the clip again in video templates)
uniform sampler2D uCardTex1;
uniform sampler2D uCardTex2;
uniform sampler2D uCardTex3;
varying vec2 vTexSamplingCoord;

uniform vec2 uOut;        // (A = outW/outH, 1/outH)
uniform float uSrcAspect; // background source width / height
uniform float uTextCells; // number of cells in the text atlas (>= 1)

uniform vec4 uBg;         // blur 0..1, dim 0..1, zoom, saturation
uniform vec4 uFx;         // flash, fade, vignette, (unused)
uniform vec4 uCam;        // x, y, zoom, rotZ (radians)

// Per card: M = inverse rotation (local <- world), C = centre xyz + alpha,
// S = half width, half height, corner radius (fraction of short half side), border (fraction)
// X = shape (0 rect, 1 clip-in-text, 2 solid text), text cell, content zoom, shadow
// P = content pan x/y (Ken Burns), back-face brightness, source aspect of this card
// K = tint rgb (border / stroke / solid-text colour), glow
uniform mat3 uM0; uniform vec4 uC0; uniform vec4 uS0; uniform vec4 uX0; uniform vec4 uP0; uniform vec4 uK0;
uniform mat3 uM1; uniform vec4 uC1; uniform vec4 uS1; uniform vec4 uX1; uniform vec4 uP1; uniform vec4 uK1;
uniform mat3 uM2; uniform vec4 uC2; uniform vec4 uS2; uniform vec4 uX2; uniform vec4 uP2; uniform vec4 uK2;
uniform mat3 uM3; uniform vec4 uC3; uniform vec4 uS3; uniform vec4 uX3; uniform vec4 uP3; uniform vec4 uK3;

const float FOCAL = 3.0;  // camera distance in screen-height units (bigger = flatter perspective)

// Cover-fit a box-local point q (-1..1 both axes, box aspect boxA) onto a source of aspect srcA.
vec2 coverUV(vec2 q, float boxA, float srcA) {
  vec2 k = vec2(min(1.0, boxA / srcA), min(1.0, srcA / boxA));
  return 0.5 + 0.5 * q * k;
}

float sdRoundRect(vec2 p, vec2 halfSize, float r) {
  vec2 q = abs(p) - halfSize + r;
  return length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - r;
}

vec3 saturateColor(vec3 c, float s) {
  float l = dot(c, vec3(0.299, 0.587, 0.114));
  return mix(vec3(l), c, s);
}

float textMask(vec2 q, float cell) {
  if (abs(q.x) > 1.0 || abs(q.y) > 1.0) return 0.0;
  // atlas row 0 = top of the bitmap = texture t 0; flip y because q.y points up
  vec2 uv = vec2(0.5 + 0.5 * q.x, (cell + 0.5 - 0.5 * q.y) / uTextCells);
  return texture2D(uTextTex, uv).a;
}

// Draws one card over `col`. Returns the new colour. `shadowAcc` collects drop shadow.
vec3 drawCard(vec3 col, vec2 s, mat3 M, vec4 C, vec4 S, vec4 X, vec4 P, vec4 K, sampler2D tex) {
  if (C.w <= 0.001) return col;
  // ray from the eye through this pixel, intersected with the card plane
  vec3 eye = vec3(0.0, 0.0, FOCAL);
  vec3 dir = vec3(s, -FOCAL);
  // plane normal = third row of M (M is the transpose of the rotation)
  vec3 n = vec3(M[0][2], M[1][2], M[2][2]);
  float denom = dot(dir, n);
  if (abs(denom) < 1e-4) return col;
  float t = dot(C.xyz - eye, n) / denom;
  if (t <= 0.0) return col;
  vec3 hit = eye + t * dir - C.xyz;
  vec2 local = (M * hit).xy;
  bool back = denom > 0.0;          // looking at the back of the card
  float px = 2.0 * uOut.y * t;      // ~1 output pixel in card units (for anti-aliasing)
  vec2 hs = S.xy;
  float shortSide = min(hs.x, hs.y);
  vec2 q = local / hs;              // -1..1 inside the card

  vec3 content;
  float cover;
  if (X.x < 0.5) {
    // ---------------- rounded rectangle "phone card" ----------------
    float r = S.z * shortSide;
    float d = sdRoundRect(local, hs, r);
    // drop shadow (soft, outside the card, slightly offset down)
    if (X.w > 0.0) {
      float ds = sdRoundRect(local + vec2(0.0, 0.035 * shortSide), hs, r);
      float sh = (1.0 - smoothstep(0.0, 0.18 * shortSide + px, ds)) * X.w * C.w;
      col *= 1.0 - 0.55 * sh * step(0.0, d);
    }
    cover = 1.0 - smoothstep(-px, px, d);
    if (cover <= 0.0) return col;
    vec2 cq = q;
    if (back) cq.x = -cq.x;
    cq = cq / max(X.z, 0.01) + P.xy;
    content = texture2D(tex, coverUV(cq, hs.x / hs.y, P.w)).rgb;
    if (back) content *= P.z;
    // border in the tint colour (white by default)
    float bw = S.w * shortSide;
    if (bw > 0.0) {
      float border = smoothstep(-bw - px, -bw + px, d);
      content = mix(content, K.rgb, border);
    }
    // neon glow around the card
    if (K.w > 0.0) {
      float g = exp(-max(d, 0.0) / (0.06 * shortSide)) * K.w * step(0.0, d);
      col += K.rgb * g * C.w;
    }
  } else {
    // ---------------- clip inside text (countdown digits, titles) ----------------
    float cell = X.y;
    vec2 cq = q;
    float m = textMask(cq, cell);
    // stroke = dilated mask minus mask (8 taps), width S.w in card units
    float w = max(S.w, 0.0);
    float dil = m;
    if (w > 0.0) {
      dil = max(dil, textMask(cq + vec2(w, 0.0), cell));
      dil = max(dil, textMask(cq - vec2(w, 0.0), cell));
      dil = max(dil, textMask(cq + vec2(0.0, w), cell));
      dil = max(dil, textMask(cq - vec2(0.0, w), cell));
      dil = max(dil, textMask(cq + vec2(0.7071 * w), cell));
      dil = max(dil, textMask(cq - vec2(0.7071 * w), cell));
      dil = max(dil, textMask(cq + vec2(0.7071 * w, -0.7071 * w), cell));
      dil = max(dil, textMask(cq + vec2(-0.7071 * w, 0.7071 * w), cell));
    }
    // glow halo in the tint colour
    if (K.w > 0.0) {
      float halo = textMask(cq + vec2(2.5 * w, 0.0), cell) + textMask(cq - vec2(2.5 * w, 0.0), cell)
                 + textMask(cq + vec2(0.0, 2.5 * w), cell) + textMask(cq - vec2(0.0, 2.5 * w), cell);
      col += K.rgb * min(halo * 0.25, 1.0) * K.w * C.w * (1.0 - dil);
    }
    cover = dil;
    if (cover <= 0.0) return col;
    float inside = m / max(dil, 0.001);
    if (X.x < 1.5) {
      // clip inside the letters, stroke in the tint colour
      vec2 vq = cq / max(X.z, 0.01) + P.xy;
      vec3 vid = texture2D(tex, coverUV(vq, hs.x / hs.y, P.w)).rgb;
      content = mix(K.rgb, vid, inside);
    } else {
      // solid title text: tint fill, dark soft outline
      content = mix(vec3(0.05, 0.03, 0.08), K.rgb, inside);
      cover = max(m, dil * 0.6);
    }
  }
  return mix(col, content, cover * C.w);
}

void main() {
  vec2 uv = vTexSamplingCoord;
  float A = uOut.x;
  vec2 s = vec2((uv.x - 0.5) * 2.0 * A, (uv.y - 0.5) * 2.0);

  // camera: pan / zoom / roll applied to the whole frame
  float cr = cos(uCam.w), sr = sin(uCam.w);
  s = mat2(cr, sr, -sr, cr) * (s - uCam.xy) / max(uCam.z, 0.01);

  // ---------------- background ----------------
  vec2 bq = vec2(s.x / A, s.y) / max(uBg.z, 0.01);
  vec2 buv = coverUV(bq, A, uSrcAspect);
  vec3 sharp = texture2D(uTexSampler, buv).rgb;
  vec3 col = sharp;
  if (uBg.x > 0.0) {
    col = mix(sharp, texture2D(uBlurTex, buv).rgb, uBg.x);
  }
  col = saturateColor(col, uBg.w) * (1.0 - uBg.y);

  // ---------------- cards (0 = back, 3 = front) ----------------
  col = drawCard(col, s, uM0, uC0, uS0, uX0, uP0, uK0, uCardTex0);
  col = drawCard(col, s, uM1, uC1, uS1, uX1, uP1, uK1, uCardTex1);
  col = drawCard(col, s, uM2, uC2, uS2, uX2, uP2, uK2, uCardTex2);
  col = drawCard(col, s, uM3, uC3, uS3, uX3, uP3, uK3, uCardTex3);

  // ---------------- finishing ----------------
  if (uFx.z > 0.0) {
    vec2 v = uv - 0.5;
    col *= 1.0 - uFx.z * smoothstep(0.25, 0.75, length(v * vec2(1.0, 0.85)));
  }
  col = mix(col, vec3(1.0), clamp(uFx.x, 0.0, 1.0));
  col *= 1.0 - clamp(uFx.y, 0.0, 1.0);
  gl_FragColor = vec4(col, 1.0);
}
