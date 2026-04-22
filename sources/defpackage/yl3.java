package defpackage;

import ads_mobile_sdk.b80;
import ads_mobile_sdk.fp0;
import ads_mobile_sdk.h61;
import ads_mobile_sdk.ia0;
import ads_mobile_sdk.ip0;
import ads_mobile_sdk.mp0;
import ads_mobile_sdk.op0;
import ads_mobile_sdk.rh2;
import ads_mobile_sdk.t71;
import ads_mobile_sdk.vl1;
import ads_mobile_sdk.zo0;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.volumepanel.VolumeApp;
import com.tombayley.volumepanel.app.ui.modules.preferences.SingleAdPreference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yl3 implements yv1 {
    public final LinkedList a;
    public boolean b;
    public volatile boolean c;
    public volatile Context d;
    public boolean e;
    public final Handler f;
    public final f62 g;
    public jo2 h;
    public final /* synthetic */ int i;
    public final ce0 j;
    public final int k;
    public final String l;
    public Object m;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public yl3(int i) {
        this((byte) 0);
        this.i = i;
        switch (i) {
            case 2:
                this((byte) 0);
                nm0 nm0Var = pp0.a;
                this.j = wx4.e(v22.a.plus(rj2.a()));
                this.k = 2;
                this.l = "ca-app-pub-3982333830511491/1279323582";
                break;
            default:
                nm0 nm0Var2 = pp0.a;
                this.j = wx4.e(v22.a.plus(rj2.a()));
                this.k = 5;
                this.l = "ca-app-pub-3982333830511491/8401306104";
                break;
        }
    }

    public final void a(tq tqVar) {
        tqVar.a.a(this);
        this.d = tqVar.getApplicationContext();
        Application application = tqVar.getApplication();
        application.getClass();
        q70 q70Var = VolumeApp.b;
        this.h = ei4.n((VolumeApp) application).d;
    }

    @Override // defpackage.yv1
    public final void d(bw1 bw1Var, rv1 rv1Var) {
        switch (qd2.a[rv1Var.ordinal()]) {
            case 1:
            case 2:
            case 5:
            case 7:
                break;
            case 3:
                if (!this.b) {
                    this.b = true;
                    if (this.c) {
                        this.f.removeCallbacksAndMessages(null);
                        this.f.postDelayed(this.g, 60000L);
                        break;
                    }
                }
                break;
            case 4:
                this.b = false;
                this.f.removeCallbacksAndMessages(null);
                break;
            case 6:
                switch (this.i) {
                    case 0:
                        this.m = null;
                        break;
                    case 1:
                        this.m = null;
                        break;
                    default:
                        this.m = null;
                        break;
                }
                break;
            default:
                ki4.a();
                break;
        }
    }

    public final void f() {
        ee0 ee0Var = null;
        switch (this.i) {
            case 0:
                v33 v33Var = new v33();
                synchronized (this.a) {
                    try {
                        v33Var.a = !this.a.isEmpty() ? (pd2) this.a.get(0) : null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                mk5.T(this.j, null, new fl(this, v33Var, ee0Var, 13), 3);
                g();
                return;
            case 1:
                v33 v33Var2 = new v33();
                synchronized (this.a) {
                    v33Var2.a = new ArrayList(this.a);
                }
                mk5.T(this.j, null, new fl(v33Var2, this, ee0Var, 14), 3);
                g();
                return;
            default:
                v33 v33Var3 = new v33();
                synchronized (this.a) {
                    v33Var3.a = new ArrayList(this.a);
                }
                mk5.T(this.j, null, new fl(v33Var3, this, ee0Var, 15), 3);
                g();
                return;
        }
    }

    public final void g() {
        ArrayList arrayList;
        this.f.removeCallbacksAndMessages(null);
        this.d = null;
        int i = 0;
        this.c = false;
        synchronized (this.a) {
            arrayList = new ArrayList(this.a);
            this.a.clear();
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pd2) obj).a.destroy();
        }
    }

    public final String h() {
        switch (this.i) {
        }
        return this.l;
    }

    public final int i() {
        switch (this.i) {
        }
        return this.k;
    }

    public final void j(tq tqVar) {
        if (this.e) {
            return;
        }
        this.e = true;
        this.d = tqVar.getApplicationContext();
        Context context = this.d;
        context.getClass();
        q70 q70Var = VolumeApp.b;
        this.h = ei4.n((VolumeApp) context).d;
        k();
    }

    public final void k() {
        ev4 op0Var;
        q70 q70Var = VolumeApp.b;
        q70 q70Var2 = VolumeApp.b;
        if (q70Var2 != null && q70Var2.K() && m()) {
            String strH = h();
            List listR = ei4.r(hd2.a);
            strH.getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle bundle = new Bundle();
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            cw0 cw0Var = cw0.a;
            ud2 ud2Var = new ud2(strH, linkedHashSet, null, linkedHashMap, bundle, hashSet, hashSet2, linkedHashMap2, null, l50.e0(listR), cw0Var, false, id2.a, a6.TOP_RIGHT, null, false, cw0Var);
            ye2 ye2Var = new ye2(29, this);
            int i = i();
            for (int i2 = 0; i2 < i; i2++) {
                List list = ud2Var.k;
                List list2 = ud2Var.l;
                list.getClass();
                list2.getClass();
                if (list.isEmpty()) {
                    op0Var = new mp0("Native ad types cannot be empty.", h61.INVALID_REQUEST);
                } else {
                    hd2 hd2Var = hd2.b;
                    if (list.contains(hd2Var) && list2.isEmpty()) {
                        op0Var = new mp0("When requesting custom native ads, you must set at least one custom format ID.", h61.INVALID_REQUEST);
                    } else {
                        hd2 hd2Var2 = hd2.c;
                        if (list.contains(hd2Var2) && list.size() == 1) {
                            op0Var = new mp0("A native ad request for banner ads only is not allowed. Suggested action: Use BannerAd to request banner ads.", h61.INVALID_REQUEST);
                        } else if (list.contains(hd2Var2)) {
                            op0Var = new mp0("When requesting a banner ad, you must set at least one AdSize. Suggested action: Call NativeRequest.setAdSizes() with at least one ad size.", h61.INVALID_REQUEST);
                        } else {
                            if (!list2.isEmpty() && !list.contains(hd2Var)) {
                                fp0.c("Custom native ad format IDs were provided, but custom native ads were not requested.", null);
                            }
                            op0Var = new op0(y44.a);
                        }
                    }
                }
                if (op0Var instanceof ip0) {
                    yy1 yy1Var = yy1.INVALID_REQUEST;
                    nl1.e((ip0) op0Var).getClass();
                    Log.i("VolumeStyles", "Ad failed to load. Code=" + yy1Var);
                } else {
                    vi4.a.getClass();
                    ku1 ku1Var = zo0.c;
                    ((t71) ((b80) ((vi4) ku1Var.getValue())).r2.get()).a((q81) new ck4(((wm4) ((wm4) ((wm4) ((wm4) ((wm4) new ia0(((b80) ((vi4) ku1Var.getValue())).c).a((rr) ud2Var)).a((h6) ud2Var)).a((xd2) ud2Var).a(ud2Var).a(rh2.i)).b(false)).a(false)).a(1).a().b(), ye2Var, null));
                }
            }
            if (this.c) {
                this.f.removeCallbacksAndMessages(null);
                this.f.postDelayed(this.g, 60000L);
            }
        }
    }

    public void l(SingleAdPreference singleAdPreference) {
        pd2 pd2Var;
        this.m = singleAdPreference;
        synchronized (this.a) {
            pd2Var = !this.a.isEmpty() ? (pd2) this.a.get(0) : null;
        }
        if (pd2Var != null) {
            vl1 vl1Var = pd2Var.a;
            vl1Var.getClass();
            singleAdPreference.M = vl1Var;
            singleAdPreference.L();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean m() {
        String str;
        if (!this.c) {
            return false;
        }
        if (this.d == null) {
            FirebaseCrashlytics.getInstance().recordException(nm4.h("Not loading native ad because appContext is null", "VolumeStyles", ""));
            return false;
        }
        String strH = h();
        switch (strH.hashCode()) {
            case -1792226782:
                str = !strH.equals("ca-app-pub-3982333830511491/9272083383") ? null : "show_style_creator_wrapper_ads";
                break;
            case -1039342556:
                str = !strH.equals("ca-app-pub-3982333830511491/8401306104") ? null : "show_style_feed_ads";
                break;
            case 1256385067:
                str = !strH.equals("ca-app-pub-3982333830511491/5791454636") ? null : "show_style_creator_panel_ads";
                break;
            case 1508292683:
                str = !strH.equals("ca-app-pub-3982333830511491/2245736537") ? null : "show_style_settings_ads";
                break;
            case 1777787977:
                str = !strH.equals("ca-app-pub-3982333830511491/1279323582") ? null : "show_style_picker_ads";
                break;
            case 1851409967:
                str = !strH.equals("ca-app-pub-3982333830511491/5983026328") ? null : "show_style_creator_slider_ads";
                break;
            default:
                str = null;
                break;
        }
        if (str == null) {
            RuntimeException runtimeException = new RuntimeException("Unexpected ad id");
            Log.e("VolumeStyles", "", runtimeException);
            FirebaseCrashlytics.getInstance().recordException(runtimeException);
        }
        if (str == null) {
            return true;
        }
        jo2 jo2Var = this.h;
        if (jo2Var == null) {
            um1.w("remoteConfigController");
            throw null;
        }
        if (((k11) jo2Var.d).a(str)) {
            return true;
        }
        f();
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public yl3(String str) {
        this((byte) 0);
        this.i = 0;
        this.l = str;
        nm0 nm0Var = pp0.a;
        this.j = wx4.e(v22.a.plus(rj2.a()));
        this.k = 1;
    }

    public yl3(byte b) {
        this.a = new LinkedList();
        this.b = true;
        this.c = true;
        this.f = new Handler();
        this.g = new f62(2, this);
    }
}
