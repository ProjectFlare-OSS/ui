package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kt0 {
    public final s15 a;
    public final long[] b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public kt0(int i) {
        this(new s15(24), new long[10]);
        switch (i) {
            case 1:
                break;
            default:
                kt0 kt0Var = lt0.b;
                this.a = new s15(kt0Var.a);
                this.b = Arrays.copyOf(kt0Var.b, 10);
                break;
        }
    }

    public static void a(kt0 kt0Var, kt0 kt0Var2) {
        s15 s15Var = kt0Var.a;
        long[] jArr = (long[]) s15Var.b;
        s15 s15Var2 = kt0Var2.a;
        long[] jArr2 = (long[]) s15Var2.b;
        long[] jArr3 = kt0Var2.b;
        mk5.W(jArr, jArr2, jArr3);
        long[] jArr4 = (long[]) s15Var.c;
        long[] jArr5 = (long[]) s15Var2.c;
        long[] jArr6 = (long[]) s15Var2.d;
        mk5.W(jArr4, jArr5, jArr6);
        mk5.W((long[]) s15Var.d, jArr6, jArr3);
        mk5.W(kt0Var.b, (long[]) s15Var2.b, (long[]) s15Var2.c);
    }

    public kt0(kt0 kt0Var) {
        this(1);
        a(this, kt0Var);
    }

    public /* synthetic */ kt0(s15 s15Var, long[] jArr) {
        this.a = s15Var;
        this.b = jArr;
    }
}
