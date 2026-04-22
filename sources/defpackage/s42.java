package defpackage;

import android.graphics.Region;
import android.os.Build;
import android.os.CountDownTimer;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import androidx.viewpager2.widget.ViewPager2;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.volumepanel.app.ui.permissions.PermissionActivity;
import com.tombayley.volumepanel.service.ui.panels.PanelMIUI;
import com.tombayley.volumepanel.service.ui.panels.PanelOneUi3;
import com.tombayley.volumepanel.service.ui.panels.PanelOneUi3Expanded;
import com.tombayley.volumepanel.service.ui.shortcuts.ShortcutItemView;
import com.tombayley.volumepanel.service.ui.views.MIUISlideTrack;
import java.io.File;
import java.io.FileInputStream;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class s42 implements o42, in3, el3, wk3, zh1, rr2, d94, lm3, tz, b5, n64, f4 {
    public final /* synthetic */ int a;
    public Object b;

    public s42(int i) {
        this.a = i;
        switch (i) {
            case 17:
                this.b = new LinkedHashMap();
                break;
            case 19:
                this.b = new Region();
                break;
            case 22:
                break;
            default:
                this.b = Build.VERSION.SDK_INT >= 28 ? new u11(17) : new m51(17);
                break;
        }
    }

    public static void d(Throwable th) {
        Log.e("VolumeStyles", "", th);
        FirebaseCrashlytics.getInstance().recordException(th);
    }

    @Override // defpackage.wk3
    public void a(oh0 oh0Var) {
        oh0Var.getClass();
        po2 shortcutClickListener = ((vo2) this.b).getShortcutClickListener();
        if (shortcutClickListener != null) {
            shortcutClickListener.b(oh0Var, true);
        }
    }

    public void b(q92 q92Var) {
        q92Var.getClass();
        int i = q92Var.a;
        int i2 = q92Var.b;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.b;
        Integer numValueOf = Integer.valueOf(i);
        Object treeMap = linkedHashMap.get(numValueOf);
        if (treeMap == null) {
            treeMap = new TreeMap();
            linkedHashMap.put(numValueOf, treeMap);
        }
        TreeMap treeMap2 = (TreeMap) treeMap;
        if (treeMap2.containsKey(Integer.valueOf(i2))) {
            Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i2)) + " with " + q92Var);
        }
        treeMap2.put(Integer.valueOf(i2), q92Var);
    }

    @Override // defpackage.zh1
    public vo2 c() {
        PanelOneUi3 panelOneUi3 = ((zo2) this.b).h;
        panelOneUi3.getClass();
        return panelOneUi3;
    }

    @Override // defpackage.d94
    public int e(View view) {
        return a.L(view) - ((ViewGroup.MarginLayoutParams) ((y23) view.getLayoutParams())).leftMargin;
    }

    @Override // defpackage.f4
    public boolean f(View view) {
        k24 k24Var = (k24) this.b;
        int currentItem = ((ViewPager2) view).getCurrentItem() + 1;
        ViewPager2 viewPager2 = (ViewPager2) k24Var.e;
        if (viewPager2.r) {
            viewPager2.d(currentItem, true);
        }
        return true;
    }

    @Override // defpackage.d94
    public int g() {
        return ((a) this.b).getPaddingLeft();
    }

    @Override // defpackage.el3
    public void h(al3 al3Var) {
        PanelOneUi3Expanded panelOneUi3Expanded = (PanelOneUi3Expanded) this.b;
        int i = PanelOneUi3Expanded.o0;
        hn3 hn3Var = new hn3();
        v50 v50Var = panelOneUi3Expanded.l0;
        if (v50Var == null) {
            um1.w("colorData");
            throw null;
        }
        hn3Var.b(v50Var);
        panelOneUi3Expanded.k0.add(hn3Var);
        View view = al3Var.a;
        view.getClass();
        ((ShortcutItemView) view).getCustomShortcut().setBackground(hn3Var);
    }

    @Override // defpackage.n64
    public FileChannel i() {
        return new FileInputStream((File) this.b).getChannel();
    }

    @Override // defpackage.rr2
    public boolean j() {
        return Settings.System.canWrite((PermissionActivity) this.b);
    }

    @Override // defpackage.lm3
    public void k(int i) {
        lm3 externalDragListener = ((MIUISlideTrack) this.b).getExternalDragListener();
        if (externalDragListener != null) {
            externalDragListener.k(i);
        }
    }

    @Override // defpackage.lm3
    public void l() {
        lm3 externalDragListener = ((MIUISlideTrack) this.b).getExternalDragListener();
        if (externalDragListener != null) {
            externalDragListener.l();
        }
    }

    @Override // defpackage.d94
    public int m() {
        a aVar = (a) this.b;
        return aVar.n - aVar.getPaddingRight();
    }

    @Override // defpackage.lm3
    public void n() {
        lm3 externalDragListener = ((MIUISlideTrack) this.b).getExternalDragListener();
        if (externalDragListener != null) {
            externalDragListener.n();
        }
    }

    @Override // defpackage.d94
    public View o(int i) {
        return ((a) this.b).F(i);
    }

    @Override // defpackage.tz
    public void onCancel() {
        ((kp3) this.b).a();
    }

    @Override // defpackage.d94
    public int p(View view) {
        return a.O(view) + ((ViewGroup.MarginLayoutParams) ((y23) view.getLayoutParams())).rightMargin;
    }

    @Override // defpackage.lm3
    public void q(int i) {
        MIUISlideTrack mIUISlideTrack = (MIUISlideTrack) this.b;
        lm3 externalDragListener = mIUISlideTrack.getExternalDragListener();
        if (externalDragListener != null) {
            externalDragListener.q(i);
        }
        if (mIUISlideTrack.getCountDownValues().length < i) {
            return;
        }
        long j = mIUISlideTrack.getCountDownValues()[i];
        mIUISlideTrack.F = j;
        mIUISlideTrack.G = j;
        mIUISlideTrack.E = true;
        in3 in3Var = mIUISlideTrack.M;
        if (in3Var != null) {
            PanelMIUI panelMIUI = (PanelMIUI) ((s42) in3Var).b;
            panelMIUI.o0.start();
            if (panelMIUI.d0) {
                panelMIUI.n0 = kn2.b;
            } else if (panelMIUI.e0) {
                panelMIUI.n0 = kn2.c;
            }
        }
        CountDownTimer countDownTimer = mIUISlideTrack.I;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        jn3 jn3Var = new jn3(j, mIUISlideTrack);
        mIUISlideTrack.I = jn3Var;
        jn3Var.start();
    }

    public void r(gj2 gj2Var) {
        gj2Var.getClass();
        y62 y62Var = (y62) this.b;
        y62.a();
        ArrayList arrayList = y62Var.b;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (((t62) arrayList.get(i)).b == gj2Var) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            arrayList.remove(i);
            y62.b().i();
        }
    }

    public void s() {
        switch (this.a) {
            case 2:
                ((NestedScrollView) this.b).d.abortAnimation();
                break;
            default:
                ((RecyclerView) this.b).r0();
                break;
        }
    }

    public /* synthetic */ s42(gj2 gj2Var) {
        this.a = 13;
        this.b = (k65) gj2Var.a;
    }

    public /* synthetic */ s42(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
