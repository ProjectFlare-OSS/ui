package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import com.tombayley.volumepanel.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sn1 extends w23 implements z23 {
    public Rect A;
    public long B;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public final qn1 m;
    public int o;
    public int q;
    public RecyclerView r;
    public VelocityTracker t;
    public ArrayList u;
    public ArrayList v;
    public GestureDetector x;
    public rn1 y;
    public final ArrayList a = new ArrayList();
    public final float[] b = new float[2];
    public o33 c = null;
    public int l = -1;
    public int n = 0;
    public final ArrayList p = new ArrayList();
    public final cd s = new cd(14, this);
    public View w = null;
    public final on1 z = new on1(0, this);

    public sn1(qn1 qn1Var) {
        this.m = qn1Var;
    }

    public static boolean p(View view, float f, float f2, float f3, float f4) {
        return f >= f3 && f <= f3 + ((float) view.getWidth()) && f2 >= f4 && f2 <= f4 + ((float) view.getHeight());
    }

    @Override // defpackage.z23
    public final void b(View view) {
        if (view == this.w) {
            this.w = null;
        }
        o33 o33VarM = this.r.M(view);
        if (o33VarM == null) {
            return;
        }
        o33 o33Var = this.c;
        if (o33Var != null && o33VarM == o33Var) {
            r(null, 0);
            return;
        }
        m(o33VarM, false);
        if (this.a.remove(o33VarM.a)) {
            this.m.b(this.r, o33VarM);
        }
    }

    @Override // defpackage.z23
    public final void d(View view) {
    }

    @Override // defpackage.w23
    public final void f(Rect rect, View view, RecyclerView recyclerView, k33 k33Var) {
        rect.setEmpty();
    }

    @Override // defpackage.w23
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        float f;
        float f2;
        if (this.c != null) {
            float[] fArr = this.b;
            o(fArr);
            f = fArr[0];
            f2 = fArr[1];
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        o33 o33Var = this.c;
        this.m.getClass();
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            pn1 pn1Var = (pn1) arrayList.get(i);
            o33 o33Var2 = pn1Var.e;
            float f3 = pn1Var.a;
            float f4 = pn1Var.c;
            if (f3 == f4) {
                pn1Var.i = o33Var2.a.getTranslationX();
            } else {
                pn1Var.i = nm4.d(f4, f3, pn1Var.m, f3);
            }
            float f5 = pn1Var.b;
            float f6 = pn1Var.d;
            if (f5 == f6) {
                pn1Var.j = o33Var2.a.getTranslationY();
            } else {
                pn1Var.j = nm4.d(f6, f5, pn1Var.m, f5);
            }
            int iSave = canvas.save();
            qn1.n(recyclerView, pn1Var.e, pn1Var.i, pn1Var.j, false);
            canvas.restoreToCount(iSave);
        }
        if (o33Var != null) {
            int iSave2 = canvas.save();
            qn1.n(recyclerView, o33Var, f, f2, true);
            canvas.restoreToCount(iSave2);
        }
    }

    @Override // defpackage.w23
    public final void h(Canvas canvas, RecyclerView recyclerView) {
        boolean z = false;
        if (this.c != null) {
            float[] fArr = this.b;
            o(fArr);
            float f = fArr[0];
            float f2 = fArr[1];
        }
        o33 o33Var = this.c;
        this.m.getClass();
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            pn1 pn1Var = (pn1) arrayList.get(i);
            int iSave = canvas.save();
            View view = pn1Var.e.a;
            canvas.restoreToCount(iSave);
        }
        if (o33Var != null) {
            canvas.restoreToCount(canvas.save());
        }
        for (int i2 = size - 1; i2 >= 0; i2--) {
            pn1 pn1Var2 = (pn1) arrayList.get(i2);
            boolean z2 = pn1Var2.l;
            if (z2 && !pn1Var2.h) {
                arrayList.remove(i2);
            } else if (!z2) {
                z = true;
            }
        }
        if (z) {
            recyclerView.invalidate();
        }
    }

    public final void i(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.r;
        if (recyclerView2 == recyclerView) {
            return;
        }
        on1 on1Var = this.z;
        if (recyclerView2 != null) {
            recyclerView2.f0(this);
            RecyclerView recyclerView3 = this.r;
            recyclerView3.r.remove(on1Var);
            if (recyclerView3.s == on1Var) {
                recyclerView3.s = null;
            }
            ArrayList arrayList = this.r.D;
            if (arrayList != null) {
                arrayList.remove(this);
            }
            ArrayList arrayList2 = this.p;
            int size = arrayList2.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                pn1 pn1Var = (pn1) arrayList2.get(0);
                pn1Var.g.cancel();
                this.m.b(this.r, pn1Var.e);
            }
            arrayList2.clear();
            this.w = null;
            VelocityTracker velocityTracker = this.t;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.t = null;
            }
            rn1 rn1Var = this.y;
            if (rn1Var != null) {
                rn1Var.a = false;
                this.y = null;
            }
            if (this.x != null) {
                this.x = null;
            }
        }
        this.r = recyclerView;
        Resources resources = recyclerView.getResources();
        this.f = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_velocity);
        this.g = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_max_velocity);
        this.q = ViewConfiguration.get(this.r.getContext()).getScaledTouchSlop();
        this.r.h(this);
        this.r.r.add(on1Var);
        RecyclerView recyclerView4 = this.r;
        if (recyclerView4.D == null) {
            recyclerView4.D = new ArrayList();
        }
        recyclerView4.D.add(this);
        this.y = new rn1(this);
        this.x = new GestureDetector(this.r.getContext(), this.y);
    }

    public final int j(int i) {
        if ((i & 12) == 0) {
            return 0;
        }
        int i2 = this.h > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.t;
        qn1 qn1Var = this.m;
        if (velocityTracker != null && this.l > -1) {
            float f = this.g;
            qn1Var.getClass();
            velocityTracker.computeCurrentVelocity(1000, f);
            float xVelocity = this.t.getXVelocity(this.l);
            float yVelocity = this.t.getYVelocity(this.l);
            int i3 = xVelocity > 0.0f ? 8 : 4;
            float fAbs = Math.abs(xVelocity);
            if ((i3 & i) != 0 && i2 == i3 && fAbs >= this.f && fAbs > Math.abs(yVelocity)) {
                return i3;
            }
        }
        float width = this.r.getWidth();
        qn1Var.getClass();
        float f2 = width * 0.5f;
        if ((i & i2) == 0 || Math.abs(this.h) <= f2) {
            return 0;
        }
        return i2;
    }

    public final void k(int i, int i2, MotionEvent motionEvent) {
        View viewN;
        if (this.c == null && i == 2 && this.n != 2) {
            qn1 qn1Var = this.m;
            qn1Var.getClass();
            if ((qn1Var instanceof hv3) || this.r.getScrollState() == 1) {
                return;
            }
            a layoutManager = this.r.getLayoutManager();
            int i3 = this.l;
            o33 o33VarM = null;
            if (i3 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i3);
                float x = motionEvent.getX(iFindPointerIndex) - this.d;
                float y = motionEvent.getY(iFindPointerIndex) - this.e;
                float fAbs = Math.abs(x);
                float fAbs2 = Math.abs(y);
                float f = this.q;
                if ((fAbs >= f || fAbs2 >= f) && ((fAbs <= fAbs2 || !layoutManager.o()) && ((fAbs2 <= fAbs || !layoutManager.p()) && (viewN = n(motionEvent)) != null))) {
                    o33VarM = this.r.M(viewN);
                }
            }
            if (o33VarM == null) {
                return;
            }
            RecyclerView recyclerView = this.r;
            int iC = (qn1.c(qn1Var.f(recyclerView, o33VarM), recyclerView.getLayoutDirection()) & 65280) >> 8;
            if (iC == 0) {
                return;
            }
            float x2 = motionEvent.getX(i2);
            float y2 = motionEvent.getY(i2);
            float f2 = x2 - this.d;
            float f3 = y2 - this.e;
            float fAbs3 = Math.abs(f2);
            float fAbs4 = Math.abs(f3);
            float f4 = this.q;
            if (fAbs3 >= f4 || fAbs4 >= f4) {
                if (fAbs3 > fAbs4) {
                    if (f2 < 0.0f && (iC & 4) == 0) {
                        return;
                    }
                    if (f2 > 0.0f && (iC & 8) == 0) {
                        return;
                    }
                } else {
                    if (f3 < 0.0f && (iC & 1) == 0) {
                        return;
                    }
                    if (f3 > 0.0f && (iC & 2) == 0) {
                        return;
                    }
                }
                this.i = 0.0f;
                this.h = 0.0f;
                this.l = motionEvent.getPointerId(0);
                r(o33VarM, 1);
            }
        }
    }

    public final int l(int i) {
        if ((i & 3) == 0) {
            return 0;
        }
        int i2 = this.i > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.t;
        qn1 qn1Var = this.m;
        if (velocityTracker != null && this.l > -1) {
            float f = this.g;
            qn1Var.getClass();
            velocityTracker.computeCurrentVelocity(1000, f);
            float xVelocity = this.t.getXVelocity(this.l);
            float yVelocity = this.t.getYVelocity(this.l);
            int i3 = yVelocity > 0.0f ? 2 : 1;
            float fAbs = Math.abs(yVelocity);
            if ((i3 & i) != 0 && i3 == i2 && fAbs >= this.f && fAbs > Math.abs(xVelocity)) {
                return i3;
            }
        }
        float height = this.r.getHeight();
        qn1Var.getClass();
        float f2 = height * 0.5f;
        if ((i & i2) == 0 || Math.abs(this.i) <= f2) {
            return 0;
        }
        return i2;
    }

    public final void m(o33 o33Var, boolean z) {
        ArrayList arrayList = this.p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            pn1 pn1Var = (pn1) arrayList.get(size);
            if (pn1Var.e == o33Var) {
                pn1Var.k |= z;
                if (!pn1Var.l) {
                    pn1Var.g.cancel();
                }
                arrayList.remove(size);
                return;
            }
        }
    }

    public final View n(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        o33 o33Var = this.c;
        if (o33Var != null) {
            View view = o33Var.a;
            if (p(view, x, y, this.j + this.h, this.k + this.i)) {
                return view;
            }
        }
        ArrayList arrayList = this.p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            pn1 pn1Var = (pn1) arrayList.get(size);
            View view2 = pn1Var.e.a;
            if (p(view2, x, y, pn1Var.i, pn1Var.j)) {
                return view2;
            }
        }
        return this.r.D(x, y);
    }

    public final void o(float[] fArr) {
        if ((this.o & 12) != 0) {
            fArr[0] = (this.j + this.h) - this.c.a.getLeft();
        } else {
            fArr[0] = this.c.a.getTranslationX();
        }
        if ((this.o & 3) != 0) {
            fArr[1] = (this.k + this.i) - this.c.a.getTop();
        } else {
            fArr[1] = this.c.a.getTranslationY();
        }
    }

    public final void q(o33 o33Var) {
        ArrayList arrayList;
        int bottom;
        int iAbs;
        int top;
        int iAbs2;
        int left;
        int iAbs3;
        int right;
        int iAbs4;
        int i;
        int i2;
        int i3;
        int i4;
        if (!this.r.isLayoutRequested() && this.n == 2) {
            qn1 qn1Var = this.m;
            qn1Var.getClass();
            int i5 = (int) (this.j + this.h);
            int i6 = (int) (this.k + this.i);
            View view = o33Var.a;
            if (Math.abs(i6 - view.getTop()) >= view.getHeight() * 0.5f || Math.abs(i5 - view.getLeft()) >= view.getWidth() * 0.5f) {
                ArrayList arrayList2 = this.u;
                if (arrayList2 == null) {
                    this.u = new ArrayList();
                    this.v = new ArrayList();
                } else {
                    arrayList2.clear();
                    this.v.clear();
                }
                int iRound = Math.round(this.j + this.h);
                int iRound2 = Math.round(this.k + this.i);
                int width = view.getWidth() + iRound;
                int height = view.getHeight() + iRound2;
                int i7 = (iRound + width) / 2;
                int i8 = (iRound2 + height) / 2;
                a layoutManager = this.r.getLayoutManager();
                int iG = layoutManager.G();
                int i9 = 0;
                while (i9 < iG) {
                    View viewF = layoutManager.F(i9);
                    if (viewF == view) {
                        i = i9;
                    } else {
                        i = i9;
                        if (viewF.getBottom() >= iRound2 && viewF.getTop() <= height && viewF.getRight() >= iRound && viewF.getLeft() <= width) {
                            o33 o33VarM = this.r.M(viewF);
                            i2 = i5;
                            i3 = i6;
                            if (qn1Var.a(this.r, this.c, o33VarM)) {
                                int iAbs5 = Math.abs(i7 - ((viewF.getRight() + viewF.getLeft()) / 2));
                                int iAbs6 = Math.abs(i8 - ((viewF.getBottom() + viewF.getTop()) / 2));
                                int i10 = (iAbs6 * iAbs6) + (iAbs5 * iAbs5);
                                int size = this.u.size();
                                i4 = iRound;
                                int i11 = 0;
                                int i12 = 0;
                                while (i12 < size) {
                                    int i13 = size;
                                    if (i10 <= ((Integer) this.v.get(i12)).intValue()) {
                                        break;
                                    }
                                    i11++;
                                    i12++;
                                    size = i13;
                                }
                                this.u.add(i11, o33VarM);
                                this.v.add(i11, Integer.valueOf(i10));
                            }
                            i9 = i + 1;
                            i5 = i2;
                            i6 = i3;
                            iRound = i4;
                        }
                        i4 = iRound;
                        i9 = i + 1;
                        i5 = i2;
                        i6 = i3;
                        iRound = i4;
                    }
                    i2 = i5;
                    i3 = i6;
                    i4 = iRound;
                    i9 = i + 1;
                    i5 = i2;
                    i6 = i3;
                    iRound = i4;
                }
                int i14 = i5;
                int i15 = i6;
                ArrayList arrayList3 = this.u;
                if (arrayList3.size() == 0) {
                    return;
                }
                int width2 = view.getWidth() + i14;
                int height2 = view.getHeight() + i15;
                int left2 = i14 - view.getLeft();
                int top2 = i15 - view.getTop();
                int size2 = arrayList3.size();
                o33 o33Var2 = null;
                int i16 = -1;
                int i17 = 0;
                while (i17 < size2) {
                    o33 o33Var3 = (o33) arrayList3.get(i17);
                    if (left2 <= 0 || (right = o33Var3.a.getRight() - width2) >= 0) {
                        arrayList = arrayList3;
                    } else {
                        arrayList = arrayList3;
                        if (o33Var3.a.getRight() > view.getRight() && (iAbs4 = Math.abs(right)) > i16) {
                            i16 = iAbs4;
                            o33Var2 = o33Var3;
                        }
                    }
                    if (left2 < 0 && (left = o33Var3.a.getLeft() - i14) > 0 && o33Var3.a.getLeft() < view.getLeft() && (iAbs3 = Math.abs(left)) > i16) {
                        i16 = iAbs3;
                        o33Var2 = o33Var3;
                    }
                    if (top2 < 0 && (top = o33Var3.a.getTop() - i15) > 0 && o33Var3.a.getTop() < view.getTop() && (iAbs2 = Math.abs(top)) > i16) {
                        i16 = iAbs2;
                        o33Var2 = o33Var3;
                    }
                    if (top2 > 0 && (bottom = o33Var3.a.getBottom() - height2) < 0 && o33Var3.a.getBottom() > view.getBottom() && (iAbs = Math.abs(bottom)) > i16) {
                        i16 = iAbs;
                        o33Var2 = o33Var3;
                    }
                    i17++;
                    arrayList3 = arrayList;
                }
                if (o33Var2 == null) {
                    this.u.clear();
                    this.v.clear();
                    return;
                }
                View view2 = o33Var2.a;
                int iB = o33Var2.b();
                o33Var.b();
                qn1Var.r(this.r, o33Var, o33Var2);
                RecyclerView recyclerView = this.r;
                a layoutManager2 = recyclerView.getLayoutManager();
                if (!(layoutManager2 instanceof LinearLayoutManager)) {
                    if (layoutManager2.o()) {
                        if (a.L(view2) <= recyclerView.getPaddingLeft()) {
                            recyclerView.j0(iB);
                        }
                        if (a.O(view2) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                            recyclerView.j0(iB);
                        }
                    }
                    if (layoutManager2.p()) {
                        if (a.P(view2) <= recyclerView.getPaddingTop()) {
                            recyclerView.j0(iB);
                        }
                        if (a.J(view2) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                            recyclerView.j0(iB);
                            return;
                        }
                        return;
                    }
                    return;
                }
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager2;
                linearLayoutManager.m("Cannot drop a view during a scroll or layout calculation");
                linearLayoutManager.W0();
                linearLayoutManager.n1();
                int iR = a.R(view);
                int iR2 = a.R(view2);
                byte b = iR < iR2 ? (byte) 1 : (byte) -1;
                boolean z = linearLayoutManager.u;
                zu0 zu0Var = linearLayoutManager.r;
                if (z) {
                    if (b == 1) {
                        linearLayoutManager.p1(iR2, zu0Var.i() - (linearLayoutManager.r.e(view) + linearLayoutManager.r.g(view2)));
                        return;
                    } else {
                        linearLayoutManager.p1(iR2, zu0Var.i() - linearLayoutManager.r.d(view2));
                        return;
                    }
                }
                if (b == -1) {
                    linearLayoutManager.p1(iR2, zu0Var.g(view2));
                } else {
                    linearLayoutManager.p1(iR2, zu0Var.d(view2) - linearLayoutManager.r.e(view));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0128  */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, qn1] */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r2v1, types: [o33] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2, types: [qn1] */
    /* JADX WARN: Type inference failed for: r3v3, types: [qn1] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r(defpackage.o33 r22, int r23) {
        /*
            Method dump skipped, instruction units count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sn1.r(o33, int):void");
    }

    public final void s(o33 o33Var) {
        RecyclerView recyclerView = this.r;
        if ((qn1.c(this.m.f(recyclerView, o33Var), recyclerView.getLayoutDirection()) & 16711680) == 0) {
            Log.e("ItemTouchHelper", "Start drag has been called but dragging is not enabled");
            return;
        }
        if (o33Var.a.getParent() != this.r) {
            Log.e("ItemTouchHelper", "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
            return;
        }
        VelocityTracker velocityTracker = this.t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.t = VelocityTracker.obtain();
        this.i = 0.0f;
        this.h = 0.0f;
        r(o33Var, 2);
    }

    public final void t(int i, int i2, MotionEvent motionEvent) {
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        float f = x - this.d;
        this.h = f;
        this.i = y - this.e;
        if ((i & 4) == 0) {
            this.h = Math.max(0.0f, f);
        }
        if ((i & 8) == 0) {
            this.h = Math.min(0.0f, this.h);
        }
        if ((i & 1) == 0) {
            this.i = Math.max(0.0f, this.i);
        }
        if ((i & 2) == 0) {
            this.i = Math.min(0.0f, this.i);
        }
    }
}
