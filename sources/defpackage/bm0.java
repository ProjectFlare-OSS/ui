package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bm0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ hm0 c;

    public /* synthetic */ bm0(hm0 hm0Var, ArrayList arrayList, int i) {
        this.a = i;
        this.c = hm0Var;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        int i2 = 0;
        ArrayList arrayList = this.b;
        switch (i) {
            case 0:
                int size = arrayList.size();
                while (true) {
                    hm0 hm0Var = this.c;
                    if (i2 >= size) {
                        arrayList.clear();
                        hm0Var.m.remove(arrayList);
                    } else {
                        Object obj = arrayList.get(i2);
                        i2++;
                        gm0 gm0Var = (gm0) obj;
                        o33 o33Var = gm0Var.a;
                        int i3 = gm0Var.b;
                        int i4 = gm0Var.c;
                        int i5 = gm0Var.d;
                        int i6 = gm0Var.e;
                        hm0Var.getClass();
                        View view = o33Var.a;
                        int i7 = i5 - i3;
                        int i8 = i6 - i4;
                        if (i7 != 0) {
                            view.animate().translationX(0.0f);
                        }
                        if (i8 != 0) {
                            view.animate().translationY(0.0f);
                        }
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                        hm0Var.p.add(o33Var);
                        viewPropertyAnimatorAnimate.setDuration(hm0Var.e).setListener(new dm0(hm0Var, o33Var, i7, view, i8, viewPropertyAnimatorAnimate)).start();
                    }
                    break;
                }
                break;
            default:
                int size2 = arrayList.size();
                while (true) {
                    hm0 hm0Var2 = this.c;
                    if (i2 >= size2) {
                        arrayList.clear();
                        hm0Var2.l.remove(arrayList);
                    } else {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        o33 o33Var2 = (o33) obj2;
                        hm0Var2.getClass();
                        View view2 = o33Var2.a;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view2.animate();
                        hm0Var2.o.add(o33Var2);
                        viewPropertyAnimatorAnimate2.alpha(1.0f).setDuration(hm0Var2.c).setListener(new cm0(hm0Var2, o33Var2, view2, viewPropertyAnimatorAnimate2)).start();
                    }
                    break;
                }
                break;
        }
    }
}
