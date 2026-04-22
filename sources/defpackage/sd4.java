package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sd4 extends pb4 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ud4 b;

    public /* synthetic */ sd4(ud4 ud4Var, int i) {
        this.a = i;
        this.b = ud4Var;
    }

    @Override // defpackage.ob4
    public final void c() {
        View view;
        int i = this.a;
        ud4 ud4Var = this.b;
        switch (i) {
            case 0:
                if (ud4Var.o && (view = ud4Var.g) != null) {
                    view.setTranslationY(0.0f);
                    ud4Var.d.setTranslationY(0.0f);
                }
                ud4Var.d.setVisibility(8);
                ud4Var.d.setTransitioning(false);
                ud4Var.s = null;
                ly2 ly2Var = ud4Var.k;
                if (ly2Var != null) {
                    ly2Var.o(ud4Var.j);
                    ud4Var.j = null;
                    ud4Var.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = ud4Var.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = s94.a;
                    h94.c(actionBarOverlayLayout);
                }
                break;
            default:
                ud4Var.s = null;
                ud4Var.d.requestLayout();
                break;
        }
    }
}
