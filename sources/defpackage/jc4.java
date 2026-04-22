package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jc4 {
    public static final List e;
    public static final HashSet f;
    public final io2 a;
    public final zk b;
    public final SharedPreferences c;
    public final jo2 d;

    static {
        dt dtVar = new dt();
        dtVar.a = "premium";
        dt dtVar2 = new dt();
        dtVar2.a = "donate_small";
        dt dtVar3 = new dt();
        dtVar3.a = "donate_medium";
        dt dtVar4 = new dt();
        dtVar4.a = "donate_large";
        e = ei4.s(dtVar, dtVar2, dtVar3, dtVar4);
        HashSet hashSet = new HashSet(y32.L(3));
        bm.n0(new String[]{"donate_small", "donate_medium", "donate_large"}, hashSet);
        f = hashSet;
    }

    public jc4(io2 io2Var, zk zkVar, SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, jo2 jo2Var) {
        this.a = io2Var;
        this.b = zkVar;
        this.c = sharedPreferences;
        this.d = jo2Var;
        Iterator it = e.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            cb1 cb1Var = cb1.a;
            ee0 ee0Var = null;
            if (!zHasNext) {
                mk5.T(cb1Var, null, new ic4(this, ee0Var, 0), 3);
                mk5.T(cb1Var, null, new ic4(this, ee0Var, 1), 3);
                return;
            }
            mk5.T(cb1Var, null, new zy3(this, (dt) it.next(), ee0Var, 4), 3);
        }
    }

    public final void a(Activity activity, String str) {
        st stVar = (st) this.a.b;
        zq3 zq3Var = (zq3) stVar.h.get(str);
        ee0 ee0Var = null;
        vx2 vx2Var = zq3Var != null ? (vx2) zq3Var.getValue() : null;
        if (vx2Var == null) {
            Log.e("st", "SkuDetails not found for: ".concat(str));
            return;
        }
        boolean z = false;
        ly2 ly2Var = new ly2(18, z);
        ly2Var.b = vx2Var;
        if (vx2Var.a() != null) {
            vx2Var.a().getClass();
            String str2 = vx2Var.a().b;
            if (str2 != null) {
                ly2Var.c = str2;
            }
        }
        List listR = ei4.r(new wt(ly2Var));
        ly2 ly2Var2 = new ly2(17, z);
        ly2Var2.c = new ul5(15);
        ly2Var2.b = new ArrayList(listR);
        mk5.T(cb1.a, null, new c0(stVar, activity, ly2Var2, ee0Var, 2), 3);
    }

    public final pt b() {
        st stVar = (st) this.a.b;
        Object obj = stVar.g.get("premium");
        obj.getClass();
        return new pt((i31) obj, stVar, 0);
    }
}
