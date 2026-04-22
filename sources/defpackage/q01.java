package defpackage;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q01 {
    public final k01 a;
    public final bf[] b;
    public final float[] c;
    public final float[] d;
    public final float[] e;

    public q01(k01 k01Var) {
        k01Var.getClass();
        this.a = k01Var;
        int i = k01Var.r;
        bf[] bfVarArr = new bf[i];
        for (int i2 = 0; i2 < i; i2++) {
            bfVarArr[i2] = cf.a();
        }
        this.b = bfVarArr;
        int i3 = this.a.u;
        float[] fArr = new float[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr[i4] = dk0.b(i4).e();
        }
        this.c = fArr;
        int i5 = this.a.w;
        float[] fArr2 = new float[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            fArr2[i6] = dk0.b(i6).e();
        }
        this.d = fArr2;
        int i7 = this.a.x;
        float[] fArr3 = new float[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            fArr3[i8] = dk0.b(i8 + 100).e();
        }
        this.e = fArr3;
    }

    public final void a(ar0 ar0Var, ArrayList arrayList, float f, float f2) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            lq2 lq2Var = (lq2) obj;
            nq2 nq2Var = lq2Var.h;
            nq2 nq2Var2 = nq2.b;
            nq2 nq2Var3 = nq2.e;
            if (nq2Var == nq2Var2 || nq2Var == nq2Var3) {
                float fN = ll0.n(ll0.n(lq2Var.e, 0.0f, 1.0f) * 1.5f, 0.0f, 1.0f);
                nq2 nq2Var4 = lq2Var.h;
                k01 k01Var = this.a;
                long j = nq2Var4 == nq2Var3 ? k01Var.V : k01Var.W;
                List listS = ei4.s(new s50(s50.b(j, fN)), new s50(s50.b(j, fN * 0.3f)), new s50(s50.e));
                float f3 = lq2Var.a * f;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(lq2Var.b * f2)) & 4294967295L) | (((long) Float.floatToRawIntBits(f3)) << 32);
                float f4 = lq2Var.g;
                ar0Var.C(new x03(listS, jFloatToRawIntBits, f4 * f * 4.0f), f4 * f * 4.0f, (((long) Float.floatToRawIntBits(lq2Var.a * f)) << 32) | (((long) Float.floatToRawIntBits(lq2Var.b * f2)) & 4294967295L), 3);
            }
        }
    }

    public final void b(ar0 ar0Var, ArrayList arrayList, float f, float f2) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            lq2 lq2Var = (lq2) obj;
            if (lq2Var.h == nq2.a) {
                float f3 = lq2Var.e;
                k01 k01Var = this.a;
                ar0.K(ar0Var, s50.b(f3 > 0.7f ? k01Var.e0 : f3 > 0.4f ? k01Var.f0 : f3 > 0.2f ? k01Var.g0 : k01Var.h0, ll0.n(f3 * 0.7f, 0.0f, 1.0f)), lq2Var.g * f, (((long) Float.floatToRawIntBits(lq2Var.a * f)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(lq2Var.b * f2))), 56);
            }
        }
    }

    public final void c(ar0 ar0Var, float f, float f2, float f3, float f4) {
        float f5 = f2;
        float f6 = f5 * f3;
        s50 s50Var = new s50(s50.e);
        k01 k01Var = this.a;
        List listS = ei4.s(s50Var, new s50(k01Var.H));
        float f7 = f6 * 0.8f;
        float f8 = f5 - f7;
        ar0.I(ar0Var, uk5.j(listS, f8, f5), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L), (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f7)) & 4294967295L), 0.0f, null, 56);
        int i = k01Var.r;
        int i2 = 0;
        while (i2 < i) {
            float f9 = i2;
            float f10 = f9 * 1.0f;
            float f11 = (0.5f + f9) / i;
            float fSin = ((float) Math.sin((f4 / 1800.0f) + f10)) * 0.08f;
            float fSin2 = ((float) Math.sin((f4 / 700.0f) + f10)) * f * 0.12f;
            float fSin3 = (((float) Math.sin((2.5f * f9) + (f4 / 130.0f))) * 0.14f) + 0.93f;
            float f12 = (i - 1) / 2.0f;
            float fAbs = Math.abs(f9 - f12) / f12;
            float f13 = (((1.0f - (fAbs * fAbs)) * 0.3f) + 0.7f) * f6 * fSin3;
            float f14 = i;
            float f15 = (((f9 * 0.25f) / f14) + 0.22f) * f;
            float f16 = ((f11 + fSin) * f) + fSin2;
            bf bfVar = this.b[i2];
            Path path = bfVar.a;
            Path path2 = bfVar.a;
            path.reset();
            path2.moveTo(f16 - f15, f5);
            float f17 = 1.1f * f15;
            float f18 = f5 - (0.35f * f13);
            float f19 = 0.4f * f15;
            float f20 = f5 - (0.85f * f13);
            float f21 = f5 - f13;
            path2.cubicTo(f16 - f17, f18, f16 - f19, f20, f16, f21);
            path2.cubicTo(f16 + f19, f20, f16 + f17, f18, f16 + f15, f5);
            path2.close();
            float fN = ll0.n((((i - i2) * 0.22f) / f14) + k01Var.s, 0.1f, k01Var.t);
            gm2[] gm2VarArr = (gm2[]) Arrays.copyOf(new gm2[]{new gm2(Float.valueOf(0.0f), new s50(k01Var.D)), new gm2(Float.valueOf(0.25f), new s50(s50.b(k01Var.E, fN))), new gm2(Float.valueOf(0.8f), new s50(s50.b(k01Var.F, 1.5f * fN))), new gm2(Float.valueOf(1.0f), new s50(s50.b(k01Var.G, fN * 2.2f)))}, 4);
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f21)) & 4294967295L);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
            ArrayList arrayList = new ArrayList(gm2VarArr.length);
            for (gm2 gm2Var : gm2VarArr) {
                arrayList.add(new s50(((s50) gm2Var.b).a));
            }
            ArrayList arrayList2 = new ArrayList(gm2VarArr.length);
            for (gm2 gm2Var2 : gm2VarArr) {
                arrayList2.add(Float.valueOf(((Number) gm2Var2.a).floatValue()));
            }
            ar0Var.w(bfVar, new rw1(arrayList, arrayList2, jFloatToRawIntBits, jFloatToRawIntBits2), 1.0f, (28 & 8) != 0 ? a01.f : null, 3);
            i2++;
            f5 = f2;
        }
    }

    public final void d(ar0 ar0Var, ArrayList arrayList, float f, float f2) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            lq2 lq2Var = (lq2) obj;
            nq2 nq2Var = lq2Var.h;
            if (nq2Var == nq2.c || nq2Var == nq2.d) {
                float fN = ll0.n(lq2Var.e * 0.25f, 0.0f, 1.0f);
                k01 k01Var = this.a;
                float f3 = k01Var.X;
                float fD = nm4.d(1.0f, lq2Var.e, k01Var.Y, f3);
                long jB = s50.b(wx4.d(fD, fD, fD, 0.0f, 24), fN);
                float f4 = lq2Var.g * f;
                float f5 = lq2Var.a * f;
                float f6 = lq2Var.b * f2;
                ar0.K(ar0Var, jB, f4, (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L), 120);
            }
        }
    }
}
