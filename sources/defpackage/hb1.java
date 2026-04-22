package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hb1 extends ir implements gh {
    public final Set b;

    /* JADX WARN: Illegal instructions before constructor call */
    public hb1(Context context, Looper looper, int i, q7 q7Var, ob1 ob1Var, pb1 pb1Var, int i2) {
        vu5 vu5VarA = ib1.a(context);
        mb1 mb1Var = mb1.d;
        n95.j(ob1Var);
        n95.j(pb1Var);
        super(context, looper, vu5VarA, mb1Var, i, new tc4(6, ob1Var), new io2(27, pb1Var), (String) q7Var.d);
        Set set = (Set) q7Var.b;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                xw.p("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.b = set;
    }

    @Override // defpackage.gh
    public final Set a() {
        return requiresSignIn() ? this.b : Collections.EMPTY_SET;
    }

    @Override // defpackage.ir
    public final Account getAccount() {
        return null;
    }

    @Override // defpackage.ir
    public final Executor getBindServiceExecutor() {
        return null;
    }

    @Override // defpackage.ir
    public final Set getScopes() {
        return this.b;
    }
}
