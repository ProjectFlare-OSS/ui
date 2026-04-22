package com.tombayley.volumepanel.service.ui.shortcuts;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import com.tombayley.volumepanel.app.ui.views.GridAutoFitLayoutManager;
import com.tombayley.volumepanel.service.ui.shortcuts.PanelShortcuts;
import defpackage.as4;
import defpackage.dl3;
import defpackage.f62;
import defpackage.fl3;
import defpackage.fp3;
import defpackage.gj2;
import defpackage.hv3;
import defpackage.io2;
import defpackage.ki4;
import defpackage.oh0;
import defpackage.oo2;
import defpackage.sn2;
import defpackage.um1;
import defpackage.ut3;
import defpackage.v23;
import defpackage.zk3;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PanelShortcuts extends RecyclerView {
    public static final /* synthetic */ int Y0 = 0;
    public Integer M0;
    public boolean N0;
    public LinkedList O0;
    public fl3 P0;
    public GridAutoFitLayoutManager Q0;
    public hv3 R0;
    public final fp3 S0;
    public boolean T0;
    public long U0;
    public final gj2 V0;
    public oo2 W0;
    public final HashMap X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelShortcuts(Context context) {
        super(context);
        context.getClass();
        this.O0 = new LinkedList();
        int i = 0;
        this.S0 = new fp3(i, i, i, 14);
        this.U0 = 200L;
        this.V0 = new gj2((Object) this);
        this.X0 = new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItems$lambda$0(PanelShortcuts panelShortcuts) {
        fl3 fl3Var = panelShortcuts.P0;
        if (fl3Var != null) {
            fl3Var.d();
        } else {
            um1.w("shortcutAdapter");
            throw null;
        }
    }

    public final boolean getFixedHeight() {
        return this.N0;
    }

    public final int getItemCount() {
        fl3 fl3Var = this.P0;
        if (fl3Var == null) {
            return 0;
        }
        if (fl3Var != null) {
            return fl3Var.a();
        }
        um1.w("shortcutAdapter");
        throw null;
    }

    public final Integer getMaxSpanCount() {
        return this.M0;
    }

    public final oo2 getNumShortcutsListener() {
        return this.W0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        v23 itemAnimator = getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.e();
        }
        super.onDetachedFromWindow();
    }

    public final void setAnimationDuration(long j) {
        this.U0 = j;
        v23 itemAnimator = getItemAnimator();
        itemAnimator.getClass();
        itemAnimator.c = j;
        v23 itemAnimator2 = getItemAnimator();
        itemAnimator2.getClass();
        itemAnimator2.d = j;
    }

    public final void setAutoFit(boolean z) {
        GridAutoFitLayoutManager gridAutoFitLayoutManager = this.Q0;
        if (gridAutoFitLayoutManager != null) {
            if (gridAutoFitLayoutManager == null) {
                um1.w("gridLayoutManager");
                throw null;
            }
            gridAutoFitLayoutManager.Q = z;
            gridAutoFitLayoutManager.I1();
        }
    }

    public final void setCornerRadius(float f) {
        fl3 fl3Var = this.P0;
        if (fl3Var == null) {
            return;
        }
        fl3Var.d.d = f;
        fl3Var.d();
    }

    public final void setEditMode(boolean z) {
        this.T0 = z;
        if (z) {
            t0();
            hv3 hv3Var = this.R0;
            if (hv3Var == null) {
                um1.w("swipeDragHelper");
                throw null;
            }
            hv3Var.g = true;
        } else {
            hv3 hv3Var2 = this.R0;
            if (hv3Var2 == null) {
                um1.w("swipeDragHelper");
                throw null;
            }
            hv3Var2.g = false;
        }
        oo2 oo2Var = this.W0;
        if (oo2Var != null) {
            ((io2) oo2Var).s();
        }
    }

    public final void setFixedHeight(boolean z) {
        this.N0 = z;
    }

    public final void setItemBackgroundColor(int i) {
        fl3 fl3Var = this.P0;
        if (fl3Var == null) {
            return;
        }
        fl3Var.d.f = i;
        fl3Var.d();
    }

    public final void setItemIconColor(int i) {
        fl3 fl3Var = this.P0;
        if (fl3Var == null) {
            return;
        }
        fl3Var.d.e = i;
        fl3Var.d();
    }

    public final void setItemOrderChangeListener(dl3 dl3Var) {
        dl3Var.getClass();
        fl3 fl3Var = this.P0;
        if (fl3Var != null) {
            fl3Var.f = dl3Var;
        } else {
            um1.w("shortcutAdapter");
            throw null;
        }
    }

    public final void setItemSize(int i) {
        GridAutoFitLayoutManager gridAutoFitLayoutManager = this.Q0;
        if (gridAutoFitLayoutManager != null) {
            gridAutoFitLayoutManager.R = i;
        }
        fl3 fl3Var = this.P0;
        if (fl3Var == null) {
            return;
        }
        fl3Var.d.b = i;
        fl3Var.d();
        u0();
    }

    public final void setItems(List<zk3> list) {
        list.getClass();
        this.O0 = new LinkedList(list);
        z0(new f62(16, this));
        oo2 oo2Var = this.W0;
        if (oo2Var != null) {
            ((io2) oo2Var).s();
        }
    }

    public final void setMaxSpanCount(Integer num) {
        this.M0 = num;
    }

    public final void setNumShortcutsListener(oo2 oo2Var) {
        this.W0 = oo2Var;
    }

    public final void setPosition(sn2 sn2Var) {
        int i;
        sn2Var.getClass();
        int iOrdinal = sn2Var.ordinal();
        if (iOrdinal != 0) {
            i = 1;
            if (iOrdinal != 1) {
                if (iOrdinal != 2 && iOrdinal != 3) {
                    if (iOrdinal == 4) {
                        return;
                    }
                    ki4.a();
                    return;
                }
                i = 0;
            }
        } else {
            i = 0;
        }
        setLayoutDirection(i);
    }

    public final void setReverseLayout(boolean z) {
        GridAutoFitLayoutManager gridAutoFitLayoutManager = this.Q0;
        if (gridAutoFitLayoutManager != null) {
            gridAutoFitLayoutManager.m(null);
            if (z == gridAutoFitLayoutManager.t) {
                return;
            }
            gridAutoFitLayoutManager.t = z;
            gridAutoFitLayoutManager.B0();
        }
    }

    public final void setSpacing(int i) {
        GridAutoFitLayoutManager gridAutoFitLayoutManager = this.Q0;
        if (gridAutoFitLayoutManager != null) {
            gridAutoFitLayoutManager.S = i;
        }
        fp3 fp3Var = this.S0;
        fp3Var.a = i;
        fp3Var.b = i;
        fp3Var.c = i;
        fp3Var.d = i;
        fl3 fl3Var = this.P0;
        if (fl3Var != null) {
            fl3Var.d();
        }
        u0();
    }

    public final void t0() {
        if (this.P0 == null) {
            um1.w("shortcutAdapter");
            throw null;
        }
        zk3 zk3Var = new zk3(r1.a() - 1, -1, "edit", "", "");
        this.O0.add(zk3Var);
        fl3 fl3Var = this.P0;
        if (fl3Var == null) {
            um1.w("shortcutAdapter");
            throw null;
        }
        fl3Var.d.a.add(zk3Var);
        fl3Var.d();
        u0();
    }

    public final void u0() {
        GridAutoFitLayoutManager gridAutoFitLayoutManager;
        if (this.P0 != null && (gridAutoFitLayoutManager = this.Q0) != null) {
            int iCeil = ((gridAutoFitLayoutManager.S * 2) + gridAutoFitLayoutManager.R) * ((int) Math.ceil(this.O0.size() / gridAutoFitLayoutManager.F));
            gj2 gj2Var = gridAutoFitLayoutManager.U;
            if (gj2Var != null) {
                PanelShortcuts panelShortcuts = (PanelShortcuts) gj2Var.a;
                if (panelShortcuts.getFixedHeight()) {
                    panelShortcuts.getLayoutParams().height = iCeil;
                    panelShortcuts.requestLayout();
                }
            }
        }
        fl3 fl3Var = this.P0;
        int iA = fl3Var != null ? fl3Var.a() : this.O0.size();
        Integer num = this.M0;
        if (num != null) {
            if (iA == 0) {
                iA = 1;
            }
            if (iA > num.intValue()) {
                Integer num2 = this.M0;
                num2.getClass();
                iA = num2.intValue();
            }
            x0(iA, false);
        }
    }

    public final void v0(int i) {
        GridAutoFitLayoutManager gridAutoFitLayoutManager = this.Q0;
        if (gridAutoFitLayoutManager != null) {
            if (gridAutoFitLayoutManager == null) {
                um1.w("gridLayoutManager");
                throw null;
            }
            gridAutoFitLayoutManager.T = i;
            gridAutoFitLayoutManager.I1();
        }
    }

    public final void w0(final boolean z) {
        fl3 fl3Var = this.P0;
        if (fl3Var == null || fl3Var.e == z) {
            return;
        }
        fl3Var.e = z;
        final int size = this.O0.size();
        z0(new Runnable() { // from class: no2
            @Override // java.lang.Runnable
            public final void run() {
                boolean z2 = z;
                PanelShortcuts panelShortcuts = this;
                int i = size;
                if (z2) {
                    fl3 fl3Var2 = panelShortcuts.P0;
                    if (fl3Var2 == null) {
                        um1.w("shortcutAdapter");
                        throw null;
                    }
                    fl3Var2.a.f(1, i - 1);
                    return;
                }
                fl3 fl3Var3 = panelShortcuts.P0;
                if (fl3Var3 == null) {
                    um1.w("shortcutAdapter");
                    throw null;
                }
                fl3Var3.a.e(1, i - 1);
            }
        });
    }

    public final void x0(int i, boolean z) {
        GridAutoFitLayoutManager gridAutoFitLayoutManager = this.Q0;
        if (gridAutoFitLayoutManager != null) {
            if (i < 1) {
                i = 1;
            }
            gridAutoFitLayoutManager.G1(i);
        }
        if (z) {
            u0();
        }
    }

    public final void y0(int i, ut3 ut3Var) {
        Integer num;
        fl3 fl3Var = this.P0;
        if (fl3Var == null) {
            return;
        }
        Iterator it = fl3Var.d.a.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (((zk3) it.next()).f() == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            return;
        }
        GridAutoFitLayoutManager gridAutoFitLayoutManager = this.Q0;
        if (gridAutoFitLayoutManager == null) {
            um1.w("gridLayoutManager");
            throw null;
        }
        ShortcutItemView shortcutItemView = (ShortcutItemView) gridAutoFitLayoutManager.B(i2);
        fl3 fl3Var2 = this.P0;
        if (shortcutItemView == null) {
            if (fl3Var2 != null) {
                fl3Var2.e(i2);
                return;
            } else {
                um1.w("shortcutAdapter");
                throw null;
            }
        }
        if (fl3Var2 == null) {
            um1.w("shortcutAdapter");
            throw null;
        }
        Object obj = fl3Var2.d.a.get(i2);
        obj.getClass();
        zk3 zk3Var = (zk3) obj;
        int iF = zk3Var.f();
        if (iF == 4 || iF == 20) {
            oh0 oh0VarA = zk3Var.a();
            Context context = getContext();
            context.getClass();
            shortcutItemView.setImageDrawable(as4.t(oh0VarA, context));
            return;
        }
        oh0 oh0VarA2 = zk3Var.a();
        Context context2 = getContext();
        context2.getClass();
        int iU = as4.u(oh0VarA2, context2, ut3Var);
        Integer numValueOf = Integer.valueOf(i);
        HashMap map = this.X0;
        if (map.containsKey(numValueOf) && (num = (Integer) map.get(Integer.valueOf(i))) != null && num.intValue() == iU) {
            return;
        }
        map.put(Integer.valueOf(i), Integer.valueOf(iU));
        shortcutItemView.setImageResource(iU);
    }

    public final void z0(Runnable runnable) {
        fl3 fl3Var = this.P0;
        if (fl3Var == null) {
            return;
        }
        fl3Var.d.a.clear();
        fl3 fl3Var2 = this.P0;
        if (fl3Var2 == null) {
            um1.w("shortcutAdapter");
            throw null;
        }
        if (!fl3Var2.e || this.O0.size() <= 0) {
            fl3 fl3Var3 = this.P0;
            if (fl3Var3 == null) {
                um1.w("shortcutAdapter");
                throw null;
            }
            fl3Var3.d.a.addAll(this.O0);
            if (this.T0) {
                if (this.O0.size() > 0) {
                    Object obj = this.O0.get(r0.size() - 1);
                    obj.getClass();
                    if (!um1.d(((zk3) obj).e(), "edit")) {
                        t0();
                    }
                } else {
                    t0();
                }
            }
        } else {
            Object obj2 = this.O0.get(0);
            obj2.getClass();
            zk3 zk3Var = (zk3) obj2;
            fl3 fl3Var4 = this.P0;
            if (fl3Var4 == null) {
                um1.w("shortcutAdapter");
                throw null;
            }
            fl3Var4.d.a.add(zk3Var);
        }
        GridAutoFitLayoutManager gridAutoFitLayoutManager = this.Q0;
        if (gridAutoFitLayoutManager == null) {
            um1.w("gridLayoutManager");
            throw null;
        }
        gridAutoFitLayoutManager.I1();
        runnable.run();
        u0();
        oo2 oo2Var = this.W0;
        if (oo2Var != null) {
            ((io2) oo2Var).s();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelShortcuts(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.O0 = new LinkedList();
        int i = 0;
        this.S0 = new fp3(i, i, i, 14);
        this.U0 = 200L;
        this.V0 = new gj2((Object) this);
        this.X0 = new HashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelShortcuts(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.O0 = new LinkedList();
        int i2 = 0;
        this.S0 = new fp3(i2, i2, i2, 14);
        this.U0 = 200L;
        this.V0 = new gj2((Object) this);
        this.X0 = new HashMap();
    }
}
