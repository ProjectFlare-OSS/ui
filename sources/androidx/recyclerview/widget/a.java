package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.f33;
import defpackage.io2;
import defpackage.k33;
import defpackage.ma4;
import defpackage.n33;
import defpackage.o33;
import defpackage.p23;
import defpackage.ps3;
import defpackage.r20;
import defpackage.s20;
import defpackage.s42;
import defpackage.s94;
import defpackage.t03;
import defpackage.t3;
import defpackage.u3;
import defpackage.ul3;
import defpackage.v23;
import defpackage.v3;
import defpackage.x23;
import defpackage.xw;
import defpackage.y23;
import defpackage.y40;
import defpackage.yw1;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public s20 a;
    public RecyclerView b;
    public final ps3 c;
    public final ps3 d;
    public yw1 e;
    public boolean f;
    public boolean g;
    public final boolean h;
    public boolean i;
    public int j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;

    public a() {
        s42 s42Var = new s42(15, this);
        io2 io2Var = new io2(8, this);
        this.c = new ps3(s42Var);
        this.d = new ps3(io2Var);
        this.f = false;
        this.g = false;
        this.h = true;
        this.i = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int H(boolean r4, int r5, int r6, int r7, int r8) {
        /*
            int r5 = r5 - r7
            r7 = 0
            int r5 = java.lang.Math.max(r7, r5)
            r0 = -2
            r1 = -1
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1073741824(0x40000000, float:2.0)
            if (r4 == 0) goto L1d
            if (r8 < 0) goto L12
        L10:
            r6 = r3
            goto L30
        L12:
            if (r8 != r1) goto L1a
            if (r6 == r2) goto L22
            if (r6 == 0) goto L1a
            if (r6 == r3) goto L22
        L1a:
            r6 = r7
            r8 = r6
            goto L30
        L1d:
            if (r8 < 0) goto L20
            goto L10
        L20:
            if (r8 != r1) goto L24
        L22:
            r8 = r5
            goto L30
        L24:
            if (r8 != r0) goto L1a
            if (r6 == r2) goto L2e
            if (r6 != r3) goto L2b
            goto L2e
        L2b:
            r8 = r5
            r6 = r7
            goto L30
        L2e:
            r8 = r5
            r6 = r2
        L30:
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.a.H(boolean, int, int, int, int):int");
    }

    public static int J(View view) {
        return view.getBottom() + ((y23) view.getLayoutParams()).b.bottom;
    }

    public static int L(View view) {
        return view.getLeft() - ((y23) view.getLayoutParams()).b.left;
    }

    public static int M(View view) {
        Rect rect = ((y23) view.getLayoutParams()).b;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    public static int N(View view) {
        Rect rect = ((y23) view.getLayoutParams()).b;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public static int O(View view) {
        return view.getRight() + ((y23) view.getLayoutParams()).b.right;
    }

    public static int P(View view) {
        return view.getTop() - ((y23) view.getLayoutParams()).b.top;
    }

    public static int R(View view) {
        return ((y23) view.getLayoutParams()).a.d();
    }

    public static x23 S(Context context, AttributeSet attributeSet, int i, int i2) {
        x23 x23Var = new x23();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t03.a, i, i2);
        x23Var.a = typedArrayObtainStyledAttributes.getInt(0, 1);
        x23Var.b = typedArrayObtainStyledAttributes.getInt(10, 1);
        x23Var.c = typedArrayObtainStyledAttributes.getBoolean(9, false);
        x23Var.d = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        return x23Var;
    }

    public static boolean X(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    public static void Y(View view, int i, int i2, int i3, int i4) {
        y23 y23Var = (y23) view.getLayoutParams();
        Rect rect = y23Var.b;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) y23Var).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) y23Var).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) y23Var).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) y23Var).bottomMargin);
    }

    public static int r(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i2, i3) : size : Math.min(size, Math.max(i2, i3));
    }

    public final void A(f33 f33Var) {
        for (int iG = G() - 1; iG >= 0; iG--) {
            View viewF = F(iG);
            o33 o33VarN = RecyclerView.N(viewF);
            if (o33VarN.q()) {
                if (RecyclerView.E0) {
                    Log.d("RecyclerView", "ignoring view " + o33VarN);
                }
            } else if (!o33VarN.h() || o33VarN.j() || this.b.m.b) {
                F(iG);
                this.a.k(iG);
                f33Var.k(viewF);
                this.b.g.q(o33VarN);
            } else {
                if (F(iG) != null) {
                    this.a.w(iG);
                }
                f33Var.j(o33VarN);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean A0(androidx.recyclerview.widget.RecyclerView r9, android.view.View r10, android.graphics.Rect r11, boolean r12, boolean r13) {
        /*
            r8 = this;
            int r0 = r8.getPaddingLeft()
            int r1 = r8.getPaddingTop()
            int r2 = r8.n
            int r3 = r8.getPaddingRight()
            int r2 = r2 - r3
            int r3 = r8.o
            int r4 = r8.getPaddingBottom()
            int r3 = r3 - r4
            int r4 = r10.getLeft()
            int r5 = r11.left
            int r4 = r4 + r5
            int r5 = r10.getScrollX()
            int r4 = r4 - r5
            int r5 = r10.getTop()
            int r6 = r11.top
            int r5 = r5 + r6
            int r10 = r10.getScrollY()
            int r5 = r5 - r10
            int r10 = r11.width()
            int r10 = r10 + r4
            int r11 = r11.height()
            int r11 = r11 + r5
            int r4 = r4 - r0
            r0 = 0
            int r6 = java.lang.Math.min(r0, r4)
            int r5 = r5 - r1
            int r1 = java.lang.Math.min(r0, r5)
            int r10 = r10 - r2
            int r2 = java.lang.Math.max(r0, r10)
            int r11 = r11 - r3
            int r11 = java.lang.Math.max(r0, r11)
            androidx.recyclerview.widget.RecyclerView r3 = r8.b
            int r3 = r3.getLayoutDirection()
            r7 = 1
            if (r3 != r7) goto L5e
            if (r2 == 0) goto L59
            goto L66
        L59:
            int r2 = java.lang.Math.max(r6, r10)
            goto L66
        L5e:
            if (r6 == 0) goto L61
            goto L65
        L61:
            int r6 = java.lang.Math.min(r4, r2)
        L65:
            r2 = r6
        L66:
            if (r1 == 0) goto L69
            goto L6d
        L69:
            int r1 = java.lang.Math.min(r5, r11)
        L6d:
            int[] r10 = new int[]{r2, r1}
            r11 = r10[r0]
            r10 = r10[r7]
            if (r13 == 0) goto Lb0
            android.view.View r13 = r9.getFocusedChild()
            if (r13 != 0) goto L7e
            goto Lb5
        L7e:
            int r1 = r8.getPaddingLeft()
            int r2 = r8.getPaddingTop()
            int r3 = r8.n
            int r4 = r8.getPaddingRight()
            int r3 = r3 - r4
            int r4 = r8.o
            int r5 = r8.getPaddingBottom()
            int r4 = r4 - r5
            androidx.recyclerview.widget.RecyclerView r5 = r8.b
            android.graphics.Rect r5 = r5.j
            r8.K(r13, r5)
            int r8 = r5.left
            int r8 = r8 - r11
            if (r8 >= r3) goto Lb5
            int r8 = r5.right
            int r8 = r8 - r11
            if (r8 <= r1) goto Lb5
            int r8 = r5.top
            int r8 = r8 - r10
            if (r8 >= r4) goto Lb5
            int r8 = r5.bottom
            int r8 = r8 - r10
            if (r8 > r2) goto Lb0
            goto Lb5
        Lb0:
            if (r11 != 0) goto Lb6
            if (r10 == 0) goto Lb5
            goto Lb6
        Lb5:
            return r0
        Lb6:
            if (r12 == 0) goto Lbc
            r9.scrollBy(r11, r10)
            return r7
        Lbc:
            r9.l0(r11, r10, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.a.A0(androidx.recyclerview.widget.RecyclerView, android.view.View, android.graphics.Rect, boolean, boolean):boolean");
    }

    public View B(int i) {
        int iG = G();
        for (int i2 = 0; i2 < iG; i2++) {
            View viewF = F(i2);
            o33 o33VarN = RecyclerView.N(viewF);
            if (o33VarN != null && o33VarN.d() == i && !o33VarN.q() && (this.b.i0.g || !o33VarN.j())) {
                return viewF;
            }
        }
        return null;
    }

    public final void B0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public abstract y23 C();

    public abstract int C0(int i, f33 f33Var, k33 k33Var);

    public y23 D(Context context, AttributeSet attributeSet) {
        return new y23(context, attributeSet);
    }

    public abstract void D0(int i);

    public y23 E(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof y23 ? new y23((y23) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new y23((ViewGroup.MarginLayoutParams) layoutParams) : new y23(layoutParams);
    }

    public abstract int E0(int i, f33 f33Var, k33 k33Var);

    public final View F(int i) {
        s20 s20Var = this.a;
        if (s20Var != null) {
            return s20Var.p(i);
        }
        return null;
    }

    public final void F0(RecyclerView recyclerView) {
        G0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public final int G() {
        s20 s20Var = this.a;
        if (s20Var != null) {
            return s20Var.q();
        }
        return 0;
    }

    public final void G0(int i, int i2) {
        this.n = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.l = mode;
        if (mode == 0 && !RecyclerView.H0) {
            this.n = 0;
        }
        this.o = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.m = mode2;
        if (mode2 != 0 || RecyclerView.H0) {
            return;
        }
        this.o = 0;
    }

    public void H0(Rect rect, int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft() + rect.width();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + rect.height();
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = s94.a;
        this.b.setMeasuredDimension(r(i, paddingRight, recyclerView.getMinimumWidth()), r(i2, paddingBottom, this.b.getMinimumHeight()));
    }

    public int I(f33 f33Var, k33 k33Var) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || recyclerView.m == null || !o()) {
            return 1;
        }
        return this.b.m.a();
    }

    public final void I0(int i, int i2) {
        int iG = G();
        if (iG == 0) {
            this.b.p(i, i2);
            return;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < iG; i7++) {
            View viewF = F(i7);
            Rect rect = this.b.j;
            K(viewF, rect);
            int i8 = rect.left;
            if (i8 < i6) {
                i6 = i8;
            }
            int i9 = rect.right;
            if (i9 > i3) {
                i3 = i9;
            }
            int i10 = rect.top;
            if (i10 < i4) {
                i4 = i10;
            }
            int i11 = rect.bottom;
            if (i11 > i5) {
                i5 = i11;
            }
        }
        this.b.j.set(i6, i4, i3, i5);
        H0(this.b.j, i, i2);
    }

    public final void J0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.b = null;
            this.a = null;
            this.n = 0;
            this.o = 0;
        } else {
            this.b = recyclerView;
            this.a = recyclerView.f;
            this.n = recyclerView.getWidth();
            this.o = recyclerView.getHeight();
        }
        this.l = 1073741824;
        this.m = 1073741824;
    }

    public void K(View view, Rect rect) {
        RecyclerView.O(view, rect);
    }

    final boolean K0(View view, int i, int i2, y23 y23Var) {
        return (!view.isLayoutRequested() && this.h && X(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) y23Var).width) && X(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) y23Var).height)) ? false : true;
    }

    public boolean L0() {
        return false;
    }

    public final boolean M0(View view, int i, int i2, y23 y23Var) {
        return (this.h && X(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) y23Var).width) && X(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) y23Var).height)) ? false : true;
    }

    public abstract void N0(RecyclerView recyclerView, int i);

    public final void O0(yw1 yw1Var) {
        yw1 yw1Var2 = this.e;
        if (yw1Var2 != null && yw1Var != yw1Var2 && yw1Var2.e) {
            yw1Var2.i();
        }
        this.e = yw1Var;
        RecyclerView recyclerView = this.b;
        n33 n33Var = recyclerView.f0;
        n33Var.g.removeCallbacks(n33Var);
        n33Var.c.abortAnimation();
        if (yw1Var.h) {
            Log.w("RecyclerView", "An instance of " + yw1Var.getClass().getSimpleName() + " was started more than once. Each instance of" + yw1Var.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        yw1Var.b = recyclerView;
        yw1Var.c = this;
        int i = yw1Var.a;
        if (i == -1) {
            xw.l("Invalid target position");
            return;
        }
        recyclerView.i0.a = i;
        yw1Var.e = true;
        yw1Var.d = true;
        yw1Var.f = recyclerView.n.B(i);
        yw1Var.b.f0.b();
        yw1Var.h = true;
    }

    public boolean P0() {
        return false;
    }

    public final int Q() {
        RecyclerView recyclerView = this.b;
        p23 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.a();
        }
        return 0;
    }

    public int T(f33 f33Var, k33 k33Var) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || recyclerView.m == null || !p()) {
            return 1;
        }
        return this.b.m.a();
    }

    public final void U(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((y23) view.getLayoutParams()).b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.b.l;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public abstract boolean V();

    public boolean W() {
        return false;
    }

    public void Z(int i) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            int iQ = recyclerView.f.q();
            for (int i2 = 0; i2 < iQ; i2++) {
                recyclerView.f.p(i2).offsetLeftAndRight(i);
            }
        }
    }

    public void a0(int i) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            int iQ = recyclerView.f.q();
            for (int i2 = 0; i2 < iQ; i2++) {
                recyclerView.f.p(i2).offsetTopAndBottom(i);
            }
        }
    }

    public void b0() {
    }

    public void c0(RecyclerView recyclerView) {
    }

    public abstract void d0(RecyclerView recyclerView);

    public View e0(View view, int i, f33 f33Var, k33 k33Var) {
        return null;
    }

    public void f0(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.b;
        f33 f33Var = recyclerView.c;
        if (accessibilityEvent == null) {
            return;
        }
        boolean z = true;
        if (!recyclerView.canScrollVertically(1) && !this.b.canScrollVertically(-1) && !this.b.canScrollHorizontally(-1) && !this.b.canScrollHorizontally(1)) {
            z = false;
        }
        accessibilityEvent.setScrollable(z);
        p23 p23Var = this.b.m;
        if (p23Var != null) {
            accessibilityEvent.setItemCount(p23Var.a());
        }
    }

    public void g0(f33 f33Var, k33 k33Var, v3 v3Var) {
        if (this.b.canScrollVertically(-1) || this.b.canScrollHorizontally(-1)) {
            v3Var.a(UserMetadata.MAX_INTERNAL_KEY_SIZE);
            v3Var.l(true);
            v3Var.h(67108864, true);
        }
        if (this.b.canScrollVertically(1) || this.b.canScrollHorizontally(1)) {
            v3Var.a(4096);
            v3Var.l(true);
            v3Var.h(67108864, true);
        }
        v3Var.a.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) t3.a(T(f33Var, k33Var), I(f33Var, k33Var), 0).a);
    }

    public final int getPaddingBottom() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int getPaddingEnd() {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            return 0;
        }
        WeakHashMap weakHashMap = s94.a;
        return recyclerView.getPaddingEnd();
    }

    public final int getPaddingLeft() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int getPaddingRight() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int getPaddingStart() {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            return 0;
        }
        WeakHashMap weakHashMap = s94.a;
        return recyclerView.getPaddingStart();
    }

    public final int getPaddingTop() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public void h0(f33 f33Var, k33 k33Var, View view, v3 v3Var) {
        v3Var.k(u3.b(false, p() ? R(view) : 0, 1, o() ? R(view) : 0, 1));
    }

    public final void i0(View view, v3 v3Var) {
        o33 o33VarN = RecyclerView.N(view);
        if (o33VarN == null || o33VarN.j()) {
            return;
        }
        s20 s20Var = this.a;
        if (((ArrayList) s20Var.e).contains(o33VarN.a)) {
            return;
        }
        RecyclerView recyclerView = this.b;
        h0(recyclerView.c, recyclerView.i0, view, v3Var);
    }

    public void j0(int i, int i2) {
    }

    public void k0() {
    }

    public final void l(View view, int i, boolean z) {
        o33 o33VarN = RecyclerView.N(view);
        if (z || o33VarN.j()) {
            ul3 ul3Var = (ul3) this.b.g.b;
            ma4 ma4VarA = (ma4) ul3Var.get(o33VarN);
            if (ma4VarA == null) {
                ma4VarA = ma4.a();
                ul3Var.put(o33VarN, ma4VarA);
            }
            ma4VarA.a |= 1;
        } else {
            this.b.g.q(o33VarN);
        }
        y23 y23Var = (y23) view.getLayoutParams();
        if (o33VarN.r() || o33VarN.k()) {
            if (o33VarN.k()) {
                o33VarN.n.m(o33VarN);
            } else {
                o33VarN.j &= -33;
            }
            this.a.c(view, i, view.getLayoutParams(), false);
        } else {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.b;
            s20 s20Var = this.a;
            if (parent == recyclerView) {
                r20 r20Var = (r20) s20Var.d;
                int iIndexOfChild = ((RecyclerView) ((io2) s20Var.c).b).indexOfChild(view);
                int iB = (iIndexOfChild == -1 || r20Var.e(iIndexOfChild)) ? -1 : iIndexOfChild - r20Var.b(iIndexOfChild);
                if (i == -1) {
                    i = this.a.q();
                }
                if (iB == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.b.indexOfChild(view) + this.b.B());
                }
                if (iB != i) {
                    a aVar = this.b.n;
                    View viewF = aVar.F(iB);
                    if (viewF == null) {
                        throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iB + aVar.b.toString());
                    }
                    aVar.F(iB);
                    aVar.a.k(iB);
                    y23 y23Var2 = (y23) viewF.getLayoutParams();
                    o33 o33VarN2 = RecyclerView.N(viewF);
                    boolean zJ = o33VarN2.j();
                    RecyclerView recyclerView2 = aVar.b;
                    if (zJ) {
                        ul3 ul3Var2 = (ul3) recyclerView2.g.b;
                        ma4 ma4VarA2 = (ma4) ul3Var2.get(o33VarN2);
                        if (ma4VarA2 == null) {
                            ma4VarA2 = ma4.a();
                            ul3Var2.put(o33VarN2, ma4VarA2);
                        }
                        ma4VarA2.a = 1 | ma4VarA2.a;
                    } else {
                        recyclerView2.g.q(o33VarN2);
                    }
                    aVar.a.c(viewF, i, y23Var2, o33VarN2.j());
                }
            } else {
                s20Var.a(view, i, false);
                y23Var.c = true;
                yw1 yw1Var = this.e;
                if (yw1Var != null && yw1Var.e) {
                    yw1Var.b.getClass();
                    o33 o33VarN3 = RecyclerView.N(view);
                    if ((o33VarN3 != null ? o33VarN3.d() : -1) == yw1Var.a) {
                        yw1Var.f = view;
                        if (RecyclerView.E0) {
                            Log.d("RecyclerView", "smooth scroll target view has been attached");
                        }
                    }
                }
            }
        }
        if (y23Var.d) {
            if (RecyclerView.E0) {
                Log.d("RecyclerView", "consuming pending invalidate on child " + y23Var.a);
            }
            o33VarN.a.invalidate();
            y23Var.d = false;
        }
    }

    public void l0(int i, int i2) {
    }

    public void m(String str) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.j(str);
        }
    }

    public void m0(int i, int i2) {
    }

    public final void n(View view, Rect rect) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.P(view));
        }
    }

    public void n0(int i) {
    }

    public abstract boolean o();

    public void o0(RecyclerView recyclerView, int i, int i2) {
        n0(i);
    }

    public abstract boolean p();

    public abstract void p0(f33 f33Var, k33 k33Var);

    public boolean q(y23 y23Var) {
        return y23Var != null;
    }

    public abstract void q0(k33 k33Var);

    public void r0(Parcelable parcelable) {
    }

    public void s(int i, int i2, k33 k33Var, y40 y40Var) {
    }

    public Parcelable s0() {
        return null;
    }

    public void t(int i, y40 y40Var) {
    }

    public void t0(int i) {
    }

    public abstract int u(k33 k33Var);

    public boolean u0(int i, Bundle bundle) {
        RecyclerView recyclerView = this.b;
        return v0(recyclerView.c, recyclerView.i0, i, bundle);
    }

    public abstract int v(k33 k33Var);

    /* JADX WARN: Removed duplicated region for block: B:21:0x0062 A[PHI: r8
      0x0062: PHI (r8v8 int) = (r8v5 int), (r8v20 int) binds: [B:27:0x007e, B:19:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean v0(defpackage.f33 r8, defpackage.k33 r9, int r10, android.os.Bundle r11) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.a.v0(f33, k33, int, android.os.Bundle):boolean");
    }

    public abstract int w(k33 k33Var);

    public final void w0() {
        for (int iG = G() - 1; iG >= 0; iG--) {
            this.a.w(iG);
        }
    }

    public abstract int x(k33 k33Var);

    public final void x0(f33 f33Var) {
        for (int iG = G() - 1; iG >= 0; iG--) {
            if (!RecyclerView.N(F(iG)).q()) {
                View viewF = F(iG);
                if (F(iG) != null) {
                    this.a.w(iG);
                }
                f33Var.i(viewF);
            }
        }
    }

    public abstract int y(k33 k33Var);

    public final void y0(f33 f33Var) {
        ArrayList arrayList;
        int size = ((ArrayList) f33Var.d).size();
        int i = size - 1;
        while (true) {
            arrayList = (ArrayList) f33Var.d;
            if (i < 0) {
                break;
            }
            View view = ((o33) arrayList.get(i)).a;
            o33 o33VarN = RecyclerView.N(view);
            if (!o33VarN.q()) {
                o33VarN.p(false);
                if (o33VarN.l()) {
                    this.b.removeDetachedView(view, false);
                }
                v23 v23Var = this.b.N;
                if (v23Var != null) {
                    v23Var.d(o33VarN);
                }
                o33VarN.p(true);
                o33 o33VarN2 = RecyclerView.N(view);
                o33VarN2.n = null;
                o33VarN2.o = false;
                o33VarN2.j &= -33;
                f33Var.j(o33VarN2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = (ArrayList) f33Var.e;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.b.invalidate();
        }
    }

    public abstract int z(k33 k33Var);

    public final void z0(View view, f33 f33Var) {
        s20 s20Var = this.a;
        io2 io2Var = (io2) s20Var.c;
        int i = s20Var.b;
        if (i == 1) {
            xw.p("Cannot call removeView(At) within removeView(At)");
            return;
        }
        if (i == 2) {
            xw.p("Cannot call removeView(At) within removeViewIfHidden");
            return;
        }
        try {
            s20Var.b = 1;
            s20Var.f = view;
            int iIndexOfChild = ((RecyclerView) io2Var.b).indexOfChild(view);
            if (iIndexOfChild >= 0) {
                if (((r20) s20Var.d).h(iIndexOfChild)) {
                    s20Var.A(view);
                }
                io2Var.u(iIndexOfChild);
            }
            s20Var.b = 0;
            s20Var.f = null;
            f33Var.i(view);
        } catch (Throwable th) {
            s20Var.b = 0;
            s20Var.f = null;
            throw th;
        }
    }
}
