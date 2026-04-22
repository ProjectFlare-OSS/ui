package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface bi1 {
    long a();

    boolean b();

    vo2 c();

    void d(ut3 ut3Var);

    void destroy();

    void e(q81 q81Var);

    void f(tn2 tn2Var);

    default FrameLayout g(MyAccessibilityService myAccessibilityService, final eo2 eo2Var, final zh1 zh1Var) {
        FrameLayout frameLayout = new FrameLayout(myAccessibilityService);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: yh1
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (zh1Var.c().getPanelPosType() == st3.b) {
                    eo2Var.k.b(i4 - i2);
                }
            }
        });
        frameLayout.setOnTouchListener(new ai1(this, zh1Var));
        return frameLayout;
    }

    void h();

    void i(wk3 wk3Var);

    default void j() {
    }

    default void k(vo2 vo2Var, eo2 eo2Var, LinkedList linkedList, wk3 wk3Var) {
        vo2Var.getClass();
        wk3Var.getClass();
        vo2Var.setPanelManager(eo2Var);
        vo2Var.setCustomShortcutClickListener(wk3Var);
        vo2Var.setShortcutClickListener(eo2Var.K);
        vo2Var.setLayoutChangedListener(eo2Var.A);
        vo2Var.r();
        vo2Var.g();
        eo2Var.m();
        vo2Var.setPanelActions(eo2Var.G);
        vo2Var.b();
        vo2Var.setTypes(linkedList);
        vo2Var.setOriginalTypes(linkedList);
        vo2Var.a(true);
        vo2Var.setSliderListener(eo2Var.B);
        vo2Var.setInterceptTouchListener(new xh1(0, this, eo2Var));
    }

    void l(long j);

    FrameLayout m();

    tn2 n();
}
