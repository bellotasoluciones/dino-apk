package com.dino.prueba;

import android.opengl.GLES30;
import android.opengl.Matrix;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtlasOrb.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\u001a\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0001H\u0002\u001a\b\u0010\u0010\u001a\u00020\u0011H\u0002\u001a\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0001H\u0002\u001a\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002\u001aF\u0010\u0019\u001a\u00020\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b2\u0006\u0010\u001f\u001a\u00020\r2\u0018\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0!0\u001bH\u0002\u001a \u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u001cH\u0002\u001a(\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020%2\u0006\u0010*\u001a\u00020%2\u0006\u0010+\u001a\u00020%2\u0006\u0010,\u001a\u00020%H\u0002\u001a\u0010\u0010-\u001a\u00020%2\u0006\u0010.\u001a\u00020\rH\u0002\u001a \u0010/\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u001c2\u0006\u00101\u001a\u00020\r2\u0006\u00102\u001a\u00020\rH\u0002\u001a\u0010\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u000205H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b¨\u00066"}, d2 = {"COMET_FRAGMENT", "", "COMET_VERTEX", "CORE_FRAGMENT", "CORE_VERTEX", "GLOW_FRAGMENT", "GLOW_VERTEX", "NOISE", "ORBITS", "", "Lcom/dino/prueba/Orbit;", "[Lcom/dino/prueba/Orbit;", "compile", "", "type", "source", "glowQuad", "Lcom/dino/prueba/Mesh;", "link", "vertex", "fragment", "lookOf", "Lcom/dino/prueba/Look;", "pose", "Lcom/dino/prueba/MascotPose;", "meshOf", "verts", "", "", "idx", "", "stride", "attrs", "Lkotlin/Pair;", "mix", "", "dst", "", "src", "ease", "multiply", "out", "proj", "view", "model", "rgb", "hex", "sphereMesh", "radius", "stacks", "slices", "torusMesh", "compact", "", "app_debug"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class AtlasOrbKt {
    private static final String NOISE = "\nvec3 mod289(vec3 x) { return x - floor(x * (1.0 / 289.0)) * 289.0; }\nvec4 mod289(vec4 x) { return x - floor(x * (1.0 / 289.0)) * 289.0; }\nvec4 permute(vec4 x) { return mod289(((x * 34.0) + 1.0) * x); }\nvec4 taylorInvSqrt(vec4 r) { return 1.79284291400159 - 0.85373472095314 * r; }\nfloat snoise(vec3 v) {\n  const vec2 C = vec2(1.0 / 6.0, 1.0 / 3.0);\n  const vec4 D = vec4(0.0, 0.5, 1.0, 2.0);\n  vec3 i = floor(v + dot(v, C.yyy));\n  vec3 x0 = v - i + dot(i, C.xxx);\n  vec3 g = step(x0.yzx, x0.xyz);\n  vec3 l = 1.0 - g;\n  vec3 i1 = min(g.xyz, l.zxy);\n  vec3 i2 = max(g.xyz, l.zxy);\n  vec3 x1 = x0 - i1 + C.xxx;\n  vec3 x2 = x0 - i2 + C.yyy;\n  vec3 x3 = x0 - D.yyy;\n  i = mod289(i);\n  vec4 p = permute(permute(permute(\n    i.z + vec4(0.0, i1.z, i2.z, 1.0))\n    + i.y + vec4(0.0, i1.y, i2.y, 1.0))\n    + i.x + vec4(0.0, i1.x, i2.x, 1.0));\n  float n_ = 0.142857142857;\n  vec3 ns = n_ * D.wyz - D.xzx;\n  vec4 j = p - 49.0 * floor(p * ns.z * ns.z);\n  vec4 x_ = floor(j * ns.z);\n  vec4 y_ = floor(j - 7.0 * x_);\n  vec4 x = x_ * ns.x + ns.yyyy;\n  vec4 y = y_ * ns.x + ns.yyyy;\n  vec4 h = 1.0 - abs(x) - abs(y);\n  vec4 b0 = vec4(x.xy, y.xy);\n  vec4 b1 = vec4(x.zw, y.zw);\n  vec4 s0 = floor(b0) * 2.0 + 1.0;\n  vec4 s1 = floor(b1) * 2.0 + 1.0;\n  vec4 sh = -step(h, vec4(0.0));\n  vec4 a0 = b0.xzyw + s0.xzyw * sh.xxyy;\n  vec4 a1 = b1.xzyw + s1.xzyw * sh.zzww;\n  vec3 p0 = vec3(a0.xy, h.x);\n  vec3 p1 = vec3(a0.zw, h.y);\n  vec3 p2 = vec3(a1.xy, h.z);\n  vec3 p3 = vec3(a1.zw, h.w);\n  vec4 norm = taylorInvSqrt(vec4(dot(p0, p0), dot(p1, p1), dot(p2, p2), dot(p3, p3)));\n  p0 *= norm.x; p1 *= norm.y; p2 *= norm.z; p3 *= norm.w;\n  vec4 m = max(0.6 - vec4(dot(x0, x0), dot(x1, x1), dot(x2, x2), dot(x3, x3)), 0.0);\n  m = m * m;\n  return 42.0 * dot(m * m, vec4(dot(p0, x0), dot(p1, x1), dot(p2, x2), dot(p3, x3)));\n}\nfloat fbm(vec3 p) {\n  float sum = 0.0;\n  float amp = 0.5;\n  for (int i = 0; i < 4; i++) {\n    sum += amp * snoise(p);\n    p *= 2.02;\n    amp *= 0.5;\n  }\n  return sum;\n}\n";
    private static final Orbit[] ORBITS = {new Orbit(1.12f, 1.15f, 0.35f, 1.0f), new Orbit(1.27f, -0.95f, -0.55f, -0.75f), new Orbit(1.42f, 0.25f, 1.25f, 0.55f), new Orbit(1.19f, -0.4f, 0.95f, -0.9f), new Orbit(1.35f, 1.6f, -1.05f, 0.65f)};
    private static final String CORE_VERTEX = "#version 300 es\nprecision highp float;\nin vec3 aPos;\nin vec3 aNormal;\nuniform mat4 uMvp;\nuniform mat4 uModel;\nuniform vec3 uCam;\nuniform float uTime;\nuniform float uLevel;\nuniform float uWobble;\nout vec3 vNormalW;\nout vec3 vViewDir;\nout vec3 vObj;\n\nvec3 mod289(vec3 x) { return x - floor(x * (1.0 / 289.0)) * 289.0; }\nvec4 mod289(vec4 x) { return x - floor(x * (1.0 / 289.0)) * 289.0; }\nvec4 permute(vec4 x) { return mod289(((x * 34.0) + 1.0) * x); }\nvec4 taylorInvSqrt(vec4 r) { return 1.79284291400159 - 0.85373472095314 * r; }\nfloat snoise(vec3 v) {\n  const vec2 C = vec2(1.0 / 6.0, 1.0 / 3.0);\n  const vec4 D = vec4(0.0, 0.5, 1.0, 2.0);\n  vec3 i = floor(v + dot(v, C.yyy));\n  vec3 x0 = v - i + dot(i, C.xxx);\n  vec3 g = step(x0.yzx, x0.xyz);\n  vec3 l = 1.0 - g;\n  vec3 i1 = min(g.xyz, l.zxy);\n  vec3 i2 = max(g.xyz, l.zxy);\n  vec3 x1 = x0 - i1 + C.xxx;\n  vec3 x2 = x0 - i2 + C.yyy;\n  vec3 x3 = x0 - D.yyy;\n  i = mod289(i);\n  vec4 p = permute(permute(permute(\n    i.z + vec4(0.0, i1.z, i2.z, 1.0))\n    + i.y + vec4(0.0, i1.y, i2.y, 1.0))\n    + i.x + vec4(0.0, i1.x, i2.x, 1.0));\n  float n_ = 0.142857142857;\n  vec3 ns = n_ * D.wyz - D.xzx;\n  vec4 j = p - 49.0 * floor(p * ns.z * ns.z);\n  vec4 x_ = floor(j * ns.z);\n  vec4 y_ = floor(j - 7.0 * x_);\n  vec4 x = x_ * ns.x + ns.yyyy;\n  vec4 y = y_ * ns.x + ns.yyyy;\n  vec4 h = 1.0 - abs(x) - abs(y);\n  vec4 b0 = vec4(x.xy, y.xy);\n  vec4 b1 = vec4(x.zw, y.zw);\n  vec4 s0 = floor(b0) * 2.0 + 1.0;\n  vec4 s1 = floor(b1) * 2.0 + 1.0;\n  vec4 sh = -step(h, vec4(0.0));\n  vec4 a0 = b0.xzyw + s0.xzyw * sh.xxyy;\n  vec4 a1 = b1.xzyw + s1.xzyw * sh.zzww;\n  vec3 p0 = vec3(a0.xy, h.x);\n  vec3 p1 = vec3(a0.zw, h.y);\n  vec3 p2 = vec3(a1.xy, h.z);\n  vec3 p3 = vec3(a1.zw, h.w);\n  vec4 norm = taylorInvSqrt(vec4(dot(p0, p0), dot(p1, p1), dot(p2, p2), dot(p3, p3)));\n  p0 *= norm.x; p1 *= norm.y; p2 *= norm.z; p3 *= norm.w;\n  vec4 m = max(0.6 - vec4(dot(x0, x0), dot(x1, x1), dot(x2, x2), dot(x3, x3)), 0.0);\n  m = m * m;\n  return 42.0 * dot(m * m, vec4(dot(p0, x0), dot(p1, x1), dot(p2, x2), dot(p3, x3)));\n}\nfloat fbm(vec3 p) {\n  float sum = 0.0;\n  float amp = 0.5;\n  for (int i = 0; i < 4; i++) {\n    sum += amp * snoise(p);\n    p *= 2.02;\n    amp *= 0.5;\n  }\n  return sum;\n}\n\nvoid main() {\n  vec3 pos = aPos;\n  float bump = snoise(aNormal * 1.5 + vec3(uTime * 0.6));\n  pos += aNormal * bump * (uWobble + uLevel * 0.08);\n  vObj = normalize(aPos);\n  vec4 world = uModel * vec4(pos, 1.0);\n  vNormalW = normalize(mat3(uModel) * aNormal);\n  vViewDir = uCam - world.xyz;\n  gl_Position = uMvp * vec4(pos, 1.0);\n}\n";
    private static final String CORE_FRAGMENT = "#version 300 es\nprecision highp float;\nuniform float uTime;\nuniform float uLevel;\nuniform float uSwirl;\nuniform vec3 uDeep;\nuniform vec3 uMilk;\nuniform vec3 uRimTop;\nuniform vec3 uRimBottom;\nin vec3 vNormalW;\nin vec3 vViewDir;\nin vec3 vObj;\nout vec4 fragColor;\n\nvec3 mod289(vec3 x) { return x - floor(x * (1.0 / 289.0)) * 289.0; }\nvec4 mod289(vec4 x) { return x - floor(x * (1.0 / 289.0)) * 289.0; }\nvec4 permute(vec4 x) { return mod289(((x * 34.0) + 1.0) * x); }\nvec4 taylorInvSqrt(vec4 r) { return 1.79284291400159 - 0.85373472095314 * r; }\nfloat snoise(vec3 v) {\n  const vec2 C = vec2(1.0 / 6.0, 1.0 / 3.0);\n  const vec4 D = vec4(0.0, 0.5, 1.0, 2.0);\n  vec3 i = floor(v + dot(v, C.yyy));\n  vec3 x0 = v - i + dot(i, C.xxx);\n  vec3 g = step(x0.yzx, x0.xyz);\n  vec3 l = 1.0 - g;\n  vec3 i1 = min(g.xyz, l.zxy);\n  vec3 i2 = max(g.xyz, l.zxy);\n  vec3 x1 = x0 - i1 + C.xxx;\n  vec3 x2 = x0 - i2 + C.yyy;\n  vec3 x3 = x0 - D.yyy;\n  i = mod289(i);\n  vec4 p = permute(permute(permute(\n    i.z + vec4(0.0, i1.z, i2.z, 1.0))\n    + i.y + vec4(0.0, i1.y, i2.y, 1.0))\n    + i.x + vec4(0.0, i1.x, i2.x, 1.0));\n  float n_ = 0.142857142857;\n  vec3 ns = n_ * D.wyz - D.xzx;\n  vec4 j = p - 49.0 * floor(p * ns.z * ns.z);\n  vec4 x_ = floor(j * ns.z);\n  vec4 y_ = floor(j - 7.0 * x_);\n  vec4 x = x_ * ns.x + ns.yyyy;\n  vec4 y = y_ * ns.x + ns.yyyy;\n  vec4 h = 1.0 - abs(x) - abs(y);\n  vec4 b0 = vec4(x.xy, y.xy);\n  vec4 b1 = vec4(x.zw, y.zw);\n  vec4 s0 = floor(b0) * 2.0 + 1.0;\n  vec4 s1 = floor(b1) * 2.0 + 1.0;\n  vec4 sh = -step(h, vec4(0.0));\n  vec4 a0 = b0.xzyw + s0.xzyw * sh.xxyy;\n  vec4 a1 = b1.xzyw + s1.xzyw * sh.zzww;\n  vec3 p0 = vec3(a0.xy, h.x);\n  vec3 p1 = vec3(a0.zw, h.y);\n  vec3 p2 = vec3(a1.xy, h.z);\n  vec3 p3 = vec3(a1.zw, h.w);\n  vec4 norm = taylorInvSqrt(vec4(dot(p0, p0), dot(p1, p1), dot(p2, p2), dot(p3, p3)));\n  p0 *= norm.x; p1 *= norm.y; p2 *= norm.z; p3 *= norm.w;\n  vec4 m = max(0.6 - vec4(dot(x0, x0), dot(x1, x1), dot(x2, x2), dot(x3, x3)), 0.0);\n  m = m * m;\n  return 42.0 * dot(m * m, vec4(dot(p0, x0), dot(p1, x1), dot(p2, x2), dot(p3, x3)));\n}\nfloat fbm(vec3 p) {\n  float sum = 0.0;\n  float amp = 0.5;\n  for (int i = 0; i < 4; i++) {\n    sum += amp * snoise(p);\n    p *= 2.02;\n    amp *= 0.5;\n  }\n  return sum;\n}\n\nvoid main() {\n  vec3 n = normalize(vNormalW);\n  vec3 v = normalize(vViewDir);\n  float fres = pow(1.0 - max(dot(n, v), 0.0), 2.2);\n  float t = uTime * uSwirl;\n  vec3 p = vObj * 1.7;\n  vec3 q = vec3(\n    fbm(p + vec3(0.0, t * 0.35, 0.0)),\n    fbm(p + vec3(5.2, 1.3, -t * 0.3)),\n    fbm(p + vec3(-t * 0.25, 2.8, 1.1))\n  );\n  float f = fbm(p + 1.8 * q);\n  vec3 base = mix(uDeep, uMilk, smoothstep(-0.35, 0.65, f));\n  base += uMilk * 0.3 * smoothstep(0.45, 0.95, f);\n  float vertical = vObj.y * 0.5 + 0.5;\n  vec3 rim = mix(uRimBottom, uRimTop, smoothstep(0.25, 0.8, vertical));\n  vec3 color = base * (0.32 + 0.4 * (1.0 - fres));\n  color += rim * fres * (0.85 + uLevel * 0.35);\n  color += uMilk * 0.04 * (1.0 - fres) * (1.0 + uLevel * 0.5);\n  fragColor = vec4(color, 1.0);\n}\n";
    private static final String COMET_VERTEX = "#version 300 es\nprecision highp float;\nin vec3 aPos;\nin vec2 aUv;\nin vec2 aCenter;\nuniform mat4 uMvp;\nuniform float uFlip;\nuniform float uRadius;\nuniform float uCap;\nout vec2 vUv;\nvoid main() {\n  vUv = aUv;\n  float along = mix(aUv.x, 1.0 - aUv.x, uFlip);\n  float bulb = 1.0 + smoothstep(1.0 - uCap * 6.0, 1.0 - uCap, along) * 0.35;\n  float cap = clamp((along - (1.0 - uCap)) / uCap, 0.0, 1.0);\n  float width = pow(max(along, 0.0), 1.1) * bulb * sqrt(max(0.0, 1.0 - cap * cap));\n  vec2 dir = length(aCenter) > 0.0001 ? normalize(aCenter) : vec2(1.0, 0.0);\n  vec3 center = vec3(dir * uRadius, 0.0);\n  vec3 local = aPos;\n  float built = 1.27;\n  local.xy *= uRadius / built;\n  center = vec3(dir * uRadius, 0.0);\n  vec3 shaped = center + (local - center) * max(width, 0.04);\n  gl_Position = uMvp * vec4(shaped, 1.0);\n}\n";
    private static final String COMET_FRAGMENT = "#version 300 es\nprecision highp float;\nuniform float uAlpha;\nuniform float uFlip;\nuniform vec3 uColor;\nin vec2 vUv;\nout vec4 fragColor;\nvoid main() {\n  float along = mix(vUv.x, 1.0 - vUv.x, uFlip);\n  float fade = smoothstep(0.0, 0.3, along);\n  float tail = pow(along, 1.6) * fade;\n  float head = smoothstep(0.86, 0.99, along);\n  float edge = 1.0 - abs(cos(vUv.y * 6.2831853));\n  float power = min((fade * 0.3 + tail * 1.1 + head * 2.6) * uAlpha, 1.0 + head * 0.9);\n  vec3 color = uColor * power * (0.6 + edge * 0.4);\n  fragColor = vec4(color, min(power, 1.0));\n}\n";
    private static final String GLOW_VERTEX = "#version 300 es\nprecision mediump float;\nin vec3 aPos;\nin vec2 aUv;\nuniform mat4 uMvp;\nout vec2 vUv;\nvoid main() {\n  vUv = aUv;\n  gl_Position = uMvp * vec4(aPos, 1.0);\n}\n";
    private static final String GLOW_FRAGMENT = "#version 300 es\nprecision mediump float;\nin vec2 vUv;\nuniform vec3 uColor;\nuniform float uAlpha;\nout vec4 fragColor;\nvoid main() {\n  vec2 p = vUv * 2.0 - 1.0;\n  float d = length(p);\n  float glow = smoothstep(1.0, 0.0, d);\n  glow *= glow;\n  fragColor = vec4(uColor * glow * uAlpha, glow * uAlpha);\n}\n";

    /* JADX INFO: compiled from: AtlasOrb.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MascotPose.values().length];
            try {
                iArr[MascotPose.Idle.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[MascotPose.Sleepy.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[MascotPose.Thinking.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[MascotPose.Talking.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[MascotPose.Working.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[MascotPose.Writing.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[MascotPose.Listening.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[MascotPose.Alert.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[MascotPose.Transcribing.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float[] rgb(int hex) {
        return new float[]{((hex >> 16) & 255) / 255.0f, ((hex >> 8) & 255) / 255.0f, (hex & 255) / 255.0f};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Look lookOf(MascotPose pose) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[pose.ordinal()]) {
            case 1:
            case 2:
                return new Look(rgb(664104), rgb(9225418), rgb(13170431), rgb(16747050), rgb(2789276), 0.22f, 0.25f, 0.012f, 0.08f, 0.18f);
            case 3:
                return new Look(rgb(1057834), rgb(8362913), rgb(14085874), rgb(16757082), rgb(7314083), 0.1f, 1.1f, 0.016f, 0.12f, 0.28f);
            case 4:
                return new Look(rgb(2757126), rgb(15905402), rgb(16769720), rgb(16738834), rgb(16742938), 0.08f, 0.5f, 0.02f, 0.3f, 0.4f);
            case 5:
            case 6:
                return new Look(rgb(536634), rgb(8376536), rgb(8382975), rgb(16752704), rgb(2076868), 0.1f, 0.8f, 0.03f, 2.2f, 0.85f);
            case 7:
            case 8:
            case 9:
                return new Look(rgb(404019), rgb(6472914), rgb(13170431), rgb(16751164), rgb(5232895), 0.08f, 0.45f, 0.02f, 0.22f, 0.4f);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mix(float[] dst, float[] src, float ease) {
        for (int i = 0; i < 3; i++) {
            dst[i] = dst[i] + ((src[i] - dst[i]) * ease);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void multiply(float[] out, float[] proj, float[] view, float[] model) {
        float[] tmp = new float[16];
        Matrix.multiplyMM(tmp, 0, view, 0, model, 0);
        Matrix.multiplyMM(out, 0, proj, 0, tmp, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Mesh sphereMesh(float radius, int stacks, int slices) {
        ArrayList verts = new ArrayList();
        ArrayList idx = new ArrayList();
        int i = 0;
        if (0 <= stacks) {
            while (true) {
                float v = i / stacks;
                double phi = ((double) v) * 3.141592653589793d;
                int j = 0;
                if (0 <= slices) {
                    while (true) {
                        float u = j / slices;
                        double theta = ((double) u) * 6.283185307179586d;
                        float nx = (float) (Math.sin(phi) * Math.cos(theta));
                        float ny = (float) Math.cos(phi);
                        float nz = (float) (Math.sin(phi) * Math.sin(theta));
                        float v2 = v;
                        verts.add(Float.valueOf(nx * radius));
                        verts.add(Float.valueOf(ny * radius));
                        verts.add(Float.valueOf(nz * radius));
                        verts.add(Float.valueOf(nx));
                        verts.add(Float.valueOf(ny));
                        verts.add(Float.valueOf(nz));
                        if (j == slices) {
                            break;
                        }
                        j++;
                        v = v2;
                    }
                }
                if (i == stacks) {
                    break;
                }
                i++;
            }
        }
        int i2 = slices + 1;
        for (int i3 = 0; i3 < stacks; i3++) {
            for (int j2 = 0; j2 < slices; j2++) {
                short a = (short) ((i3 * i2) + j2);
                short b = (short) (a + i2);
                idx.add(Short.valueOf(a));
                idx.add(Short.valueOf(b));
                idx.add(Short.valueOf((short) (a + 1)));
                idx.add(Short.valueOf((short) (a + 1)));
                idx.add(Short.valueOf(b));
                idx.add(Short.valueOf((short) (b + 1)));
            }
        }
        return meshOf(verts, idx, 6, CollectionsKt.listOf(new Pair[]{TuplesKt.to("aPos", 3), TuplesKt.to("aNormal", 3)}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Mesh torusMesh(boolean compact) {
        int radial;
        int tubular;
        ArrayList idx;
        int j;
        int arc;
        int tubular2;
        float tube = compact ? 0.05f : 0.026f;
        int radial2 = 1071459082;
        int radial3 = 16;
        int tubular3 = compact ? 120 : 240;
        ArrayList verts = new ArrayList();
        ArrayList idx2 = new ArrayList();
        int j2 = 0;
        if (0 <= tubular3) {
            while (true) {
                float u = j2 / tubular3;
                float theta = u * radial2;
                int i = 0;
                while (true) {
                    float v = i / radial3;
                    float phi = 6.2831855f * v;
                    float cx = ((float) Math.cos(theta)) * 1.27f;
                    float cy = ((float) Math.sin(theta)) * 1.27f;
                    idx = idx2;
                    j = j2;
                    arc = radial2;
                    int radial4 = radial3;
                    float x = ((((float) Math.cos(phi)) * tube) + 1.27f) * ((float) Math.cos(theta));
                    tubular2 = tubular3;
                    float y = ((((float) Math.cos(phi)) * tube) + 1.27f) * ((float) Math.sin(theta));
                    float z = ((float) Math.sin(phi)) * tube;
                    verts.add(Float.valueOf(x));
                    verts.add(Float.valueOf(y));
                    verts.add(Float.valueOf(z));
                    verts.add(Float.valueOf(u));
                    verts.add(Float.valueOf(v));
                    verts.add(Float.valueOf(cx));
                    verts.add(Float.valueOf(cy));
                    radial = radial4;
                    if (i == radial) {
                        break;
                    }
                    i++;
                    radial3 = radial;
                    idx2 = idx;
                    j2 = j;
                    radial2 = arc;
                    tubular3 = tubular2;
                }
                tubular = tubular2;
                if (j == tubular) {
                    break;
                }
                j2 = j + 1;
                tubular3 = tubular;
                idx2 = idx;
                radial3 = radial;
                radial2 = arc;
            }
        } else {
            radial = 16;
            tubular = tubular3;
            idx = idx2;
        }
        int tubular4 = radial + 1;
        for (int j3 = 0; j3 < tubular; j3++) {
            for (int i2 = 0; i2 < radial; i2++) {
                short a = (short) ((j3 * tubular4) + i2);
                short b = (short) (((j3 + 1) * tubular4) + i2);
                idx.add(Short.valueOf(a));
                idx.add(Short.valueOf(b));
                idx.add(Short.valueOf((short) (a + 1)));
                idx.add(Short.valueOf((short) (a + 1)));
                idx.add(Short.valueOf(b));
                idx.add(Short.valueOf((short) (b + 1)));
            }
        }
        return meshOf(verts, idx, 7, CollectionsKt.listOf(new Pair[]{TuplesKt.to("aPos", 3), TuplesKt.to("aUv", 2), TuplesKt.to("aCenter", 2)}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Mesh glowQuad() {
        float[] verts = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
        short[] idx = {0, 1, 2, 3};
        return meshOf(ArraysKt.toList(verts), ArraysKt.toList(idx), 5, CollectionsKt.listOf(new Pair[]{TuplesKt.to("aPos", 3), TuplesKt.to("aUv", 2)}));
    }

    private static final Mesh meshOf(List<Float> list, List<Short> list2, int stride, List<Pair<String, Integer>> list3) {
        FloatBuffer vb = ByteBuffer.allocateDirect(list.size() * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        List<Float> $this$forEach$iv = list;
        for (Object element$iv : $this$forEach$iv) {
            float it = ((Number) element$iv).floatValue();
            vb.put(it);
        }
        vb.position(0);
        ShortBuffer ib = ByteBuffer.allocateDirect(list2.size() * 2).order(ByteOrder.nativeOrder()).asShortBuffer();
        List<Short> $this$forEach$iv2 = list2;
        for (Object element$iv2 : $this$forEach$iv2) {
            short it2 = ((Number) element$iv2).shortValue();
            ib.put(it2);
        }
        ib.position(0);
        Intrinsics.checkNotNull(vb);
        Intrinsics.checkNotNull(ib);
        return new Mesh(vb, ib, list2.size(), stride, list3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int link(String vertex, String fragment) {
        int vs = compile(35633, vertex);
        int fs = compile(35632, fragment);
        int program = GLES30.glCreateProgram();
        GLES30.glAttachShader(program, vs);
        GLES30.glAttachShader(program, fs);
        GLES30.glLinkProgram(program);
        int[] ok = new int[1];
        GLES30.glGetProgramiv(program, 35714, ok, 0);
        if (ok[0] == 0) {
            String log = GLES30.glGetProgramInfoLog(program);
            GLES30.glDeleteProgram(program);
            throw new IllegalStateException(log);
        }
        GLES30.glDeleteShader(vs);
        GLES30.glDeleteShader(fs);
        return program;
    }

    private static final int compile(int type, String source) {
        int shader = GLES30.glCreateShader(type);
        GLES30.glShaderSource(shader, source);
        GLES30.glCompileShader(shader);
        int[] ok = new int[1];
        GLES30.glGetShaderiv(shader, 35713, ok, 0);
        if (ok[0] == 0) {
            String log = GLES30.glGetShaderInfoLog(shader);
            GLES30.glDeleteShader(shader);
            throw new IllegalStateException(log);
        }
        return shader;
    }
}
