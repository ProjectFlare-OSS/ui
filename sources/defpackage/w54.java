package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w54 extends c64 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w54(Unsafe unsafe, int i) {
        super(unsafe);
        this.b = i;
    }

    @Override // defpackage.c64
    public final boolean c(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (f64.g) {
                    if (f64.h(obj, j) == 0) {
                    }
                } else if (f64.i(obj, j) == 0) {
                }
                break;
            default:
                if (f64.g) {
                    if (f64.h(obj, j) == 0) {
                    }
                } else if (f64.i(obj, j) == 0) {
                }
                break;
        }
        return false;
    }

    @Override // defpackage.c64
    public final byte d(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!f64.g) {
                }
                break;
            default:
                if (!f64.g) {
                }
                break;
        }
        return f64.i(obj, j);
    }

    @Override // defpackage.c64
    public final double e(Object obj, long j) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(h(obj, j));
    }

    @Override // defpackage.c64
    public final float f(Object obj, long j) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(g(obj, j));
    }

    @Override // defpackage.c64
    public final void k(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!f64.g) {
                    f64.l(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    f64.k(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!f64.g) {
                    f64.l(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    f64.k(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // defpackage.c64
    public final void l(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                o(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                o(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // defpackage.c64
    public final void m(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                n(Float.floatToIntBits(f), j, obj);
                break;
            default:
                n(Float.floatToIntBits(f), j, obj);
                break;
        }
    }

    @Override // defpackage.c64
    public final boolean r() {
        switch (this.b) {
        }
        return false;
    }
}
