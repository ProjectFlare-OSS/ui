package defpackage;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x45 implements Comparator {
    public final /* synthetic */ p35 a;
    public final /* synthetic */ k24 b;

    public x45(p35 p35Var, k24 k24Var) {
        this.a = p35Var;
        this.b = k24Var;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        c45 c45Var = (c45) obj;
        c45 c45Var2 = (c45) obj2;
        if (c45Var instanceof o45) {
            return !(c45Var2 instanceof o45) ? 1 : 0;
        }
        if (c45Var2 instanceof o45) {
            return -1;
        }
        p35 p35Var = this.a;
        return p35Var == null ? c45Var.h().compareTo(c45Var2.h()) : (int) q74.o0(p35Var.f(this.b, Arrays.asList(c45Var, c45Var2)).p().doubleValue());
    }
}
