package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ud4 implements l4 {
    public static final AccelerateInterpolator y = new AccelerateInterpolator();
    public static final DecelerateInterpolator z = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public ml0 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public td4 i;
    public td4 j;
    public ly2 k;
    public boolean l;
    public final ArrayList m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public nb4 s;
    public boolean t;
    public boolean u;
    public final sd4 v;
    public final sd4 w;
    public final io2 x;

    public ud4(Activity activity, boolean z2) {
        new ArrayList();
        this.m = new ArrayList();
        this.n = 0;
        this.o = true;
        this.r = true;
        this.v = new sd4(this, 0);
        this.w = new sd4(this, 1);
        this.x = new io2(23, this);
        View decorView = activity.getWindow().getDecorView();
        c(decorView);
        if (z2) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z2) {
        mb4 mb4VarI;
        mb4 mb4VarI2;
        boolean z3 = this.q;
        if (z2) {
            if (!z3) {
                this.q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                f(false);
            }
        } else if (z3) {
            this.q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            f(false);
        }
        boolean zIsLaidOut = this.d.isLaidOut();
        ml0 ml0Var = this.e;
        if (!zIsLaidOut) {
            if (z2) {
                ((z04) ml0Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((z04) ml0Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z2) {
            z04 z04Var = (z04) ml0Var;
            mb4VarI = s94.b(z04Var.a);
            mb4VarI.a(0.0f);
            mb4VarI.c(100L);
            mb4VarI.d(new y04(z04Var, 4));
            mb4VarI2 = this.f.i(0, 200L);
        } else {
            z04 z04Var2 = (z04) ml0Var;
            mb4 mb4VarB = s94.b(z04Var2.a);
            mb4VarB.a(1.0f);
            mb4VarB.c(200L);
            mb4VarB.d(new y04(z04Var2, 0));
            mb4VarI = this.f.i(8, 100L);
            mb4VarI2 = mb4VarB;
        }
        nb4 nb4Var = new nb4();
        ArrayList arrayList = nb4Var.a;
        arrayList.add(mb4VarI);
        View view = (View) mb4VarI.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) mb4VarI2.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(mb4VarI2);
        nb4Var.b();
    }

    public final Context b() {
        if (this.b == null) {
            TypedValue typedValue = new TypedValue();
            this.a.getTheme().resolveAttribute(com.tombayley.volumepanel.R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.b = new ContextThemeWrapper(this.a, i);
            } else {
                this.b = this.a;
            }
        }
        return this.b;
    }

    public final void c(View view) {
        ml0 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.tombayley.volumepanel.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.tombayley.volumepanel.R.id.action_bar);
        if (callbackFindViewById instanceof ml0) {
            wrapper = (ml0) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.e = wrapper;
        this.f = (ActionBarContextView) view.findViewById(com.tombayley.volumepanel.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.tombayley.volumepanel.R.id.action_bar_container);
        this.d = actionBarContainer;
        ml0 ml0Var = this.e;
        if (ml0Var == null || this.f == null || actionBarContainer == null) {
            xw.p(ud4.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((z04) ml0Var).a.getContext();
        this.a = context;
        if ((((z04) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        e(context.getResources().getBoolean(com.tombayley.volumepanel.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.a.obtainStyledAttributes(null, w03.a, com.tombayley.volumepanel.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.g) {
                xw.p("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.u = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = s94.a;
            j94.k(actionBarContainer2, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void d(boolean z2) {
        if (this.h) {
            return;
        }
        int i = z2 ? 4 : 0;
        z04 z04Var = (z04) this.e;
        int i2 = z04Var.b;
        this.h = true;
        z04Var.a((i & 4) | (i2 & (-5)));
    }

    public final void e(boolean z2) {
        if (z2) {
            this.d.setTabContainer(null);
            ((z04) this.e).getClass();
        } else {
            ((z04) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((z04) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
    }

    public final void f(boolean z2) {
        boolean z3 = this.q || !this.p;
        boolean z4 = this.r;
        io2 io2Var = this.x;
        View view = this.g;
        if (!z3) {
            if (z4) {
                this.r = false;
                nb4 nb4Var = this.s;
                if (nb4Var != null) {
                    nb4Var.a();
                }
                int i = this.n;
                sd4 sd4Var = this.v;
                if (i != 0 || (!this.t && !z2)) {
                    sd4Var.c();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                nb4 nb4Var2 = new nb4();
                float f = -this.d.getHeight();
                if (z2) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f -= r12[1];
                }
                mb4 mb4VarB = s94.b(this.d);
                mb4VarB.e(f);
                View view2 = (View) mb4VarB.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(io2Var != null ? new tb(io2Var, view2) : null);
                }
                boolean z5 = nb4Var2.e;
                ArrayList arrayList = nb4Var2.a;
                if (!z5) {
                    arrayList.add(mb4VarB);
                }
                if (this.o && view != null) {
                    mb4 mb4VarB2 = s94.b(view);
                    mb4VarB2.e(f);
                    if (!nb4Var2.e) {
                        arrayList.add(mb4VarB2);
                    }
                }
                boolean z6 = nb4Var2.e;
                if (!z6) {
                    nb4Var2.c = y;
                }
                if (!z6) {
                    nb4Var2.b = 250L;
                }
                if (!z6) {
                    nb4Var2.d = sd4Var;
                }
                this.s = nb4Var2;
                nb4Var2.b();
                return;
            }
            return;
        }
        if (z4) {
            return;
        }
        this.r = true;
        nb4 nb4Var3 = this.s;
        if (nb4Var3 != null) {
            nb4Var3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        sd4 sd4Var2 = this.w;
        if (i2 == 0 && (this.t || z2)) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z2) {
                this.d.getLocationInWindow(new int[]{0, 0});
                f2 -= r12[1];
            }
            this.d.setTranslationY(f2);
            nb4 nb4Var4 = new nb4();
            mb4 mb4VarB3 = s94.b(this.d);
            mb4VarB3.e(0.0f);
            View view3 = (View) mb4VarB3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(io2Var != null ? new tb(io2Var, view3) : null);
            }
            boolean z7 = nb4Var4.e;
            ArrayList arrayList2 = nb4Var4.a;
            if (!z7) {
                arrayList2.add(mb4VarB3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                mb4 mb4VarB4 = s94.b(view);
                mb4VarB4.e(0.0f);
                if (!nb4Var4.e) {
                    arrayList2.add(mb4VarB4);
                }
            }
            boolean z8 = nb4Var4.e;
            if (!z8) {
                nb4Var4.c = z;
            }
            if (!z8) {
                nb4Var4.b = 250L;
            }
            if (!z8) {
                nb4Var4.d = sd4Var2;
            }
            this.s = nb4Var4;
            nb4Var4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            sd4Var2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = s94.a;
            h94.c(actionBarOverlayLayout);
        }
    }

    public ud4(Dialog dialog) {
        new ArrayList();
        this.m = new ArrayList();
        this.n = 0;
        this.o = true;
        this.r = true;
        this.v = new sd4(this, 0);
        this.w = new sd4(this, 1);
        this.x = new io2(23, this);
        c(dialog.getWindow().getDecorView());
    }
}
