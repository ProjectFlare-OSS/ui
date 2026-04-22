package defpackage;

import android.app.ActivityManager;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import com.android.billingclient.api.ProxyBillingActivityV2;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c65 implements zx5, o5, fu5 {
    public final /* synthetic */ int a;
    public Object b;

    public c65(yb5 yb5Var) {
        this.a = 2;
        Charset charset = wd5.a;
        this.b = yb5Var;
        yb5Var.a = this;
    }

    @Override // defpackage.fu5
    public void a(String str, String str2, Bundle bundle) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        do5 do5Var = (do5) this.b;
        if (zIsEmpty) {
            ((ji5) do5Var.b).k.getClass();
            do5Var.u("auto", "_err", bundle, true, true, System.currentTimeMillis());
        } else {
            do5Var.getClass();
            xw.p("Unexpected call on client side");
        }
    }

    public void b() {
        cs5 cs5Var = (cs5) this.b;
        cs5Var.p();
        ji5 ji5Var = (ji5) cs5Var.b;
        ug5 ug5Var = ji5Var.e;
        ji5.j(ug5Var);
        ji5Var.k.getClass();
        if (ug5Var.z(System.currentTimeMillis())) {
            ug5 ug5Var2 = ji5Var.e;
            ji5.j(ug5Var2);
            ug5Var2.m.b(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                if5 if5Var = ji5Var.f;
                ji5.l(if5Var);
                if5Var.o.b("Detected application was in foreground");
                d(System.currentTimeMillis());
            }
        }
    }

    public void c(long j) {
        cs5 cs5Var = (cs5) this.b;
        cs5Var.p();
        cs5Var.t();
        ji5 ji5Var = (ji5) cs5Var.b;
        ug5 ug5Var = ji5Var.e;
        ji5.j(ug5Var);
        if (ug5Var.z(j)) {
            ji5.j(ug5Var);
            ug5Var.m.b(true);
            ji5Var.q().u();
        }
        ji5.j(ug5Var);
        ug5Var.q.b(j);
        if (ug5Var.m.a()) {
            d(j);
        }
    }

    public void d(long j) {
        cs5 cs5Var = (cs5) this.b;
        cs5Var.p();
        ji5 ji5Var = (ji5) cs5Var.b;
        if (ji5Var.d()) {
            ug5 ug5Var = ji5Var.e;
            ji5.j(ug5Var);
            ug5Var.q.b(j);
            ji5Var.k.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.o.c(Long.valueOf(jElapsedRealtime), "Session started, time");
            long j2 = j / 1000;
            Long lValueOf = Long.valueOf(j2);
            do5 do5Var = ji5Var.m;
            ji5.k(do5Var);
            do5Var.A(j, lValueOf, "auto", "_sid");
            ji5.j(ug5Var);
            ug5Var.r.b(j2);
            ug5Var.m.b(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j2);
            ji5.k(do5Var);
            do5Var.x("auto", "_s", bundle, j);
            String strB = ug5Var.w.b();
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_ffr", strB);
            ji5.k(do5Var);
            do5Var.x("auto", "_ssr", bundle2, j);
        }
    }

    @Override // defpackage.o5
    public void e(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        n5 n5Var = (n5) obj;
        Intent intent = n5Var.b;
        int i = z65.e(intent, "ProxyBillingActivityV2").a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.z;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = n5Var.a;
        if (i2 != -1 || i != 0) {
            z65.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    public void f(int i, Object obj, gx5 gx5Var) throws IOException {
        mu5 mu5Var = (mu5) this.b;
        kt5 kt5Var = (kt5) obj;
        mu5Var.B0(i, 2);
        mu5Var.D0(kt5Var.b(gx5Var));
        gx5Var.f(kt5Var, this);
    }

    @Override // defpackage.ay5
    public Object g() {
        switch (this.a) {
            case 0:
                rd.K(w85.b);
                return new a65((vm2) this.b);
            default:
                yx5 yx5Var = (yx5) this.b;
                if (yx5Var != null) {
                    return yx5Var.g();
                }
                ki4.i();
                return null;
        }
    }

    public void h(int i, Object obj, eh5 eh5Var) throws a50 {
        yb5 yb5Var = (yb5) this.b;
        cb5 cb5Var = (cb5) obj;
        yb5Var.j(i, 2);
        yb5Var.l(cb5Var.c(eh5Var));
        eh5Var.e(cb5Var, this);
    }

    public /* synthetic */ c65(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public /* synthetic */ c65() {
        this.a = 7;
    }

    public c65(mu5 mu5Var) {
        this.a = 6;
        Charset charset = tv5.a;
        this.b = mu5Var;
        mu5Var.l = this;
    }
}
