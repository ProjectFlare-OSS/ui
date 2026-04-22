package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vd5 extends cc5 {
    public boolean c;

    public vd5(ji5 ji5Var) {
        super(ji5Var);
        ((ji5) this.b).A++;
    }

    public final void q() {
        if (this.c) {
            return;
        }
        xw.p("Not initialized");
    }

    public final void r() {
        if (this.c) {
            xw.p("Can't initialize twice");
        } else {
            if (s()) {
                return;
            }
            ((ji5) this.b).C.incrementAndGet();
            this.c = true;
        }
    }

    public abstract boolean s();
}
