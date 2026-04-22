package defpackage;

import ads_mobile_sdk.r91;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.ContentInfo;
import android.view.MenuItem;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.appbar.AppBarLayout;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.app.ui.views.PanelPreviewHolder;
import com.tombayley.volumepanel.service.ui.panels.PanelMIUI;
import com.tombayley.volumepanel.service.ui.shortcuts.PanelShortcuts;
import java.io.Closeable;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b93 implements pd0, a82, q40, nz, yy, rd0, xy0, uw0, wy0, o5, f6, bz {
    public static b93 c;
    public static final b93 e;
    public static volatile b93 g;
    public static final aa1 h;
    public final /* synthetic */ int a;
    public Object b;
    public static final c93 d = new c93(0, 0, 0, false, false);
    public static final Object f = new Object();
    public static final ba5 i = new ba5(28);

    static {
        int i2 = 1;
        e = new b93(i2, new float[]{0.8951f, -0.7502f, 0.0389f, 0.2664f, 1.7135f, -0.0685f, -0.1614f, 0.0367f, 1.0296f});
        h = new aa1(i2);
    }

    public b93(int i2) {
        x82 x82Var;
        this.a = i2;
        switch (i2) {
            case 3:
                ny2 ny2Var = ny2.c;
                try {
                    x82Var = (x82) Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    x82Var = h;
                }
                x82[] x82VarArr = {aa1.b, x82Var};
                z22 z22Var = new z22();
                z22Var.a = x82VarArr;
                Charset charset = lm1.a;
                this.b = z22Var;
                break;
            case 4:
                int i3 = ot5.a;
                tc4 tc4Var = new tc4(12, new sw5[]{xm5.k, i});
                Charset charset2 = tv5.a;
                this.b = tc4Var;
                break;
            case 16:
                this.b = new ArrayList();
                break;
            case 23:
                this.b = null;
                break;
            case 24:
                this.b = new AtomicBoolean(false);
                break;
            case 28:
                this.b = new HashSet();
                break;
            default:
                this.b = new ConcurrentHashMap();
                break;
        }
    }

    public static synchronized b93 q() {
        try {
            if (c == null) {
                c = new b93(0, false);
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public static b93 r() {
        if (g == null) {
            synchronized (f) {
                try {
                    if (g == null) {
                        g = new b93(2);
                    }
                } finally {
                }
            }
        }
        b93 b93Var = g;
        n95.j(b93Var);
        return b93Var;
    }

    @Override // defpackage.q40
    public void a(Closeable closeable, Throwable th, Throwable th2) {
        if (th == th2) {
            return;
        }
        try {
            ((Method) this.b).invoke(th, th2);
        } catch (Throwable unused) {
            m40.a.log(Level.WARNING, "Suppressing exception thrown when closing " + closeable, th2);
        }
    }

    @Override // defpackage.rd0
    public void b(Uri uri) {
        ((ContentInfo.Builder) this.b).setLinkUri(uri);
    }

    @Override // defpackage.rd0
    public ud0 build() {
        return new ud0(new wa1(((ContentInfo.Builder) this.b).build()));
    }

    @Override // defpackage.a82
    public void c(y72 y72Var, MenuItem menuItem) {
        ((i00) this.b).g.removeCallbacksAndMessages(y72Var);
    }

    @Override // defpackage.nz
    public void d(Typeface typeface) {
        f50 f50Var = (f50) this.b;
        if (f50Var.z(typeface)) {
            f50Var.l(false);
        }
    }

    @Override // defpackage.o5
    public void e(Object obj) {
        n5 n5Var = (n5) obj;
        m71 m71Var = (m71) this.b;
        j71 j71Var = (j71) m71Var.C.pollFirst();
        if (j71Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = j71Var.a;
        int i2 = j71Var.b;
        w61 w61VarU = m71Var.c.u(str);
        if (w61VarU != null) {
            w61VarU.D(i2, n5Var.a, n5Var.b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // defpackage.yy
    public Type f() {
        return (Type) this.b;
    }

    @Override // defpackage.rd0
    public void g(int i2) {
        ((ContentInfo.Builder) this.b).setFlags(i2);
    }

    @Override // defpackage.zy2
    public Object get() {
        switch (this.a) {
            case 18:
                return new s15((Context) ((ml1) this.b).a, new p14(3), new k14(2), 17);
            default:
                a11 a11Var = (a11) ((u3) this.b).a;
                a11Var.getClass();
                mh3 mh3Var = mh3.a;
                return mh3.a(a11Var);
        }
    }

    @Override // defpackage.yy
    public Object h(qh2 qh2Var) {
        r70 r70Var = new r70(qh2Var);
        qh2Var.b(new ye2(13, r70Var));
        return r70Var;
    }

    @Override // defpackage.uw0
    public Object i(String str) throws GeneralSecurityException {
        String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (int i3 = 0; i3 < 3; i3++) {
            Provider provider = Security.getProvider(strArr[i3]);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        int size = arrayList.size();
        Exception exc = null;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            try {
                return ((ww0) this.b).e(str, (Provider) obj);
            } catch (Exception e2) {
                if (exc == null) {
                    exc = e2;
                }
            }
        }
        throw new GeneralSecurityException("No good Provider found.", exc);
    }

    public void j(Path path) {
        ArrayList arrayList = (ArrayList) this.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            o34 o34Var = (o34) arrayList.get(size);
            Matrix matrix = r74.a;
            if (o34Var != null && !o34Var.a) {
                r74.a(path, o34Var.d.l() / 100.0f, o34Var.e.l() / 100.0f, o34Var.f.l() / 360.0f);
            }
        }
    }

    @Override // defpackage.a82
    public void k(y72 y72Var, b82 b82Var) {
        i00 i00Var = (i00) this.b;
        Handler handler = i00Var.g;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = i00Var.i;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (y72Var == ((h00) arrayList.get(i2)).b) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == -1) {
            return;
        }
        int i3 = i2 + 1;
        handler.postAtTime(new g00(this, i3 < arrayList.size() ? (h00) arrayList.get(i3) : null, b82Var, y72Var, 0), y72Var, SystemClock.uptimeMillis() + 200);
    }

    public vo2 l() {
        vo2 vo2Var = ((MainActivity) this.b).F;
        if (vo2Var != null) {
            return vo2Var;
        }
        return null;
    }

    @Override // defpackage.bz
    public void m(vy vyVar, z63 z63Var) {
        ((rz) this.b).resumeWith(z63Var);
    }

    @Override // defpackage.f6
    public void n(Object obj) {
        r91 r91Var = (r91) obj;
        r91Var.getClass();
        tm1 tm1Var = (tm1) this.b;
        tm1Var.b = r91Var;
        r91Var.setAdEventCallback(tm1Var.f);
        tm1Var.c = false;
    }

    @Override // defpackage.f6
    public void o(zy1 zy1Var) {
        zy1Var.getClass();
        tm1 tm1Var = (tm1) this.b;
        tm1Var.b = null;
        tm1Var.c = false;
        Objects.toString(zy1Var.k);
    }

    @Override // defpackage.bz
    public void p(vy vyVar, Throwable th) {
        ((rz) this.b).resumeWith(new i73(th));
    }

    public void s(zt ztVar, String str) {
        q70 q70Var = (q70) this.b;
        ztVar.getClass();
        q70Var.N(new kd0(ztVar, str));
    }

    @Override // defpackage.rd0
    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.b).setExtras(bundle);
    }

    public void t(View view) {
        if (view.getParent() != null) {
            view.setVisibility(8);
        }
        ((ks) this.b).a(0);
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "Bradford";
            default:
                return super.toString();
        }
    }

    public void u(ut3 ut3Var, boolean z) {
        ut3Var.getClass();
        MainActivity mainActivity = (MainActivity) this.b;
        mainActivity.J = z;
        vo2 vo2Var = mainActivity.F;
        if (vo2Var == null) {
            um1.w("panelStyle");
            throw null;
        }
        if (ut3Var == vo2Var.getStyle()) {
            return;
        }
        eo2 eo2Var = eo2.O;
        if (eo2Var != null) {
            eo2Var.j(ut3Var);
        }
        mainActivity.C(ut3Var);
        uf1 uf1Var = mainActivity.C;
        if (uf1Var == null) {
            um1.w("viewModel");
            throw null;
        }
        if (uf1Var.c().d() != null) {
            vo2 vo2Var2 = mainActivity.F;
            if (vo2Var2 == null) {
                um1.w("panelStyle");
                throw null;
            }
            PanelShortcuts panelShortcuts = vo2Var2.getPanelShortcuts();
            uf1 uf1Var2 = mainActivity.C;
            if (uf1Var2 == null) {
                um1.w("viewModel");
                throw null;
            }
            Object objD = uf1Var2.c().d();
            objD.getClass();
            panelShortcuts.setItems((List) objD);
        }
        SharedPreferences sharedPreferences = mainActivity.getSharedPreferences(lv2.b(mainActivity), 0);
        sharedPreferences.getClass();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        ut3 ut3Var2 = xt3.a;
        editorEdit.putString("slider_style", xt3.y(ut3Var, "slider_style")).apply();
        List<qc3> listZ = mainActivity.m().c.z();
        listZ.getClass();
        for (qc3 qc3Var : listZ) {
            if (qc3Var instanceof o22) {
                ((o22) qc3Var).k(ut3Var);
            }
        }
        j5 j5Var = mainActivity.E;
        if (j5Var == null) {
            um1.w("binding");
            throw null;
        }
        ((AppBarLayout) j5Var.c).setExpanded(true);
    }

    public void v(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b;
        if ((serviceConnection instanceof ur5) || !concurrentHashMap.containsKey(serviceConnection)) {
            try {
                context.unbindService(serviceConnection);
            } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
            }
        } else {
            try {
                try {
                    context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
                }
            } finally {
                concurrentHashMap.remove(serviceConnection);
            }
        }
    }

    public void w(ut3 ut3Var) {
        pw2 pw2Var;
        ut3Var.getClass();
        MainActivity mainActivity = (MainActivity) this.b;
        int i2 = MainActivity.S;
        it3 it3Var = (it3) mainActivity.v(it3.class);
        if (it3Var == null || (pw2Var = it3Var.Y) == null) {
            return;
        }
        int i3 = 0;
        for (Object obj : pw2Var.d) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                ei4.A();
                throw null;
            }
            qw2 qw2Var = (qw2) obj;
            if (qw2Var.a == 0) {
                Object obj2 = qw2Var.b;
                obj2.getClass();
                if (((yy3) obj2).a == ut3Var) {
                    LinearLayoutManager linearLayoutManager = it3Var.Z;
                    if (linearLayoutManager == null) {
                        um1.w("layoutManager");
                        throw null;
                    }
                    View viewB = linearLayoutManager.B(i3);
                    if (viewB != null && !(viewB instanceof PanelPreviewHolder)) {
                        ClassCastException classCastException = new ClassCastException("updateStyleSettingsForPanel: expected PanelPreviewHolder at index " + i3 + " but got " + viewB.getClass().getSimpleName());
                        Log.e("VolumeStyles", "", classCastException);
                        FirebaseCrashlytics.getInstance().recordException(classCastException);
                    }
                    PanelPreviewHolder panelPreviewHolder = viewB instanceof PanelPreviewHolder ? (PanelPreviewHolder) viewB : null;
                    pw2 pw2Var2 = it3Var.Y;
                    if (pw2Var2 == null) {
                        um1.w("adapter");
                        throw null;
                    }
                    vo2 panel = panelPreviewHolder != null ? panelPreviewHolder.getPanel() : null;
                    if (panel == null) {
                        panel = (vo2) pw2Var2.j.get(ut3Var);
                    }
                    if (panel == null) {
                        pw2 pw2Var3 = it3Var.Y;
                        if (pw2Var3 != null) {
                            pw2Var3.e(i3);
                            return;
                        } else {
                            um1.w("adapter");
                            throw null;
                        }
                    }
                    panel.a(false);
                    panel.G();
                    if (ow2.a[panel.getStyle().ordinal()] == 2) {
                        ((PanelMIUI) panel).setUseOriginalStyle(false);
                        return;
                    }
                    return;
                }
            }
            i3 = i4;
        }
    }

    public boolean x(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i2, Executor executor) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((jh4.a(context).b(0, packageName).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof ur5) {
            if (executor == null) {
                executor = null;
            }
            return (Build.VERSION.SDK_INT < 29 || executor == null) ? context.bindService(intent, serviceConnection, i2) : context.bindService(intent, i2, executor, serviceConnection);
        }
        ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
        }
        if (executor == null) {
            executor = null;
        }
        try {
            boolean zBindService = (Build.VERSION.SDK_INT < 29 || executor == null) ? context.bindService(intent, serviceConnection, i2) : context.bindService(intent, i2, executor, serviceConnection);
            if (zBindService) {
                return zBindService;
            }
            return false;
        } finally {
            concurrentHashMap.remove(serviceConnection, serviceConnection);
        }
    }

    public /* synthetic */ b93(int i2, boolean z) {
        this.a = i2;
    }

    public /* synthetic */ b93(int i2, Object obj) {
        this.a = i2;
        this.b = obj;
    }

    public b93(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = 25;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new vk1(uri, clipDescription, uri2);
        } else {
            this.b = new bk1(uri, clipDescription, uri2, 1);
        }
    }

    public b93(ClipData clipData, int i2) {
        this.a = 17;
        this.b = qc.i(clipData, i2);
    }
}
