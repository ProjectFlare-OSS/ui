package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import com.tombayley.volumepanel.R;
import defpackage.ee4;
import defpackage.fe4;
import defpackage.fl1;
import defpackage.ge4;
import defpackage.h94;
import defpackage.he4;
import defpackage.ie4;
import defpackage.j4;
import defpackage.j94;
import defpackage.je4;
import defpackage.k4;
import defpackage.l4;
import defpackage.m4;
import defpackage.ml0;
import defpackage.n4;
import defpackage.n82;
import defpackage.nb4;
import defpackage.qe2;
import defpackage.re2;
import defpackage.re4;
import defpackage.rx;
import defpackage.s94;
import defpackage.se2;
import defpackage.u04;
import defpackage.ud4;
import defpackage.ue4;
import defpackage.xw;
import defpackage.y4;
import defpackage.y72;
import defpackage.z04;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements qe2, re2 {
    public static final int[] C = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public static final ue4 D;
    public static final Rect E;
    public final se2 A;
    public final n4 B;
    public int a;
    public int b;
    public ContentFrameLayout c;
    public ActionBarContainer d;
    public ml0 e;
    public Drawable f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public int k;
    public int l;
    public final Rect m;
    public final Rect n;
    public final Rect o;
    public final Rect p;
    public ue4 q;
    public ue4 r;
    public ue4 s;
    public ue4 t;
    public l4 u;
    public OverScroller v;
    public ViewPropertyAnimator w;
    public final j4 x;
    public final k4 y;
    public final k4 z;

    static {
        int i = Build.VERSION.SDK_INT;
        je4 ie4Var = i >= 34 ? new ie4() : i >= 31 ? new he4() : i >= 30 ? new ge4() : i >= 29 ? new fe4() : new ee4();
        ie4Var.g(fl1.c(0, 1, 0, 1));
        D = ie4Var.b();
        E = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
        this.m = new Rect();
        this.n = new Rect();
        this.o = new Rect();
        this.p = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        ue4 ue4Var = ue4.b;
        this.q = ue4Var;
        this.r = ue4Var;
        this.s = ue4Var;
        this.t = ue4Var;
        this.x = new j4(0, this);
        this.y = new k4(this, 0);
        this.z = new k4(this, 1);
        i(context);
        this.A = new se2();
        n4 n4Var = new n4(context);
        n4Var.setWillNotDraw(true);
        this.B = n4Var;
        addView(n4Var);
    }

    public static boolean a(View view, Rect rect, boolean z) {
        boolean z2;
        m4 m4Var = (m4) view.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) m4Var).leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            ((ViewGroup.MarginLayoutParams) m4Var).leftMargin = i2;
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) m4Var).topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) m4Var).topMargin = i4;
            z2 = true;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) m4Var).rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) m4Var).rightMargin = i6;
            z2 = true;
        }
        if (z) {
            int i7 = ((ViewGroup.MarginLayoutParams) m4Var).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) m4Var).bottomMargin = i8;
                return true;
            }
        }
        return z2;
    }

    @Override // defpackage.re2
    public final void b(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        c(view, i, i2, i3, i4, i5);
    }

    @Override // defpackage.qe2
    public final void c(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof m4;
    }

    @Override // defpackage.qe2
    public final boolean d(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f != null) {
            if (this.d.getVisibility() == 0) {
                translationY = (int) (this.d.getTranslationY() + this.d.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.f.setBounds(0, translationY, getWidth(), this.f.getIntrinsicHeight() + translationY);
            this.f.draw(canvas);
        }
    }

    @Override // defpackage.qe2
    public final void e(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // defpackage.qe2
    public final void f(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // defpackage.qe2
    public final void g(View view, int i, int i2, int[] iArr, int i3) {
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new m4(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new m4(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        se2 se2Var = this.A;
        return se2Var.b | se2Var.a;
    }

    public CharSequence getTitle() {
        k();
        return ((z04) this.e).a.getTitle();
    }

    public final void h() {
        removeCallbacks(this.y);
        removeCallbacks(this.z);
        ViewPropertyAnimator viewPropertyAnimator = this.w;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void i(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(C);
        this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.v = new OverScroller(context);
    }

    public final void j(int i) {
        k();
        if (i == 2) {
            ((z04) this.e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i == 5) {
            ((z04) this.e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public final void k() {
        ml0 wrapper;
        if (this.c == null) {
            this.c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.d = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof ml0) {
                wrapper = (ml0) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    xw.p("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                    return;
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.e = wrapper;
        }
    }

    public final void l(Menu menu, n82 n82Var) {
        k();
        z04 z04Var = (z04) this.e;
        Toolbar toolbar = z04Var.a;
        if (z04Var.m == null) {
            z04Var.m = new y4(toolbar.getContext());
        }
        y4 y4Var = z04Var.m;
        y4Var.e = n82Var;
        y72 y72Var = (y72) menu;
        if (y72Var == null && toolbar.a == null) {
            return;
        }
        toolbar.f();
        y72 y72Var2 = toolbar.a.p;
        if (y72Var2 == y72Var) {
            return;
        }
        if (y72Var2 != null) {
            y72Var2.r(toolbar.K);
            y72Var2.r(toolbar.L);
        }
        if (toolbar.L == null) {
            toolbar.L = new u04(toolbar);
        }
        y4Var.q = true;
        Context context = toolbar.j;
        if (y72Var != null) {
            y72Var.b(y4Var, context);
            y72Var.b(toolbar.L, toolbar.j);
        } else {
            y4Var.k(context, null);
            toolbar.L.k(toolbar.j, null);
            y4Var.i();
            toolbar.L.i();
        }
        toolbar.a.setPopupTheme(toolbar.k);
        toolbar.a.setPresenter(y4Var);
        toolbar.K = y4Var;
        toolbar.t();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        k();
        ue4 ue4VarG = ue4.g(windowInsets, this);
        boolean zA = a(this.d, new Rect(ue4VarG.b(), ue4VarG.d(), ue4VarG.c(), ue4VarG.a()), false);
        WeakHashMap weakHashMap = s94.a;
        Rect rect = this.m;
        j94.b(this, ue4VarG, rect);
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        re4 re4Var = ue4VarG.a;
        ue4 ue4VarM = re4Var.m(i, i2, i3, i4);
        this.q = ue4VarM;
        boolean z = true;
        if (!this.r.equals(ue4VarM)) {
            this.r = this.q;
            zA = true;
        }
        Rect rect2 = this.n;
        if (rect2.equals(rect)) {
            z = zA;
        } else {
            rect2.set(rect);
        }
        if (z) {
            requestLayout();
        }
        return re4Var.a().a.c().a.b().f();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(getContext());
        WeakHashMap weakHashMap = s94.a;
        h94.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                m4 m4Var = (m4) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) m4Var).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) m4Var).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00aa  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r13, int r14) {
        /*
            Method dump skipped, instruction units count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.i || !z) {
            return false;
        }
        this.v.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.v.getFinalY() > this.d.getHeight()) {
            h();
            this.z.run();
        } else {
            h();
            this.y.run();
        }
        this.j = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.k + i2;
        this.k = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        ud4 ud4Var;
        nb4 nb4Var;
        this.A.a = i;
        this.k = getActionBarHideOffset();
        h();
        l4 l4Var = this.u;
        if (l4Var == null || (nb4Var = (ud4Var = (ud4) l4Var).s) == null) {
            return;
        }
        nb4Var.a();
        ud4Var.s = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.d.getVisibility() != 0) {
            return false;
        }
        return this.i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.i || this.j) {
            return;
        }
        if (this.k <= this.d.getHeight()) {
            h();
            postDelayed(this.y, 600L);
        } else {
            h();
            postDelayed(this.z, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        k();
        int i2 = this.l ^ i;
        this.l = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        l4 l4Var = this.u;
        if (l4Var != null) {
            ud4 ud4Var = (ud4) l4Var;
            ud4Var.o = !z2;
            if (z || !z2) {
                if (ud4Var.p) {
                    ud4Var.p = false;
                    ud4Var.f(true);
                }
            } else if (!ud4Var.p) {
                ud4Var.p = true;
                ud4Var.f(true);
            }
        }
        if ((i2 & 256) == 0 || this.u == null) {
            return;
        }
        WeakHashMap weakHashMap = s94.a;
        h94.c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.b = i;
        l4 l4Var = this.u;
        if (l4Var != null) {
            ((ud4) l4Var).n = i;
        }
    }

    public void setActionBarHideOffset(int i) {
        h();
        this.d.setTranslationY(-Math.max(0, Math.min(i, this.d.getHeight())));
    }

    public void setActionBarVisibilityCallback(l4 l4Var) {
        this.u = l4Var;
        if (getWindowToken() != null) {
            ((ud4) this.u).n = this.b;
            int i = this.l;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                WeakHashMap weakHashMap = s94.a;
                h94.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.h = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.i) {
            this.i = z;
            if (z) {
                return;
            }
            h();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        k();
        z04 z04Var = (z04) this.e;
        z04Var.d = i != 0 ? rx.y(z04Var.a.getContext(), i) : null;
        z04Var.c();
    }

    public void setLogo(int i) {
        k();
        z04 z04Var = (z04) this.e;
        z04Var.e = i != 0 ? rx.y(z04Var.a.getContext(), i) : null;
        z04Var.c();
    }

    public void setOverlayMode(boolean z) {
        this.g = z;
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    public void setWindowCallback(Window.Callback callback) {
        k();
        ((z04) this.e).k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        k();
        z04 z04Var = (z04) this.e;
        if (z04Var.g) {
            return;
        }
        Toolbar toolbar = z04Var.a;
        z04Var.h = charSequence;
        if ((z04Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (z04Var.g) {
                s94.o(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new m4(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        k();
        z04 z04Var = (z04) this.e;
        z04Var.d = drawable;
        z04Var.c();
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }
}
