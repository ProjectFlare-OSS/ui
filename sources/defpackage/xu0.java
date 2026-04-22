package defpackage;

import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xu0 extends mk5 {
    public final /* synthetic */ yu0 j;

    public xu0(yu0 yu0Var) {
        this.j = yu0Var;
    }

    @Override // defpackage.mk5
    public final void Y(Throwable th) {
        this.j.a.e(th);
    }

    @Override // defpackage.mk5
    public final void Z(o14 o14Var) {
        yu0 yu0Var = this.j;
        yu0Var.c = o14Var;
        o14 o14Var2 = yu0Var.c;
        cv0 cv0Var = yu0Var.a;
        yu0Var.b = new s15(o14Var2, cv0Var.g, cv0Var.i, Build.VERSION.SDK_INT >= 34 ? iv0.a() : vk5.l());
        cv0 cv0Var2 = yu0Var.a;
        ArrayList arrayList = new ArrayList();
        cv0Var2.a.writeLock().lock();
        try {
            cv0Var2.c = 1;
            arrayList.addAll(cv0Var2.b);
            cv0Var2.b.clear();
            cv0Var2.a.writeLock().unlock();
            cv0Var2.d.post(new vr(arrayList, cv0Var2.c, (Throwable) null));
        } catch (Throwable th) {
            cv0Var2.a.writeLock().unlock();
            throw th;
        }
    }
}
