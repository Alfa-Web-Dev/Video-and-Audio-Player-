// Full-screen quad. Media3 feeds aFramePosition in normalized device coords (-1..1).
attribute vec4 aFramePosition;
varying vec2 vTexSamplingCoord;

void main() {
  gl_Position = aFramePosition;
  vTexSamplingCoord = aFramePosition.xy * 0.5 + 0.5;
}
