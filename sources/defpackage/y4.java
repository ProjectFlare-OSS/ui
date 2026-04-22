package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.tombayley.volumepanel.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y4 implements o82 {
    public final Context a;
    public Context b;
    public y72 c;
    public final LayoutInflater d;
    public n82 e;
    public q82 h;
    public x4 i;
    public Drawable j;
    public boolean k;
    public boolean l;
    public boolean m;
    public int n;
    public int o;
    public int p;
    public boolean q;
    public v4 s;
    public v4 t;
    public t91 u;
    public w4 v;
    public final int f = R.layout.abc_action_menu_layout;
    public final int g = R.layout.abc_action_menu_item_layout;
    public final SparseBooleanArray r = new SparseBooleanArray();
    public final wa1 w = new wa1(3, this);

    public y4(Context context) {
        this.a = context;
        this.d = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View a(b82 b82Var, View view, ViewGroup viewGroup) {
        View actionView = b82Var.getActionView();
        if (actionView == null || b82Var.e()) {
            p82 p82Var = view instanceof p82 ? (p82) view : (p82) this.d.inflate(this.g, viewGroup, false);
            p82Var.a(b82Var);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) p82Var;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.h);
            if (this.v == null) {
                this.v = new w4(this);
            }
            actionMenuItemView.setPopupCallback(this.v);
            actionView = (View) p82Var;
        }
        actionView.setVisibility(b82Var.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof a5)) {
            actionView.setLayoutParams(ActionMenuView.j(layoutParams));
        }
        return actionView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.o82
    public final boolean b(zt3 zt3Var) {
        boolean z;
        if (zt3Var.hasVisibleItems()) {
            zt3 zt3Var2 = zt3Var;
            while (true) {
                y72 y72Var = zt3Var2.z;
                if (y72Var == this.c) {
                    break;
                }
                zt3Var2 = (zt3) y72Var;
            }
            b82 b82Var = zt3Var2.A;
            ViewGroup viewGroup = (ViewGroup) this.h;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof p82) && ((p82) childAt).getItemData() == b82Var) {
                        view = childAt;
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                zt3Var.A.getClass();
                int size = zt3Var.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = zt3Var.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                v4 v4Var = new v4(this, this.b, zt3Var, view);
                this.t = v4Var;
                v4Var.h = z;
                g82 g82Var = v4Var.j;
                if (g82Var != null) {
                    g82Var.o(z);
                }
                v4 v4Var2 = this.t;
                if (!v4Var2.b()) {
                    if (v4Var2.f == null) {
                        xw.p("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    v4Var2.d(0, 0, false, false);
                }
                n82 n82Var = this.e;
                if (n82Var != null) {
                    n82Var.l(zt3Var);
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.o82
    public final boolean c() {
        int size;
        ArrayList arrayListL;
        int i;
        boolean z;
        y4 y4Var = this;
        y72 y72Var = y4Var.c;
        if (y72Var != null) {
            arrayListL = y72Var.l();
            size = arrayListL.size();
        } else {
            size = 0;
            arrayListL = null;
        }
        int i2 = y4Var.p;
        int i3 = y4Var.o;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) y4Var.h;
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 2;
            z = true;
            if (i4 >= size) {
                break;
            }
            b82 b82Var = (b82) arrayListL.get(i4);
            int i7 = b82Var.y;
            if ((i7 & 2) == 2) {
                i5++;
            } else if ((i7 & 1) == 1) {
                i6++;
            } else {
                z2 = true;
            }
            if (y4Var.q && b82Var.C) {
                i2 = 0;
            }
            i4++;
        }
        if (y4Var.l && (z2 || i6 + i5 > i2)) {
            i2--;
        }
        int i8 = i2 - i5;
        SparseBooleanArray sparseBooleanArray = y4Var.r;
        sparseBooleanArray.clear();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            b82 b82Var2 = (b82) arrayListL.get(i9);
            int i11 = b82Var2.y;
            boolean z3 = (i11 & 2) == i ? z : false;
            int i12 = b82Var2.b;
            if (z3) {
                View viewA = y4Var.a(b82Var2, null, viewGroup);
                viewA.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewA.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                if (i12 != 0) {
                    sparseBooleanArray.put(i12, z);
                }
                b82Var2.f(z);
            } else if ((i11 & 1) == z) {
                boolean z4 = sparseBooleanArray.get(i12);
                boolean z5 = ((i8 > 0 || z4) && i3 > 0) ? z : false;
                if (z5) {
                    View viewA2 = y4Var.a(b82Var2, null, viewGroup);
                    viewA2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    int measuredWidth2 = viewA2.getMeasuredWidth();
                    i3 -= measuredWidth2;
                    if (i10 == 0) {
                        i10 = measuredWidth2;
                    }
                    z5 &= i3 + i10 > 0;
                }
                if (z5 && i12 != 0) {
                    sparseBooleanArray.put(i12, true);
                } else if (z4) {
                    sparseBooleanArray.put(i12, false);
                    for (int i13 = 0; i13 < i9; i13++) {
                        b82 b82Var3 = (b82) arrayListL.get(i13);
                        if (b82Var3.b == i12) {
                            if ((b82Var3.x & 32) == 32) {
                                i8++;
                            }
                            b82Var3.f(false);
                        }
                    }
                }
                if (z5) {
                    i8--;
                }
                b82Var2.f(z5);
            } else {
                b82Var2.f(false);
                i9++;
                i = 2;
                y4Var = this;
                z = true;
            }
            i9++;
            i = 2;
            y4Var = this;
            z = true;
        }
        return z;
    }

    @Override // defpackage.o82
    public final void d(y72 y72Var, boolean z) {
        f();
        v4 v4Var = this.t;
        if (v4Var != null && v4Var.b()) {
            v4Var.j.dismiss();
        }
        n82 n82Var = this.e;
        if (n82Var != null) {
            n82Var.d(y72Var, z);
        }
    }

    @Override // defpackage.o82
    public final boolean e(b82 b82Var) {
        return false;
    }

    public final boolean f() {
        Object obj;
        t91 t91Var = this.u;
        if (t91Var != null && (obj = this.h) != null) {
            ((View) obj).removeCallbacks(t91Var);
            this.u = null;
            return true;
        }
        v4 v4Var = this.s;
        if (v4Var == null) {
            return false;
        }
        if (v4Var.b()) {
            v4Var.j.dismiss();
        }
        return true;
    }

    @Override // defpackage.o82
    public final void g(n82 n82Var) {
        throw null;
    }

    @Override // defpackage.o82
    public final boolean h(b82 b82Var) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.o82
    public final void i() {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.h;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            y72 y72Var = this.c;
            if (y72Var != null) {
                y72Var.i();
                ArrayList arrayListL = this.c.l();
                int size = arrayListL.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    b82 b82Var = (b82) arrayListL.get(i2);
                    if ((b82Var.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        b82 itemData = childAt instanceof p82 ? ((p82) childAt).getItemData() : null;
                        View viewA = a(b82Var, childAt, viewGroup);
                        if (b82Var != itemData) {
                            viewA.setPressed(false);
                            viewA.jumpDrawablesToCurrentState();
                        }
                        if (viewA != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewA.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewA);
                            }
                            ((ViewGroup) this.h).addView(viewA, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.i) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.h).requestLayout();
        y72 y72Var2 = this.c;
        if (y72Var2 != null) {
            y72Var2.i();
            ArrayList arrayList2 = y72Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                c82 c82Var = ((b82) arrayList2.get(i3)).A;
            }
        }
        y72 y72Var3 = this.c;
        if (y72Var3 != null) {
            y72Var3.i();
            arrayList = y72Var3.j;
        }
        if (this.l && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((b82) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z = true;
            }
        }
        x4 x4Var = this.i;
        if (z) {
            if (x4Var == null) {
                this.i = new x4(this, this.a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.i.getParent();
            if (viewGroup3 != this.h) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.i);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.h;
                x4 x4Var2 = this.i;
                actionMenuView.getClass();
                a5 a5VarI = ActionMenuView.i();
                a5VarI.a = true;
                actionMenuView.addView(x4Var2, a5VarI);
            }
        } else if (x4Var != null) {
            Object parent = x4Var.getParent();
            Object obj = this.h;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.i);
            }
        }
        ((ActionMenuView) this.h).setOverflowReserved(this.l);
    }

    public final boolean j() {
        v4 v4Var = this.s;
        return v4Var != null && v4Var.b();
    }

    @Override // defpackage.o82
    public final void k(Context context, y72 y72Var) {
        this.b = context;
        LayoutInflater.from(context);
        this.c = y72Var;
        Resources resources = context.getResources();
        if (!this.m) {
            this.l = true;
        }
        int i = 2;
        this.n = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.p = i;
        int measuredWidth = this.n;
        if (this.l) {
            if (this.i == null) {
                x4 x4Var = new x4(this, this.a);
                this.i = x4Var;
                if (this.k) {
                    x4Var.setImageDrawable(this.j);
                    this.j = null;
                    this.k = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.i.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.i.getMeasuredWidth();
        } else {
            this.i = null;
        }
        this.o = measuredWidth;
        float f = resources.getDisplayMetrics().density;
    }

    public final boolean l() {
        y72 y72Var;
        boolean z = false;
        if (this.l && !j() && (y72Var = this.c) != null && this.h != null && this.u == null) {
            y72Var.i();
            if (!y72Var.j.isEmpty()) {
                t91 t91Var = new t91(1, this, new v4(this, this.b, this.c, this.i), z);
                this.u = t91Var;
                ((View) this.h).post(t91Var);
                return true;
            }
        }
        return false;
    }
}
