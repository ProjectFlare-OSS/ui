package defpackage;

import android.view.View;
import com.tombayley.volumepanel.R;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zg4 extends nt1 implements e91 {
    public final /* synthetic */ int i;
    public final /* synthetic */ ah4 j;
    public final /* synthetic */ e91 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zg4(ah4 ah4Var, e91 e91Var, int i) {
        super(2);
        this.i = i;
        this.j = ah4Var;
        this.k = e91Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        int i = this.i;
        y44 y44Var = y44.a;
        e91 e91Var = this.k;
        ah4 ah4Var = this.j;
        int i2 = 1;
        int i3 = 0;
        switch (i) {
            case 0:
                q90 q90Var = (q90) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (!q90Var.G(iIntValue & 1, (iIntValue & 3) != 2)) {
                    q90Var.J();
                } else {
                    ae.a(ah4Var.a, e91Var, q90Var, 0);
                }
                break;
            default:
                q90 q90Var2 = (q90) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (!q90Var2.G(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    q90Var2.J();
                } else {
                    ed edVar = ah4Var.a;
                    Object tag = edVar.getTag(R.id.inspection_slot_table_set);
                    ee0 ee0Var = null;
                    Set set = (!(tag instanceof Set) || ((tag instanceof zq1) && !(tag instanceof cr1))) ? null : (Set) tag;
                    if (set == null) {
                        Object parent = edVar.getParent();
                        View view = parent instanceof View ? (View) parent : null;
                        Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                        set = (!(tag2 instanceof Set) || ((tag2 instanceof zq1) && !(tag2 instanceof cr1))) ? null : (Set) tag2;
                    }
                    if (set != null) {
                        set.add(q90Var2.q());
                        q90Var2.q = true;
                        q90Var2.C = true;
                        q90Var2.c.b();
                        q90Var2.H.b();
                        rn3 rn3Var = q90Var2.I;
                        on3 on3Var = rn3Var.a;
                        rn3Var.e = on3Var.j;
                        rn3Var.f = on3Var.k;
                    }
                    boolean zD = q90Var2.d(ah4Var);
                    Object objE = q90Var2.E();
                    uk5 uk5Var = l90.a;
                    if (zD || objE == uk5Var) {
                        objE = new yg4(ah4Var, ee0Var, i3);
                        q90Var2.W(objE);
                    }
                    d55.b(q90Var2, (e91) objE, edVar);
                    boolean zD2 = q90Var2.d(ah4Var);
                    Object objE2 = q90Var2.E();
                    if (zD2 || objE2 == uk5Var) {
                        objE2 = new yg4(ah4Var, ee0Var, i2);
                        q90Var2.W(objE2);
                    }
                    d55.b(q90Var2, (e91) objE2, edVar);
                    rx.a(il1.a.a(set), w22.v(-280240369, new zg4(ah4Var, e91Var, i3), q90Var2), q90Var2, 56);
                }
                break;
        }
        return y44Var;
    }
}
