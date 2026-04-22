package defpackage;

import android.app.NotificationManager;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.button.MaterialButton;
import com.tombayley.volumepanel.app.ui.permissions.PermissionActivity;
import com.tombayley.volumepanel.service.ui.panels.PanelOneUi3Expanded;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperCustom;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperIOS;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperWave;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;
import org.chromium.support_lib_boundary.WebViewStartUpConfigBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class io2 implements oo2, ah3, zh1, rr2, zx2, d94, wy0, rm2, mb3, w72, n64, f4, WebViewStartUpConfigBoundaryInterface, rm3, fr, y64 {
    public final /* synthetic */ int a;
    public Object b;

    public io2(long[] jArr) {
        xb2 xb2Var;
        this.a = 12;
        if (jArr != null) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
            xb2Var = new xb2(jArrCopyOf.length);
            int i = xb2Var.b;
            if (i < 0) {
                ki4.o("");
                throw null;
            }
            if (jArrCopyOf.length != 0) {
                int length = jArrCopyOf.length + i;
                long[] jArr2 = xb2Var.a;
                if (jArr2.length < length) {
                    xb2Var.a = Arrays.copyOf(jArr2, Math.max(length, (jArr2.length * 3) / 2));
                }
                long[] jArr3 = xb2Var.a;
                int i2 = xb2Var.b;
                if (i != i2) {
                    bm.Z(jArr3, jArr3, jArrCopyOf.length + i, i, i2);
                }
                bm.Z(jArrCopyOf, jArr3, i, 0, jArrCopyOf.length);
                xb2Var.b += jArrCopyOf.length;
            }
        } else {
            xb2Var = new xb2(16);
        }
        this.b = xb2Var;
    }

    @Override // defpackage.y64
    public void a(y75 y75Var) {
        ((gc0) this.b).a(y75Var);
    }

    @Override // defpackage.w72
    public boolean b(y72 y72Var, MenuItem menuItem) {
        return false;
    }

    @Override // defpackage.zh1
    public vo2 c() {
        PanelOneUi3Expanded panelOneUi3Expanded = ((zo2) this.b).i;
        panelOneUi3Expanded.getClass();
        return panelOneUi3Expanded;
    }

    @Override // defpackage.rm3
    public void d() {
        switch (this.a) {
            case 24:
                ((WrapperCustom) this.b).k();
                break;
            case 25:
                WrapperIOS wrapperIOS = (WrapperIOS) this.b;
                int i = WrapperIOS.i0;
                wrapperIOS.m();
                break;
            default:
                WrapperWave wrapperWave = (WrapperWave) this.b;
                int i2 = WrapperWave.k0;
                wrapperWave.m();
                break;
        }
    }

    @Override // defpackage.d94
    public int e(View view) {
        return a.P(view) - ((ViewGroup.MarginLayoutParams) ((y23) view.getLayoutParams())).topMargin;
    }

    @Override // defpackage.f4
    public boolean f(View view) {
        k24 k24Var = (k24) this.b;
        int currentItem = ((ViewPager2) view).getCurrentItem() - 1;
        ViewPager2 viewPager2 = (ViewPager2) k24Var.e;
        if (viewPager2.r) {
            viewPager2.d(currentItem, true);
        }
        return true;
    }

    @Override // defpackage.d94
    public int g() {
        return ((a) this.b).getPaddingTop();
    }

    @Override // defpackage.zy2
    public Object get() {
        return new hh3((qh3) ((zy2) this.b).get());
    }

    @Override // org.chromium.support_lib_boundary.WebViewStartUpConfigBoundaryInterface
    public Executor getBackgroundExecutor() {
        return (Executor) ((rl5) this.b).c;
    }

    @Override // org.chromium.support_lib_boundary.WebViewStartUpConfigBoundaryInterface
    public Set getProfileNamesToLoad() {
        return (HashSet) ((rl5) this.b).d;
    }

    @Override // defpackage.mb3
    public lb3 h(String str) {
        str.getClass();
        wu3 wu3Var = (wu3) this.b;
        String databaseName = wu3Var.getDatabaseName();
        if (databaseName == null) {
            if (!str.equals(":memory:")) {
                xw.o(s82.q("This driver is configured to open an in-memory database but a file-based named '", str, "' was requested."));
                return null;
            }
        } else if (!databaseName.equals(str)) {
            int iX = bs3.X(databaseName, '/', 0, 6);
            if (iX != -1) {
                databaseName = databaseName.substring(iX + 1, databaseName.length());
            }
            int iX2 = bs3.X(str, '/', 0, 6);
            if (!databaseName.equals(iX2 == -1 ? str : str.substring(iX2 + 1, str.length()))) {
                throw new IllegalArgumentException(("This driver is configured to open a database named '" + wu3Var.getDatabaseName() + "' but '" + str + "' was requested.").toString());
            }
        }
        return new uu3(wu3Var.y());
    }

    @Override // defpackage.n64
    public FileChannel i() throws IOException {
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) this.b;
        if (parcelFileDescriptor.getStatSize() != -1) {
            return new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor).getChannel();
        }
        parcelFileDescriptor.close();
        xw.l("Not a file: ".concat(String.valueOf(parcelFileDescriptor)));
        return null;
    }

    @Override // defpackage.rr2
    public boolean j() {
        Object systemService = ((PermissionActivity) this.b).getApplicationContext().getSystemService("notification");
        systemService.getClass();
        return ((NotificationManager) systemService).isNotificationPolicyAccessGranted();
    }

    @Override // defpackage.zx2
    public void k() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // defpackage.zx2
    public void l(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.b).setResultCode(i);
    }

    @Override // defpackage.d94
    public int m() {
        a aVar = (a) this.b;
        return aVar.o - aVar.getPaddingBottom();
    }

    @Override // defpackage.w72
    public void n(y72 y72Var) {
        Toolbar toolbar = (Toolbar) this.b;
        y4 y4Var = toolbar.a.t;
        if (y4Var == null || !y4Var.j()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.G.c).iterator();
            while (it.hasNext()) {
                ((g71) it.next()).a.s();
            }
        }
    }

    @Override // defpackage.d94
    public View o(int i) {
        return ((a) this.b).F(i);
    }

    @Override // defpackage.fr
    public void onConnectionFailed(pb0 pb0Var) {
        ((pb1) this.b).onConnectionFailed(pb0Var);
    }

    @Override // defpackage.d94
    public int p(View view) {
        return a.J(view) + ((ViewGroup.MarginLayoutParams) ((y23) view.getLayoutParams())).bottomMargin;
    }

    @Override // defpackage.mb3
    public boolean q() {
        return true;
    }

    public a73 r() throws IOException {
        Object obj;
        Object obj2;
        jo2 jo2Var = (jo2) this.b;
        d73 d73Var = ((i63) jo2Var.d).c;
        s53 s53Var = (s53) jo2Var.c;
        mh2 mh2Var = (mh2) jo2Var.b;
        ai3 ai3Var = mh2Var.i;
        uj1 uj1Var = d73.a;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = ai3Var.get();
                    break;
                } catch (ExecutionException e) {
                    throw new IOException(e);
                }
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        UrlResponseInfo urlResponseInfo = (UrlResponseInfo) obj;
        ai3 ai3Var2 = mh2Var.e;
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj2 = ai3Var2.get();
                    break;
                } catch (ExecutionException e2) {
                    throw new IOException(e2);
                }
            } catch (InterruptedException unused2) {
                z2 = true;
            } catch (Throwable th2) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        y63 y63VarA = d73.a(s53Var, urlResponseInfo, (ap3) obj2);
        List listUnmodifiableList = Collections.unmodifiableList(mh2Var.k);
        List<String> urlChain = urlResponseInfo.getUrlChain();
        if (!listUnmodifiableList.isEmpty()) {
            if (!(urlChain.size() == listUnmodifiableList.size() + 1)) {
                xw.l("The number of redirects should be consistent across URLs and headers!");
                return null;
            }
            a73 a73VarA = null;
            for (int i = 0; i < listUnmodifiableList.size(); i++) {
                r53 r53VarA = s53Var.a();
                r53VarA.e(urlChain.get(i));
                y63 y63VarA2 = d73.a(r53VarA.a(), (UrlResponseInfo) listUnmodifiableList.get(i), null);
                if (a73VarA != null && a73VarA.g != null) {
                    xw.l("priorResponse.body != null");
                    return null;
                }
                y63VarA2.j = a73VarA;
                a73VarA = y63VarA2.a();
            }
            r53 r53VarA2 = s53Var.a();
            r53VarA2.e((String) n95.v(urlChain));
            y63VarA.a = r53VarA2.a();
            if (a73VarA != null && a73VarA.g != null) {
                xw.l("priorResponse.body != null");
                return null;
            }
            y63VarA.j = a73VarA;
        }
        return y63VarA.a();
    }

    public void s() {
        PanelOneUi3Expanded panelOneUi3Expanded = (PanelOneUi3Expanded) this.b;
        if (!panelOneUi3Expanded.u && panelOneUi3Expanded.getPanelShortcuts().getItemCount() == 0) {
            ConstraintLayout constraintLayout = panelOneUi3Expanded.a0;
            if (constraintLayout != null) {
                t83.E(constraintLayout, panelOneUi3Expanded.e0);
                return;
            } else {
                um1.w("cardConstraint");
                throw null;
            }
        }
        if (panelOneUi3Expanded.u) {
            return;
        }
        ConstraintLayout constraintLayout2 = panelOneUi3Expanded.a0;
        if (constraintLayout2 != null) {
            t83.E(constraintLayout2, panelOneUi3Expanded.f0);
        } else {
            um1.w("cardConstraint");
            throw null;
        }
    }

    @Override // org.chromium.support_lib_boundary.WebViewStartUpConfigBoundaryInterface
    public boolean shouldRunUiThreadStartUpTasks() {
        return ((rl5) this.b).b;
    }

    public xg0 t(l92 l92Var, ed edVar) {
        long j;
        boolean z;
        long jE;
        p02 p02Var = (p02) this.b;
        List list = (List) l92Var.b;
        p02 p02Var2 = new p02(list.size());
        int size = list.size();
        int i = 0;
        while (i < size) {
            qt2 qt2Var = (qt2) list.get(i);
            long j2 = qt2Var.a;
            pt2 pt2Var = (pt2) p02Var.c(j2);
            if (pt2Var == null) {
                j = qt2Var.b;
                jE = qt2Var.d;
                z = false;
            } else {
                long j3 = pt2Var.a;
                j = j3;
                z = pt2Var.c;
                jE = edVar.E(pt2Var.b);
            }
            long j4 = qt2Var.a;
            int i2 = i;
            List list2 = list;
            int i3 = size;
            p02Var2.h(new ot2(j4, qt2Var.b, qt2Var.d, qt2Var.e, qt2Var.f, j, jE, z, qt2Var.g, qt2Var.i, qt2Var.j, qt2Var.k), j4);
            boolean z2 = qt2Var.e;
            if (z2) {
                p02Var.h(new pt2(qt2Var.b, qt2Var.c, z2), j2);
            } else {
                p02Var.i(j2);
            }
            i = i2 + 1;
            list = list2;
            size = i3;
        }
        return new xg0(23, p02Var2, l92Var);
    }

    public String toString() {
        switch (this.a) {
            case 28:
                StringBuilder sb = new StringBuilder("1");
                for (sk5 sk5Var : sk5.values()) {
                    x35 x35Var = (x35) ((EnumMap) this.b).get(sk5Var);
                    if (x35Var == null) {
                        x35Var = x35.UNSET;
                    }
                    sb.append(x35Var.a);
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void u(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.q(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void v(defpackage.sk5 r2, int r3) {
        /*
            r1 = this;
            r0 = -30
            if (r3 == r0) goto L1e
            r0 = -20
            if (r3 == r0) goto L1b
            r0 = -10
            if (r3 == r0) goto L18
            if (r3 == 0) goto L1b
            r0 = 30
            if (r3 == r0) goto L15
            x35 r3 = defpackage.x35.UNSET
            goto L20
        L15:
            x35 r3 = defpackage.x35.INITIALIZATION
            goto L20
        L18:
            x35 r3 = defpackage.x35.MANIFEST
            goto L20
        L1b:
            x35 r3 = defpackage.x35.API
            goto L20
        L1e:
            x35 r3 = defpackage.x35.TCF
        L20:
            java.lang.Object r1 = r1.b
            java.util.EnumMap r1 = (java.util.EnumMap) r1
            r1.put(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io2.v(sk5, int):void");
    }

    public void w(sk5 sk5Var, x35 x35Var) {
        ((EnumMap) this.b).put(sk5Var, x35Var);
    }

    public io2(EnumMap enumMap) {
        this.a = 28;
        EnumMap enumMap2 = new EnumMap(sk5.class);
        this.b = enumMap2;
        enumMap2.putAll(enumMap);
    }

    public io2(wu3 wu3Var) {
        this.a = 16;
        wu3Var.getClass();
        this.b = wu3Var;
    }

    public io2(ConstraintLayout constraintLayout, MaterialButton materialButton, AppCompatTextView appCompatTextView) {
        this.a = 13;
        this.b = constraintLayout;
    }

    public /* synthetic */ io2(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public io2(UrlRequest urlRequest, jo2 jo2Var) {
        this.a = 9;
        this.b = jo2Var;
    }

    public io2(int i) {
        this.a = i;
        switch (i) {
            case 10:
                this.b = new LinkedHashSet();
                break;
            case 21:
                break;
            case 28:
                this.b = new EnumMap(sk5.class);
                break;
            default:
                this.b = new p02((Object) null);
                break;
        }
    }

    public io2(i74 i74Var) {
        this.a = 17;
        this.b = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), i74Var);
    }
}
