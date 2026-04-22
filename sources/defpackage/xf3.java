package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xf3 implements Comparator {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Comparator b;

    public xf3(xf3 xf3Var) {
        this.b = xf3Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.a;
        Comparator comparator = this.b;
        switch (i) {
            case 0:
                int iCompare = comparator.compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                return du1.Q.compare(((of3) obj).c, ((of3) obj2).c);
            default:
                int iCompare2 = ((xf3) comparator).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : vk5.f(Integer.valueOf(((of3) obj).g), Integer.valueOf(((of3) obj2).g));
        }
    }

    public xf3(Comparator comparator) {
        this.b = comparator;
    }
}
