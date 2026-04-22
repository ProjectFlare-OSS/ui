package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kx0 extends bf0 {
    public static final /* synthetic */ int f = 0;
    public long c;
    public boolean d;
    public ql e;

    @Override // defpackage.bf0
    public final bf0 X(int i, String str) {
        z34.j(i);
        return str != null ? new gd2(this, str) : this;
    }

    public final void Y(boolean z) {
        long j = this.c - (z ? 4294967296L : 1L);
        this.c = j;
        if (j <= 0 && this.d) {
            shutdown();
        }
    }

    public final void Z(mp0 mp0Var) {
        ql qlVar = this.e;
        if (qlVar == null) {
            qlVar = new ql();
            this.e = qlVar;
        }
        qlVar.addLast(mp0Var);
    }

    public final void a0(boolean z) {
        this.c = (z ? 4294967296L : 1L) + this.c;
        if (z) {
            return;
        }
        this.d = true;
    }

    public abstract long b0();

    public final boolean c0() {
        ql qlVar = this.e;
        if (qlVar == null) {
            return false;
        }
        mp0 mp0Var = (mp0) (qlVar.isEmpty() ? null : qlVar.removeFirst());
        if (mp0Var == null) {
            return false;
        }
        mp0Var.run();
        return true;
    }

    public abstract void shutdown();
}
