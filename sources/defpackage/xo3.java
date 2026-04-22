package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xo3 implements Comparable {
    public boolean a;
    public float e;
    public int l;
    public int b = -1;
    public int c = -1;
    public int d = 0;
    public boolean f = false;
    public final float[] g = new float[9];
    public final float[] h = new float[9];
    public zl[] i = new zl[16];
    public int j = 0;
    public int k = 0;

    public xo3(int i) {
        this.l = i;
    }

    public final void a(zl zlVar) {
        int i = 0;
        while (true) {
            int i2 = this.j;
            zl[] zlVarArr = this.i;
            if (i >= i2) {
                if (i2 >= zlVarArr.length) {
                    this.i = (zl[]) Arrays.copyOf(zlVarArr, zlVarArr.length * 2);
                }
                zl[] zlVarArr2 = this.i;
                int i3 = this.j;
                zlVarArr2[i3] = zlVar;
                this.j = i3 + 1;
                return;
            }
            if (zlVarArr[i] == zlVar) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void b(zl zlVar) {
        int i = this.j;
        int i2 = 0;
        while (i2 < i) {
            if (this.i[i2] == zlVar) {
                while (i2 < i - 1) {
                    zl[] zlVarArr = this.i;
                    int i3 = i2 + 1;
                    zlVarArr[i2] = zlVarArr[i3];
                    i2 = i3;
                }
                this.j--;
                return;
            }
            i2++;
        }
    }

    public final void c() {
        this.l = 5;
        this.d = 0;
        this.b = -1;
        this.c = -1;
        this.e = 0.0f;
        this.f = false;
        int i = this.j;
        for (int i2 = 0; i2 < i; i2++) {
            this.i[i2] = null;
        }
        this.j = 0;
        this.k = 0;
        this.a = false;
        Arrays.fill(this.h, 0.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.b - ((xo3) obj).b;
    }

    public final void d(zw1 zw1Var, float f) {
        this.e = f;
        this.f = true;
        int i = this.j;
        this.c = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.i[i2].h(zw1Var, this, false);
        }
        this.j = 0;
    }

    public final void e(zw1 zw1Var, zl zlVar) {
        int i = this.j;
        for (int i2 = 0; i2 < i; i2++) {
            this.i[i2].i(zw1Var, zlVar, false);
        }
        this.j = 0;
    }

    public final String toString() {
        return "" + this.b;
    }
}
