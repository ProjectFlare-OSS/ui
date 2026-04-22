package defpackage;

import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import com.tombayley.volumepanel.service.ui.panels.PanelCustom;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cj0 implements q81 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cj0(int i, int i2, Object obj) {
        this.a = i2;
        this.b = i;
        this.c = obj;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        int i = this.a;
        Object obj2 = this.c;
        int i2 = this.b;
        switch (i) {
            case 0:
                PanelCustom panelCustom = (PanelCustom) obj;
                panelCustom.getClass();
                panelCustom.getCustomStyleData().e1(i2);
                panelCustom.setSpacingPx(d55.o((StyleCreatorActivity) obj2, Integer.valueOf(i2)));
                return y44.a;
            default:
                return Boolean.valueOf(((List) obj).addAll(i2, (Collection) obj2));
        }
    }
}
