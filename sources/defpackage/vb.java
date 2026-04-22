package defpackage;

import com.tombayley.volumepanel.service.ui.panels.PanelAndroid16RGB;
import com.tombayley.volumepanel.service.ui.panels.PanelCustom;
import com.tombayley.volumepanel.service.ui.panels.PanelRGB;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vb implements q81 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;

    public /* synthetic */ vb(int i, long j) {
        this.a = i;
        this.b = j;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        rz rzVar;
        Object i73Var;
        int i = this.a;
        y44 y44Var = y44.a;
        long j = this.b;
        switch (i) {
            case 0:
                vo2 vo2Var = (vo2) obj;
                vo2Var.getClass();
                ((PanelAndroid16RGB) vo2Var).setRgbAnimSpeed(j);
                return y44Var;
            case 1:
                yw ywVar = (yw) obj;
                q81 q81Var = ywVar.b;
                if (q81Var != null && (rzVar = ywVar.a) != null) {
                    try {
                        i73Var = q81Var.invoke(Long.valueOf(j));
                    } catch (Throwable th) {
                        i73Var = new i73(th);
                    }
                    rzVar.resumeWith(i73Var);
                    break;
                }
                return y44Var;
            case 2:
                PanelCustom panelCustom = (PanelCustom) obj;
                panelCustom.getClass();
                panelCustom.getCustomStyleData().i0(j);
                panelCustom.c0();
                return y44Var;
            case 3:
                ((hc2) obj).c(ne1.b, Long.valueOf(j));
                return null;
            default:
                vo2 vo2Var2 = (vo2) obj;
                vo2Var2.getClass();
                ((PanelRGB) vo2Var2).setRgbAnimSpeed(j);
                return y44Var;
        }
    }
}
