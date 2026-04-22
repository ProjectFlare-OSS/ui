package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class it0 {
    public final long[] a;
    public final long[] b;
    public final long[] c;

    public it0() {
        it0 it0Var = lt0.a;
        this.a = Arrays.copyOf(it0Var.a, 10);
        this.b = Arrays.copyOf(it0Var.b, 10);
        this.c = Arrays.copyOf(it0Var.c, 10);
    }

    public final void a(it0 it0Var, int i) {
        mk5.w(this.a, it0Var.a, i);
        mk5.w(this.b, it0Var.b, i);
        mk5.w(this.c, it0Var.c, i);
    }

    public void b(long[] jArr, long[] jArr2) {
        System.arraycopy(jArr2, 0, jArr, 0, 10);
    }

    public it0(long[] jArr, long[] jArr2, long[] jArr3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = jArr3;
    }
}
