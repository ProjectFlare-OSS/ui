package defpackage;

import com.tombayley.volumepanel.service.ui.panels.PanelCustom;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gh0 implements q81 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ gh0(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) throws Exception {
        int i = this.a;
        y44 y44Var = y44.a;
        String str = this.b;
        switch (i) {
            case 0:
                PanelCustom panelCustom = (PanelCustom) obj;
                panelCustom.getClass();
                panelCustom.getCustomStyleData().g1(str);
                panelCustom.U();
                return y44Var;
            case 1:
                PanelCustom panelCustom2 = (PanelCustom) obj;
                panelCustom2.getClass();
                panelCustom2.getCustomStyleData().E0(str);
                panelCustom2.g0();
                return y44Var;
            case 2:
                PanelCustom panelCustom3 = (PanelCustom) obj;
                panelCustom3.getClass();
                panelCustom3.getCustomStyleData().h0(str);
                panelCustom3.c0();
                return y44Var;
            case 3:
                PanelCustom panelCustom4 = (PanelCustom) obj;
                panelCustom4.getClass();
                panelCustom4.getCustomStyleData().j0(str);
                panelCustom4.c0();
                return y44Var;
            case 4:
                PanelCustom panelCustom5 = (PanelCustom) obj;
                panelCustom5.getClass();
                panelCustom5.getCustomStyleData().m0(str);
                panelCustom5.S(true);
                return y44Var;
            case 5:
                lb3 lb3Var = (lb3) obj;
                lb3Var.getClass();
                rb3 rb3VarR = lb3Var.R("\n        DELETE FROM shortcut_items\n        WHERE shortcut_key LIKE ?\n        ");
                try {
                    rb3VarR.r(1, str);
                    rb3VarR.N();
                    return y44Var;
                } finally {
                    rb3VarR.close();
                }
            default:
                String str2 = (String) obj;
                str2.getClass();
                return bs3.U(str2) ? str2.length() < str.length() ? str : str2 : str.concat(str2);
        }
    }
}
