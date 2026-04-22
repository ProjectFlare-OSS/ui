package defpackage;

import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hj0 implements q81 {
    public final /* synthetic */ int a;
    public final /* synthetic */ LinkedList b;

    public /* synthetic */ hj0(LinkedList linkedList, int i) {
        this.a = i;
        this.b = linkedList;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        int i = this.a;
        y44 y44Var = y44.a;
        LinkedList linkedList = this.b;
        vo2 vo2Var = (vo2) obj;
        switch (i) {
            case 0:
                vo2Var.getClass();
                vo2Var.setTypes(linkedList);
                vo2Var.setOriginalTypes(linkedList);
                break;
            default:
                vo2Var.getClass();
                vo2Var.setTypes(linkedList);
                vo2Var.a(true);
                break;
        }
        return y44Var;
    }
}
