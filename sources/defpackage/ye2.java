package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.cardview.widget.CardView;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.preferences.AdvancedSeekBarLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.extensions.SwitcherXLayout;
import com.tombayley.volumepanel.service.ui.fire.FireView;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class ye2 implements ai2, wj, d30, nz, bz, uw0, o5, wy0, od2 {
    public static final ba5 c = new ba5(26);
    public final /* synthetic */ int a;
    public Object b;

    public ye2(int i) {
        this.a = i;
        switch (i) {
            case 2:
                if (Build.VERSION.SDK_INT < 26) {
                    this.b = new w3(this);
                } else {
                    this.b = new x3(this);
                }
                break;
            case 6:
                this.b = new AtomicInteger(0);
                break;
            case 16:
                this.b = vk5.h(Looper.getMainLooper());
                break;
            case 25:
                this.b = l70.a();
                break;
            default:
                kr5 kr5Var = kr5.c;
                tc4 tc4Var = new tc4(10, new xq5[]{uk5.d, c});
                Charset charset = bq5.a;
                this.b = tc4Var;
                break;
        }
    }

    public static void k(List list) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            throw pk4.i(it);
        }
    }

    public void a(int i) {
    }

    public void b(int i) {
    }

    @Override // defpackage.wj
    public void c(int i, float f) {
    }

    @Override // defpackage.nz
    public void d(Typeface typeface) {
        f50 f50Var = (f50) this.b;
        if (f50Var.t(typeface)) {
            f50Var.l(false);
        }
    }

    @Override // defpackage.o5
    public void e(Object obj) {
        Map map = (Map) obj;
        m71 m71Var = (m71) this.b;
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        j71 j71Var = (j71) m71Var.C.pollFirst();
        if (j71Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = j71Var.a;
        int i2 = j71Var.b;
        w61 w61VarU = m71Var.c.u(str);
        if (w61VarU != null) {
            w61VarU.N(i2, strArr, iArr);
            return;
        }
        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
    }

    public void f(int i, v3 v3Var, String str, Bundle bundle) {
    }

    public v3 g(int i) {
        return null;
    }

    @Override // defpackage.zy2
    public Object get() {
        return new kz1((Context) ((u3) this.b).a);
    }

    public void h() {
        ((v90) this.b).getClass();
    }

    @Override // defpackage.uw0
    public Object i(String str) {
        return ((ww0) this.b).e(str, null);
    }

    @Override // defpackage.ai2
    public ue4 j(View view, ue4 ue4Var) {
        int i;
        int i2;
        boolean z;
        ue4 ue4VarB;
        boolean z2;
        switch (this.a) {
            case 4:
                int iD = ue4Var.d();
                qi qiVar = (qi) this.b;
                Context context = qiVar.k;
                int iD2 = ue4Var.d();
                ActionBarContextView actionBarContextView = qiVar.u;
                if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    i = 0;
                    i2 = 8;
                    z = false;
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) qiVar.u.getLayoutParams();
                    if (qiVar.u.isShown()) {
                        if (qiVar.b0 == null) {
                            qiVar.b0 = new Rect();
                            qiVar.c0 = new Rect();
                        }
                        Rect rect = qiVar.b0;
                        Rect rect2 = qiVar.c0;
                        rect.set(ue4Var.b(), ue4Var.d(), ue4Var.c(), ue4Var.a());
                        ViewGroup viewGroup = qiVar.z;
                        if (Build.VERSION.SDK_INT >= 29) {
                            boolean z3 = tb4.a;
                            rb4.a(viewGroup, rect, rect2);
                        } else {
                            if (!tb4.a) {
                                tb4.a = true;
                                try {
                                    Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                                    tb4.b = declaredMethod;
                                    if (!declaredMethod.isAccessible()) {
                                        tb4.b.setAccessible(true);
                                    }
                                } catch (NoSuchMethodException unused) {
                                    Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
                                }
                            }
                            Method method = tb4.b;
                            if (method != null) {
                                try {
                                    method.invoke(viewGroup, rect, rect2);
                                } catch (Exception e) {
                                    Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                                }
                            }
                        }
                        int i3 = rect.top;
                        int i4 = rect.left;
                        int i5 = rect.right;
                        ViewGroup viewGroup2 = qiVar.z;
                        WeakHashMap weakHashMap = s94.a;
                        ue4 ue4VarA = k94.a(viewGroup2);
                        int iB = ue4VarA == null ? 0 : ue4VarA.b();
                        int iC = ue4VarA == null ? 0 : ue4VarA.c();
                        if (marginLayoutParams.topMargin == i3 && marginLayoutParams.leftMargin == i4 && marginLayoutParams.rightMargin == i5) {
                            z2 = false;
                        } else {
                            marginLayoutParams.topMargin = i3;
                            marginLayoutParams.leftMargin = i4;
                            marginLayoutParams.rightMargin = i5;
                            z2 = true;
                        }
                        if (i3 <= 0 || qiVar.B != null) {
                            i2 = 8;
                            View view2 = qiVar.B;
                            if (view2 != null) {
                                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                                int i6 = marginLayoutParams2.height;
                                int i7 = marginLayoutParams.topMargin;
                                if (i6 != i7 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                                    marginLayoutParams2.height = i7;
                                    marginLayoutParams2.leftMargin = iB;
                                    marginLayoutParams2.rightMargin = iC;
                                    qiVar.B.setLayoutParams(marginLayoutParams2);
                                }
                            }
                        } else {
                            View view3 = new View(context);
                            qiVar.B = view3;
                            i2 = 8;
                            view3.setVisibility(8);
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                            layoutParams.leftMargin = iB;
                            layoutParams.rightMargin = iC;
                            qiVar.z.addView(qiVar.B, -1, layoutParams);
                        }
                        View view4 = qiVar.B;
                        z = view4 != null;
                        if (z && view4.getVisibility() != 0) {
                            View view5 = qiVar.B;
                            view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & UserMetadata.MAX_INTERNAL_KEY_SIZE) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                        }
                        if (!qiVar.G && z) {
                            iD2 = 0;
                        }
                        i = 0;
                        z = z;
                        z = z2;
                        break;
                    } else {
                        i2 = 8;
                        i = 0;
                        if (marginLayoutParams.topMargin != 0) {
                            marginLayoutParams.topMargin = 0;
                            z = false;
                        } else {
                            z = false;
                            z = false;
                        }
                    }
                    if (z) {
                        qiVar.u.setLayoutParams(marginLayoutParams);
                    }
                }
                View view6 = qiVar.B;
                if (view6 != null) {
                    if (z) {
                        i2 = i;
                    }
                    view6.setVisibility(i2);
                }
                if (iD != iD2) {
                    int iB2 = ue4Var.b();
                    int iC2 = ue4Var.c();
                    int iA = ue4Var.a();
                    int i8 = Build.VERSION.SDK_INT;
                    je4 ie4Var = i8 >= 34 ? new ie4(ue4Var) : i8 >= 31 ? new he4(ue4Var) : i8 >= 30 ? new ge4(ue4Var) : i8 >= 29 ? new fe4(ue4Var) : new ee4(ue4Var);
                    ie4Var.g(fl1.c(iB2, iD2, iC2, iA));
                    ue4VarB = ie4Var.b();
                } else {
                    ue4VarB = ue4Var;
                }
                WeakHashMap weakHashMap2 = s94.a;
                WindowInsets windowInsetsF = ue4VarB.f();
                if (windowInsetsF == null) {
                    return ue4VarB;
                }
                WindowInsets windowInsetsB = h94.b(view, windowInsetsF);
                return !windowInsetsB.equals(windowInsetsF) ? ue4.g(windowInsetsB, view) : ue4VarB;
            default:
                ks ksVar = (ks) this.b;
                ksVar.m = ue4Var.a();
                ksVar.n = ue4Var.b();
                ksVar.o = ue4Var.c();
                ksVar.e();
                return ue4Var;
        }
    }

    public v3 l(int i) {
        return null;
    }

    @Override // defpackage.bz
    public void m(vy vyVar, z63 z63Var) {
        switch (this.a) {
            case 13:
                boolean zC = z63Var.a.c();
                r70 r70Var = (r70) this.b;
                if (!zC) {
                    r70Var.completeExceptionally(new x70(z63Var));
                } else {
                    r70Var.complete(z63Var.b);
                }
                break;
            default:
                boolean zC2 = z63Var.a.c();
                rz rzVar = (rz) this.b;
                if (!zC2) {
                    rzVar.resumeWith(new i73(new x70(z63Var)));
                } else {
                    rzVar.resumeWith(z63Var.b);
                }
                break;
        }
    }

    public a22 n(Context context, String str, InputStream inputStream, String str2, String str3) {
        a22 a22VarG;
        mz0 mz0Var;
        te2 te2Var = (te2) this.b;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            h02.a();
            mz0 mz0Var2 = mz0.c;
            a22VarG = str3 != null ? k12.g(context, new ZipInputStream(new FileInputStream(te2Var.A(str, inputStream, mz0Var2))), str) : k12.g(context, new ZipInputStream(inputStream), null);
            mz0Var = mz0Var2;
        } else if (str2.contains("application/gzip") || str2.contains("application/x-gzip") || str.split("\\?")[0].endsWith(".tgs")) {
            h02.a();
            mz0Var = mz0.d;
            a22VarG = str3 != null ? k12.d(new GZIPInputStream(new FileInputStream(te2Var.A(str, inputStream, mz0Var))), str) : k12.d(new GZIPInputStream(inputStream), null);
        } else {
            h02.a();
            mz0Var = mz0.b;
            a22VarG = str3 != null ? k12.d(new FileInputStream(te2Var.A(str, inputStream, mz0Var).getAbsolutePath()), str) : k12.d(inputStream, null);
        }
        if (str3 != null && a22VarG.a != null) {
            File file = new File(te2Var.x(), te2.s(str, mz0Var, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
            boolean zRenameTo = file.renameTo(file2);
            file2.toString();
            h02.a();
            if (!zRenameTo) {
                h02.b("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
            }
        }
        return a22VarG;
    }

    public void o(zt ztVar, List list) {
        st stVar = (st) this.b;
        ztVar.getClass();
        int i = ztVar.a;
        ee0 ee0Var = null;
        if (i != 0) {
            if (i == 1) {
                uk5 uk5Var = st.s;
                Log.i("st", "onPurchasesUpdated: User canceled the purchase");
            } else if (i == 5) {
                uk5 uk5Var2 = st.s;
                Log.e("st", "onPurchasesUpdated: Developer error means that Google Play does not recognize the configuration. If you are just getting started, make sure you have configured the application correctly in the Google Play Console. The SKU product ID must match and the APK you are using must be signed with release keys.");
            } else if (i != 7) {
                uk5 uk5Var3 = st.s;
                Log.d("st", "BillingResult [" + i + "]: " + ztVar.c);
            } else {
                uk5 uk5Var4 = st.s;
                Log.i("st", "onPurchasesUpdated: The user already owns this item");
            }
        } else if (list != null) {
            stVar.i(list, null);
            return;
        } else {
            uk5 uk5Var5 = st.s;
            Log.d("st", "Null Purchase List Returned from OK response!");
        }
        mk5.T(cb1.a, null, new lt(stVar, ee0Var, 2), 3);
    }

    @Override // defpackage.bz
    public void p(vy vyVar, Throwable th) {
        switch (this.a) {
            case 13:
                ((r70) this.b).completeExceptionally(th);
                break;
            default:
                ((rz) this.b).resumeWith(new i73(th));
                break;
        }
    }

    public void q(zt ztVar, List list) {
        q70 q70Var = (q70) this.b;
        ztVar.getClass();
        list.getClass();
        q70Var.N(new hz2(ztVar, list));
    }

    public boolean r(int i, int i2, Bundle bundle) {
        return false;
    }

    public void s(Object obj, Object... objArr) {
        List listAsList = Arrays.asList(objArr);
        l70 l70Var = (l70) this.b;
        if (obj == null) {
            StringBuilder sb = new StringBuilder("null key in entry: null=");
            Iterator it = listAsList.iterator();
            StringBuilder sb2 = new StringBuilder("[");
            boolean z = true;
            while (it.hasNext()) {
                if (!z) {
                    sb2.append(", ");
                }
                sb2.append(it.next());
                z = false;
            }
            sb2.append(']');
            sb.append(sb2.toString());
            throw new NullPointerException(sb.toString());
        }
        Collection collection = (Collection) l70Var.get(obj);
        if (collection != null) {
            for (Object obj2 : listAsList) {
                z34.h(obj, obj2);
                collection.add(obj2);
            }
            return;
        }
        Iterator it2 = listAsList.iterator();
        if (it2.hasNext()) {
            n70 n70VarA = n70.a();
            while (it2.hasNext()) {
                Object next = it2.next();
                z34.h(obj, next);
                n70VarA.add(next);
            }
            l70Var.put(obj, n70VarA);
        }
    }

    public String toString() {
        switch (this.a) {
            case 28:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ye2(int i, boolean z) {
        this.a = i;
    }

    public /* synthetic */ ye2(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public ye2(LinearLayout linearLayout, AdvancedSeekBarLayout advancedSeekBarLayout) {
        this.a = 18;
        this.b = advancedSeekBarLayout;
    }

    public ye2(te2 te2Var, ul5 ul5Var) {
        this.a = 0;
        this.b = te2Var;
    }

    public ye2(LinearLayout linearLayout, CardView cardView, FireView fireView, SwitcherXLayout switcherXLayout) {
        this.a = 17;
        this.b = switcherXLayout;
    }

    public ye2(EditText editText) {
        this.a = 19;
        this.b = new xg0(editText);
    }
}
