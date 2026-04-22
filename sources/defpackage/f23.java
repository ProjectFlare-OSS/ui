package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f23 {
    public static final f23 e = new f23(0.0f, 0.0f, 0.0f, 0.0f);
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public f23(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final long a() {
        float f = this.c;
        float f2 = this.a;
        float f3 = ((f - f2) / 2.0f) + f2;
        float f4 = this.d;
        float f5 = this.b;
        return (((long) Float.floatToRawIntBits(((f4 - f5) / 2.0f) + f5)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32);
    }

    public final long b() {
        float f = this.c - this.a;
        return (((long) Float.floatToRawIntBits(this.d - this.b)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public final f23 c(float f, float f2) {
        return new f23(this.a + f, this.b + f2, this.c + f, this.d + f2);
    }

    public final f23 d(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new f23(Float.intBitsToFloat(i) + this.a, Float.intBitsToFloat(i2) + this.b, Float.intBitsToFloat(i) + this.c, Float.intBitsToFloat(i2) + this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f23)) {
            return false;
        }
        f23 f23Var = (f23) obj;
        return Float.compare(this.a, f23Var.a) == 0 && Float.compare(this.b, f23Var.b) == 0 && Float.compare(this.c, f23Var.c) == 0 && Float.compare(this.d, f23Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + s82.j(s82.j(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + d55.E(this.a) + ", " + d55.E(this.b) + ", " + d55.E(this.c) + ", " + d55.E(this.d) + ')';
    }
}
