package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface un0 {
    default int F(float f) {
        float fV = v(f);
        if (Float.isInfinite(fV)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fV);
    }

    default long J(long j) {
        if (j == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float fV = v(Float.intBitsToFloat((int) (j >> 32)));
        float fV2 = v(Float.intBitsToFloat((int) (j & 4294967295L)));
        return (((long) Float.floatToRawIntBits(fV)) << 32) | (((long) Float.floatToRawIntBits(fV2)) & 4294967295L);
    }

    default float M(long j) {
        if (!uy3.a(ty3.b(j), 4294967296L)) {
            ok1.b("Only Sp can convert to Px");
        }
        return v(i(j));
    }

    float d();

    default float i(long j) {
        if (!uy3.a(ty3.b(j), 4294967296L)) {
            ok1.b("Only Sp can convert to Px");
        }
        float[] fArr = y51.a;
        if (u() < 1.03f) {
            return u() * ty3.c(j);
        }
        x51 x51VarA = y51.a(u());
        if (x51VarA != null) {
            return x51VarA.a(ty3.c(j));
        }
        return u() * ty3.c(j);
    }

    float u();

    default float v(float f) {
        return d() * f;
    }
}
