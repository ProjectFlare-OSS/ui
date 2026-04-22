package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vr0 implements hg3, as0 {
    public final hg3 a;
    public final int b;

    public vr0(hg3 hg3Var, int i) {
        hg3Var.getClass();
        this.a = hg3Var;
        this.b = i;
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
    }

    @Override // defpackage.as0
    public final hg3 a(int i) {
        int i2 = this.b + i;
        return i2 < 0 ? new vr0(this, i) : new vr0(this.a, i2);
    }

    @Override // defpackage.hg3
    public final Iterator iterator() {
        return new p1(this);
    }
}
