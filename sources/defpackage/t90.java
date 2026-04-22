package defpackage;

import android.util.Pair;
import com.rd.PageIndicatorView2;
import com.tombayley.bottomnav.BottomNav;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import com.tombayley.volumepanel.service.ui.panels.PanelIosOverlay;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t90 extends gb4 {
    public final /* synthetic */ int a;
    public final Object b;

    public t90() {
        this.a = 0;
        this.b = new ArrayList(3);
    }

    @Override // defpackage.gb4
    public void a(int i) {
        eo2 panelManager;
        eo2 panelManager2;
        int i2 = this.a;
        int i3 = 0;
        Object obj = this.b;
        switch (i2) {
            case 0:
                try {
                    ArrayList arrayList = (ArrayList) obj;
                    int size = arrayList.size();
                    while (i3 < size) {
                        Object obj2 = arrayList.get(i3);
                        i3++;
                        ((gb4) obj2).a(i);
                    }
                    return;
                } catch (ConcurrentModificationException e) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                }
            case 1:
                ((sa0) obj).c(false);
                return;
            case 2:
            default:
                return;
            case 3:
                PageIndicatorView2 pageIndicatorView2 = (PageIndicatorView2) obj;
                if (i == 0) {
                    ((s15) pageIndicatorView2.a.b).t().k = pageIndicatorView2.e;
                    return;
                }
                return;
            case 4:
                PanelIosOverlay panelIosOverlay = (PanelIosOverlay) obj;
                if (i == 0) {
                    eo2 panelManager3 = panelIosOverlay.getPanelManager();
                    if (panelManager3 == null || panelManager3.u || (panelManager = panelIosOverlay.getPanelManager()) == null) {
                        return;
                    }
                    panelManager.h();
                    return;
                }
                if (i != 1) {
                    if (i == 2 && (panelManager2 = panelIosOverlay.getPanelManager()) != null) {
                        panelManager2.h();
                        return;
                    }
                    return;
                }
                eo2 panelManager4 = panelIosOverlay.getPanelManager();
                if (panelManager4 != null) {
                    panelManager4.v.removeCallbacks(panelManager4.w);
                    panelManager4.u = false;
                    return;
                }
                return;
        }
    }

    @Override // defpackage.gb4
    public void b(int i, float f, int i2) {
        int i3 = this.a;
        int i4 = 0;
        Object obj = this.b;
        switch (i3) {
            case 0:
                try {
                    ArrayList arrayList = (ArrayList) obj;
                    int size = arrayList.size();
                    while (i4 < size) {
                        Object obj2 = arrayList.get(i4);
                        i4++;
                        ((gb4) obj2).b(i, f, i2);
                    }
                    return;
                } catch (ConcurrentModificationException e) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                }
            case 3:
                PageIndicatorView2 pageIndicatorView2 = (PageIndicatorView2) obj;
                ak1 ak1VarT = ((s15) pageIndicatorView2.a.b).t();
                xg xgVarA = ak1VarT.a();
                boolean z = ak1VarT.k;
                if ((pageIndicatorView2.getMeasuredHeight() == 0 && pageIndicatorView2.getMeasuredWidth() == 0) || !z || xgVarA == xg.a) {
                    return;
                }
                boolean zC = pageIndicatorView2.c();
                int i5 = ak1VarT.q;
                int i6 = ak1VarT.r;
                if (zC) {
                    i = (i5 - 1) - i;
                }
                if (i < 0) {
                    i = 0;
                } else {
                    int i7 = i5 - 1;
                    if (i > i7) {
                        i = i7;
                    }
                }
                boolean z2 = i > i6;
                boolean z3 = !zC ? i + 1 >= i6 : i + (-1) >= i6;
                if (z2 || z3) {
                    ak1VarT.r = i;
                    i6 = i;
                }
                if (i6 != i || f == 0.0f) {
                    f = 1.0f - f;
                } else {
                    i = zC ? i - 1 : i + 1;
                }
                if (f > 1.0f) {
                    f = 1.0f;
                } else if (f < 0.0f) {
                    f = 0.0f;
                }
                Pair pair = new Pair(Integer.valueOf(i), Float.valueOf(f));
                int iIntValue = ((Integer) pair.first).intValue();
                float fFloatValue = ((Float) pair.second).floatValue();
                ak1 ak1VarT2 = ((s15) pageIndicatorView2.a.b).t();
                if (ak1VarT2.k) {
                    int i8 = ak1VarT2.q;
                    if (i8 > 0 && iIntValue >= 0 && iIntValue <= i8 - 1) {
                        i4 = iIntValue;
                    }
                    float f2 = fFloatValue >= 0.0f ? fFloatValue > 1.0f ? 1.0f : fFloatValue : 0.0f;
                    if (f2 == 1.0f) {
                        ak1VarT2.t = ak1VarT2.r;
                        ak1VarT2.r = i4;
                    }
                    ak1VarT2.s = i4;
                    sg sgVar = (sg) ((wa1) pageIndicatorView2.a.c).b;
                    if (sgVar != null) {
                        sgVar.f = true;
                        sgVar.e = f2;
                        sgVar.a();
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // defpackage.gb4
    public void c(int i) {
        int i2 = this.a;
        int i3 = 0;
        Object obj = this.b;
        switch (i2) {
            case 0:
                try {
                    ArrayList arrayList = (ArrayList) obj;
                    int size = arrayList.size();
                    while (i3 < size) {
                        Object obj2 = arrayList.get(i3);
                        i3++;
                        ((gb4) obj2).c(i);
                    }
                    return;
                } catch (ConcurrentModificationException e) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                }
            case 1:
                ((sa0) obj).c(false);
                return;
            case 2:
                j5 j5Var = ((MainActivity) obj).E;
                if (j5Var != null) {
                    ((BottomNav) j5Var.d).c(i);
                    return;
                } else {
                    um1.w("binding");
                    throw null;
                }
            case 3:
            default:
                return;
            case 4:
                PanelIosOverlay panelIosOverlay = (PanelIosOverlay) obj;
                MyAccessibilityService myAccessibilityService = panelIosOverlay.Q;
                if (myAccessibilityService != null) {
                    o44 o44Var = panelIosOverlay.getTypes().get(i);
                    o44Var.getClass();
                    myAccessibilityService.d = o44Var;
                    return;
                }
                return;
        }
    }

    public /* synthetic */ t90(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
