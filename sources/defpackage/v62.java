package defpackage;

import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v62 {
    public final p62 a;
    public final int b;
    public final boolean c;
    public final x62 d;
    public final x62 e;
    public final x62 f;
    public final ArrayList g;
    public final WeakReference h;
    public boolean i = false;
    public boolean j = false;

    public v62(za1 za1Var, x62 x62Var, p62 p62Var, int i, boolean z, x62 x62Var2, Collection collection) {
        this.h = new WeakReference(za1Var);
        this.e = x62Var;
        this.a = p62Var;
        this.b = i;
        this.c = z;
        this.d = za1Var.c;
        this.f = x62Var2;
        this.g = collection == null ? null : new ArrayList(collection);
        za1Var.a.postDelayed(new f62(1, this), 15000L);
    }

    public final void a() {
        if (this.i || this.j) {
            return;
        }
        this.j = true;
        p62 p62Var = this.a;
        if (p62Var != null) {
            p62Var.h(0);
            p62Var.d();
        }
    }

    public final void b() {
        y62.a();
        if (this.i || this.j) {
            return;
        }
        WeakReference weakReference = this.h;
        za1 za1Var = (za1) weakReference.get();
        if (za1Var == null || za1Var.e != this) {
            a();
            return;
        }
        this.i = true;
        za1Var.e = null;
        za1 za1Var2 = (za1) weakReference.get();
        x62 x62Var = this.d;
        int i = this.b;
        if (za1Var2 != null) {
            HashMap map = za1Var2.b;
            if (za1Var2.c == x62Var) {
                Message messageObtainMessage = za1Var2.a.obtainMessage(263, x62Var);
                messageObtainMessage.arg1 = i;
                messageObtainMessage.sendToTarget();
                p62 p62Var = za1Var2.d;
                if (p62Var != null) {
                    p62Var.h(i);
                    za1Var2.d.d();
                }
                if (!map.isEmpty()) {
                    for (p62 p62Var2 : map.values()) {
                        p62Var2.h(i);
                        p62Var2.d();
                    }
                    map.clear();
                }
                za1Var2.d = null;
            }
        }
        za1 za1Var3 = (za1) weakReference.get();
        if (za1Var3 == null) {
            return;
        }
        x62 x62Var2 = this.e;
        za1Var3.c = x62Var2;
        za1Var3.d = this.a;
        xa1 xa1Var = za1Var3.a;
        boolean z = this.c;
        x62 x62Var3 = this.f;
        if (x62Var3 == null) {
            xa1Var.getClass();
            Message messageObtainMessage2 = xa1Var.obtainMessage(262, new ya1(x62Var, x62Var2, z));
            messageObtainMessage2.arg1 = i;
            messageObtainMessage2.sendToTarget();
        } else {
            xa1Var.getClass();
            Message messageObtainMessage3 = xa1Var.obtainMessage(264, new ya1(x62Var3, x62Var2, z));
            messageObtainMessage3.arg1 = i;
            messageObtainMessage3.sendToTarget();
        }
        za1Var3.b.clear();
        za1Var3.f();
        za1Var3.j();
        ArrayList arrayList = this.g;
        if (arrayList != null) {
            x62 x62Var4 = za1Var3.c;
            x62Var4.getClass();
            u62 u62Var = x62Var4 instanceof u62 ? (u62) x62Var4 : null;
            if (u62Var != null) {
                u62Var.e(arrayList);
            }
        }
    }
}
