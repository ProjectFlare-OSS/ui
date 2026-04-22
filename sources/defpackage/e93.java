package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e93 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    static {
        vk5.b(0.0f, 0.0f, 0.0f, 0.0f, 0L);
    }

    public e93(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = j4;
    }

    public final float a() {
        return this.d - this.b;
    }

    public final float b() {
        return this.c - this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e93)) {
            return false;
        }
        e93 e93Var = (e93) obj;
        return Float.compare(this.a, e93Var.a) == 0 && Float.compare(this.b, e93Var.b) == 0 && Float.compare(this.c, e93Var.c) == 0 && Float.compare(this.d, e93Var.d) == 0 && n52.q(this.e, e93Var.e) && n52.q(this.f, e93Var.f) && n52.q(this.g, e93Var.g) && n52.q(this.h, e93Var.h);
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + pk4.h(pk4.h(pk4.h(s82.j(s82.j(s82.j(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31), this.g, 31);
    }

    public final String toString() {
        String str = d55.E(this.a) + ", " + d55.E(this.b) + ", " + d55.E(this.c) + ", " + d55.E(this.d);
        long j = this.e;
        long j2 = this.f;
        boolean zQ = n52.q(j, j2);
        long j3 = this.g;
        long j4 = this.h;
        if (!zQ || !n52.q(j2, j3) || !n52.q(j3, j4)) {
            StringBuilder sbS = pk4.s("RoundRect(rect=", str, ", topLeft=");
            sbS.append((Object) n52.D(j));
            sbS.append(", topRight=");
            sbS.append((Object) n52.D(j2));
            sbS.append(", bottomRight=");
            sbS.append((Object) n52.D(j3));
            sbS.append(", bottomLeft=");
            sbS.append((Object) n52.D(j4));
            sbS.append(')');
            return sbS.toString();
        }
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i) == Float.intBitsToFloat(i2)) {
            StringBuilder sbS2 = pk4.s("RoundRect(rect=", str, ", radius=");
            sbS2.append(d55.E(Float.intBitsToFloat(i)));
            sbS2.append(')');
            return sbS2.toString();
        }
        StringBuilder sbS3 = pk4.s("RoundRect(rect=", str, ", x=");
        sbS3.append(d55.E(Float.intBitsToFloat(i)));
        sbS3.append(", y=");
        sbS3.append(d55.E(Float.intBitsToFloat(i2)));
        sbS3.append(')');
        return sbS3.toString();
    }
}
