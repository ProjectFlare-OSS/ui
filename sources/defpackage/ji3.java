package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ji3 {
    public vm2 a;
    public long b = 9205357640488583168L;

    public final void a(float f, long j, ve veVar) {
        Paint paint = (Paint) veVar.c;
        vm2 vm2Var = this.a;
        if (vm2Var == null || this.b != j) {
            if (((j == 9205357640488583168L) | (Float.intBitsToFloat((int) (j >> 32)) <= 0.0f)) || (Float.intBitsToFloat((int) (4294967295L & j)) <= 0.0f)) {
                this.a = null;
                this.b = 9205357640488583168L;
                vm2Var = null;
            } else {
                vm2Var = this.a;
                if (vm2Var == null) {
                    vm2Var = new vm2();
                    this.a = vm2Var;
                }
                vm2Var.b = b(j);
                this.a = vm2Var;
                this.b = j;
            }
        }
        long jB = wx4.b(paint.getColor());
        long j2 = s50.b;
        if (!s50.c(jB, j2)) {
            veVar.q(j2);
        }
        if (!um1.d((Shader) veVar.d, vm2Var != null ? (Shader) vm2Var.b : null)) {
            Shader shader = vm2Var != null ? (Shader) vm2Var.b : null;
            veVar.d = shader;
            paint.setShader(shader);
        }
        if (paint.getAlpha() / 255.0f == f) {
            return;
        }
        veVar.o(f);
    }

    public abstract Shader b(long j);
}
