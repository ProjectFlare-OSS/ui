package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lg3 implements Iterable, zq1 {
    public final /* synthetic */ sn0 a;

    public lg3(sn0 sn0Var) {
        this.a = sn0Var;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new rn0(this.a);
    }
}
