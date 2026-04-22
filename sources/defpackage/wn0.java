package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wn0 implements un0 {
    public final float b;
    public final float c;
    public final x51 d;

    public wn0(float f, float f2, x51 x51Var) {
        this.b = f;
        this.c = f2;
        this.d = x51Var;
    }

    @Override // defpackage.un0
    public final float d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wn0)) {
            return false;
        }
        wn0 wn0Var = (wn0) obj;
        return Float.compare(this.b, wn0Var.b) == 0 && Float.compare(this.c, wn0Var.c) == 0 && this.d.equals(wn0Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + s82.j(Float.hashCode(this.b) * 31, this.c, 31);
    }

    @Override // defpackage.un0
    public final float i(long j) {
        if (uy3.a(ty3.b(j), 4294967296L)) {
            return this.d.a(ty3.c(j));
        }
        xw.p("Only Sp can convert to Px");
        return 0.0f;
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.b + ", fontScale=" + this.c + ", converter=" + this.d + ')';
    }

    @Override // defpackage.un0
    public final float u() {
        return this.c;
    }
}
