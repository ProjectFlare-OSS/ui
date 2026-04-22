package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nx5 extends wi5 {
    @Override // defpackage.wi5
    public final double a(Object obj, long j) {
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // defpackage.wi5
    public final float c(Object obj, long j) {
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // defpackage.wi5
    public final void e(Object obj, long j, boolean z) {
        if (px5.g) {
            px5.c(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            px5.d(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // defpackage.wi5
    public final void g(Object obj, long j, byte b) {
        if (px5.g) {
            px5.c(obj, j, b);
        } else {
            px5.d(obj, j, b);
        }
    }

    @Override // defpackage.wi5
    public final void h(Object obj, long j, double d) {
        this.a.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // defpackage.wi5
    public final void k(Object obj, long j, float f) {
        this.a.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // defpackage.wi5
    public final boolean m(Object obj, long j) {
        return px5.g ? px5.m(obj, j) : px5.n(obj, j);
    }
}
