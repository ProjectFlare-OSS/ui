package defpackage;

import com.google.android.material.button.MaterialButton;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import com.tombayley.volumepanel.service.ui.shortcuts.PanelShortcuts;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m22 implements ch2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ tq b;

    public /* synthetic */ m22(tq tqVar, int i) {
        this.a = i;
        this.b = tqVar;
    }

    @Override // defpackage.ch2
    public final void b(Object obj) {
        int i = this.a;
        tq tqVar = this.b;
        switch (i) {
            case 0:
                List<zk3> list = (List) obj;
                vo2 vo2Var = ((MainActivity) tqVar).F;
                if (vo2Var == null) {
                    um1.w("panelStyle");
                    throw null;
                }
                PanelShortcuts panelShortcuts = vo2Var.getPanelShortcuts();
                list.getClass();
                panelShortcuts.setItems(list);
                return;
            default:
                StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) tqVar;
                v5 v5Var = styleCreatorActivity.E;
                if (v5Var != null) {
                    ((MaterialButton) v5Var.j).setVisibility(styleCreatorActivity.A().f().d() != null ? 0 : 8);
                    return;
                } else {
                    um1.w("binding");
                    throw null;
                }
        }
    }
}
