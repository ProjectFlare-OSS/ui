package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nt1 implements o91, Serializable {
    private final int arity;

    public nt1(int i) {
        this.arity = i;
    }

    @Override // defpackage.o91
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        x33.a.getClass();
        return y33.a(this);
    }
}
