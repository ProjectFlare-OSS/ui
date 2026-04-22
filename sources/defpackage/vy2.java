package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vy2 implements x74 {
    public boolean a = false;
    public boolean b = false;
    public hz0 c;
    public final uy2 d;

    public vy2(uy2 uy2Var) {
        this.d = uy2Var;
    }

    @Override // defpackage.x74
    public final x74 b(String str) {
        if (this.a) {
            throw new lw0("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
        this.d.i(this.c, str, this.b);
        return this;
    }

    @Override // defpackage.x74
    public final x74 c(boolean z) {
        if (this.a) {
            throw new lw0("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
        this.d.c(this.c, z ? 1 : 0, this.b);
        return this;
    }
}
