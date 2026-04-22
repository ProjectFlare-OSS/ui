package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hm0 extends v23 {
    public static TimeInterpolator s;
    public boolean g;
    public ArrayList h;
    public ArrayList i;
    public ArrayList j;
    public ArrayList k;
    public ArrayList l;
    public ArrayList m;
    public ArrayList n;
    public ArrayList o;
    public ArrayList p;
    public ArrayList q;
    public ArrayList r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((o33) arrayList.get(size)).a.animate().cancel();
        }
    }

    @Override // defpackage.v23
    public final boolean a(o33 o33Var, o33 o33Var2, se2 se2Var, se2 se2Var2) {
        int i;
        int i2;
        int i3 = se2Var.a;
        int i4 = se2Var.b;
        if (o33Var2.q()) {
            int i5 = se2Var.a;
            i2 = se2Var.b;
            i = i5;
        } else {
            i = se2Var2.a;
            i2 = se2Var2.b;
        }
        if (o33Var == o33Var2) {
            return g(o33Var, i3, i4, i, i2);
        }
        View view = o33Var.a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        l(o33Var);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = o33Var2.a;
        l(o33Var2);
        view2.setTranslationX(-((int) ((i - i3) - translationX)));
        view2.setTranslationY(-((int) ((i2 - i4) - translationY)));
        view2.setAlpha(0.0f);
        ArrayList arrayList = this.k;
        fm0 fm0Var = new fm0();
        fm0Var.a = o33Var;
        fm0Var.b = o33Var2;
        fm0Var.c = i3;
        fm0Var.d = i4;
        fm0Var.e = i;
        fm0Var.f = i2;
        arrayList.add(fm0Var);
        return true;
    }

    @Override // defpackage.v23
    public final void d(o33 o33Var) {
        ArrayList arrayList = this.l;
        ArrayList arrayList2 = this.m;
        ArrayList arrayList3 = this.n;
        View view = o33Var.a;
        view.animate().cancel();
        ArrayList arrayList4 = this.j;
        int size = arrayList4.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((gm0) arrayList4.get(size)).a == o33Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(o33Var);
                arrayList4.remove(size);
            }
        }
        j(this.k, o33Var);
        if (this.h.remove(o33Var)) {
            view.setAlpha(1.0f);
            c(o33Var);
        }
        if (this.i.remove(o33Var)) {
            view.setAlpha(1.0f);
            c(o33Var);
        }
        for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList5 = (ArrayList) arrayList3.get(size2);
            j(arrayList5, o33Var);
            if (arrayList5.isEmpty()) {
                arrayList3.remove(size2);
            }
        }
        for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList6 = (ArrayList) arrayList2.get(size3);
            int size4 = arrayList6.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((gm0) arrayList6.get(size4)).a == o33Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(o33Var);
                    arrayList6.remove(size4);
                    if (arrayList6.isEmpty()) {
                        arrayList2.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList.get(size5);
            if (arrayList7.remove(o33Var)) {
                view.setAlpha(1.0f);
                c(o33Var);
                if (arrayList7.isEmpty()) {
                    arrayList.remove(size5);
                }
            }
        }
        this.q.remove(o33Var);
        this.o.remove(o33Var);
        this.r.remove(o33Var);
        this.p.remove(o33Var);
        i();
    }

    @Override // defpackage.v23
    public final void e() {
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = this.n;
        ArrayList arrayList3 = this.l;
        ArrayList arrayList4 = this.m;
        ArrayList arrayList5 = this.i;
        ArrayList arrayList6 = this.h;
        ArrayList arrayList7 = this.j;
        int size = arrayList7.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            gm0 gm0Var = (gm0) arrayList7.get(size);
            View view = gm0Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(gm0Var.a);
            arrayList7.remove(size);
        }
        for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
            c((o33) arrayList6.get(size2));
            arrayList6.remove(size2);
        }
        int size3 = arrayList5.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            o33 o33Var = (o33) arrayList5.get(size3);
            o33Var.a.setAlpha(1.0f);
            c(o33Var);
            arrayList5.remove(size3);
        }
        for (int size4 = arrayList.size() - 1; size4 >= 0; size4--) {
            fm0 fm0Var = (fm0) arrayList.get(size4);
            o33 o33Var2 = fm0Var.a;
            if (o33Var2 != null) {
                k(fm0Var, o33Var2);
            }
            o33 o33Var3 = fm0Var.b;
            if (o33Var3 != null) {
                k(fm0Var, o33Var3);
            }
        }
        arrayList.clear();
        if (f()) {
            for (int size5 = arrayList4.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList8 = (ArrayList) arrayList4.get(size5);
                for (int size6 = arrayList8.size() - 1; size6 >= 0; size6--) {
                    gm0 gm0Var2 = (gm0) arrayList8.get(size6);
                    View view2 = gm0Var2.a.a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(gm0Var2.a);
                    arrayList8.remove(size6);
                    if (arrayList8.isEmpty()) {
                        arrayList4.remove(arrayList8);
                    }
                }
            }
            for (int size7 = arrayList3.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList9 = (ArrayList) arrayList3.get(size7);
                for (int size8 = arrayList9.size() - 1; size8 >= 0; size8--) {
                    o33 o33Var4 = (o33) arrayList9.get(size8);
                    o33Var4.a.setAlpha(1.0f);
                    c(o33Var4);
                    arrayList9.remove(size8);
                    if (arrayList9.isEmpty()) {
                        arrayList3.remove(arrayList9);
                    }
                }
            }
            for (int size9 = arrayList2.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList2.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    fm0 fm0Var2 = (fm0) arrayList10.get(size10);
                    o33 o33Var5 = fm0Var2.a;
                    if (o33Var5 != null) {
                        k(fm0Var2, o33Var5);
                    }
                    o33 o33Var6 = fm0Var2.b;
                    if (o33Var6 != null) {
                        k(fm0Var2, o33Var6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList2.remove(arrayList10);
                    }
                }
            }
            h(this.q);
            h(this.p);
            h(this.o);
            h(this.r);
            ArrayList arrayList11 = this.b;
            if (arrayList11.size() <= 0) {
                arrayList11.clear();
            } else {
                arrayList11.get(0).getClass();
                ki4.p();
            }
        }
    }

    @Override // defpackage.v23
    public final boolean f() {
        return (this.i.isEmpty() && this.k.isEmpty() && this.j.isEmpty() && this.h.isEmpty() && this.p.isEmpty() && this.q.isEmpty() && this.o.isEmpty() && this.r.isEmpty() && this.m.isEmpty() && this.l.isEmpty() && this.n.isEmpty()) ? false : true;
    }

    public final boolean g(o33 o33Var, int i, int i2, int i3, int i4) {
        View view = o33Var.a;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) o33Var.a.getTranslationY());
        l(o33Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            c(o33Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        ArrayList arrayList = this.j;
        gm0 gm0Var = new gm0();
        gm0Var.a = o33Var;
        gm0Var.b = translationX;
        gm0Var.c = translationY;
        gm0Var.d = i3;
        gm0Var.e = i4;
        arrayList.add(gm0Var);
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            arrayList.get(0).getClass();
            ki4.p();
        }
    }

    public final void j(ArrayList arrayList, o33 o33Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            fm0 fm0Var = (fm0) arrayList.get(size);
            if (k(fm0Var, o33Var) && fm0Var.a == null && fm0Var.b == null) {
                arrayList.remove(fm0Var);
            }
        }
    }

    public final boolean k(fm0 fm0Var, o33 o33Var) {
        if (fm0Var.b == o33Var) {
            fm0Var.b = null;
        } else {
            if (fm0Var.a != o33Var) {
                return false;
            }
            fm0Var.a = null;
        }
        View view = o33Var.a;
        View view2 = o33Var.a;
        view.setAlpha(1.0f);
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        c(o33Var);
        return true;
    }

    public final void l(o33 o33Var) {
        if (s == null) {
            s = new ValueAnimator().getInterpolator();
        }
        o33Var.a.animate().setInterpolator(s);
        d(o33Var);
    }
}
