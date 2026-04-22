package defpackage;

import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.volumepanel.app.ui.TransparentActivity;
import com.tombayley.volumepanel.service.ui.panels.PanelAndroid;
import com.tombayley.volumepanel.service.ui.panels.PanelAndroid17;
import com.tombayley.volumepanel.service.ui.panels.PanelColorOs6;
import com.tombayley.volumepanel.service.ui.panels.PanelCustom;
import com.tombayley.volumepanel.service.ui.panels.PanelEMUI;
import com.tombayley.volumepanel.service.ui.panels.PanelFire;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalOneUi;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalSmartisan;
import com.tombayley.volumepanel.service.ui.panels.PanelIOS;
import com.tombayley.volumepanel.service.ui.panels.PanelOneUi3Expanded;
import com.tombayley.volumepanel.service.ui.panels.PanelOxygenOs;
import com.tombayley.volumepanel.service.ui.panels.PanelParanoid;
import com.tombayley.volumepanel.service.ui.panels.PanelRealme;
import com.tombayley.volumepanel.service.ui.panels.PanelWave;
import com.tombayley.volumepanel.service.ui.panels.PanelWindows10;
import com.tombayley.volumepanel.service.ui.shortcuts.PanelShortcuts;
import com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f62 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f62(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((g62) obj).n = -1;
                break;
            case 1:
                ((v62) obj).b();
                break;
            case 2:
                yl3 yl3Var = (yl3) obj;
                if (yl3Var.b) {
                    yl3Var.k();
                }
                break;
            case 3:
                int i3 = PanelAndroid.W;
                ((PanelAndroid) obj).M();
                break;
            case 4:
                int i4 = PanelAndroid17.e0;
                ((PanelAndroid17) obj).M();
                break;
            case 5:
                int i5 = PanelColorOs6.o0;
                ((PanelColorOs6) obj).M();
                break;
            case 6:
                int i6 = PanelCustom.l0;
                ((PanelCustom) obj).M();
                break;
            case 7:
                int i7 = PanelEMUI.V;
                ((PanelEMUI) obj).M();
                break;
            case 8:
                int i8 = PanelFire.c0;
                ((PanelFire) obj).M();
                break;
            case 9:
                int i9 = PanelHorizontalOneUi.f0;
                ((PanelHorizontalOneUi) obj).T();
                break;
            case 10:
                ((PanelHorizontalSmartisan) obj).g0 = false;
                break;
            case 11:
                int i10 = PanelIOS.n0;
                ((PanelIOS) obj).M();
                break;
            case 12:
                int i11 = PanelOneUi3Expanded.o0;
                ((PanelOneUi3Expanded) obj).M();
                break;
            case 13:
                int i12 = PanelOxygenOs.f0;
                ((PanelOxygenOs) obj).M();
                break;
            case 14:
                int i13 = PanelParanoid.c0;
                ((PanelParanoid) obj).M();
                break;
            case 15:
                int i14 = PanelRealme.b0;
                ((PanelRealme) obj).M();
                break;
            case 16:
                PanelShortcuts.setItems$lambda$0((PanelShortcuts) obj);
                break;
            case 17:
                int i15 = PanelWave.c0;
                ((PanelWave) obj).M();
                break;
            case 18:
                int i16 = PanelWindows10.c0;
                ((PanelWindows10) obj).M();
                break;
            case 19:
                jr2 jr2Var = (jr2) obj;
                try {
                    try {
                        w22.o().c(jr2Var);
                    } catch (IOException unused) {
                        return;
                    }
                } catch (qf2 unused2) {
                    ArrayList arrayList = jr2Var.a;
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        ((g70) obj2).getClass();
                    }
                    return;
                }
                break;
            case 20:
                nx2 nx2Var = (nx2) obj;
                dw1 dw1Var = nx2Var.f;
                if (nx2Var.b == 0) {
                    nx2Var.c = true;
                    dw1Var.e(rv1.ON_PAUSE);
                }
                if (nx2Var.a == 0 && nx2Var.c) {
                    dw1Var.e(rv1.ON_STOP);
                    nx2Var.d = true;
                    break;
                }
                break;
            case 21:
                rk3 rk3Var = (rk3) obj;
                while (true) {
                    nk3 nk3VarD = rk3Var.d(false);
                    if (nk3VarD == null) {
                        break;
                    } else {
                        try {
                            rk3Var.b(nk3VarD);
                        } catch (IOException unused3) {
                        }
                    }
                }
                break;
            case 22:
                kv kvVar = (kv) obj;
                kvVar.c = false;
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) kvVar.e;
                y94 y94Var = sideSheetBehavior.i;
                if (y94Var != null && y94Var.f()) {
                    kvVar.a(kvVar.b);
                } else if (sideSheetBehavior.h == 2) {
                    sideSheetBehavior.x(kvVar.b);
                }
                break;
            case 23:
                int i17 = SliderMaster.c0;
                ((SliderMaster) obj).invalidate();
                break;
            case 24:
                q74.I((z61) obj, "com.tombayley.statusbar");
                break;
            case 25:
                int[] iArr = SwipeRefreshLayout.K;
                ((SwipeRefreshLayout) obj).l();
                break;
            case 26:
                dw3 dw3Var = ((fw3) obj).a;
                ViewParent parent = dw3Var.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(dw3Var);
                }
                break;
            case 27:
                ((TextInputLayout) obj).e.requestLayout();
                break;
            case 28:
                int i18 = TransparentActivity.A;
                ((u5) obj).U("android.permission.BLUETOOTH_CONNECT");
                break;
            default:
                ((UserMetadata) obj).serializeUserDataIfNeeded();
                break;
        }
    }
}
