package defpackage;

import android.view.View;
import com.tombayley.volumepanel.service.ui.panels.PanelOxygenOs;
import com.tombayley.volumepanel.service.ui.views.CustomShortcutView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ko2 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ PanelOxygenOs b;

    public /* synthetic */ ko2(PanelOxygenOs panelOxygenOs, int i) {
        this.a = i;
        this.b = panelOxygenOs;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.a;
        PanelOxygenOs panelOxygenOs = this.b;
        switch (i) {
            case 0:
                CustomShortcutView customShortcutView = panelOxygenOs.d0;
                if (customShortcutView != null) {
                    customShortcutView.callOnClick();
                    return;
                } else {
                    um1.w("customShortcutTop");
                    throw null;
                }
            default:
                int i2 = PanelOxygenOs.f0;
                panelOxygenOs.z();
                return;
        }
    }
}
