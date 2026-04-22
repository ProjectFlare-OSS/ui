package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.view.MenuItem;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f3 {
    public Object a;
    public Object b;

    public f3() {
        this.b = new int[2];
    }

    public void c() {
        ni niVar = (ni) this.a;
        if (niVar != null) {
            try {
                ((qi) this.b).k.unregisterReceiver(niVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public void d() {
        kp3 kp3Var = (kp3) this.a;
        uz uzVar = (uz) this.b;
        HashSet hashSet = kp3Var.e;
        if (hashSet.remove(uzVar) && hashSet.isEmpty()) {
            kp3Var.b();
        }
    }

    public abstract IntentFilter e();

    public abstract int[] f(int i);

    public abstract int g();

    public MenuItem h(MenuItem menuItem) {
        if (!(menuItem instanceof tu3)) {
            return menuItem;
        }
        tu3 tu3Var = (tu3) menuItem;
        if (((ul3) this.b) == null) {
            this.b = new ul3(0);
        }
        MenuItem menuItem2 = (MenuItem) ((ul3) this.b).get(tu3Var);
        if (menuItem2 != null) {
            return menuItem2;
        }
        f82 f82Var = new f82((Context) this.a, tu3Var);
        ((ul3) this.b).put(tu3Var, f82Var);
        return f82Var;
    }

    public int[] i(int i, int i2) {
        if (i < 0 || i2 < 0 || i == i2) {
            return null;
        }
        int[] iArr = (int[]) this.b;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }

    public String j() {
        String str = (String) this.a;
        if (str != null) {
            return str;
        }
        um1.w("text");
        throw null;
    }

    public abstract void k();

    public abstract int[] l(int i);

    public void m() {
        c();
        IntentFilter intentFilterE = e();
        if (intentFilterE.countActions() == 0) {
            return;
        }
        if (((ni) this.a) == null) {
            this.a = new ni(0, this);
        }
        ((qi) this.b).k.registerReceiver((ni) this.a, intentFilterE);
    }

    public f3(Context context) {
        this.a = context;
    }

    public /* synthetic */ f3(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    public f3(qi qiVar) {
        this.b = qiVar;
    }
}
