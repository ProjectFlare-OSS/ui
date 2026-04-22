package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ik5 extends wq {
    public boolean c;

    public ik5(ji5 ji5Var) {
        super(ji5Var);
        ((ji5) this.b).A++;
    }

    public abstract boolean q();

    public final void r() {
        if (this.c) {
            return;
        }
        xw.p("Not initialized");
    }

    public final void s() {
        if (this.c) {
            xw.p("Can't initialize twice");
        } else {
            if (q()) {
                return;
            }
            ((ji5) this.b).C.incrementAndGet();
            this.c = true;
        }
    }
}
