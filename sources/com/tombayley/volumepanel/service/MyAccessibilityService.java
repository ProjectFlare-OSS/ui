package com.tombayley.volumepanel.service;

import android.accessibilityservice.AccessibilityService;
import android.animation.LayoutTransition;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.hardware.camera2.CameraManager;
import android.media.AudioManager;
import android.media.AudioManager$AudioPlaybackCallback;
import android.media.ToneGenerator;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.os.Build;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.volumepanel.R;
import defpackage.as4;
import defpackage.b0;
import defpackage.bd2;
import defpackage.bh0;
import defpackage.bm;
import defpackage.bs3;
import defpackage.cd;
import defpackage.cd2;
import defpackage.ce0;
import defpackage.dd2;
import defpackage.di3;
import defpackage.do2;
import defpackage.du;
import defpackage.ee0;
import defpackage.eo2;
import defpackage.fc4;
import defpackage.gv;
import defpackage.gw0;
import defpackage.j14;
import defpackage.k00;
import defpackage.kv;
import defpackage.l00;
import defpackage.l92;
import defpackage.lv2;
import defpackage.m00;
import defpackage.ma;
import defpackage.mj2;
import defpackage.mk5;
import defpackage.mn2;
import defpackage.mr1;
import defpackage.n95;
import defpackage.ni;
import defpackage.nm2;
import defpackage.nm4;
import defpackage.nr1;
import defpackage.o44;
import defpackage.oe;
import defpackage.or1;
import defpackage.pd1;
import defpackage.q7;
import defpackage.qw;
import defpackage.rd1;
import defpackage.rj2;
import defpackage.sq;
import defpackage.t83;
import defpackage.te2;
import defpackage.um1;
import defpackage.ut3;
import defpackage.vn2;
import defpackage.vo2;
import defpackage.wn2;
import defpackage.ww;
import defpackage.wx4;
import defpackage.xg0;
import defpackage.xn2;
import defpackage.xp;
import defpackage.xr2;
import defpackage.zn2;
import defpackage.zp;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class MyAccessibilityService extends AccessibilityService {
    public static boolean A;
    public static MyAccessibilityService z;
    public final kv a = new kv(4);
    public eo2 b;
    public o44 c;
    public o44 d;
    public boolean e;
    public ww f;
    public fc4 g;
    public m00 h;
    public xg0 i;
    public l92 j;
    public String[] k;
    public final du l;
    public boolean m;
    public int n;
    public final boolean o;
    public ni p;
    public final cd2 q;
    public final dd2 r;
    public final or1 s;
    public final CopyOnWriteArrayList t;
    public final CopyOnWriteArrayList u;
    public boolean v;
    public bd2 w;
    public String x;
    public long y;

    public MyAccessibilityService() {
        o44 o44Var = o44.a;
        this.c = o44Var;
        this.d = o44Var;
        this.k = new String[0];
        this.l = new du(0);
        this.o = Build.VERSION.SDK_INT >= 30;
        te2 te2Var = new te2(28, this);
        this.q = new cd2(this);
        this.r = new dd2(this);
        this.s = new or1(te2Var);
        this.t = new CopyOnWriteArrayList();
        this.u = new CopyOnWriteArrayList();
        this.w = new bd2();
        this.x = "";
    }

    public static void e(bd2 bd2Var, Configuration configuration) {
        int i = Resources.getSystem().getDisplayMetrics().widthPixels;
        int i2 = Resources.getSystem().getDisplayMetrics().heightPixels;
        bd2Var.a = i;
        bd2Var.b = i2;
        bd2Var.c = configuration.orientation;
        bd2Var.d = configuration.densityDpi;
        bd2Var.e = configuration.fontScale;
        bd2Var.f = configuration.locale;
    }

    public final o44 a() {
        if (!this.e) {
            return this.c;
        }
        m00 m00Var = this.h;
        boolean z2 = false;
        if (m00Var != null && ((MediaController) m00Var.g) != null) {
            z2 = true;
        }
        fc4 fc4Var = this.g;
        o44 o44VarZ = as4.z(fc4Var != null ? Integer.valueOf(fc4Var.j) : null);
        if (o44VarZ != o44.h && o44VarZ != o44.i) {
            if (z2) {
                return o44.g;
            }
            if (o44VarZ == null) {
                return this.c;
            }
        }
        return o44VarZ;
    }

    public final void b() {
        z = this;
        SharedPreferences sharedPreferences = getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences.getClass();
        if (sharedPreferences.getBoolean("start_on_boot", false)) {
            f();
        }
    }

    public final void c(bd2 bd2Var) {
        boolean z2;
        if (A) {
            boolean z3 = true;
            if (this.w.c != bd2Var.c) {
                this.y = System.currentTimeMillis();
                z2 = true;
            } else {
                z2 = false;
            }
            bd2 bd2Var2 = this.w;
            boolean z4 = (bd2Var2.a == bd2Var.a && bd2Var2.b == bd2Var.b) ? false : true;
            if (bd2Var2.d == bd2Var.d && bd2Var2.e == bd2Var.e && um1.d(bd2Var2.f, bd2Var.f) && (!z4 || z2)) {
                z3 = false;
            }
            this.w = bd2Var;
            if (z3 && A) {
                t83.L(this);
                t83.J(this);
            }
            if (z2) {
                for (xn2 xn2Var : this.u) {
                    int i = this.w.c;
                    eo2 eo2Var = xn2Var.a;
                    eo2Var.g().h();
                    eo2Var.g().e(new qw(12));
                    eo2Var.p();
                    eo2Var.n();
                    vo2 vo2VarC = eo2Var.g().c();
                    vo2VarC.getClass();
                    if (eo2Var.f() == ut3.d || eo2Var.f() == ut3.p) {
                        LayoutTransition layoutTransition = vo2VarC.getLayoutTransition();
                        vo2VarC.setLayoutTransition(null);
                        vo2VarC.post(new ma(26, vo2VarC, layoutTransition));
                    }
                }
            }
        }
    }

    public final void d() {
        int i;
        o44 o44Var = this.d;
        kv kvVar = this.a;
        kvVar.getClass();
        o44Var.getClass();
        if (!kvVar.c || o44Var == o44.e || o44Var == o44.g) {
            return;
        }
        int iOrdinal = o44Var.ordinal();
        if (iOrdinal != 0) {
            i = 2;
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    i = 5;
                } else if (iOrdinal == 3) {
                    i = 4;
                } else if (iOrdinal == 5) {
                    i = 1;
                } else if (iOrdinal == 7) {
                    i = 0;
                } else if (iOrdinal != 8) {
                    FirebaseCrashlytics.getInstance().recordException(nm4.h("This should never happen", "VolumeStyles", ""));
                    i = 3;
                } else {
                    i = 6;
                }
            }
        } else {
            i = 3;
        }
        mk5.T((ce0) kvVar.d, null, new sq(kvVar, i, (ee0) null), 3);
    }

    public final void f() {
        o44 o44Var;
        int integer;
        Locale locale;
        int i = 0;
        SharedPreferences sharedPreferences = getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences.getClass();
        sharedPreferences.edit().putBoolean("should_service_be_running_accessibility", true).apply();
        if (A) {
            return;
        }
        SharedPreferences sharedPreferences2 = getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences2.getClass();
        ee0 ee0Var = null;
        String string = sharedPreferences2.getString("app_language_code", null);
        if (string != null) {
            if (bs3.O(string, '-')) {
                List listE0 = bs3.e0(string, new char[]{'-'});
                locale = new Locale((String) listE0.get(0), (String) listE0.get(1));
            } else {
                locale = new Locale(string);
            }
            Resources resources = getResources();
            Configuration configuration = resources.getConfiguration();
            configuration.setLocale(locale);
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            if (Build.VERSION.SDK_INT > 24) {
                createConfigurationContext(configuration);
                resources.updateConfiguration(configuration, displayMetrics);
            } else {
                resources.updateConfiguration(configuration, displayMetrics);
            }
        }
        A = true;
        SharedPreferences sharedPreferences3 = getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences3.getClass();
        sharedPreferences3.edit().putBoolean("has_ever_started_vs_service", true).apply();
        if (ww.g == null) {
            Context applicationContext = getApplicationContext();
            applicationContext.getClass();
            ww wwVar = new ww();
            wwVar.e = applicationContext;
            try {
                integer = Resources.getSystem().getInteger(Resources.getSystem().getIdentifier("config_screenBrightnessSettingMaximum", "integer", "android"));
            } catch (Resources.NotFoundException e) {
                e.printStackTrace();
                integer = 0;
            }
            if (integer <= 1) {
                integer = 255;
            }
            wwVar.c = integer;
            wwVar.d = (int) (integer / 30.0f);
            wwVar.f = new CopyOnWriteArrayList();
            wwVar.a = true;
            ww.g = wwVar;
            ww.g = wwVar;
        }
        ww wwVar2 = ww.g;
        wwVar2.getClass();
        SharedPreferences sharedPreferences4 = getSharedPreferences(lv2.b(this), 0);
        sharedPreferences4.getClass();
        wwVar2.b = sharedPreferences4.getBoolean(getString(R.string.key_allow_changing_auto_brightness), getResources().getBoolean(R.bool.default_allow_changing_auto_brightness));
        this.f = wwVar2;
        if (fc4.m == null) {
            Context applicationContext2 = getApplicationContext();
            applicationContext2.getClass();
            fc4.m = new fc4(applicationContext2);
        }
        fc4 fc4Var = fc4.m;
        fc4Var.getClass();
        fc4Var.h = true;
        this.g = fc4Var;
        int i2 = Build.VERSION.SDK_INT;
        dd2 dd2Var = this.r;
        if (i2 >= 26) {
            dd2Var.getClass();
            if (!fc4Var.g) {
                fc4Var.g = true;
                AudioManager audioManager = fc4Var.b;
                AudioManager$AudioPlaybackCallback audioManager$AudioPlaybackCallback = fc4Var.k;
                audioManager$AudioPlaybackCallback.getClass();
                audioManager.registerAudioPlaybackCallback(audioManager$AudioPlaybackCallback, null);
            }
            fc4Var.e.add(dd2Var);
        }
        if (m00.i == null) {
            Context applicationContext3 = getApplicationContext();
            applicationContext3.getClass();
            m00.i = new m00(applicationContext3);
        }
        m00 m00Var = m00.i;
        m00Var.getClass();
        this.h = m00Var;
        cd2 cd2Var = this.q;
        cd2Var.getClass();
        ((CopyOnWriteArrayList) m00Var.d).add(cd2Var);
        if (xg0.d == null) {
            Context applicationContext4 = getApplicationContext();
            applicationContext4.getClass();
            xg0.d = new xg0(applicationContext4);
        }
        xg0 xg0Var = xg0.d;
        xg0Var.getClass();
        this.i = xg0Var;
        if (l92.d == null) {
            Context applicationContext5 = getApplicationContext();
            applicationContext5.getClass();
            l92.d = new l92(applicationContext5, 27);
        }
        l92 l92Var = l92.d;
        l92Var.getClass();
        this.j = l92Var;
        Context applicationContext6 = getApplicationContext();
        applicationContext6.getClass();
        if (gv.d == null) {
            gv gvVar = new gv(3);
            gvVar.c = new di3(i);
            gv.d = gvVar;
        }
        gv gvVar2 = gv.d;
        gvVar2.getClass();
        if (!gvVar2.b) {
            gvVar2.b = true;
            BroadcastReceiver broadcastReceiver = (di3) gvVar2.c;
            if (i2 >= 33) {
                applicationContext6.registerReceiver(broadcastReceiver, gv.c(), null, null, 2);
            } else {
                applicationContext6.registerReceiver(broadcastReceiver, gv.c(), null, null);
            }
        }
        if (!this.v) {
            this.v = true;
            SharedPreferences sharedPreferences5 = getSharedPreferences(lv2.b(this), 0);
            sharedPreferences5.getClass();
            Set<String> stringSet = sharedPreferences5.getStringSet("app_blacklist", gw0.a);
            stringSet.getClass();
            this.k = (String[]) stringSet.toArray(new String[0]);
            LinkedList linkedListU = n95.u(this);
            if (linkedListU.isEmpty()) {
                RuntimeException runtimeException = new RuntimeException("No enabled slider types found. This should not happen.");
                Log.e("VolumeStyles", "", runtimeException);
                FirebaseCrashlytics.getInstance().recordException(runtimeException);
                o44Var = o44.a;
            } else {
                o44Var = (o44) linkedListU.get(0);
            }
            o44Var.getClass();
            this.c = o44Var;
            this.d = o44Var;
            if (this.g != null) {
                MyAccessibilityService myAccessibilityService = dd2Var.a;
                if (myAccessibilityService.e) {
                    myAccessibilityService.h();
                }
            }
            long jW = rj2.w(this);
            or1 or1Var = this.s;
            or1Var.c = jW;
            or1Var.d = rj2.v(this);
            SharedPreferences sharedPreferences6 = getSharedPreferences(lv2.b(this), 0);
            sharedPreferences6.getClass();
            or1Var.b = sharedPreferences6.getBoolean(getString(R.string.key_hide_panel_taking_screenshot), getResources().getBoolean(R.bool.default_hide_panel_taking_screenshot));
            SharedPreferences sharedPreferences7 = getSharedPreferences(lv2.b(this), 0);
            sharedPreferences7.getClass();
            this.e = sharedPreferences7.getBoolean(getString(R.string.key_auto_change_main_slider), getResources().getBoolean(R.bool.default_auto_change_main_slider));
            h();
            SharedPreferences sharedPreferences8 = getSharedPreferences(lv2.b(this), 0);
            sharedPreferences8.getClass();
            this.m = sharedPreferences8.getBoolean(getString(R.string.key_change_volume_on_first_click), getResources().getBoolean(R.bool.default_change_volume_on_first_click));
            SharedPreferences sharedPreferences9 = getSharedPreferences(lv2.b(this), 0);
            sharedPreferences9.getClass();
            boolean z2 = sharedPreferences9.getBoolean(getString(R.string.key_sound_on_volume_change), getResources().getBoolean(R.bool.default_sound_on_volume_change));
            kv kvVar = this.a;
            kvVar.c = z2;
            if (!z2) {
                mk5.T((ce0) kvVar.d, null, new b0(kvVar, ee0Var, 8), 3);
            }
            try {
                bd2 bd2Var = this.w;
                Configuration configuration2 = getApplicationContext().getResources().getConfiguration();
                configuration2.getClass();
                e(bd2Var, configuration2);
            } catch (Exception e2) {
                nm4.n("VolumeStyles", "", e2, e2);
            }
            if (eo2.O == null) {
                eo2.O = new eo2(this);
            }
            eo2 eo2Var = eo2.O;
            eo2Var.getClass();
            this.b = eo2Var;
            if (this.o) {
                if (this.p == null) {
                    this.p = new ni(4, this);
                }
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.CONFIGURATION_CHANGED");
                int i3 = Build.VERSION.SDK_INT;
                ni niVar = this.p;
                if (i3 >= 33) {
                    niVar.getClass();
                    registerReceiver(niVar, intentFilter, 2);
                } else {
                    niVar.getClass();
                    registerReceiver(niVar, intentFilter);
                }
            }
        }
        sendBroadcast(new Intent("vs_service_changed").putExtra("extra_boolean", true));
    }

    public final void g() {
        ni niVar;
        fc4 fc4Var;
        Context applicationContext = getApplicationContext();
        eo2 eo2Var = this.b;
        int i = 0;
        if (eo2Var != null) {
            eo2Var.g().destroy();
            mj2 mj2Var = eo2Var.y;
            if (mj2Var != null) {
                mj2Var.b();
            }
            try {
                eo2Var.a.unregisterReceiver(eo2Var.l);
            } catch (IllegalArgumentException unused) {
            }
            fc4 fc4Var2 = eo2Var.f;
            do2 do2Var = eo2Var.E;
            fc4Var2.getClass();
            do2Var.getClass();
            CopyOnWriteArrayList copyOnWriteArrayList = fc4Var2.d;
            copyOnWriteArrayList.remove(do2Var);
            if (copyOnWriteArrayList.size() == 0) {
                fc4Var2.f = false;
                fc4Var2.a.getContentResolver().unregisterContentObserver(fc4Var2.i);
            }
            l92 l92Var = eo2Var.i;
            nm2 nm2Var = eo2Var.H;
            l92Var.getClass();
            nm2Var.getClass();
            ((CopyOnWriteArrayList) l92Var.b).remove(nm2Var);
            oe oeVar = eo2Var.N;
            zn2 zn2Var = eo2Var.I;
            oeVar.getClass();
            zn2Var.getClass();
            ((CopyOnWriteArrayList) oeVar.c).remove(zn2Var);
            ww wwVar = eo2Var.e;
            vn2 vn2Var = eo2Var.C;
            wwVar.getClass();
            vn2Var.getClass();
            ((CopyOnWriteArrayList) wwVar.f).remove(vn2Var);
            m00 m00Var = eo2Var.g;
            wn2 wn2Var = eo2Var.F;
            m00Var.getClass();
            wn2Var.getClass();
            ((CopyOnWriteArrayList) m00Var.c).remove(wn2Var);
            xg0 xg0Var = eo2Var.h;
            mn2 mn2Var = eo2Var.D;
            xg0Var.getClass();
            mn2Var.getClass();
            ((CopyOnWriteArrayList) xg0Var.b).remove(mn2Var);
            eo2Var.v.removeCallbacks(eo2Var.w);
            oe oeVar2 = eo2Var.M;
            oeVar2.getClass();
            oe.h = null;
            ((CopyOnWriteArrayList) oeVar2.c).clear();
            CameraManager cameraManager = (CameraManager) oeVar2.d;
            if (cameraManager == null) {
                um1.w("cameraManager");
                throw null;
            }
            j14 j14Var = (j14) oeVar2.e;
            j14Var.getClass();
            cameraManager.unregisterTorchCallback(j14Var);
            oe oeVar3 = eo2Var.N;
            oeVar3.a = false;
            ((Context) oeVar3.b).getContentResolver().unregisterContentObserver((bh0) oeVar3.e);
            ((CopyOnWriteArrayList) oeVar3.c).clear();
            oe.g = null;
            zp zpVar = eo2Var.j;
            zpVar.getClass();
            zp.i = null;
            zpVar.d.post(new xp(zpVar, i));
            rd1 rd1Var = eo2Var.k;
            rd1Var.a(false);
            MyAccessibilityService myAccessibilityService = z;
            if (myAccessibilityService != null) {
                pd1 pd1Var = rd1Var.k;
                pd1Var.getClass();
                myAccessibilityService.t.remove(pd1Var);
            }
            View view = rd1Var.d;
            if (view != null) {
                view.removeOnLayoutChangeListener(rd1Var.j);
            }
            MyAccessibilityService myAccessibilityService2 = eo2Var.b;
            xn2 xn2Var = eo2Var.L;
            myAccessibilityService2.getClass();
            xn2Var.getClass();
            myAccessibilityService2.u.remove(xn2Var);
            eo2.O = null;
        }
        if (Build.VERSION.SDK_INT >= 26 && (fc4Var = this.g) != null) {
            dd2 dd2Var = this.r;
            dd2Var.getClass();
            CopyOnWriteArrayList copyOnWriteArrayList2 = fc4Var.e;
            copyOnWriteArrayList2.remove(dd2Var);
            if (copyOnWriteArrayList2.size() == 0) {
                fc4Var.g = false;
                AudioManager audioManager = fc4Var.b;
                AudioManager$AudioPlaybackCallback audioManager$AudioPlaybackCallback = fc4Var.k;
                audioManager$AudioPlaybackCallback.getClass();
                audioManager.unregisterAudioPlaybackCallback(audioManager$AudioPlaybackCallback);
            }
        }
        m00 m00Var2 = this.h;
        if (m00Var2 != null) {
            cd2 cd2Var = this.q;
            cd2Var.getClass();
            ((CopyOnWriteArrayList) m00Var2.d).remove(cd2Var);
        }
        try {
            if (this.o && (niVar = this.p) != null) {
                unregisterReceiver(niVar);
            }
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        ww wwVar2 = this.f;
        if (wwVar2 != null) {
            ((CopyOnWriteArrayList) wwVar2.f).clear();
            ww.g = null;
        }
        fc4 fc4Var3 = this.g;
        if (fc4Var3 != null) {
            if (fc4Var3.h) {
                fc4.m = null;
            }
            fc4Var3.f = false;
            fc4Var3.a.getContentResolver().unregisterContentObserver(fc4Var3.i);
            if (Build.VERSION.SDK_INT >= 26) {
                fc4Var3.g = false;
                AudioManager audioManager2 = fc4Var3.b;
                AudioManager$AudioPlaybackCallback audioManager$AudioPlaybackCallback2 = fc4Var3.k;
                audioManager$AudioPlaybackCallback2.getClass();
                audioManager2.unregisterAudioPlaybackCallback(audioManager$AudioPlaybackCallback2);
            }
        }
        m00 m00Var3 = this.h;
        if (m00Var3 != null) {
            HashMap map = (HashMap) m00Var3.f;
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                l00 l00Var = (l00) ((Map.Entry) it.next()).getValue();
                MediaController mediaController = l00Var.a;
                if (mediaController != null) {
                    mediaController.unregisterCallback(l00Var);
                }
            }
            map.clear();
            m00Var3.a = false;
            ((MediaSessionManager) m00Var3.e).removeOnActiveSessionsChangedListener((k00) m00Var3.h);
            ((CopyOnWriteArrayList) m00Var3.c).clear();
            ((CopyOnWriteArrayList) m00Var3.d).clear();
            m00.i = null;
        }
        xg0 xg0Var2 = this.i;
        if (xg0Var2 != null) {
            ((CopyOnWriteArrayList) xg0Var2.b).clear();
            xg0.d = null;
        }
        l92 l92Var2 = this.j;
        if (l92Var2 != null) {
            ((CopyOnWriteArrayList) l92Var2.b).clear();
            l92.d = null;
        }
        xg0 xg0Var3 = xg0.d;
        if (xg0Var3 != null) {
            ((CopyOnWriteArrayList) xg0Var3.b).clear();
            xg0.d = null;
        }
        q7 q7Var = q7.g;
        if (q7Var != null) {
            q7Var.m();
        }
        if (applicationContext != null) {
            if (gv.d == null) {
                gv gvVar = new gv(3);
                gvVar.c = new di3(i);
                gv.d = gvVar;
            }
            gv gvVar2 = gv.d;
            gvVar2.getClass();
            gvVar2.b = false;
            try {
                applicationContext.unregisterReceiver((di3) gvVar2.c);
            } catch (IllegalArgumentException e2) {
                e2.printStackTrace();
            }
        }
        or1 or1Var = this.s;
        or1Var.h = false;
        or1Var.i.removeCallbacks(or1Var.j);
        or1Var.k.removeCallbacks(or1Var.l);
        or1Var.e = false;
        or1Var.f = nr1.c;
        this.v = false;
        A = false;
        this.t.clear();
        this.u.clear();
        sendBroadcast(new Intent("vs_service_changed").putExtra("extra_boolean", false));
    }

    public final void h() {
        o44 o44VarA = a();
        if (o44VarA == null) {
            o44VarA = this.c;
        }
        this.d = o44VarA;
    }

    @Override // android.accessibilityservice.AccessibilityService
    public final void onAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        CharSequence packageName;
        String string;
        CharSequence className;
        accessibilityEvent.getClass();
        if (A && accessibilityEvent.getEventType() == 32 && (packageName = accessibilityEvent.getPackageName()) != null && (string = packageName.toString()) != null) {
            if ((System.currentTimeMillis() - this.y >= 1000 || !bs3.N(string, "com.android.systemui", false)) && (className = accessibilityEvent.getClassName()) != null) {
                try {
                    getPackageManager().getActivityInfo(new ComponentName(string, String.valueOf(accessibilityEvent.getClassName())), UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                    du duVar = this.l;
                    duVar.getClass();
                    duVar.a = ((List) duVar.c).contains(string);
                    String string2 = className.toString();
                    string2.getClass();
                    if (bs3.N(string2, "camera", true)) {
                        duVar.b = true;
                    } else {
                        duVar.b = ((List) duVar.d).contains(string2);
                    }
                    this.x = string;
                    Iterator it = this.t.iterator();
                    while (it.hasNext()) {
                        ((pd1) it.next()).a(string, bm.U(string, this.k));
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
        }
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        if (Build.VERSION.SDK_INT >= 30) {
            return;
        }
        bd2 bd2Var = new bd2();
        e(bd2Var, configuration);
        c(bd2Var);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        g();
        z = null;
        kv kvVar = this.a;
        wx4.r((ce0) kvVar.d, null);
        ToneGenerator toneGenerator = (ToneGenerator) kvVar.e;
        if (toneGenerator != null) {
            toneGenerator.release();
        }
        kvVar.e = null;
        kvVar.b = -1;
    }

    @Override // android.accessibilityservice.AccessibilityService
    public final void onInterrupt() {
    }

    @Override // android.accessibilityservice.AccessibilityService
    public final boolean onKeyEvent(KeyEvent keyEvent) throws Exception {
        fc4 fc4Var;
        keyEvent.getClass();
        int i = 0;
        if (A) {
            if (!bm.U(this.x, this.k)) {
                du duVar = this.l;
                if (!duVar.a && !duVar.b) {
                    eo2 eo2Var = eo2.O;
                    boolean z2 = eo2Var != null && eo2Var.g().b();
                    if (this.e && !z2 && (fc4Var = this.g) != null) {
                        AudioManager audioManager = fc4Var.b;
                        int mode = audioManager.getMode();
                        if (mode == 1) {
                            fc4Var.a(2);
                        } else if (mode == 2 || mode == 3) {
                            fc4Var.a(audioManager.isBluetoothScoOn() ? 6 : 0);
                        } else if (audioManager.isMusicActive()) {
                            fc4Var.a(3);
                        } else {
                            fc4Var.a(-1);
                        }
                    }
                    or1 or1Var = this.s;
                    te2 te2Var = or1Var.a;
                    Handler handler = or1Var.k;
                    cd cdVar = or1Var.l;
                    MyAccessibilityService myAccessibilityService = (MyAccessibilityService) te2Var.b;
                    int keyCode = keyEvent.getKeyCode();
                    nr1 nr1Var = nr1.c;
                    if (keyCode == 24) {
                        int action = keyEvent.getAction();
                        if (action == 0) {
                            or1Var.g = keyEvent.getDownTime();
                            nr1 nr1Var2 = nr1.a;
                            te2Var.w(nr1Var2);
                            or1Var.f = nr1Var2;
                            or1Var.e = true;
                            cdVar.run();
                            return true;
                        }
                        if (action == 1) {
                            or1Var.g = 0L;
                            eo2 eo2Var2 = myAccessibilityService.b;
                            eo2Var2.getClass();
                            eo2Var2.h();
                            handler.removeCallbacks(cdVar);
                            or1Var.e = false;
                            or1Var.f = nr1Var;
                            return true;
                        }
                    } else if (keyCode == 25) {
                        int action2 = keyEvent.getAction();
                        if (action2 == 0) {
                            or1Var.g = keyEvent.getDownTime();
                            eo2 eo2Var3 = eo2.O;
                            eo2Var3.getClass();
                            if (eo2Var3.g().b()) {
                                nr1 nr1Var3 = nr1.b;
                                te2Var.w(nr1Var3);
                                or1Var.f = nr1Var3;
                                or1Var.e = true;
                                cdVar.run();
                                return true;
                            }
                            or1Var.e = true;
                            or1Var.h = true;
                            if (!or1Var.b) {
                                or1Var.i.postDelayed(or1Var.j, 300L);
                                return true;
                            }
                        } else if (action2 == 1) {
                            if (or1Var.h) {
                                mr1 mr1Var = new mr1(or1Var, i);
                                if (!or1Var.b || keyEvent.getDownTime() >= keyEvent.getEventTime() - 500) {
                                    mr1Var.run();
                                } else {
                                    new Handler().postDelayed(mr1Var, 300L);
                                }
                            }
                            or1Var.g = 0L;
                            eo2 eo2Var4 = myAccessibilityService.b;
                            eo2Var4.getClass();
                            eo2Var4.h();
                            handler.removeCallbacks(cdVar);
                            or1Var.e = false;
                            or1Var.f = nr1Var;
                            return true;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        b();
    }

    @Override // android.accessibilityservice.AccessibilityService
    public final void onServiceConnected() {
        b();
        xr2 xr2Var = um1.d;
        boolean z2 = xr2Var.a;
        Intent[] intentArr = xr2Var.c;
        if (z2 && System.currentTimeMillis() - xr2Var.b < 20000) {
            intentArr.getClass();
            int length = intentArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                Intent intent = intentArr[i];
                int i3 = i2 + 1;
                if (i2 == 0) {
                    intent.addFlags(32768);
                }
                intent.addFlags(268435456);
                i++;
                i2 = i3;
            }
            startActivities(intentArr);
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        b();
        return 1;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        g();
        z = null;
        kv kvVar = this.a;
        wx4.r((ce0) kvVar.d, null);
        ToneGenerator toneGenerator = (ToneGenerator) kvVar.e;
        if (toneGenerator != null) {
            toneGenerator.release();
        }
        kvVar.e = null;
        kvVar.b = -1;
        return super.onUnbind(intent);
    }
}
