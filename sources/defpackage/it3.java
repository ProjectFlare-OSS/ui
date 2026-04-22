package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.app.ui.views.PanelPreviewHolder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class it3 extends w61 implements p22 {
    public static final int[] e0 = {3, 16};
    public final jg V = as4.l(this, x33.a(uf1.class), new ht3(this, 0), new ht3(this, 1));
    public b93 W;
    public r22 X;
    public pw2 Y;
    public LinearLayoutManager Z;
    public fp3 a0;
    public boolean b0;
    public boolean c0;
    public qw2 d0;

    public static final void c0(it3 it3Var) {
        d42 d42Var = new d42(it3Var.V());
        d42Var.y(R.string.style_custom);
        d42Var.r(R.string.dialog_style_creator_try_later_message);
        ((wa) d42Var.c).m = true;
        d42Var.t(android.R.string.ok, new k(13));
        d42Var.o();
    }

    public static yy3 e0(ut3 ut3Var, int i, z61 z61Var) {
        ut3 ut3Var2 = xt3.a;
        return new yy3(ut3Var, i, xt3.o(ut3Var, z61Var), xt3.n(ut3Var, z61Var));
    }

    /* JADX WARN: Type inference failed for: r5v31, types: [gt3] */
    /* JADX WARN: Type inference failed for: r5v42, types: [gt3] */
    @Override // defpackage.w61
    public final void F(Bundle bundle) {
        long j;
        ArrayList arrayList;
        super.F(bundle);
        Context contextW = W();
        final int i = 0;
        SharedPreferences sharedPreferences = contextW.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences.getClass();
        final int i2 = 1;
        this.b0 = sharedPreferences.getBoolean("allow_style_creator", nl1.y(contextW) != xt3.a);
        SharedPreferences sharedPreferences2 = contextW.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences2.getClass();
        this.c0 = sharedPreferences2.getBoolean("show_custom_style_item", false);
        int i3 = 8;
        int iO = d55.o(contextW, 8);
        this.a0 = new fp3(iO, d55.o(contextW, 12), iO, i3);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(false);
        if (Build.VERSION.SDK_INT <= 29 && linearLayoutManager.i) {
            linearLayoutManager.i = false;
            linearLayoutManager.j = 0;
            RecyclerView recyclerView = linearLayoutManager.b;
            if (recyclerView != null) {
                recyclerView.c.n();
            }
        }
        this.Z = linearLayoutManager;
        LinkedList<qw2> linkedList = new LinkedList();
        z61 z61VarV = V();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            j = z61VarV.getPackageManager().getPackageInfo("com.tombayley.volumepanel", 0).firstInstallTime;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("VolumeStyles", "", e);
            FirebaseCrashlytics.getInstance().recordException(e);
            j = 0;
        } catch (DeadObjectException e2) {
            Log.e("VolumeStyles", "", e2);
            FirebaseCrashlytics.getInstance().recordException(e2);
            j = 0;
        }
        int i4 = 2;
        if ((jCurrentTimeMillis - j) / 3600000 < 48) {
            String strV = v(R.string.panel_theme_preview_desc);
            strV.getClass();
            linkedList.add(new qw2(2, new ux3(strV)));
        }
        qw2 qw2Var = new qw2(5, new yf0(new ps3(4, this, z61VarV)));
        this.d0 = qw2Var;
        linkedList.add(qw2Var);
        if (this.c0) {
            linkedList.add(new qw2(0, e0(ut3.x, R.layout.volume_panel_custom, z61VarV)));
        }
        linkedList.add(new qw2(0, e0(ut3.z, R.layout.volume_panel_android_16, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.c, R.layout.volume_panel_ios, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.i, R.layout.volume_panel_wave, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.j, R.layout.volume_panel_fire, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.D, R.layout.volume_panel_one_ui_3, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.A, R.layout.volume_panel_android_16_rgb, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.o, R.layout.volume_panel_rgb, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.d, R.layout.volume_panel_miui, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.p, R.layout.volume_panel_color_os_6, z61VarV)));
        if (!((uf1) this.V.getValue()).d()) {
            linkedList.add(new qw2(3, new hw2(new View.OnClickListener(this) { // from class: gt3
                public final /* synthetic */ it3 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i5 = i;
                    it3 it3Var = this.b;
                    switch (i5) {
                        case 0:
                            r22 r22Var = it3Var.X;
                            if (r22Var != null) {
                                r22Var.a("premium");
                                return;
                            } else {
                                um1.w("activityCallback");
                                throw null;
                            }
                        default:
                            q74.J(it3Var.W(), "https://feedback.tombayley.dev/volume-styles");
                            return;
                    }
                }
            })));
        }
        linkedList.add(new qw2(0, e0(ut3.g, R.layout.volume_panel_one_ui, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.r, R.layout.volume_panel_paranoid, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.y, R.layout.volume_panel_android_12, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.a, R.layout.volume_panel_android, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.f, R.layout.volume_panel_oxygen_os, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.v, R.layout.volume_panel_vivo, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.h, R.layout.volume_panel_emui, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.s, R.layout.volume_panel_realme, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.l, R.layout.volume_panel_windows_10, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.t, R.layout.volume_panel_ios_overlay, z61VarV)));
        PackageManager packageManager = z61VarV.getPackageManager();
        packageManager.getClass();
        try {
            packageManager.getPackageInfo("com.tombayley.statusbar", 0);
        } catch (PackageManager.NameNotFoundException unused) {
            o4 o4Var = new o4(19, z61VarV, this);
            String strV2 = v(R.string.status_bar);
            strV2.getClass();
            linkedList.add(new qw2(6, new y91(o4Var, strV2)));
        }
        linkedList.add(new qw2(0, e0(ut3.b, R.layout.volume_panel_horizontal_android, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.n, R.layout.volume_panel_horizontal_one_ui, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.u, R.layout.volume_panel_horizontal_ios_alt, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.w, R.layout.volume_panel_horizontal_smartisan, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.q, R.layout.volume_panel_horizontal_windows_phone, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.e, R.layout.volume_panel_horizontal_rubber, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.k, R.layout.volume_panel_horizontal_emoji, z61VarV)));
        linkedList.add(new qw2(0, e0(ut3.m, R.layout.volume_panel_knob_croller, z61VarV)));
        linkedList.add(new qw2(1, new eu3(v(R.string.more_theme_soon_desc), new View.OnClickListener(this) { // from class: gt3
            public final /* synthetic */ it3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = i2;
                it3 it3Var = this.b;
                switch (i5) {
                    case 0:
                        r22 r22Var = it3Var.X;
                        if (r22Var != null) {
                            r22Var.a("premium");
                            return;
                        } else {
                            um1.w("activityCallback");
                            throw null;
                        }
                    default:
                        q74.J(it3Var.W(), "https://feedback.tombayley.dev/volume-styles");
                        return;
                }
            }
        })));
        ut3 ut3Var = xt3.a;
        ArrayList arrayListE = ei4.e(ut3.o, ut3.A, ut3.j);
        for (qw2 qw2Var2 : linkedList) {
            if (qw2Var2.a == 0) {
                Object obj = qw2Var2.b;
                obj.getClass();
                yy3 yy3Var = (yy3) obj;
                yy3Var.f = arrayListE.contains(yy3Var.a);
            }
        }
        f0(linkedList, false);
        s42 s42Var = new s42(25, this);
        TypedValue typedValue = new TypedValue();
        contextW.getTheme().resolveAttribute(R.attr.colorVerySoft, typedValue, true);
        int i5 = typedValue.data;
        int color = contextW.getColor(R.color.colorPrimary);
        int iArgb = Build.VERSION.SDK_INT >= 26 ? Color.argb(0.75f, Color.red(color) / 255.0f, Color.green(color) / 255.0f, Color.blue(color) / 255.0f) : Color.argb(191, Color.red(color), Color.green(color), Color.blue(color));
        TypedValue typedValue2 = new TypedValue();
        contextW.getTheme().resolveAttribute(R.attr.colorBackground, typedValue2, true);
        int i6 = typedValue2.data;
        TypedValue typedValue3 = new TypedValue();
        contextW.getTheme().resolveAttribute(R.attr.colorBackgroundHighlight, typedValue3, true);
        pw2 pw2Var = new pw2(linkedList, s42Var, i5, iArgb, i6, typedValue3.data, contextW);
        pw2Var.q(true);
        this.Y = pw2Var;
        yl3 yl3Var = ((uf1) this.V.getValue()).c;
        yl3Var.getClass();
        yl3Var.m = this;
        synchronized (yl3Var.a) {
            arrayList = new ArrayList(yl3Var.a);
        }
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj2 = arrayList.get(i7);
            i7++;
            int i8 = i + 1;
            if (i < 0) {
                ei4.A();
                throw null;
            }
            d0((pd2) obj2, i);
            i = i8;
        }
        ((uf1) this.V.getValue()).e().e(this, new o(new zs3(i4, this), i3));
    }

    @Override // defpackage.w61
    public final View G(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(R.layout.fragment_theme_picker, viewGroup, false);
        viewInflate.getClass();
        return viewInflate;
    }

    @Override // defpackage.w61
    public final void H() {
        this.C = true;
        pw2 pw2Var = this.Y;
        if (pw2Var == null) {
            um1.w("adapter");
            throw null;
        }
        Collection collectionValues = pw2Var.j.values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((vo2) it.next()).w(false);
        }
    }

    @Override // defpackage.w61
    public final void M() {
        this.C = true;
        pw2 pw2Var = this.Y;
        if (pw2Var == null) {
            um1.w("adapter");
            throw null;
        }
        Collection collectionValues = pw2Var.j.values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((vo2) it.next()).w(false);
        }
    }

    @Override // defpackage.w61
    public final void O() {
        this.C = true;
        pw2 pw2Var = this.Y;
        if (pw2Var == null) {
            um1.w("adapter");
            throw null;
        }
        Collection collectionValues = pw2Var.j.values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((vo2) it.next()).w(true);
        }
    }

    @Override // defpackage.w61
    public final void S(View view, Bundle bundle) {
        view.getClass();
        i(((MainActivity) V()).R);
        r22 r22Var = ((MainActivity) V()).Q;
        r22Var.getClass();
        this.X = r22Var;
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.preview_theme_recyclerview);
        fp3 fp3Var = this.a0;
        if (fp3Var == null) {
            um1.w("decoration");
            throw null;
        }
        recyclerView.h(fp3Var);
        LinearLayoutManager linearLayoutManager = this.Z;
        if (linearLayoutManager == null) {
            um1.w("layoutManager");
            throw null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        pw2 pw2Var = this.Y;
        if (pw2Var != null) {
            recyclerView.setAdapter(pw2Var);
        } else {
            um1.w("adapter");
            throw null;
        }
    }

    public final void d0(pd2 pd2Var, int i) {
        pd2Var.getClass();
        if (i < 0 || i >= 2) {
            Exception exc = new Exception(pk4.k(i, "ThemePicker onAdLoaded position out of bounds. Position="));
            nm4.n("VolumeStyles", "", exc, exc);
            return;
        }
        int i2 = e0[i];
        pw2 pw2Var = this.Y;
        if (pw2Var == null) {
            um1.w("adapter");
            throw null;
        }
        pw2Var.d.add(i2, new qw2(4, pd2Var));
        pw2 pw2Var2 = this.Y;
        if (pw2Var2 != null) {
            pw2Var2.f(i2);
        } else {
            um1.w("adapter");
            throw null;
        }
    }

    public final void f0(LinkedList linkedList, boolean z) {
        ut3 ut3VarY;
        Context contextW = W();
        b93 b93Var = this.W;
        if (b93Var == null) {
            ut3VarY = nl1.y(contextW);
        } else {
            if (b93Var == null) {
                um1.w("panelPreview");
                throw null;
            }
            vo2 vo2VarL = b93Var.l();
            vo2VarL.getClass();
            ut3VarY = vo2VarL.getStyle();
        }
        int i = 0;
        for (Object obj : linkedList) {
            int i2 = i + 1;
            if (i < 0) {
                ei4.A();
                throw null;
            }
            Object obj2 = ((qw2) obj).b;
            if (obj2 instanceof yy3) {
                yy3 yy3Var = (yy3) obj2;
                boolean z2 = yy3Var.a == ut3VarY;
                boolean z3 = yy3Var.e;
                yy3Var.e = z2;
                if (z) {
                    LinearLayoutManager linearLayoutManager = this.Z;
                    if (linearLayoutManager == null) {
                        um1.w("layoutManager");
                        throw null;
                    }
                    View viewB = linearLayoutManager.B(i);
                    if (!(viewB != null ? viewB instanceof PanelPreviewHolder : true)) {
                        FirebaseCrashlytics.getInstance().recordException(nm4.h("Trying to update selection for a non PanelPreviewHolder", "VolumeStyles", ""));
                    } else if (viewB != null) {
                        pw2 pw2Var = this.Y;
                        if (pw2Var == null) {
                            um1.w("adapter");
                            throw null;
                        }
                        pw2Var.s(z2, (PanelPreviewHolder) viewB, i);
                    } else if (z3) {
                        pw2 pw2Var2 = this.Y;
                        if (pw2Var2 == null) {
                            um1.w("adapter");
                            throw null;
                        }
                        pw2Var2.e(i);
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            i = i2;
        }
    }

    @Override // defpackage.p22
    public final void i(b93 b93Var) {
        b93Var.getClass();
        this.W = b93Var;
    }
}
