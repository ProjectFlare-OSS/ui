package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qs5 extends wi5 {
    @Override // defpackage.wi5
    public final void b(Object obj, long j, byte b) {
        if (vs5.g) {
            vs5.c(obj, j, b);
        } else {
            vs5.d(obj, j, b);
        }
    }

    @Override // defpackage.wi5
    public final boolean d(Object obj, long j) {
        return vs5.g ? vs5.n(obj, j) : vs5.o(obj, j);
    }

    @Override // defpackage.wi5
    public final void e(Object obj, long j, boolean z) {
        if (vs5.g) {
            vs5.c(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            vs5.d(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // defpackage.wi5
    public final float f(Object obj, long j) {
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // defpackage.wi5
    public final void i(Object obj, long j, float f) {
        this.a.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // defpackage.wi5
    public final double j(Object obj, long j) {
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // defpackage.wi5
    public final void l(Object obj, long j, double d) {
        this.a.putLong(obj, j, Double.doubleToLongBits(d));
    }
}
