package defpackage;

import ads_mobile_sdk.ib;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.TransparentActivity;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class eo2 {
    public static eo2 O;
    public final gj2 A;
    public final bo2 B;
    public final vn2 C;
    public final mn2 D;
    public final do2 E;
    public final wn2 F;
    public final vm2 G;
    public final nm2 H;
    public final zn2 I;
    public final yn2 J;
    public final yn2 K;
    public final xn2 L;
    public final oe M;
    public final oe N;
    public final MyAccessibilityService a;
    public final MyAccessibilityService b;
    public final WindowManager c;
    public final KeyguardManager d;
    public final ww e;
    public final fc4 f;
    public final m00 g;
    public final xg0 h;
    public final l92 i;
    public final zp j;
    public final rd1 k;
    public final ni l;
    public ut3 m;
    public bi1 n;
    public float o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final int s;
    public boolean t;
    public boolean u;
    public final Handler v;
    public final pn2 w;
    public long x;
    public mj2 y;
    public boolean z;

    public eo2(MyAccessibilityService myAccessibilityService) {
        xn2 xn2Var;
        rd1 rd1Var;
        int i;
        this.a = myAccessibilityService;
        MyAccessibilityService myAccessibilityService2 = MyAccessibilityService.z;
        myAccessibilityService2.getClass();
        this.b = myAccessibilityService2;
        Object systemService = myAccessibilityService.getSystemService("window");
        systemService.getClass();
        WindowManager windowManager = (WindowManager) systemService;
        this.c = windowManager;
        Object systemService2 = myAccessibilityService.getSystemService("keyguard");
        systemService2.getClass();
        this.d = (KeyguardManager) systemService2;
        ww wwVar = ww.g;
        wwVar.getClass();
        this.e = wwVar;
        fc4 fc4Var = fc4.m;
        fc4Var.getClass();
        this.f = fc4Var;
        m00 m00Var = m00.i;
        m00Var.getClass();
        this.g = m00Var;
        xg0 xg0Var = xg0.d;
        xg0Var.getClass();
        this.h = xg0Var;
        l92 l92Var = l92.d;
        l92Var.getClass();
        this.i = l92Var;
        zp zpVar = new zp(myAccessibilityService);
        this.j = zpVar;
        rd1 rd1Var2 = new rd1(myAccessibilityService, windowManager);
        this.k = rd1Var2;
        ni niVar = new ni(6, this);
        this.l = niVar;
        this.o = a74.p(myAccessibilityService);
        SharedPreferences sharedPreferences = myAccessibilityService.getSharedPreferences(lv2.b(myAccessibilityService), 0);
        sharedPreferences.getClass();
        this.p = sharedPreferences.getBoolean(myAccessibilityService.getString(R.string.key_panel_auto_dark_mode), myAccessibilityService.getResources().getBoolean(R.bool.default_panel_auto_dark_mode));
        this.q = (myAccessibilityService.getResources().getConfiguration().uiMode & 48) == 32;
        SharedPreferences sharedPreferences2 = myAccessibilityService.getSharedPreferences(lv2.b(myAccessibilityService), 0);
        sharedPreferences2.getClass();
        this.r = sharedPreferences2.getBoolean(myAccessibilityService.getString(R.string.key_show_panel_as_expanded), myAccessibilityService.getResources().getBoolean(R.bool.default_show_panel_as_expanded));
        int color = myAccessibilityService.getColor(R.color.background_dim_color);
        this.s = color;
        SharedPreferences sharedPreferences3 = myAccessibilityService.getSharedPreferences(lv2.b(myAccessibilityService), 0);
        sharedPreferences3.getClass();
        this.t = sharedPreferences3.getBoolean(myAccessibilityService.getString(R.string.key_dim_background), myAccessibilityService.getResources().getBoolean(R.bool.default_dim_background));
        this.v = new Handler();
        this.w = new pn2(this, 2);
        this.x = a74.o(myAccessibilityService);
        this.z = true;
        this.A = new gj2(this);
        this.B = new bo2(this);
        vn2 vn2Var = new vn2(this);
        this.C = vn2Var;
        mn2 mn2Var = new mn2(1, this);
        this.D = mn2Var;
        do2 do2Var = new do2(this);
        this.E = do2Var;
        wn2 wn2Var = new wn2(this);
        this.F = wn2Var;
        this.G = new vm2(1, this);
        nm2 nm2Var = new nm2(4, this);
        this.H = nm2Var;
        zn2 zn2Var = new zn2(this);
        this.I = zn2Var;
        this.J = new yn2(this);
        this.K = new yn2(this);
        xn2 xn2Var2 = new xn2(this);
        this.L = xn2Var2;
        if (oe.h == null) {
            xn2Var = xn2Var2;
            i = color;
            Context applicationContext = myAccessibilityService.getApplicationContext();
            applicationContext.getClass();
            rd1Var = rd1Var2;
            oe.h = new oe(applicationContext, 7);
        } else {
            xn2Var = xn2Var2;
            rd1Var = rd1Var2;
            i = color;
        }
        oe oeVar = oe.h;
        oeVar.getClass();
        this.M = oeVar;
        if (oe.g == null) {
            Context applicationContext2 = myAccessibilityService.getApplicationContext();
            applicationContext2.getClass();
            oe.g = new oe(applicationContext2, 4);
        }
        oe oeVar2 = oe.g;
        oeVar2.getClass();
        this.N = oeVar2;
        if (!fc4Var.f) {
            fc4Var.f = true;
            fc4Var.a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, fc4Var.i);
        }
        fc4Var.d.add(do2Var);
        l92Var.h(nm2Var, false);
        ((CopyOnWriteArrayList) oeVar2.c).add(zn2Var);
        ((CopyOnWriteArrayList) wwVar.f).add(vn2Var);
        ((CopyOnWriteArrayList) m00Var.c).add(wn2Var);
        ((CopyOnWriteArrayList) xg0Var.b).add(mn2Var);
        this.z = true;
        j(nl1.y(myAccessibilityService));
        o();
        n();
        p();
        SharedPreferences sharedPreferences4 = myAccessibilityService.getSharedPreferences(lv2.b(myAccessibilityService), 0);
        sharedPreferences4.getClass();
        rd1 rd1Var3 = rd1Var;
        rd1Var3.g(sharedPreferences4.getInt("handle_top_bottom_width", 8));
        if (this.t) {
            zpVar.h = i;
        } else {
            zpVar.h = 0;
        }
        myAccessibilityService2.u.add(xn2Var);
        SharedPreferences sharedPreferences5 = myAccessibilityService.getSharedPreferences(lv2.b(myAccessibilityService), 0);
        sharedPreferences5.getClass();
        rd1Var3.a(sharedPreferences5.getBoolean(myAccessibilityService.getString(R.string.key_swipe_to_open), myAccessibilityService.getResources().getBoolean(R.bool.default_swipe_to_open)));
        IntentFilter intentFilter = new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        if (Build.VERSION.SDK_INT >= 33) {
            myAccessibilityService.registerReceiver(niVar, intentFilter, 2);
        } else {
            myAccessibilityService.registerReceiver(niVar, intentFilter);
        }
    }

    public static final void a(eo2 eo2Var, int i) {
        try {
            fc4 fc4Var = eo2Var.f;
            AudioManager audioManager = fc4Var.b;
            if (i == 4 || i == 0 || i == 6) {
                int i2 = i == 0 ? 1 : 0;
                int iC = fc4Var.d(i, true) > i2 ? i2 : fc4Var.c(i) / 2;
                if (iC != 0) {
                    i2 = iC;
                }
                audioManager.setStreamVolume(i, i2, 0);
            } else {
                audioManager.adjustStreamVolume(i, ib.T0, 0);
            }
            fc4Var.b(i, fc4Var.d(i, true));
        } catch (SecurityException unused) {
            eo2Var.e(null);
            int i3 = TransparentActivity.A;
            nl1.N(eo2Var.a);
        }
    }

    public final void b(vo2 vo2Var, FrameLayout frameLayout) {
        vo2Var.c();
        try {
            vk5.d(frameLayout, vo2Var.getWindowParams(), this.c);
        } catch (WindowManager.BadTokenException e) {
            Log.e("VolumeStyles", "", e);
            FirebaseCrashlytics.getInstance().recordException(e);
        } catch (IllegalStateException e2) {
            Log.e("VolumeStyles", "", e2);
            FirebaseCrashlytics.getInstance().recordException(e2);
        } catch (RuntimeException e3) {
            Log.e("VolumeStyles", "", e3);
            FirebaseCrashlytics.getInstance().recordException(e3);
        }
    }

    public final void c(tn2 tn2Var, ma maVar) throws Exception {
        tn2 tn2Var2;
        if (g().n() == tn2Var) {
            return;
        }
        System.currentTimeMillis();
        Objects.toString(tn2Var);
        int iOrdinal = tn2Var.ordinal();
        if (iOrdinal == 0) {
            tn2Var2 = tn2.d;
        } else {
            if (iOrdinal != 1) {
                throw new Exception("Unexpected state");
            }
            tn2Var2 = tn2.c;
        }
        g().f(tn2Var2);
        vo2 vo2VarC = g().c();
        vo2VarC.getClass();
        FrameLayout frameLayoutM = g().m();
        frameLayoutM.getClass();
        int iOrdinal2 = vo2VarC.getPanelPosition().ordinal();
        tn2 tn2Var3 = tn2.b;
        if (iOrdinal2 == 0 || iOrdinal2 == 1) {
            if (tn2Var == tn2Var3) {
                b(vo2VarC, frameLayoutM);
            }
        } else if (iOrdinal2 == 2 || iOrdinal2 == 3) {
            if (tn2Var == tn2Var3) {
                b(vo2VarC, frameLayoutM);
                ViewGroup.LayoutParams layoutParams = frameLayoutM.getLayoutParams();
                layoutParams.getClass();
                WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
                layoutParams2.y = 0;
                vk5.E(frameLayoutM, layoutParams2, this.c);
            }
        } else if (iOrdinal2 != 4) {
            ki4.a();
            return;
        } else if (tn2Var == tn2Var3) {
            b(vo2VarC, frameLayoutM);
        }
        vo2VarC.f(frameLayoutM, tn2Var, new on2(tn2Var, vo2VarC, this, frameLayoutM, maVar));
    }

    public final int d() {
        vo2 vo2VarC = g().c();
        vo2VarC.getClass();
        vo2VarC.measure(0, 0);
        int measuredHeight = vo2VarC.getMeasuredHeight();
        MyAccessibilityService myAccessibilityService = this.b;
        int i = myAccessibilityService.w.b;
        int iU = d55.u(this.a);
        if (myAccessibilityService.w.c == 2) {
            return Math.max((int) (((i - iU) - measuredHeight) / 2.0f), iU);
        }
        int i2 = (int) ((this.o / 100.0f) * i);
        return i2 < iU ? iU : i2 + measuredHeight > i ? i - measuredHeight : i2;
    }

    public final void e(pn2 pn2Var) {
        if (g().n() == tn2.d) {
            return;
        }
        this.b.h();
        vo2 vo2VarC = g().c();
        vo2VarC.getClass();
        this.v.removeCallbacks(this.w);
        this.u = false;
        c(tn2.a, new ma(25, vo2VarC, pn2Var));
        int i = 1;
        pn2 pn2Var2 = new pn2(this, i);
        zp zpVar = this.j;
        zpVar.d.post(new la(zpVar, 0, i, pn2Var2));
    }

    public final ut3 f() {
        ut3 ut3Var = this.m;
        if (ut3Var != null) {
            return ut3Var;
        }
        um1.w("mainStyle");
        throw null;
    }

    public final bi1 g() {
        bi1 bi1Var = this.n;
        if (bi1Var != null) {
            return bi1Var;
        }
        um1.w("panelControl");
        throw null;
    }

    public final void h() {
        Handler handler = this.v;
        pn2 pn2Var = this.w;
        handler.removeCallbacks(pn2Var);
        handler.postDelayed(pn2Var, this.x);
        this.u = true;
    }

    public final void i() throws Exception {
        boolean z;
        if (this.d.isKeyguardLocked()) {
            return;
        }
        mj2 mj2Var = this.y;
        int i = 0;
        if (mj2Var != null) {
            mj2Var.a(false);
        }
        fc4 fc4Var = this.f;
        fc4Var.getClass();
        nm0 nm0Var = pp0.a;
        ce0 ce0VarE = wx4.e(am0.c);
        ee0 ee0Var = null;
        int i2 = 7;
        b0 b0Var = new b0(fc4Var, ee0Var, i2);
        int i3 = 3;
        mk5.T(ce0VarE, null, b0Var, 3);
        h();
        int i4 = 1;
        if (this.p) {
            boolean z2 = (this.a.getResources().getConfiguration().uiMode & 48) == 32;
            if (this.q != z2) {
                this.q = z2;
                g().e(new qw(8));
            }
        }
        if (g().b()) {
            return;
        }
        zp zpVar = this.j;
        zpVar.d.post(new xp(zpVar, i3));
        if (this.t) {
            zpVar.d.post(new la(zpVar, this.s, i4, ee0Var));
        }
        vo2 vo2VarC = g().c();
        vo2VarC.getClass();
        MyAccessibilityService myAccessibilityService = this.b;
        if (myAccessibilityService.e) {
            o44 o44VarA = myAccessibilityService.a();
            if (!l50.L(vo2VarC.getTypes(), o44VarA) || o44VarA != vo2VarC.getTypes().get(0)) {
                if (o44VarA != null) {
                    LinkedList linkedList = new LinkedList();
                    linkedList.add(o44VarA);
                    vo2 vo2VarC2 = g().c();
                    vo2VarC2.getClass();
                    for (o44 o44Var : vo2VarC2.getOriginalTypes()) {
                        if (o44Var != o44VarA) {
                            linkedList.add(o44Var);
                        }
                    }
                    g().e(new hj0(linkedList, i4));
                } else {
                    List<o44> types = vo2VarC.getTypes();
                    List<o44> originalTypes = vo2VarC.getOriginalTypes();
                    types.getClass();
                    originalTypes.getClass();
                    if (types.size() != originalTypes.size()) {
                        z = false;
                    } else {
                        int i5 = 0;
                        z = true;
                        for (Object obj : types) {
                            int i6 = i5 + 1;
                            if (i5 < 0) {
                                ei4.A();
                                throw null;
                            }
                            if (!um1.d(obj, originalTypes.get(i5))) {
                                z = false;
                            }
                            i5 = i6;
                        }
                    }
                    if (!z) {
                        g().e(new qw(i2));
                    }
                }
            }
        } else {
            g().e(new qw(11));
        }
        vo2 vo2VarC3 = g().c();
        vo2VarC3.getClass();
        vo2VarC3.s(this.r, false);
        vo2 vo2VarC4 = g().c();
        vo2VarC4.getClass();
        vo2VarC4.m(true);
        q();
        c(tn2.b, null);
        if (this.z) {
            this.z = false;
            g().e(new qn2(this, i));
        }
    }

    public final void j(ut3 ut3Var) {
        ut3Var.getClass();
        if (this.n != null) {
            g().destroy();
        }
        this.m = ut3Var;
        ut3 ut3Var2 = xt3.a;
        int i = wt3.a[f().ordinal()];
        MyAccessibilityService myAccessibilityService = this.a;
        this.n = i == 1 ? new zo2(myAccessibilityService, this) : new xo2(myAccessibilityService, this);
        g().i(this.J);
        g().d(f());
    }

    public final void k(int i) {
        FrameLayout frameLayoutM = g().m();
        frameLayoutM.getClass();
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) frameLayoutM.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        layoutParams.height = i;
        vk5.E(frameLayoutM, layoutParams, this.c);
    }

    public final void l(int i) {
        FrameLayout frameLayoutM = g().m();
        frameLayoutM.getClass();
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) frameLayoutM.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        layoutParams.width = i;
        vk5.E(frameLayoutM, layoutParams, this.c);
    }

    public final void m() {
        LinkedList linkedList = new LinkedList();
        nm0 nm0Var = pp0.a;
        mk5.T(cb1.a, v22.a, new c0(this, linkedList, null, 12), 2);
    }

    public final void n() {
        vo2 vo2VarC = g().c();
        vo2VarC.getClass();
        int iOrdinal = vo2VarC.getPanelPosType().ordinal();
        rd1 rd1Var = this.k;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                vo2VarC.measure(0, 0);
                rd1Var.b(vo2VarC.getMeasuredHeight());
                return;
            } else if (iOrdinal != 3) {
                return;
            }
        }
        MyAccessibilityService myAccessibilityService = this.a;
        SharedPreferences sharedPreferences = myAccessibilityService.getSharedPreferences(lv2.b(myAccessibilityService), 0);
        sharedPreferences.getClass();
        rd1Var.e(sharedPreferences.getInt("handle_top_bottom_length", 30));
    }

    public final void o() {
        vo2 vo2VarC = g().c();
        vo2VarC.getClass();
        int iOrdinal = vo2VarC.getPanelPosition().ordinal();
        od1 od1Var = od1.a;
        rd1 rd1Var = this.k;
        if (iOrdinal == 0) {
            rd1Var.c(od1Var);
            return;
        }
        od1 od1Var2 = od1.b;
        if (iOrdinal == 1) {
            rd1Var.c(od1Var2);
            return;
        }
        if (iOrdinal != 2 && iOrdinal != 3 && iOrdinal != 4) {
            ki4.a();
            return;
        }
        MyAccessibilityService myAccessibilityService = this.a;
        SharedPreferences sharedPreferences = myAccessibilityService.getSharedPreferences(lv2.b(myAccessibilityService), 0);
        sharedPreferences.getClass();
        String string = sharedPreferences.getString("handle_top_bottom_pos", "handle_top_bottom_pos_right");
        if (!um1.d(string, "handle_top_bottom_pos_left") && um1.d(string, "handle_top_bottom_pos_right")) {
            od1Var = od1Var2;
        }
        rd1Var.c(od1Var);
    }

    public final void p() {
        vo2 vo2VarC = g().c();
        vo2VarC.getClass();
        int iOrdinal = vo2VarC.getPanelPosType().ordinal();
        rd1 rd1Var = this.k;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                rd1Var.d(d());
                return;
            } else if (iOrdinal != 3) {
                return;
            }
        }
        MyAccessibilityService myAccessibilityService = this.a;
        SharedPreferences sharedPreferences = myAccessibilityService.getSharedPreferences(lv2.b(myAccessibilityService), 0);
        sharedPreferences.getClass();
        rd1Var.f(sharedPreferences.getInt("handle_top_bottom_vert_pos", 50));
    }

    public final void q() {
        g().e(new qw(9));
        ww wwVar = this.e;
        this.C.a.g().e(new un2(wwVar.b(), wwVar.c, 0));
        m00 m00Var = this.g;
        this.F.a.g().e(new un2(m00Var.n(), m00Var.o(), 1));
        Iterator it = ei4.s(3, 2, 5, 4, 1, 0, 6).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            fc4 fc4Var = this.f;
            ec4 ec4Var = (ec4) fc4Var.c.get(Integer.valueOf(iIntValue));
            int i = ec4Var != null ? ec4Var.a : 0;
            int iC = fc4Var.c(iIntValue);
            eo2 eo2Var = this.E.a;
            o44 o44VarZ = as4.z(Integer.valueOf(iIntValue));
            if (o44VarZ != null) {
                eo2Var.g().e(new co2(i, iC, o44VarZ, iIntValue, eo2Var));
            }
        }
        g().e(new qw(10));
    }
}
