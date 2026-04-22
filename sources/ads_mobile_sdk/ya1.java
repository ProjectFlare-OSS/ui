package ads_mobile_sdk;

import android.view.View;
import android.webkit.WebView;
import defpackage.bd4;
import defpackage.ed4;
import defpackage.fl4;
import defpackage.hd4;
import defpackage.ki4;
import defpackage.ov4;
import defpackage.tc4;
import defpackage.xq4;
import defpackage.xw;
import defpackage.y25;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ya1 {
    public final p22 a;
    public final WebView b;
    public final boolean c;
    public ov4 d;
    public final HashMap e = new HashMap();
    public final pm0 f = new pm0();

    public ya1(p22 p22Var, WebView webView, boolean z) {
        if (!fl4.a.a) {
            xw.p("Method called before OM SDK activation");
            throw null;
        }
        if (p22Var == null) {
            xw.l("Partner is null");
            throw null;
        }
        if (webView == null) {
            xw.l("WebView is null");
            throw null;
        }
        this.a = p22Var;
        this.b = webView;
        this.c = z;
        if (z) {
            a(webView);
        }
        a();
    }

    public final void a() {
        if (!y25.u("WEB_MESSAGE_LISTENER")) {
            ki4.t("The JavaScriptSessionService cannot be supported in this WebView version.");
            return;
        }
        WebView webView = this.b;
        WeakHashMap weakHashMap = bd4.a;
        defpackage.mh mhVar = ed4.d;
        if (!mhVar.b()) {
            throw ed4.a();
        }
        bd4.b(webView).a.removeWebMessageListener("omidJsSessionService");
        wa1 wa1Var = new wa1(this);
        WebView webView2 = this.b;
        HashSet hashSet = new HashSet(Arrays.asList("*"));
        if (!mhVar.b()) {
            throw ed4.a();
        }
        hd4 hd4VarB = bd4.b(webView2);
        hd4VarB.a.addWebMessageListener("omidJsSessionService", (String[]) hashSet.toArray(new String[0]), new defpackage.nw(new tc4(0, wa1Var)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(String str) {
        p4 p4VarB;
        cx cxVar = cx.b;
        fx0 fx0Var = fx0.b;
        l12 l12Var = l12.c;
        int i = 0;
        o4 o4VarA = o4.a(cxVar, fx0Var, l12Var, l12Var, false);
        boolean z = this.c;
        p22 p22Var = this.a;
        if (z) {
            p4VarB = p4.a(p22Var, this.b, null, null);
        } else {
            p4VarB = p4.b(p22Var, this.b, null, null);
        }
        r4 r4Var = new r4(o4VarA, p4VarB, str);
        this.e.put(str, r4Var);
        ov4 ov4Var = this.d;
        r4Var.a(ov4Var != null ? (View) ov4Var.get() : null);
        ArrayList arrayList = this.f.a;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            nm0 nm0Var = (nm0) obj;
            View view = (View) nm0Var.a.get();
            om0 om0Var = nm0Var.c;
            String str2 = nm0Var.d;
            if (!r4Var.f) {
                r4Var.b.a(view, om0Var, str2);
            }
        }
        r4Var.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(View view) {
        ov4 ov4Var = this.d;
        if ((ov4Var == null ? null : (View) ov4Var.get()) == view) {
            return;
        }
        Iterator it = this.e.values().iterator();
        while (it.hasNext()) {
            ((xq4) it.next()).a(view);
        }
        this.d = new ov4(view);
    }
}
