package defpackage;

import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.tombayley.volumepanel.R;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i0 extends ViewGroup {
    public WeakReference a;
    public IBinder b;
    public ah4 c;
    public v90 d;
    public o81 e;
    public boolean f;
    public boolean g;
    public boolean h;

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    private final void setParentContext(v90 v90Var) {
        if (this.d != v90Var) {
            this.d = v90Var;
            if (v90Var != null) {
                this.a = null;
            }
            ah4 ah4Var = this.c;
            if (ah4Var != null) {
                ah4Var.a();
                this.c = null;
                if (isAttachedToWindow()) {
                    d();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.b != iBinder) {
            this.b = iBinder;
            this.a = null;
        }
    }

    public abstract void a(q90 q90Var, int i);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        b();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        b();
        return super.addViewInLayout(view, i, layoutParams);
    }

    public final void b() {
        if (this.g) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void c() {
        ah4 ah4Var = this.c;
        if (ah4Var != null) {
            ah4Var.a();
        }
        this.c = null;
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        if (this.c == null) {
            boolean z = false;
            Object[] objArr = 0;
            try {
                this.g = true;
                this.c = ih4.a(this, e(), new z80(-656146368, true, new h0((int) (objArr == true ? 1 : 0), (Object) this)));
            } finally {
                this.g = false;
            }
        }
    }

    public final v90 e() {
        d23 d23Var;
        ye0 ye0Var;
        pf pfVar;
        v90 v90VarB = this.d;
        if (v90VarB == null) {
            v90VarB = jf4.b(this);
            if (v90VarB == null) {
                Object parent = getParent();
                while (v90VarB == null && (parent instanceof View)) {
                    View view = (View) parent;
                    v90VarB = jf4.b(view);
                    parent = nl1.x(view);
                }
            }
            boolean z = false;
            if (v90VarB != null) {
                v90 v90Var = (!(v90VarB instanceof d23) || ((z13) ((d23) v90VarB).u.getValue()).compareTo(z13.b) > 0) ? v90VarB : null;
                if (v90Var != null) {
                    this.a = new WeakReference(v90Var);
                }
            } else {
                v90VarB = null;
            }
            if (v90VarB == null) {
                WeakReference weakReference = this.a;
                if (weakReference == null || (v90VarB = (v90) weakReference.get()) == null || ((v90VarB instanceof d23) && ((z13) ((d23) v90VarB).u.getValue()).compareTo(z13.b) <= 0)) {
                    v90VarB = null;
                }
                if (v90VarB == null) {
                    if (!isAttachedToWindow()) {
                        mk1.b("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
                    }
                    View view2 = this;
                    Object parent2 = getParent();
                    while (parent2 instanceof View) {
                        View view3 = (View) parent2;
                        if (view3.getId() == 16908290) {
                            break;
                        }
                        view2 = view3;
                        parent2 = view3.getParent();
                    }
                    v90 v90VarB2 = jf4.b(view2);
                    if (v90VarB2 == null) {
                        ((ef4) ff4.a.get()).getClass();
                        ye0 ye0Var2 = zv0.a;
                        aw3 aw3Var = nf.m;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            ye0Var = (ye0) nf.m.getValue();
                        } else {
                            ye0Var = (ye0) nf.n.get();
                            if (ye0Var == null) {
                                xw.p("no AndroidUiDispatcher for this thread");
                                return null;
                            }
                        }
                        ye0 ye0VarPlus = ye0Var.plus(ye0Var2);
                        pf pfVar2 = (pf) ye0VarPlus.get(tx.z);
                        if (pfVar2 != null) {
                            pfVar = new pf(pfVar2);
                            xt xtVar = (xt) pfVar.c;
                            synchronized (xtVar.c) {
                                xtVar.b = false;
                            }
                        } else {
                            pfVar = null;
                        }
                        v33 v33Var = new v33();
                        ga2 ga2Var = (ga2) ye0VarPlus.get(ju0.n);
                        if (ga2Var == null) {
                            ga2Var = new ga2();
                            v33Var.a = ga2Var;
                        }
                        if (pfVar != null) {
                            ye0Var2 = pfVar;
                        }
                        ye0 ye0VarPlus2 = ye0VarPlus.plus(ye0Var2).plus(ga2Var);
                        d23Var = new d23(ye0VarPlus2);
                        synchronized (d23Var.c) {
                            d23Var.t = true;
                        }
                        ce0 ce0VarE = wx4.e(ye0VarPlus2);
                        bw1 bw1VarJ = um1.j(view2);
                        tv1 lifecycle = bw1VarJ != null ? bw1VarJ.getLifecycle() : null;
                        if (lifecycle == null) {
                            mk1.c("ViewTreeLifecycleOwner not found from " + view2);
                            throw new x70();
                        }
                        view2.addOnAttachStateChangeListener(new b71(view2, d23Var, 2));
                        lifecycle.a(new hf4(ce0VarE, pfVar, d23Var, v33Var, view2));
                        view2.setTag(R.id.androidx_compose_ui_view_composition_context, d23Var);
                        cb1 cb1Var = cb1.a;
                        Handler handler = view2.getHandler();
                        int i = ud1.a;
                        view2.addOnAttachStateChangeListener(new ne(9, mk5.T(cb1Var, new td1(handler, "windowRecomposer cleanup", false).f, new zy3((Object) d23Var, (Object) view2, (ee0) (z ? 1 : 0), 5), 2)));
                    } else {
                        if (!(v90VarB2 instanceof d23)) {
                            xw.p("root viewTreeParentCompositionContext is not a Recomposer");
                            return null;
                        }
                        d23Var = (d23) v90VarB2;
                    }
                    d23 d23Var2 = ((z13) d23Var.u.getValue()).compareTo(z13.b) > 0 ? d23Var : null;
                    if (d23Var2 != null) {
                        this.a = new WeakReference(d23Var2);
                    }
                    return d23Var;
                }
            }
        }
        return v90VarB;
    }

    /* JADX INFO: renamed from: getAutoClearFocusBehavior-4UtRPd4, reason: not valid java name */
    public final int m21getAutoClearFocusBehavior4UtRPd4() {
        Object tag = getTag(R.id.auto_clear_focus_behavior_tag);
        dn dnVar = tag instanceof dn ? (dn) tag : null;
        if (dnVar != null) {
            return dnVar.a;
        }
        return 1;
    }

    public final boolean getHasComposition() {
        return this.c != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.f;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.h || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            d();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        d();
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i);
        }
    }

    /* JADX INFO: renamed from: setAutoClearFocusBehavior-17tfJxM, reason: not valid java name */
    public final void m22setAutoClearFocusBehavior17tfJxM(int i) {
        setTag(R.id.auto_clear_focus_behavior_tag, new dn(i));
    }

    public final void setParentCompositionContext(v90 v90Var) {
        setParentContext(v90Var);
    }

    public final void setShowLayoutBounds(boolean z) {
        this.f = z;
        View childAt = getChildAt(0);
        if (childAt != null) {
            ((ed) childAt).setShowLayoutBounds(z);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.h = true;
    }

    public final void setViewCompositionStrategy(u94 u94Var) {
        o81 o81Var = this.e;
        if (o81Var != null) {
            o81Var.invoke();
        }
        this.e = u94Var.l(this);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        b();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        b();
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        b();
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, i, layoutParams);
    }
}
