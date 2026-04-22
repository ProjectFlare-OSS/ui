package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z03 {
    public static final d2 a;

    static {
        Integer num = wn1.a;
        a = (num == null || num.intValue() >= 34) ? new gt2() : new az0();
    }

    public abstract int a(int i);

    public double b() {
        return ((((long) a(26)) << 27) + ((long) a(27))) / 9.007199254740992E15d;
    }

    public double c() {
        return d();
    }

    public double d() {
        double dB;
        if (!Double.isInfinite(1.0d) || Math.abs(0.0d) > Double.MAX_VALUE || Math.abs(1.0d) > Double.MAX_VALUE) {
            dB = 0.0d + (b() * 1.0d);
        } else {
            double dB2 = b() * 0.5d;
            dB = 0.0d + dB2 + dB2;
        }
        return dB >= 1.0d ? Math.nextAfter(1.0d, Double.NEGATIVE_INFINITY) : dB;
    }

    public float e() {
        return a(24) / 1.6777216E7f;
    }
}
