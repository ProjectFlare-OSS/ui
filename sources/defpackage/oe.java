package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import android.view.Choreographer;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.volumepanel.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oe implements lc1 {
    public static boolean f = true;
    public static oe g;
    public static oe h;
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public oe(Context context, int i) {
        switch (i) {
            case 7:
                this.b = context;
                this.c = new CopyOnWriteArrayList();
                j14 j14Var = new j14(this);
                this.e = j14Var;
                Object systemService = context.getSystemService("camera");
                systemService.getClass();
                CameraManager cameraManager = (CameraManager) systemService;
                this.d = cameraManager;
                try {
                    cameraManager.registerTorchCallback(j14Var, (Handler) null);
                } catch (IllegalStateException e) {
                    Log.e("VolumeStyles", "", e);
                    FirebaseCrashlytics.getInstance().recordException(e);
                    return;
                }
                break;
            default:
                this.b = context;
                this.c = new CopyOnWriteArrayList();
                Object systemService2 = context.getSystemService("window");
                systemService2.getClass();
                this.d = (WindowManager) systemService2;
                bh0 bh0Var = new bh0(1, this);
                this.e = bh0Var;
                if (!this.a) {
                    this.a = true;
                    context.getContentResolver().registerContentObserver(Settings.System.getUriFor("accelerometer_rotation"), true, bh0Var);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.lc1
    public void a(mc1 mc1Var) {
        synchronized (this.c) {
            if (!mc1Var.s) {
                mc1Var.s = true;
                mc1Var.b();
            }
        }
    }

    @Override // defpackage.lc1
    public mc1 b() {
        nc1 uc1Var;
        nc1 sc1Var;
        mc1 mc1Var;
        synchronized (this.c) {
            try {
                ed edVar = (ed) this.b;
                int i = Build.VERSION.SDK_INT;
                if (i >= 29) {
                    edVar.getUniqueDrawingId();
                }
                if (i >= 29) {
                    sc1Var = new sc1();
                } else {
                    if (f) {
                        try {
                            uc1Var = new qc1((ed) this.b, new a00(), new zz());
                        } catch (Throwable unused) {
                            f = false;
                            uc1Var = new uc1(g((ed) this.b));
                        }
                    } else {
                        uc1Var = new uc1(g((ed) this.b));
                    }
                    sc1Var = uc1Var;
                }
                mc1Var = new mc1(sc1Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        return mc1Var;
    }

    public void c(String str) {
        up3 up3Var = (up3) ((HashMap) this.b).get(str);
        if (up3Var == null) {
            xw.l(s82.q("springId ", str, " does not reference a registered spring"));
            return;
        }
        ((CopyOnWriteArraySet) this.c).add(up3Var);
        if (this.a) {
            this.a = false;
            kf kfVar = (kf) this.d;
            jf jfVar = kfVar.c;
            Choreographer choreographer = kfVar.b;
            if (kfVar.d) {
                return;
            }
            kfVar.d = true;
            kfVar.e = SystemClock.uptimeMillis();
            choreographer.removeFrameCallback(jfVar);
            choreographer.postFrameCallback(jfVar);
        }
    }

    public IOException d(boolean z, boolean z2, IOException iOException) {
        q13 q13Var = (q13) this.b;
        if (iOException != null) {
            l(iOException);
        }
        return q13Var.i(this, z2, z, iOException);
    }

    public up3 e() {
        up3 up3Var = new up3(this);
        HashMap map = (HashMap) this.b;
        String str = up3Var.c;
        if (map.containsKey(str)) {
            xw.l("spring is already registered");
            return null;
        }
        map.put(str, up3Var);
        return up3Var;
    }

    public d93 f() {
        int i;
        try {
            i = Settings.System.getInt(((Context) this.b).getContentResolver(), "accelerometer_rotation");
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
            i = 0;
        }
        if (i == 1) {
            return d93.c;
        }
        int rotation = ((WindowManager) this.d).getDefaultDisplay().getRotation();
        d93 d93Var = d93.a;
        return rotation != 0 ? (rotation == 1 || (rotation != 2 && rotation == 3)) ? d93.b : d93Var : d93Var;
    }

    public wq0 g(ed edVar) {
        sa4 sa4Var = (sa4) this.d;
        if (sa4Var != null) {
            return sa4Var;
        }
        sa4 sa4Var2 = new sa4(edVar.getContext());
        sa4Var2.setClipChildren(false);
        sa4Var2.setClipToPadding(false);
        sa4Var2.setTag(R.id.hide_graphics_layer_in_inspector_tag, Boolean.TRUE);
        edVar.addView(sa4Var2, -1);
        this.d = sa4Var2;
        return sa4Var2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void h() throws Exception {
        TabLayout tabLayout = (TabLayout) this.b;
        ArrayList arrayList = tabLayout.b;
        tabLayout.f();
        p23 p23Var = (p23) this.e;
        if (p23Var != null) {
            int iA = p23Var.a();
            for (int i = 0; i < iA; i++) {
                tw3 tw3VarE = tabLayout.e();
                ts3 ts3Var = (ts3) ((qs3) this.d).b;
                if (i == 0) {
                    tw3VarE.b(ts3Var.v(R.string.slider));
                    tw3VarE.a(R.drawable.nav_style_creator_slider);
                } else if (i == 1) {
                    tw3VarE.b(ts3Var.v(R.string.slider_layout));
                    tw3VarE.a(R.drawable.nav_style_creator_slider_layout);
                } else {
                    if (i != 2) {
                        throw new Exception(pk4.k(i, "Unexpected position: "));
                    }
                    tw3VarE.b(ts3Var.v(R.string.panel));
                    tw3VarE.a(R.drawable.nav_style_creator_panel);
                }
                int size = arrayList.size();
                if (tw3VarE.e != tabLayout) {
                    xw.l("Tab belongs to a different TabLayout.");
                    return;
                }
                tw3VarE.c = size;
                arrayList.add(size, tw3VarE);
                int size2 = arrayList.size();
                int i2 = -1;
                for (int i3 = size + 1; i3 < size2; i3++) {
                    if (((tw3) arrayList.get(i3)).c == tabLayout.a) {
                        i2 = i3;
                    }
                    ((tw3) arrayList.get(i3)).c = i3;
                }
                tabLayout.a = i2;
                vw3 vw3Var = tw3VarE.f;
                vw3Var.setSelected(false);
                vw3Var.setActivated(false);
                sw3 sw3Var = tabLayout.d;
                int i4 = tw3VarE.c;
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
                if (tabLayout.D == 1 && tabLayout.A == 0) {
                    layoutParams.width = 0;
                    layoutParams.weight = 1.0f;
                } else {
                    layoutParams.width = -2;
                    layoutParams.weight = 0.0f;
                }
                sw3Var.addView(vw3Var, i4, layoutParams);
            }
            if (iA > 0) {
                int iMin = Math.min(((ViewPager2) this.c).getCurrentItem(), tabLayout.getTabCount() - 1);
                if (iMin != tabLayout.getSelectedTabPosition()) {
                    tabLayout.g((iMin < 0 || iMin >= tabLayout.getTabCount()) ? null : (tw3) arrayList.get(iMin), true);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int i(l92 l92Var, ed edVar, boolean z) {
        Object[] objArr;
        int i;
        int i2;
        ef1 ef1Var = (ef1) this.c;
        hf1 hf1Var = (hf1) this.e;
        if (this.a) {
            return 0;
        }
        try {
            this.a = true;
            xg0 xg0VarT = ((io2) this.d).t(l92Var, edVar);
            p02 p02Var = (p02) xg0VarT.b;
            int iJ = p02Var.j();
            for (int i3 = 0; i3 < iJ; i3++) {
                ot2 ot2Var = (ot2) p02Var.k(i3);
                if (!ot2Var.d && !ot2Var.h) {
                }
                objArr = false;
                break;
            }
            objArr = true;
            int iJ2 = p02Var.j();
            for (int i4 = 0; i4 < iJ2; i4++) {
                ot2 ot2Var2 = (ot2) p02Var.k(i4);
                if (objArr != false || as4.f(ot2Var2)) {
                    ((du1) this.b).v(ot2Var2.c, (hf1) this.e, ot2Var2.i, true);
                    if (!hf1Var.a.h()) {
                        ef1Var.a(ot2Var2.a, hf1Var, as4.f(ot2Var2));
                        hf1Var.clear();
                    }
                }
            }
            boolean zB = ef1Var.b(xg0VarT, z);
            int iJ3 = p02Var.j();
            int i5 = 0;
            while (true) {
                if (i5 >= iJ3) {
                    i = 0;
                    break;
                }
                ot2 ot2Var3 = (ot2) p02Var.k(i5);
                if (!hh2.a(as4.D(ot2Var3, true), 0L) && ot2Var3.a()) {
                    i = 1;
                    break;
                }
                i5++;
            }
            int iJ4 = p02Var.j();
            int i6 = 0;
            while (true) {
                if (i6 >= iJ4) {
                    i2 = 0;
                    break;
                }
                if (((ot2) p02Var.k(i6)).a()) {
                    i2 = 1;
                    break;
                }
                i6++;
            }
            int i7 = (zB ? 1 : 0) | (i << 1) | (i2 << 2);
            this.a = false;
            return i7;
        } catch (Throwable th) {
            this.a = false;
            throw th;
        }
    }

    public y63 j(boolean z) throws IOException {
        try {
            y63 y63VarE = ((tx0) this.d).e(z);
            if (y63VarE == null) {
                return y63VarE;
            }
            y63VarE.m = this;
            return y63VarE;
        } catch (IOException e) {
            l(e);
            throw e;
        }
    }

    public void k() throws CameraAccessException {
        boolean z = !this.a;
        if (((Context) this.b).getPackageManager().hasSystemFeature("android.hardware.camera.flash")) {
            this.a = z;
            CameraManager cameraManager = (CameraManager) this.d;
            if (cameraManager == null) {
                um1.w("cameraManager");
                throw null;
            }
            String[] cameraIdList = cameraManager.getCameraIdList();
            cameraIdList.getClass();
            if (cameraIdList.length == 0) {
                return;
            }
            cameraManager.setTorchMode(cameraIdList[0], z);
        }
    }

    public void l(IOException iOException) {
        this.a = true;
        ((ux0) this.c).b(iOException);
        t13 t13VarF = ((tx0) this.d).f();
        q13 q13Var = (q13) this.b;
        synchronized (t13VarF) {
            try {
                if (!(iOException instanceof ur3)) {
                    if (!(t13VarF.g != null) || (iOException instanceof qb0)) {
                        t13VarF.j = true;
                        if (t13VarF.m == 0) {
                            t13.d(q13Var.a, t13VarF.b, iOException);
                            t13VarF.l++;
                        }
                    }
                } else if (((ur3) iOException).a == 8) {
                    int i = t13VarF.n + 1;
                    t13VarF.n = i;
                    if (i > 1) {
                        t13VarF.j = true;
                        t13VarF.l++;
                    }
                } else if (((ur3) iOException).a != 9 || !q13Var.m) {
                    t13VarF.j = true;
                    t13VarF.l++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public oe(kf kfVar) {
        this.b = new HashMap();
        this.c = new CopyOnWriteArraySet();
        this.e = new CopyOnWriteArraySet();
        this.a = true;
        this.d = kfVar;
        kfVar.a = this;
    }
}
