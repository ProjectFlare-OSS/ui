package defpackage;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d24 implements Cloneable {
    public static final Animator[] w = new Animator[0];
    public static final int[] x = {2, 1, 3, 4};
    public static final z14 y = new z14(0);
    public static final ThreadLocal z = new ThreadLocal();
    public ArrayList k;
    public ArrayList l;
    public c24[] m;
    public final String a = getClass().getName();
    public long b = -1;
    public long c = -1;
    public TimeInterpolator d = null;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public k24 g = new k24(0);
    public k24 h = new k24(0);
    public vn i = null;
    public final int[] j = x;
    public final ArrayList n = new ArrayList();
    public Animator[] o = w;
    public int p = 0;
    public boolean q = false;
    public boolean r = false;
    public d24 s = null;
    public ArrayList t = null;
    public ArrayList u = new ArrayList();
    public z14 v = y;

    public static void c(k24 k24Var, View view, j24 j24Var) {
        xl xlVar = (xl) k24Var.b;
        xl xlVar2 = (xl) k24Var.c;
        SparseArray sparseArray = (SparseArray) k24Var.d;
        p02 p02Var = (p02) k24Var.e;
        xlVar.put(view, j24Var);
        int id = view.getId();
        if (id >= 0) {
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = s94.a;
        String strF = j94.f(view);
        if (strF != null) {
            if (xlVar2.containsKey(strF)) {
                xlVar2.put(strF, null);
            } else {
                xlVar2.put(strF, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (p02Var.e(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    p02Var.h(view, itemIdAtPosition);
                    return;
                }
                View view2 = (View) p02Var.c(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    p02Var.h(null, itemIdAtPosition);
                }
            }
        }
    }

    public static xl r() {
        ThreadLocal threadLocal = z;
        xl xlVar = (xl) threadLocal.get();
        if (xlVar != null) {
            return xlVar;
        }
        xl xlVar2 = new xl(0);
        threadLocal.set(xlVar2);
        return xlVar2;
    }

    public static boolean w(j24 j24Var, j24 j24Var2, String str) {
        Object obj = j24Var.a.get(str);
        Object obj2 = j24Var2.a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A(View view) {
        if (this.q) {
            if (!this.r) {
                ArrayList arrayList = this.n;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.o);
                this.o = w;
                for (int i = size - 1; i >= 0; i--) {
                    Animator animator = animatorArr[i];
                    animatorArr[i] = null;
                    animator.resume();
                }
                this.o = animatorArr;
                x(this, tk3.f);
            }
            this.q = false;
        }
    }

    public void B() {
        I();
        xl xlVarR = r();
        ArrayList arrayList = this.u;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Animator animator = (Animator) obj;
            if (xlVarR.containsKey(animator)) {
                I();
                if (animator != null) {
                    animator.addListener(new a24(this, xlVarR));
                    long j = this.c;
                    if (j >= 0) {
                        animator.setDuration(j);
                    }
                    long j2 = this.b;
                    if (j2 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j2);
                    }
                    TimeInterpolator timeInterpolator = this.d;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new j4(12, this));
                    animator.start();
                }
            }
        }
        this.u.clear();
        n();
    }

    public void C(long j) {
        this.c = j;
    }

    public void D(yi1 yi1Var) {
    }

    public void E(TimeInterpolator timeInterpolator) {
        this.d = timeInterpolator;
    }

    public void F(z14 z14Var) {
        if (z14Var == null) {
            this.v = y;
        } else {
            this.v = z14Var;
        }
    }

    public void G() {
    }

    public void H(long j) {
        this.b = j;
    }

    public final void I() {
        if (this.p == 0) {
            x(this, tk3.b);
            this.r = false;
        }
        this.p++;
    }

    public String J(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.c != -1) {
            sb.append("dur(");
            sb.append(this.c);
            sb.append(") ");
        }
        if (this.b != -1) {
            sb.append("dly(");
            sb.append(this.b);
            sb.append(") ");
        }
        if (this.d != null) {
            sb.append("interp(");
            sb.append(this.d);
            sb.append(") ");
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f;
        if (size > 0 || arrayList2.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i2));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    public void a(c24 c24Var) {
        if (this.t == null) {
            this.t = new ArrayList();
        }
        this.t.add(c24Var);
    }

    public void cancel() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.o);
        this.o = w;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.cancel();
        }
        this.o = animatorArr;
        x(this, tk3.d);
    }

    public abstract void e(j24 j24Var);

    public final void f(View view, boolean z2) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            j24 j24Var = new j24(view);
            if (z2) {
                h(j24Var);
            } else {
                e(j24Var);
            }
            j24Var.c.add(this);
            g(j24Var);
            if (z2) {
                c(this.g, view, j24Var);
            } else {
                c(this.h, view, j24Var);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                f(viewGroup.getChildAt(i), z2);
            }
        }
    }

    public void g(j24 j24Var) {
    }

    public abstract void h(j24 j24Var);

    public final void i(ViewGroup viewGroup, boolean z2) {
        j(z2);
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f;
        if (size <= 0 && arrayList2.size() <= 0) {
            f(viewGroup, z2);
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i)).intValue());
            if (viewFindViewById != null) {
                j24 j24Var = new j24(viewFindViewById);
                if (z2) {
                    h(j24Var);
                } else {
                    e(j24Var);
                }
                j24Var.c.add(this);
                g(j24Var);
                if (z2) {
                    c(this.g, viewFindViewById, j24Var);
                } else {
                    c(this.h, viewFindViewById, j24Var);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            View view = (View) arrayList2.get(i2);
            j24 j24Var2 = new j24(view);
            if (z2) {
                h(j24Var2);
            } else {
                e(j24Var2);
            }
            j24Var2.c.add(this);
            g(j24Var2);
            if (z2) {
                c(this.g, view, j24Var2);
            } else {
                c(this.h, view, j24Var2);
            }
        }
    }

    public final void j(boolean z2) {
        if (z2) {
            ((xl) this.g.b).clear();
            ((SparseArray) this.g.d).clear();
            ((p02) this.g.e).a();
        } else {
            ((xl) this.h.b).clear();
            ((SparseArray) this.h.d).clear();
            ((p02) this.h.e).a();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: k */
    public d24 clone() {
        try {
            d24 d24Var = (d24) super.clone();
            d24Var.u = new ArrayList();
            d24Var.g = new k24(0);
            d24Var.h = new k24(0);
            d24Var.k = null;
            d24Var.l = null;
            d24Var.s = this;
            d24Var.t = null;
            return d24Var;
        } catch (CloneNotSupportedException e) {
            zz0.m(e);
            return null;
        }
    }

    public Animator l(ViewGroup viewGroup, j24 j24Var, j24 j24Var2) {
        return null;
    }

    public void m(ViewGroup viewGroup, k24 k24Var, k24 k24Var2, ArrayList arrayList, ArrayList arrayList2) {
        int i;
        int i2;
        View view;
        j24 j24Var;
        Animator animator;
        j24 j24Var2;
        xl xlVarR = r();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        q().getClass();
        int i3 = 0;
        while (i3 < size) {
            j24 j24Var3 = (j24) arrayList.get(i3);
            j24 j24Var4 = (j24) arrayList2.get(i3);
            if (j24Var3 != null && !j24Var3.c.contains(this)) {
                j24Var3 = null;
            }
            if (j24Var4 != null && !j24Var4.c.contains(this)) {
                j24Var4 = null;
            }
            if ((j24Var3 != null || j24Var4 != null) && (j24Var3 == null || j24Var4 == null || u(j24Var3, j24Var4))) {
                Animator animatorL = l(viewGroup, j24Var3, j24Var4);
                if (animatorL != null) {
                    String str = this.a;
                    if (j24Var4 != null) {
                        view = j24Var4.b;
                        String[] strArrS = s();
                        if (strArrS != null && strArrS.length > 0) {
                            j24Var2 = new j24(view);
                            j24 j24Var5 = (j24) ((xl) k24Var2.b).get(view);
                            i = size;
                            if (j24Var5 != null) {
                                int i4 = 0;
                                while (i4 < strArrS.length) {
                                    String str2 = strArrS[i4];
                                    int i5 = i3;
                                    j24Var2.a.put(str2, j24Var5.a.get(str2));
                                    i4++;
                                    i3 = i5;
                                    j24Var5 = j24Var5;
                                }
                            }
                            i2 = i3;
                            int i6 = xlVarR.c;
                            int i7 = 0;
                            while (true) {
                                if (i7 >= i6) {
                                    animator = animatorL;
                                    break;
                                }
                                b24 b24Var = (b24) xlVarR.get((Animator) xlVarR.g(i7));
                                if (b24Var.c != null && b24Var.a == view && b24Var.b.equals(str) && b24Var.c.equals(j24Var2)) {
                                    animator = null;
                                    break;
                                }
                                i7++;
                            }
                        } else {
                            i = size;
                            i2 = i3;
                            animator = animatorL;
                            j24Var2 = null;
                        }
                        animatorL = animator;
                        j24Var = j24Var2;
                    } else {
                        i = size;
                        i2 = i3;
                        view = j24Var3.b;
                        j24Var = null;
                    }
                    if (animatorL != null) {
                        WindowId windowId = viewGroup.getWindowId();
                        b24 b24Var2 = new b24();
                        b24Var2.a = view;
                        b24Var2.b = str;
                        b24Var2.c = j24Var;
                        b24Var2.d = windowId;
                        b24Var2.e = this;
                        b24Var2.f = animatorL;
                        xlVarR.put(animatorL, b24Var2);
                        this.u.add(animatorL);
                    }
                }
                i3 = i2 + 1;
                size = i;
            }
            i = size;
            i2 = i3;
            i3 = i2 + 1;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i8 = 0; i8 < sparseIntArray.size(); i8++) {
                b24 b24Var3 = (b24) xlVarR.get((Animator) this.u.get(sparseIntArray.keyAt(i8)));
                b24Var3.f.setStartDelay(b24Var3.f.getStartDelay() + (((long) sparseIntArray.valueAt(i8)) - Long.MAX_VALUE));
            }
        }
    }

    public final void n() {
        int i = this.p - 1;
        this.p = i;
        if (i == 0) {
            x(this, tk3.c);
            for (int i2 = 0; i2 < ((p02) this.g.e).j(); i2++) {
                View view = (View) ((p02) this.g.e).k(i2);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i3 = 0; i3 < ((p02) this.h.e).j(); i3++) {
                View view2 = (View) ((p02) this.h.e).k(i3);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.r = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x002c, code lost:
    
        if (r2 < 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002e, code lost:
    
        if (r6 == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0030, code lost:
    
        r4 = r4.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0033, code lost:
    
        r4 = r4.k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003b, code lost:
    
        return (defpackage.j24) r4.get(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003c, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.j24 o(android.view.View r5, boolean r6) {
        /*
            r4 = this;
            vn r0 = r4.i
            if (r0 == 0) goto L9
            j24 r4 = r0.o(r5, r6)
            return r4
        L9:
            if (r6 == 0) goto Le
            java.util.ArrayList r0 = r4.k
            goto L10
        Le:
            java.util.ArrayList r0 = r4.l
        L10:
            if (r0 != 0) goto L13
            goto L3c
        L13:
            int r1 = r0.size()
            r2 = 0
        L18:
            if (r2 >= r1) goto L2b
            java.lang.Object r3 = r0.get(r2)
            j24 r3 = (defpackage.j24) r3
            if (r3 != 0) goto L23
            goto L3c
        L23:
            android.view.View r3 = r3.b
            if (r3 != r5) goto L28
            goto L2c
        L28:
            int r2 = r2 + 1
            goto L18
        L2b:
            r2 = -1
        L2c:
            if (r2 < 0) goto L3c
            if (r6 == 0) goto L33
            java.util.ArrayList r4 = r4.l
            goto L35
        L33:
            java.util.ArrayList r4 = r4.k
        L35:
            java.lang.Object r4 = r4.get(r2)
            j24 r4 = (defpackage.j24) r4
            return r4
        L3c:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d24.o(android.view.View, boolean):j24");
    }

    public final d24 q() {
        vn vnVar = this.i;
        return vnVar != null ? vnVar.q() : this;
    }

    public String[] s() {
        return null;
    }

    public final j24 t(View view, boolean z2) {
        vn vnVar = this.i;
        if (vnVar != null) {
            return vnVar.t(view, z2);
        }
        return (j24) ((xl) (z2 ? this.g : this.h).b).get(view);
    }

    public final String toString() {
        return J("");
    }

    public boolean u(j24 j24Var, j24 j24Var2) {
        if (j24Var != null && j24Var2 != null) {
            String[] strArrS = s();
            if (strArrS != null) {
                for (String str : strArrS) {
                    if (w(j24Var, j24Var2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = j24Var.a.keySet().iterator();
                while (it.hasNext()) {
                    if (w(j24Var, j24Var2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean v(View view) {
        int id = view.getId();
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    public final void x(d24 d24Var, tk3 tk3Var) {
        d24 d24Var2 = this.s;
        if (d24Var2 != null) {
            d24Var2.x(d24Var, tk3Var);
        }
        ArrayList arrayList = this.t;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.t.size();
        c24[] c24VarArr = this.m;
        if (c24VarArr == null) {
            c24VarArr = new c24[size];
        }
        this.m = null;
        c24[] c24VarArr2 = (c24[]) this.t.toArray(c24VarArr);
        for (int i = 0; i < size; i++) {
            c24 c24Var = c24VarArr2[i];
            switch (tk3Var.a) {
                case 4:
                    c24Var.d(d24Var);
                    break;
                case 5:
                    c24Var.c(d24Var);
                    break;
                case 6:
                    c24Var.f(d24Var);
                    break;
                case 7:
                    c24Var.e(d24Var);
                    break;
                default:
                    c24Var.b(d24Var);
                    break;
            }
            c24VarArr2[i] = null;
        }
        this.m = c24VarArr2;
    }

    public void y(View view) {
        if (this.r) {
            return;
        }
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.o);
        this.o = w;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.pause();
        }
        this.o = animatorArr;
        x(this, tk3.e);
        this.q = true;
    }

    public d24 z(c24 c24Var) {
        d24 d24Var;
        ArrayList arrayList = this.t;
        if (arrayList != null) {
            if (!arrayList.remove(c24Var) && (d24Var = this.s) != null) {
                d24Var.z(c24Var);
            }
            if (this.t.size() == 0) {
                this.t = null;
            }
        }
        return this;
    }
}
