package defpackage;

import com.tombayley.volumepanel.service.ui.panels.PanelAndroid16RGB;
import com.tombayley.volumepanel.service.ui.panels.PanelCustom;
import com.tombayley.volumepanel.service.ui.panels.PanelRGB;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wb implements q81 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ArrayList b;

    public /* synthetic */ wb(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        int i = this.a;
        y44 y44Var = y44.a;
        ArrayList<Integer> arrayList = this.b;
        switch (i) {
            case 0:
                vo2 vo2Var = (vo2) obj;
                vo2Var.getClass();
                ((PanelAndroid16RGB) vo2Var).setRgbColors(arrayList);
                break;
            case 1:
                PanelCustom panelCustom = (PanelCustom) obj;
                panelCustom.getClass();
                panelCustom.getCustomStyleData().n0(l50.d0(arrayList));
                panelCustom.c0();
                break;
            default:
                vo2 vo2Var2 = (vo2) obj;
                vo2Var2.getClass();
                ((PanelRGB) vo2Var2).setRgbColors(arrayList);
                break;
        }
        return y44Var;
    }
}
