package defpackage;

import android.animation.Animator;
import android.util.Log;
import android.view.WindowManager;
import com.tombayley.volumepanel.service.ui.panels.PanelIosOverlay;
import com.tombayley.volumepanel.service.ui.shortcuts.PanelShortcuts;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hn2 implements tl3 {
    public final /* synthetic */ tn2 a;
    public final /* synthetic */ PanelIosOverlay b;
    public final /* synthetic */ WindowManager c;

    public hn2(tn2 tn2Var, PanelIosOverlay panelIosOverlay, WindowManager windowManager) {
        this.a = tn2Var;
        this.b = panelIosOverlay;
        this.c = windowManager;
    }

    public final void a() {
        if (this.a == tn2.a) {
            PanelShortcuts panelShortcuts = this.b.getPanelShortcuts();
            if (panelShortcuts == null) {
                Log.e("WindowUtil", "Trying to remove null view from window");
            } else if (vk5.v(panelShortcuts)) {
                this.c.removeViewImmediate(panelShortcuts);
            } else {
                Log.e("WindowUtil", "Trying to update view not attached to window");
            }
        }
    }

    @Override // defpackage.tl3, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.getClass();
        a();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        a();
    }
}
