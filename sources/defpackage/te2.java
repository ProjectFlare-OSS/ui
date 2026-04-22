package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.volumepanel.app.ui.TransparentActivity;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class te2 implements w72, se0, ai2, n82, gr, vt, yy, uw0, xy0, m7, o73 {
    public static final ca1 c = new ca1(1);
    public static final aa5 d = new aa5(23);
    public final /* synthetic */ int a;
    public Object b;

    public te2(int i) {
        z82 z82Var;
        this.a = i;
        switch (i) {
            case 2:
                int i2 = fb5.a;
                tc4 tc4Var = new tc4(9, new wf5[]{ke1.w, d});
                Charset charset = wd5.a;
                this.b = tc4Var;
                break;
            case 10:
                break;
            case 18:
                this.b = new ConcurrentHashMap(16);
                break;
            case 25:
                this.b = new ArrayList(20);
                break;
            case 26:
                y22 y22Var = new y22();
                this.b = y22Var;
                if (!y22Var.b) {
                    if (y22Var.c) {
                        ru2.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    y22Var.a();
                    y22Var.c = true;
                    break;
                }
                break;
            default:
                qy2 qy2Var = qy2.c;
                try {
                    z82Var = (z82) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    z82Var = c;
                }
                z82[] z82VarArr = {ca1.b, z82Var};
                b32 b32Var = new b32();
                b32Var.a = z82VarArr;
                Charset charset2 = nm1.a;
                this.b = b32Var;
                break;
        }
    }

    public static String s(String str, mz0 mz0Var, boolean z) {
        String strConcat = mz0Var.a;
        if (z) {
            strConcat = ".temp".concat(strConcat);
        }
        String strReplaceAll = str.replaceAll("\\W+", "");
        int length = 242 - strConcat.length();
        if (strReplaceAll.length() > length) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(strReplaceAll.getBytes());
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    sb.append(String.format("%02x", Byte.valueOf(b)));
                }
                strReplaceAll = sb.toString();
            } catch (NoSuchAlgorithmException unused) {
                strReplaceAll = strReplaceAll.substring(0, length);
            }
        }
        return s82.q("lottie_cache_", strReplaceAll, strConcat);
    }

    public File A(String str, InputStream inputStream, mz0 mz0Var) throws IOException {
        File file = new File(x(), s(str, mz0Var, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[UserMetadata.MAX_ATTRIBUTE_SIZE];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } finally {
            inputStream.close();
        }
    }

    @Override // defpackage.gr
    public void a(pb0 pb0Var) {
        boolean z = pb0Var.g == 0;
        ir irVar = (ir) this.b;
        if (z) {
            irVar.getRemoteService(null, irVar.getScopes());
        } else if (irVar.zzl() != null) {
            irVar.zzl().onConnectionFailed(pb0Var);
        }
    }

    @Override // defpackage.w72
    public boolean b(y72 y72Var, MenuItem menuItem) {
        b5 b5Var = ((ActionMenuView) this.b).z;
        if (b5Var == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((s42) b5Var).b).G.c).iterator();
        while (it.hasNext()) {
            if (((g71) it.next()).a.o()) {
                return true;
            }
        }
        return false;
    }

    public void c(String str, String str2) {
        str.getClass();
        str2.getClass();
        sg0.m(str);
        sg0.o(str2, str);
        o(str, str2);
    }

    @Override // defpackage.n82
    public void d(y72 y72Var, boolean z) {
        pi piVar;
        qi qiVar = (qi) this.b;
        y72 y72VarK = y72Var.k();
        int i = 0;
        boolean z2 = y72VarK != y72Var;
        if (z2) {
            y72Var = y72VarK;
        }
        pi[] piVarArr = qiVar.K;
        int length = piVarArr != null ? piVarArr.length : 0;
        while (true) {
            if (i < length) {
                piVar = piVarArr[i];
                if (piVar != null && piVar.h == y72Var) {
                    break;
                } else {
                    i++;
                }
            } else {
                piVar = null;
                break;
            }
        }
        if (piVar != null) {
            if (!z2) {
                qiVar.r(piVar, z);
            } else {
                qiVar.p(piVar.a, piVar, y72VarK);
                qiVar.r(piVar, true);
            }
        }
    }

    @Override // defpackage.vt
    public void e(zt ztVar) {
        ztVar.getClass();
        int i = ztVar.a;
        String str = ztVar.c;
        str.getClass();
        uk5 uk5Var = st.s;
        Log.d("st", "onBillingSetupFinished: " + i + " " + str);
        st stVar = (st) this.b;
        if (i != 0) {
            st.g(stVar);
            return;
        }
        stVar.e = 1000L;
        mk5.T(cb1.a, null, new lt(stVar, null, 0), 3);
    }

    @Override // defpackage.yy
    public Type f() {
        return (Type) this.b;
    }

    @Override // defpackage.m7
    public void g(int i) {
        switch (this.a) {
            case 23:
                ((f91) this.b).invoke(Integer.valueOf(i), Boolean.TRUE, Boolean.FALSE);
                break;
            default:
                ((kh0) this.b).e(i, false);
                break;
        }
    }

    @Override // defpackage.zy2
    public Object get() {
        String packageName = ((Context) ((zy2) this.b).get()).getPackageName();
        if (packageName != null) {
            return packageName;
        }
        ki4.q("Cannot return null from a non-@Nullable @Provides method");
        return null;
    }

    @Override // defpackage.yy
    public Object h(qh2 qh2Var) {
        r70 r70Var = new r70(qh2Var);
        qh2Var.b(new wa1(13, r70Var));
        return r70Var;
    }

    @Override // defpackage.uw0
    public Object i(String str) {
        ww0 ww0Var = (ww0) this.b;
        String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL"};
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (int i2 = 0; i2 < 2; i2++) {
            Provider provider = Security.getProvider(strArr[i2]);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        int size = arrayList.size();
        Exception exc = null;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            try {
                return ww0Var.e(str, (Provider) obj);
            } catch (Exception e) {
                if (exc == null) {
                    exc = e;
                }
            }
        }
        return ww0Var.e(str, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ai2
    public ue4 j(View view, ue4 ue4Var) {
        int i = 0;
        switch (this.a) {
            case 5:
                AppBarLayout appBarLayout = (AppBarLayout) this.b;
                ue4 ue4Var2 = appBarLayout.getFitsSystemWindows() ? ue4Var : null;
                if (!Objects.equals(appBarLayout.g, ue4Var2)) {
                    appBarLayout.g = ue4Var2;
                    if (appBarLayout.x != null && appBarLayout.getTopInset() > 0) {
                        i = 1;
                    }
                    appBarLayout.setWillNotDraw(i ^ 1);
                    appBarLayout.requestLayout();
                }
                break;
            case 11:
                nv nvVar = (nv) this.b;
                mv mvVar = nvVar.n;
                if (mvVar != null) {
                    nvVar.g.Z.remove(mvVar);
                }
                mv mvVar2 = new mv(nvVar.j, ue4Var);
                nvVar.n = mvVar2;
                mvVar2.e(nvVar.getWindow());
                BottomSheetBehavior bottomSheetBehavior = nvVar.g;
                mv mvVar3 = nvVar.n;
                ArrayList arrayList = bottomSheetBehavior.Z;
                if (!arrayList.contains(mvVar3)) {
                    arrayList.add(mvVar3);
                }
                break;
            default:
                re4 re4Var = ue4Var.a;
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.b;
                if (!Objects.equals(coordinatorLayout.n, ue4Var)) {
                    coordinatorLayout.n = ue4Var;
                    boolean z = ue4Var.d() > 0;
                    coordinatorLayout.o = z;
                    coordinatorLayout.setWillNotDraw(!z && coordinatorLayout.getBackground() == null);
                    if (!re4Var.n()) {
                        int childCount = coordinatorLayout.getChildCount();
                        while (i < childCount) {
                            View childAt = coordinatorLayout.getChildAt(i);
                            WeakHashMap weakHashMap = s94.a;
                            if (!childAt.getFitsSystemWindows() || ((pe0) childAt.getLayoutParams()).a == null || !re4Var.n()) {
                                i++;
                            }
                        }
                    }
                    coordinatorLayout.requestLayout();
                }
                break;
        }
        return ue4Var;
    }

    @Override // defpackage.vt
    public void k() {
        uk5 uk5Var = st.s;
        Log.d("st", "onBillingServiceDisconnected");
        st.g((st) this.b);
    }

    @Override // defpackage.n82
    public boolean l(y72 y72Var) {
        Window.Callback callback;
        qi qiVar = (qi) this.b;
        if (y72Var != y72Var.k() || !qiVar.E || (callback = qiVar.l.getCallback()) == null || qiVar.P) {
            return true;
        }
        callback.onMenuOpened(108, y72Var);
        return true;
    }

    @Override // defpackage.m7
    public void m(int i) {
        switch (this.a) {
            case 23:
                ((f91) this.b).invoke(Integer.valueOf(i), Boolean.TRUE, Boolean.FALSE);
                break;
            default:
                ((kh0) this.b).e(i, false);
                break;
        }
    }

    @Override // defpackage.w72
    public void n(y72 y72Var) {
        io2 io2Var = ((ActionMenuView) this.b).u;
        if (io2Var != null) {
            io2Var.n(y72Var);
        }
    }

    public void o(String str, String str2) {
        str.getClass();
        str2.getClass();
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.add(str);
        arrayList.add(bs3.i0(str2).toString());
    }

    public void p(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (str.length() <= 0) {
            xw.l("name is empty");
            return;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ('!' > cCharAt || cCharAt >= 127) {
                xw.o(k74.g("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str));
                return;
            }
        }
        o(str, str2);
    }

    public ge1 q() {
        return new ge1((String[]) ((ArrayList) this.b).toArray(new String[0]));
    }

    public void r(nr1 nr1Var) {
        fc4 fc4Var;
        nr1Var.getClass();
        MyAccessibilityService myAccessibilityService = (MyAccessibilityService) this.b;
        if (as4.C(myAccessibilityService.d, myAccessibilityService)) {
            if (myAccessibilityService.m || myAccessibilityService.n != 1) {
                eo2 eo2Var = myAccessibilityService.b;
                Integer num = null;
                vo2 vo2VarC = eo2Var != null ? eo2Var.g().c() : null;
                int iOrdinal = nr1Var.ordinal();
                int i = 0;
                if (iOrdinal == 0) {
                    if (vo2VarC != null) {
                        vo2VarC.p(nr1Var);
                    }
                    int iOrdinal2 = myAccessibilityService.d.ordinal();
                    if (iOrdinal2 != 4) {
                        if (iOrdinal2 != 6) {
                            int iY = as4.y(myAccessibilityService.d);
                            Integer numValueOf = Integer.valueOf(iY);
                            try {
                                fc4 fc4Var2 = myAccessibilityService.g;
                                fc4Var2.getClass();
                                fc4Var2.b.adjustStreamVolume(iY, 1, 0);
                            } catch (SecurityException unused) {
                                eo2 eo2Var2 = myAccessibilityService.b;
                                if (eo2Var2 != null) {
                                    eo2Var2.e(null);
                                }
                                int i2 = TransparentActivity.A;
                                nl1.N(myAccessibilityService);
                            }
                            num = numValueOf;
                        } else {
                            m00 m00Var = myAccessibilityService.h;
                            m00Var.getClass();
                            MediaController mediaController = (MediaController) m00Var.g;
                            if (mediaController != null) {
                                mediaController.adjustVolume(1, 0);
                            }
                            m00Var.c();
                        }
                        i = 1;
                    } else {
                        try {
                            ww wwVar = myAccessibilityService.f;
                            wwVar.getClass();
                            wwVar.c(wwVar.b() + wwVar.d);
                            int iB = wwVar.b();
                            Iterator it = ((CopyOnWriteArrayList) wwVar.f).iterator();
                            while (it.hasNext()) {
                                ((vn2) it.next()).a.g().e(new un2(iB, wwVar.c, i));
                            }
                        } catch (IllegalArgumentException e) {
                            Log.e("VolumeStyles", "", e);
                            FirebaseCrashlytics.getInstance().recordException(e);
                        } catch (SecurityException unused2) {
                            eo2 eo2Var3 = myAccessibilityService.b;
                            if (eo2Var3 != null) {
                                eo2Var3.e(null);
                            }
                            int i3 = TransparentActivity.A;
                            nl1.O(myAccessibilityService);
                        }
                    }
                } else {
                    if (iOrdinal != 1) {
                        return;
                    }
                    if (vo2VarC != null) {
                        vo2VarC.p(nr1Var);
                    }
                    int iOrdinal3 = myAccessibilityService.d.ordinal();
                    if (iOrdinal3 == 4) {
                        try {
                            ww wwVar2 = myAccessibilityService.f;
                            wwVar2.getClass();
                            wwVar2.c(wwVar2.b() - wwVar2.d);
                            int iB2 = wwVar2.b();
                            Iterator it2 = ((CopyOnWriteArrayList) wwVar2.f).iterator();
                            while (it2.hasNext()) {
                                ((vn2) it2.next()).a.g().e(new un2(iB2, wwVar2.c, i));
                            }
                        } catch (IllegalArgumentException e2) {
                            Log.e("VolumeStyles", "", e2);
                            FirebaseCrashlytics.getInstance().recordException(e2);
                        } catch (SecurityException unused3) {
                            eo2 eo2Var4 = myAccessibilityService.b;
                            if (eo2Var4 != null) {
                                eo2Var4.e(null);
                            }
                            int i4 = TransparentActivity.A;
                            nl1.O(myAccessibilityService);
                        }
                    } else if (iOrdinal3 != 6) {
                        int iY2 = as4.y(myAccessibilityService.d);
                        Integer numValueOf2 = Integer.valueOf(iY2);
                        try {
                            fc4 fc4Var3 = myAccessibilityService.g;
                            fc4Var3.getClass();
                            fc4Var3.b.adjustStreamVolume(iY2, -1, 0);
                        } catch (SecurityException unused4) {
                            eo2 eo2Var5 = myAccessibilityService.b;
                            if (eo2Var5 != null) {
                                eo2Var5.e(null);
                            }
                            int i5 = TransparentActivity.A;
                            nl1.N(myAccessibilityService);
                        }
                        i = 1;
                        num = numValueOf2;
                    } else {
                        m00 m00Var2 = myAccessibilityService.h;
                        m00Var2.getClass();
                        MediaController mediaController2 = (MediaController) m00Var2.g;
                        if (mediaController2 != null) {
                            mediaController2.adjustVolume(-1, 0);
                        }
                        m00Var2.c();
                        i = 1;
                    }
                }
                if (Build.VERSION.SDK_INT > 33 && num != null && (fc4Var = myAccessibilityService.g) != null) {
                    int iIntValue = num.intValue();
                    fc4Var.b(iIntValue, fc4Var.d(iIntValue, true));
                }
                if (i != 0) {
                    myAccessibilityService.d();
                }
            }
        }
    }

    public File t(String str) {
        File file = new File(x(), s(str, mz0.b, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(x(), s(str, mz0.c, false));
        if (file2.exists()) {
            return file2;
        }
        File file3 = new File(x(), s(str, mz0.d, false));
        if (file3.exists()) {
            return file3;
        }
        return null;
    }

    public void u() {
        ((y61) this.b).i.O();
    }

    public void v(zt ztVar) {
        q70 q70Var = (q70) this.b;
        ztVar.getClass();
        q70Var.N(ztVar);
    }

    public void w(nr1 nr1Var) throws Exception {
        MyAccessibilityService myAccessibilityService = (MyAccessibilityService) this.b;
        eo2 eo2Var = myAccessibilityService.b;
        eo2Var.getClass();
        tn2 tn2VarN = eo2Var.g().n();
        if (tn2VarN == tn2.a || tn2VarN == tn2.d) {
            myAccessibilityService.n = 1;
        } else {
            myAccessibilityService.n++;
        }
        eo2 eo2Var2 = myAccessibilityService.b;
        eo2Var2.getClass();
        eo2Var2.i();
        eo2 eo2Var3 = myAccessibilityService.b;
        eo2Var3.getClass();
        eo2Var3.v.removeCallbacks(eo2Var3.w);
        eo2Var3.u = false;
    }

    public File x() {
        File file = new File(((Context) ((g7) this.b).b).getCacheDir(), "lottie_network_cache");
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public void y(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        int i = 0;
        while (i < arrayList.size()) {
            if (str.equalsIgnoreCase((String) arrayList.get(i))) {
                arrayList.remove(i);
                arrayList.remove(i);
                i -= 2;
            }
            i += 2;
        }
    }

    public void z(int i, Object obj, nd3 nd3Var) {
        c50 c50Var = (c50) this.b;
        c50Var.B(i, 3);
        nd3Var.i((y1) obj, c50Var.a);
        c50Var.B(i, 4);
    }

    public te2(ir irVar) {
        this.a = 8;
        Objects.requireNonNull(irVar);
        this.b = irVar;
    }

    public te2(c50 c50Var) {
        this.a = 13;
        nm1.a(c50Var, "output");
        this.b = c50Var;
        c50Var.a = this;
    }

    public te2(boolean z) {
        this.a = 7;
        this.b = new AtomicBoolean(z);
    }

    public te2(int i, long j) {
        this.a = 16;
        TimeUnit.MINUTES.getClass();
        this.b = new u13(lx3.h, i, j);
    }

    public te2(ConstraintLayout constraintLayout, LinearLayout linearLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        this.a = 19;
        this.b = constraintLayout;
    }

    public /* synthetic */ te2(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
