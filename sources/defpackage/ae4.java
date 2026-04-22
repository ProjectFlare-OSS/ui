package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ae4 extends WindowInsetsAnimation$Callback {
    public final x40 a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public ae4(x40 x40Var) {
        super(x40Var.a);
        this.d = new HashMap();
        this.a = x40Var;
    }

    public final de4 a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap map = this.d;
        de4 de4Var = (de4) map.get(windowInsetsAnimation);
        if (de4Var == null) {
            de4Var = new de4(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                de4Var.a = new be4(windowInsetsAnimation);
            }
            map.put(windowInsetsAnimation, de4Var);
        }
        return de4Var;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.d(a(windowInsetsAnimation));
        this.d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.e(a(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimationK = to3.k(list.get(size));
            de4 de4VarA = a(windowInsetsAnimationK);
            de4VarA.a.e(windowInsetsAnimationK.getFraction());
            this.c.add(de4VarA);
        }
        return this.a.f(ue4.g(windowInsets, null), this.b).f();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        ps3 ps3VarG = this.a.g(a(windowInsetsAnimation), new ps3(bounds));
        ps3VarG.getClass();
        to3.m();
        return to3.i(((fl1) ps3VarG.b).e(), ((fl1) ps3VarG.c).e());
    }
}
