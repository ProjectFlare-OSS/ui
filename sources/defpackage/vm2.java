package defpackage;

import ads_mobile_sdk.ib;
import android.animation.ValueAnimator;
import android.app.Application;
import android.content.SharedPreferences;
import android.media.session.MediaController;
import android.os.Parcel;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.TransparentActivity;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import com.tombayley.volumepanel.service.ui.panels.PanelCustom;
import com.tombayley.volumepanel.service.ui.panels.PanelOneUi3;
import com.tombayley.volumepanel.service.ui.panels.PanelRGB;
import com.tombayley.volumepanel.service.ui.shortcuts.ShortcutItemView;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperMIUI;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperWindows10;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class vm2 implements el3, rn2, om3, qf0, fc3, wy0, rp3, bz, hb3, y60, yu3, rm3, a53, ay5, zx5 {
    public static vm2 c;
    public final /* synthetic */ int a;
    public Object b;

    public vm2(LinkedHashMap linkedHashMap) {
        lc2 lc2Var;
        this.a = 10;
        if (linkedHashMap == null || linkedHashMap.isEmpty()) {
            lc2Var = null;
        } else {
            lc2Var = new lc2(linkedHashMap.size());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                lc2Var.l(entry.getKey(), entry.getValue());
            }
        }
        this.b = lc2Var;
    }

    @Override // defpackage.om3
    public void a() {
        switch (this.a) {
            case 4:
                wo2 wo2Var = (wo2) this.b;
                b44 sliderListener = wo2Var.getSliderListener();
                if (sliderListener != null) {
                    ((bo2) sliderListener).b(wo2Var.T);
                }
                break;
            default:
                om3 om3Var = ((WrapperWindows10) this.b).g;
                if (om3Var != null) {
                    om3Var.a();
                }
                break;
        }
    }

    @Override // defpackage.a53
    public void accept(Object obj, Object obj2) {
        hx3 hx3Var = (hx3) obj2;
        r05 r05Var = (r05) ((w05) obj).getService();
        nx3 nx3Var = (nx3) this.b;
        r05Var.getClass();
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(r05Var.c);
        int i = d05.a;
        if (nx3Var == null) {
            parcelObtain.writeInt(0);
        } else {
            parcelObtain.writeInt(1);
            nx3Var.writeToParcel(parcelObtain, 0);
        }
        try {
            r05Var.b.transact(1, parcelObtain, null, 1);
            parcelObtain.recycle();
            hx3Var.a(null);
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    @Override // defpackage.om3
    public void b(int i, boolean z) {
        switch (this.a) {
            case 4:
                wo2 wo2Var = (wo2) this.b;
                b44 sliderListener = wo2Var.getSliderListener();
                if (sliderListener != null) {
                    ((bo2) sliderListener).a(i, wo2Var.T);
                }
                wo2Var.H(wo2Var.getTypes().indexOf(wo2Var.T), wo2Var.T, i, false);
                return;
            default:
                WrapperWindows10 wrapperWindows10 = (WrapperWindows10) this.b;
                om3 om3Var = wrapperWindows10.g;
                if (om3Var != null) {
                    om3Var.b(i, z);
                }
                AppCompatTextView appCompatTextView = wrapperWindows10.e;
                if (appCompatTextView != null) {
                    appCompatTextView.setText(String.valueOf(i));
                    return;
                } else {
                    um1.w("progressText");
                    throw null;
                }
        }
    }

    @Override // defpackage.y60
    public boolean c() {
        ut3 ut3Var = xt3.a;
        nl1.y(((qt3) this.b).W()).getClass();
        return !ei4.s(ut3.t, ut3.e, ut3.k, ut3.m, ut3.j).contains(r5);
    }

    @Override // defpackage.rm3
    public void d() {
        WrapperMIUI wrapperMIUI = (WrapperMIUI) this.b;
        int i = WrapperMIUI.h0;
        wrapperMIUI.m();
    }

    @Override // defpackage.om3
    public void e() {
        switch (this.a) {
            case 4:
                wo2 wo2Var = (wo2) this.b;
                b44 sliderListener = wo2Var.getSliderListener();
                if (sliderListener != null) {
                    ((bo2) sliderListener).c(wo2Var.T);
                }
                break;
            default:
                om3 om3Var = ((WrapperWindows10) this.b).g;
                if (om3Var != null) {
                    om3Var.e();
                }
                break;
        }
    }

    @Override // defpackage.y60
    public boolean f() {
        vo2 vo2VarL = ((qt3) this.b).h0().l();
        if (vo2VarL == null) {
            return true;
        }
        ut3 ut3Var = xt3.a;
        vo2VarL.getStyle().getClass();
        return !ei4.s(ut3.i, ut3.j).contains(r3);
    }

    @Override // defpackage.ay5
    public Object g() {
        switch (this.a) {
            case 28:
                return new v15((l35) ((l35) this.b).a);
            default:
                return new j45((Application) ((ml1) this.b).a);
        }
    }

    @Override // defpackage.zy2
    public Object get() {
        return new vh3((ik3) ((yy2) this.b).get());
    }

    @Override // defpackage.el3
    public void h(al3 al3Var) {
        switch (this.a) {
            case 0:
                PanelCustom panelCustom = (PanelCustom) this.b;
                int i = PanelCustom.l0;
                gm2 gm2VarR = panelCustom.R();
                bc1 bc1Var = (bc1) gm2VarR.a;
                ValueAnimator valueAnimator = (ValueAnimator) gm2VarR.b;
                View view = al3Var.a;
                view.getClass();
                view.setForeground(bc1Var);
                if (panelCustom.Z()) {
                    valueAnimator.start();
                    return;
                } else {
                    valueAnimator.cancel();
                    return;
                }
            case 1:
            default:
                PanelRGB panelRGB = (PanelRGB) this.b;
                int i2 = PanelRGB.h0;
                bc1 bc1VarQ = panelRGB.Q();
                View view2 = al3Var.a;
                view2.getClass();
                view2.setForeground(bc1VarQ);
                return;
            case 2:
                PanelOneUi3 panelOneUi3 = (PanelOneUi3) this.b;
                int i3 = PanelOneUi3.c0;
                hn3 hn3Var = new hn3();
                v50 v50Var = panelOneUi3.a0;
                if (v50Var == null) {
                    um1.w("colorData");
                    throw null;
                }
                hn3Var.b(v50Var);
                panelOneUi3.W.add(hn3Var);
                View view3 = al3Var.a;
                view3.getClass();
                ((ShortcutItemView) view3).getCustomShortcut().setBackground(hn3Var);
                return;
        }
    }

    @Override // defpackage.y60
    public z2 i() {
        qt3 qt3Var = (qt3) this.b;
        vo2 vo2VarL = qt3Var.h0().l();
        if (vo2VarL == null) {
            return z2.a;
        }
        ut3 ut3Var = xt3.a;
        return xt3.t(vo2VarL.getStyle(), qt3Var.W());
    }

    public void j() {
        ((eo2) this.b).e(null);
    }

    public void k(u6 u6Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int i = u6Var.a;
        if (i == 1) {
            recyclerView.n.j0(u6Var.b, u6Var.d);
            return;
        }
        if (i == 2) {
            recyclerView.n.m0(u6Var.b, u6Var.d);
        } else if (i == 4) {
            recyclerView.n.o0(recyclerView, u6Var.b, u6Var.d);
        } else {
            if (i != 8) {
                return;
            }
            recyclerView.n.l0(u6Var.b, u6Var.d);
        }
    }

    public o33 l(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int iT = recyclerView.f.t();
        int i2 = 0;
        o33 o33Var = null;
        while (true) {
            if (i2 >= iT) {
                break;
            }
            o33 o33VarN = RecyclerView.N(recyclerView.f.s(i2));
            if (o33VarN != null && !o33VarN.j() && o33VarN.c == i) {
                if (!((ArrayList) recyclerView.f.e).contains(o33VarN.a)) {
                    o33Var = o33VarN;
                    break;
                }
                o33Var = o33VarN;
            }
            i2++;
        }
        if (o33Var != null) {
            if (!((ArrayList) recyclerView.f.e).contains(o33Var.a)) {
                return o33Var;
            }
            if (RecyclerView.E0) {
                Log.d("RecyclerView", "assuming view holder cannot be find because it is hidden");
            }
        }
        return null;
    }

    @Override // defpackage.bz
    public void m(vy vyVar, z63 z63Var) {
        jo2 jo2Var = (jo2) this.b;
        if (!z63Var.a.c()) {
            FirebaseCrashlytics.getInstance().recordException(nm4.h("Create user response from server not successful.", "VolumeStyles", ""));
            jo2Var.w();
            return;
        }
        StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) jo2Var.c;
        styleCreatorActivity.A();
        SharedPreferences sharedPreferences = styleCreatorActivity.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences.getClass();
        sharedPreferences.edit().putBoolean("has_created_user_on_server", true).apply();
        ((pv) jo2Var.b).h0();
        v5 v5Var = styleCreatorActivity.E;
        if (v5Var == null) {
            um1.w("binding");
            throw null;
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) v5Var.l;
        int[] iArr = wn3.C;
        wn3.f(coordinatorLayout, coordinatorLayout.getResources().getText(R.string.sign_in_success_message), 0).g();
    }

    @Override // defpackage.qf0
    public Object n(pf0 pf0Var) {
        return ((q81) this.b).invoke(pf0Var);
    }

    public void o() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // defpackage.bz
    public void p(vy vyVar, Throwable th) {
        if ((th instanceof UnknownHostException) || (th instanceof SocketTimeoutException)) {
            Log.e("VolumeStyles", String.valueOf(th));
        } else {
            Exception exc = new Exception(String.valueOf(th));
            nm4.n("VolumeStyles", "", exc, exc);
        }
        ((jo2) this.b).w();
    }

    @Override // defpackage.yu3
    public String q() {
        return ((bv3) this.b).b;
    }

    @Override // defpackage.rp3
    public Iterator r(sp3 sp3Var, CharSequence charSequence) {
        return new op3(this, sp3Var, charSequence);
    }

    public void s(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int iT = recyclerView.f.t();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < iT; i6++) {
            View viewS = recyclerView.f.s(i6);
            o33 o33VarN = RecyclerView.N(viewS);
            if (o33VarN != null && !o33VarN.q() && (i4 = o33VarN.c) >= i && i4 < i5) {
                o33VarN.a(2);
                if (obj == null) {
                    o33VarN.a(UserMetadata.MAX_ATTRIBUTE_SIZE);
                } else if ((1024 & o33VarN.j) == 0) {
                    if (o33VarN.k == null) {
                        ArrayList arrayList = new ArrayList();
                        o33VarN.k = arrayList;
                        o33VarN.l = Collections.unmodifiableList(arrayList);
                    }
                    o33VarN.k.add(obj);
                }
                ((y23) viewS.getLayoutParams()).c = true;
            }
        }
        f33 f33Var = recyclerView.c;
        ArrayList arrayList2 = (ArrayList) f33Var.f;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            o33 o33Var = (o33) arrayList2.get(size);
            if (o33Var != null && (i3 = o33Var.c) >= i && i3 < i5) {
                o33Var.a(2);
                f33Var.h(size);
            }
        }
        recyclerView.m0 = true;
    }

    public void t(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int iT = recyclerView.f.t();
        for (int i3 = 0; i3 < iT; i3++) {
            o33 o33VarN = RecyclerView.N(recyclerView.f.s(i3));
            if (o33VarN != null && !o33VarN.q() && o33VarN.c >= i) {
                if (RecyclerView.E0) {
                    Log.d("RecyclerView", "offsetPositionRecordsForInsert attached child " + i3 + " holder " + o33VarN + " now at position " + (o33VarN.c + i2));
                }
                o33VarN.n(i2, false);
                recyclerView.i0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.c.f;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            o33 o33Var = (o33) arrayList.get(i4);
            if (o33Var != null && o33Var.c >= i) {
                if (RecyclerView.E0) {
                    Log.d("RecyclerView", "offsetPositionRecordsForInsert cached " + i4 + " holder " + o33Var + " now at position " + (o33Var.c + i2));
                }
                o33Var.n(i2, false);
            }
        }
        recyclerView.requestLayout();
        recyclerView.l0 = true;
    }

    @Override // defpackage.yu3
    public void u(xu3 xu3Var) {
        bv3 bv3Var = (bv3) this.b;
        int length = bv3Var.d.length;
        for (int i = 1; i < length; i++) {
            int i2 = bv3Var.d[i];
            if (i2 == 1) {
                xu3Var.a(i, bv3Var.e[i]);
            } else if (i2 == 2) {
                xu3Var.l(i, bv3Var.f[i]);
            } else if (i2 == 3) {
                String str = bv3Var.g[i];
                str.getClass();
                xu3Var.g(i, str);
            } else if (i2 == 4) {
                byte[] bArr = bv3Var.h[i];
                bArr.getClass();
                xu3Var.v(i, bArr);
            } else if (i2 == 5) {
                xu3Var.G(i);
            }
        }
    }

    public void v(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int iT = recyclerView.f.t();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < iT; i11++) {
            o33 o33VarN = RecyclerView.N(recyclerView.f.s(i11));
            if (o33VarN != null && (i9 = o33VarN.c) >= i4 && i9 <= i3) {
                if (RecyclerView.E0) {
                    Log.d("RecyclerView", "offsetPositionRecordsForMove attached child " + i11 + " holder " + o33VarN);
                }
                if (o33VarN.c == i) {
                    o33VarN.n(i2 - i, false);
                } else {
                    o33VarN.n(i5, false);
                }
                recyclerView.i0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.c.f;
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            o33 o33Var = (o33) arrayList.get(i12);
            if (o33Var != null && (i8 = o33Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    o33Var.n(i2 - i, false);
                } else {
                    o33Var.n(i10, false);
                }
                if (RecyclerView.E0) {
                    Log.d("RecyclerView", "offsetPositionRecordsForMove cached child " + i12 + " holder " + o33Var);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.l0 = true;
    }

    public void w(o44 o44Var) {
        eo2 eo2Var = (eo2) this.b;
        o44Var.getClass();
        int iOrdinal = o44Var.ordinal();
        int i = 1;
        if (iOrdinal == 4) {
            try {
                ww wwVar = eo2Var.e;
                wwVar.d((wwVar.a() == 1 ? 1 : 0) ^ 1);
            } catch (SecurityException unused) {
                j();
                int i2 = TransparentActivity.A;
                nl1.O(eo2Var.a);
            }
        } else if (iOrdinal != 6) {
            int iOrdinal2 = o44Var.ordinal();
            if (iOrdinal2 == 0) {
                i = 3;
                eo2.a(eo2Var, i);
            } else {
                if (iOrdinal2 == 1) {
                    i = 2;
                } else if (iOrdinal2 == 2) {
                    i = 5;
                } else if (iOrdinal2 == 3) {
                    i = 4;
                } else if (iOrdinal2 != 5) {
                    if (iOrdinal2 == 7) {
                        i = 0;
                    } else if (iOrdinal2 != 8) {
                        FirebaseCrashlytics.getInstance().recordException(nm4.h("This should never happen", "VolumeStyles", ""));
                        i = 3;
                    } else {
                        i = 6;
                    }
                }
                eo2.a(eo2Var, i);
            }
        } else {
            m00 m00Var = eo2Var.g;
            MediaController mediaController = (MediaController) m00Var.g;
            if (mediaController != null) {
                mediaController.adjustVolume(ib.T0, 0);
            }
            m00Var.c();
        }
        eo2Var.h();
    }

    public void x(int i) {
        ((WebSettingsBoundaryInterface) this.b).setForceDark(i);
    }

    public /* synthetic */ vm2(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public /* synthetic */ vm2() {
        this.a = 19;
    }
}
