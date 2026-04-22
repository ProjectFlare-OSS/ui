package ads_mobile_sdk;

import defpackage.bn4;
import defpackage.cw4;
import defpackage.dk4;
import defpackage.ki4;
import defpackage.mw4;
import defpackage.sy1;
import defpackage.wx4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class us2 {
    public final sy1 a;
    public final a b;
    public final Set c;
    public final String d;
    public final dk4 e;
    public final bn4 f;
    public final n33 g;

    public us2(sy1 sy1Var, a aVar, bn4 bn4Var, rw2 rw2Var, String str, dk4 dk4Var, cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, n33 n33Var) {
        this.a = sy1Var;
        this.b = aVar;
        this.d = str;
        this.f = bn4Var;
        this.e = dk4Var;
        this.g = n33Var;
        int iOrdinal = rw2Var.ordinal();
        if (iOrdinal == 0) {
            this.c = (Set) cw4Var.get();
            return;
        }
        if (iOrdinal == 1) {
            this.c = (Set) cw4Var2.get();
        } else if (iOrdinal == 2) {
            this.c = (Set) cw4Var3.get();
        } else {
            ki4.i();
            throw null;
        }
    }

    public final String a() {
        n33 n33Var = this.g;
        try {
            new o23(zg0.EVENT_ID_ENCRYPTION, n33Var.b, n33Var.a).b();
            return c();
        } finally {
        }
    }

    public final defpackage.my1 b() {
        boolean z;
        a aVar = this.b;
        synchronized (aVar) {
            z = aVar.d;
        }
        if (!z) {
            return wx4.G(Integer.toString(7));
        }
        if (!((hh1) this.f).b()) {
            return wx4.K(new mw4(this, 0), this.a);
        }
        ArrayList arrayList = new ArrayList(this.c.size());
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            arrayList.add(this.a.submit((Callable) it.next()));
        }
        defpackage.qj1 qj1VarQ = defpackage.qj1.q(arrayList);
        mw4 mw4Var = new mw4(this, 1);
        defpackage.c70 c70Var = new defpackage.c70(qj1VarQ, false, false);
        c70Var.p = new defpackage.b70(c70Var, mw4Var);
        c70Var.w();
        return c70Var;
    }

    public final /* synthetic */ String c() {
        return this.b.a((ib) this.e.a(), this.d);
    }

    public final /* synthetic */ String d() {
        return this.b.a(xa.PSN_INITIALIZATION_FAIL, this.d);
    }
}
