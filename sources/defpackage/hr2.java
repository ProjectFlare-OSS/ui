package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hr2 implements o81 {
    public final /* synthetic */ ir2 a;

    public hr2(ir2 ir2Var) {
        this.a = ir2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, qr1] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v3, types: [ec2] */
    /* JADX WARN: Type inference failed for: r9v2, types: [ec2] */
    @Override // defpackage.o81
    public final Object invoke() {
        ArrayList arrayList = this.a.a;
        lc2 lc2Var = new lc2(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ?? r4 = (qr1) arrayList.get(i);
            Object obj = r4.b;
            int i2 = r4.a;
            Object mp1Var = obj != null ? new mp1(Integer.valueOf(i2), r4.b) : Integer.valueOf(i2);
            int iF = lc2Var.f(mp1Var);
            boolean z = iF < 0;
            Object obj2 = z ? null : lc2Var.c[iF];
            if (obj2 != null) {
                if (obj2 instanceof ec2) {
                    ?? r8 = (ec2) obj2;
                    r8.a(r4);
                    r4 = r8;
                } else {
                    Object[] objArr = xg2.a;
                    ?? ec2Var = new ec2(2);
                    ec2Var.a(obj2);
                    ec2Var.a(r4);
                    r4 = ec2Var;
                }
            }
            if (z) {
                int i3 = ~iF;
                lc2Var.b[i3] = mp1Var;
                lc2Var.c[i3] = r4;
            } else {
                lc2Var.c[iF] = r4;
            }
        }
        return new eb2(lc2Var);
    }
}
