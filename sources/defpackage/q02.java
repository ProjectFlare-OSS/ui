package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q02 implements un0 {
    public boolean b;
    public long c = 9223372034707292159L;
    public long d = 0;
    public final /* synthetic */ t02 e;

    public q02(t02 t02Var) {
        this.e = t02Var;
    }

    public final void a(xf1 xf1Var, float f) {
        t02 t02Var = this.e;
        v6 v6Var = t02Var.m;
        if (v6Var == null) {
            v6Var = new v6();
            t02Var.m = v6Var;
        }
        int iI0 = bm.i0(xf1Var, (xf1[]) v6Var.b);
        if (iI0 >= 0) {
            float[] fArr = (float[]) v6Var.c;
            if (fArr[iI0] != f) {
                fArr[iI0] = f;
                ((byte[]) v6Var.d)[iI0] = 1;
                return;
            } else {
                byte[] bArr = (byte[]) v6Var.d;
                if (bArr[iI0] == 2) {
                    bArr[iI0] = 0;
                    return;
                }
                return;
            }
        }
        int i = v6Var.a;
        xf1[] xf1VarArr = (xf1[]) v6Var.b;
        if (i == xf1VarArr.length) {
            int i2 = i * 2;
            v6Var.b = (xf1[]) Arrays.copyOf(xf1VarArr, i2);
            v6Var.c = Arrays.copyOf((float[]) v6Var.c, i2);
            v6Var.d = Arrays.copyOf((byte[]) v6Var.d, i2);
        }
        ((xf1[]) v6Var.b)[i] = xf1Var;
        ((byte[]) v6Var.d)[i] = 3;
        ((float[]) v6Var.c)[i] = f;
        v6Var.a++;
    }

    @Override // defpackage.un0
    public final float d() {
        return this.e.d();
    }

    @Override // defpackage.un0
    public final float u() {
        return this.e.u();
    }
}
