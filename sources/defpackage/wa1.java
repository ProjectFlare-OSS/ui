package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import android.view.ContentInfo;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.gson.a;
import com.google.gson.b;
import com.tombayley.volumepanel.app.ui.shortcutpicker.AppPickerActivity;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wa1 implements n82, z, d52, ai2, bz, td0, wy0, o5, je0, gk0 {
    public static volatile wa1 c;
    public static final ba1 d = new ba1(1);
    public static final wa1 e = new wa1(2, false);
    public final /* synthetic */ int a;
    public Object b;

    public wa1(int i) {
        y82 y82Var;
        this.a = i;
        switch (i) {
            case 1:
                try {
                    y82Var = (y82) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    y82Var = d;
                }
                y82[] y82VarArr = {ba1.b, y82Var};
                a32 a32Var = new a32();
                a32Var.a = y82VarArr;
                Charset charset = mm1.a;
                this.b = a32Var;
                break;
            case 15:
                this.b = new yo3(rj2.a);
                break;
            case 26:
                this.b = new LinkedHashMap(0, 0.75f, true);
                break;
            default:
                this.b = new HashSet();
                break;
        }
    }

    public static u05 o(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ISignInButtonCreator");
        return iInterfaceQueryLocalInterface instanceof u05 ? (u05) iInterfaceQueryLocalInterface : new u05(iBinder, "com.google.android.gms.common.internal.ISignInButtonCreator", 0);
    }

    public static View v(Context context, int i, int i2) throws e53 {
        wa1 wa1Var = e;
        try {
            b15 b15Var = new b15(1, i, i2, null);
            return (View) zg2.I(((u05) wa1Var.q(context)).M(new zg2(context), b15Var));
        } catch (Exception e2) {
            throw new e53(pk4.j(i, i2, "Could not get button with size ", " and color "), e2);
        }
    }

    @Override // defpackage.td0
    public ClipData a() {
        return ((ContentInfo) this.b).getClip();
    }

    public void b(du1 du1Var) {
        if (!du1Var.C()) {
            mk1.b("DepthSortedSet.add called on an unattached node");
        }
        ((yo3) this.b).add(du1Var);
    }

    @Override // defpackage.td0
    public int c() {
        return ((ContentInfo) this.b).getFlags();
    }

    @Override // defpackage.n82
    public void d(y72 y72Var, boolean z) {
        switch (this.a) {
            case 3:
                if (y72Var instanceof zt3) {
                    ((zt3) y72Var).z.k().c(false);
                }
                n82 n82Var = ((y4) this.b).e;
                if (n82Var != null) {
                    n82Var.d(y72Var, z);
                }
                break;
            default:
                ((qi) this.b).q(y72Var);
                break;
        }
    }

    @Override // defpackage.o5
    public void e(Object obj) {
        n5 n5Var = (n5) obj;
        m71 m71Var = (m71) this.b;
        j71 j71Var = (j71) m71Var.C.pollFirst();
        if (j71Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = j71Var.a;
        int i = j71Var.b;
        w61 w61VarU = m71Var.c.u(str);
        if (w61VarU != null) {
            w61VarU.D(i, n5Var.a, n5Var.b);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    @Override // defpackage.td0
    public ContentInfo f() {
        return (ContentInfo) this.b;
    }

    public ve0 g(ve0 ve0Var) {
        return ve0Var instanceof v43 ? ve0Var : new a7(-((j52) this.b).k(), ve0Var);
    }

    @Override // defpackage.zy2
    public Object get() {
        return new jx0((az2) ((u3) this.b).a);
    }

    @Override // defpackage.z
    public void h(LinkedList linkedList) {
        AppPickerActivity appPickerActivity = (AppPickerActivity) this.b;
        s15 s15Var = appPickerActivity.C;
        if (s15Var == null) {
            um1.w("binding");
            throw null;
        }
        ((ProgressBar) s15Var.c).setVisibility(8);
        pk pkVar = new pk(linkedList, new b93(8, appPickerActivity));
        appPickerActivity.F = pkVar;
        s15 s15Var2 = appPickerActivity.C;
        if (s15Var2 != null) {
            ((RecyclerView) s15Var2.d).setAdapter(pkVar);
        } else {
            um1.w("binding");
            throw null;
        }
    }

    @Override // defpackage.je0
    public Object i(Object obj) {
        switch (this.a) {
            case 23:
                c73 c73Var = (c73) obj;
                b73 b73Var = c73Var.a;
                if (b73Var == null) {
                    b73Var = new b73(c73Var.h(), c73Var.c());
                    c73Var.a = b73Var;
                }
                jq1 jq1Var = new jq1(b73Var);
                jq1Var.i0(2);
                try {
                    Object objB = ((b) this.b).b(jq1Var);
                    if (jq1Var.f0() == 10) {
                        return objB;
                    }
                    throw new bq1("JSON document was not fully consumed.");
                } finally {
                    c73Var.close();
                }
            default:
                return Optional.ofNullable(((je0) this.b).i((c73) obj));
        }
    }

    @Override // defpackage.ai2
    public ue4 j(View view, ue4 ue4Var) {
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) this.b;
        ue4 ue4Var2 = collapsingToolbarLayout.getFitsSystemWindows() ? ue4Var : null;
        if (!Objects.equals(collapsingToolbarLayout.E, ue4Var2)) {
            collapsingToolbarLayout.E = ue4Var2;
            collapsingToolbarLayout.requestLayout();
        }
        return ue4Var.a.c();
    }

    @Override // defpackage.td0
    public int k() {
        return ((ContentInfo) this.b).getSource();
    }

    @Override // defpackage.n82
    public boolean l(y72 y72Var) {
        switch (this.a) {
            case 3:
                y4 y4Var = (y4) this.b;
                if (y72Var != y4Var.c) {
                    ((zt3) y72Var).A.getClass();
                    n82 n82Var = y4Var.e;
                    if (n82Var != null) {
                        return n82Var.l(y72Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((qi) this.b).l.getCallback();
                if (callback == null) {
                    return true;
                }
                callback.onMenuOpened(108, y72Var);
                return true;
        }
    }

    @Override // defpackage.bz
    public void m(vy vyVar, z63 z63Var) {
        ((r70) this.b).complete(z63Var);
    }

    public String n(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            up1 up1Var = (up1) this.b;
            tq1 tq1Var = new tq1(stringWriter, up1Var.a, up1Var.b, up1Var.c, up1Var.d);
            tq1Var.h(obj);
            tq1Var.j();
            tq1Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override // defpackage.bz
    public void p(vy vyVar, Throwable th) {
        ((r70) this.b).completeExceptionally(th);
    }

    public Object q(Context context) throws e53 {
        Context contextCreatePackageContext;
        if (((u05) this.b) == null) {
            n95.j(context);
            int i = tb1.e;
            try {
                contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
            } catch (PackageManager.NameNotFoundException unused) {
                contextCreatePackageContext = null;
            }
            if (contextCreatePackageContext == null) {
                throw new e53("Could not get remote context.");
            }
            try {
                this.b = o((IBinder) contextCreatePackageContext.getClassLoader().loadClass("com.google.android.gms.common.ui.SignInButtonCreatorImpl").newInstance());
            } catch (ClassNotFoundException e2) {
                throw new e53("Could not load creator class.", e2);
            } catch (IllegalAccessException e3) {
                throw new e53("Could not access creator.", e3);
            } catch (InstantiationException e4) {
                throw new e53("Could not instantiate creator.", e4);
            }
        }
        return (u05) this.b;
    }

    public void r(o62 o62Var, l62 l62Var, Collection collection) {
        za1 za1Var = (za1) this.b;
        if (o62Var != za1Var.v || l62Var == null) {
            if (o62Var == za1Var.d) {
                if (l62Var != null) {
                    za1Var.l(za1Var.c, l62Var);
                }
                x62 x62Var = za1Var.c;
                x62Var.getClass();
                u62 u62Var = x62Var instanceof u62 ? (u62) x62Var : null;
                if (u62Var != null) {
                    u62Var.e(collection);
                    return;
                }
                return;
            }
            return;
        }
        w62 w62Var = za1Var.u.a;
        String strD = l62Var.d();
        u62 u62Var2 = new u62(w62Var, strD, za1Var.b(w62Var, strD));
        u62Var2.c(l62Var);
        if (za1Var.c == u62Var2) {
            return;
        }
        o62 o62Var2 = za1Var.v;
        x62 x62Var2 = za1Var.u;
        v62 v62Var = za1Var.e;
        if (v62Var != null) {
            v62Var.a();
            za1Var.e = null;
        }
        v62 v62Var2 = new v62(za1Var, u62Var2, o62Var2, 3, true, x62Var2, collection);
        za1Var.e = v62Var2;
        v62Var2.b();
        za1Var.u = null;
        za1Var.v = null;
    }

    public boolean s(du1 du1Var) {
        if (!du1Var.C()) {
            mk1.b("DepthSortedSet.remove called on an unattached node");
        }
        return ((yo3) this.b).remove(du1Var);
    }

    public void t(int i, Object obj, ld3 ld3Var) {
        d50 d50Var = (d50) this.b;
        d50Var.t(i, 3);
        ld3Var.i((x1) obj, d50Var.a);
        d50Var.t(i, 4);
    }

    public String toString() {
        switch (this.a) {
            case 14:
                return "ContentInfoCompat{" + ((ContentInfo) this.b) + "}";
            case 15:
                return ((yo3) this.b).toString();
            default:
                return super.toString();
        }
    }

    public void u(int i, Object obj, ld3 ld3Var) {
        x1 x1Var = (x1) obj;
        d50 d50Var = (d50) this.b;
        d50Var.t(i, 2);
        d50Var.v(x1Var.b(ld3Var));
        ld3Var.i(x1Var, this);
    }

    public /* synthetic */ wa1(int i, boolean z) {
        this.a = i;
    }

    public wa1(LinearLayout linearLayout, LinearLayout linearLayout2, AppCompatTextView appCompatTextView) {
        this.a = 16;
        this.b = linearLayout2;
    }

    public wa1(d50 d50Var) {
        this.a = 11;
        lm1.a(d50Var, "output");
        this.b = d50Var;
        d50Var.a = this;
    }

    public wa1(a aVar, b bVar) {
        this.a = 23;
        this.b = bVar;
    }

    public /* synthetic */ wa1(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public wa1(View view) {
        this.a = 24;
        this.b = view;
        n52.v(su1.b, new q(7, this));
    }

    public wa1(TextView textView) {
        this.a = 18;
        this.b = new sv0(textView);
    }

    public wa1(ContentInfo contentInfo) {
        this.a = 14;
        contentInfo.getClass();
        this.b = qc.k(contentInfo);
    }
}
