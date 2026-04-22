package defpackage;

import ads_mobile_sdk.e0;
import ads_mobile_sdk.f0;
import ads_mobile_sdk.g0;
import ads_mobile_sdk.h0;
import ads_mobile_sdk.i0;
import ads_mobile_sdk.j0;
import ads_mobile_sdk.k0;
import ads_mobile_sdk.l0;
import ads_mobile_sdk.q33;
import ads_mobile_sdk.yg0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uq4 extends yg0 implements fs4 {
    @Override // defpackage.fs4
    public final void a() {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            kf0 kf0Var = this.a;
            k0 k0Var = new k0("onStop", str, value, null);
            kf0Var.getClass();
            mk5.T(kf0Var, zv0.a, new q33(k0Var, null), 2);
        }
    }

    @Override // defpackage.fs4
    public final void b() {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            kf0 kf0Var = this.a;
            j0 j0Var = new j0("onStart", str, value, null);
            kf0Var.getClass();
            mk5.T(kf0Var, zv0.a, new q33(j0Var, null), 2);
        }
    }

    @Override // defpackage.fs4
    public final void c() {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            kf0 kf0Var = this.a;
            l0 l0Var = new l0("onUserLeaveHint", str, value, null);
            kf0Var.getClass();
            mk5.T(kf0Var, zv0.a, new q33(l0Var, null), 2);
        }
    }

    @Override // defpackage.fs4
    public final void d() {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            kf0 kf0Var = this.a;
            h0 h0Var = new h0("onRestart", str, value, null);
            kf0Var.getClass();
            mk5.T(kf0Var, zv0.a, new q33(h0Var, null), 2);
        }
    }

    @Override // defpackage.fs4
    public final void e() {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            kf0 kf0Var = this.a;
            e0 e0Var = new e0("onCreate", str, value, null);
            kf0Var.getClass();
            mk5.T(kf0Var, zv0.a, new q33(e0Var, null), 2);
        }
    }

    @Override // defpackage.fs4
    public final void onDestroy() {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            kf0 kf0Var = this.a;
            f0 f0Var = new f0("onDestroy", str, value, null);
            kf0Var.getClass();
            mk5.T(kf0Var, zv0.a, new q33(f0Var, null), 2);
        }
    }

    @Override // defpackage.fs4
    public final void onPause() {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            kf0 kf0Var = this.a;
            g0 g0Var = new g0("onPause", str, value, null);
            kf0Var.getClass();
            mk5.T(kf0Var, zv0.a, new q33(g0Var, null), 2);
        }
    }

    @Override // defpackage.fs4
    public final void onResume() {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            kf0 kf0Var = this.a;
            i0 i0Var = new i0("onResume", str, value, null);
            kf0Var.getClass();
            mk5.T(kf0Var, zv0.a, new q33(i0Var, null), 2);
        }
    }
}
