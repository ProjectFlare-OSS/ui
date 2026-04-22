package ads_mobile_sdk;

import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import android.webkit.WebView;
import defpackage.ov4;
import defpackage.qq4;
import defpackage.xq4;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r4 extends xq4 {
    public final p4 a;
    public ov4 c;
    public t4 d;
    public final String g;
    public final pm0 b = new pm0();
    public boolean e = false;
    public boolean f = false;

    public r4(o4 o4Var, p4 p4Var, String str) {
        this.a = p4Var;
        this.g = str;
        c();
        if (p4Var.a() == q4.b || p4Var.a() == q4.c) {
            WebView webViewD = p4Var.d();
            qq4 qq4Var = new qq4(str);
            if (webViewD != null && !webViewD.getSettings().getJavaScriptEnabled()) {
                webViewD.getSettings().setJavaScriptEnabled(true);
            }
            qq4Var.a(webViewD);
            this.d = qq4Var;
        } else {
            this.d = new pm1(str, p4Var.c(), p4Var.b());
        }
        this.d.c();
        s4.a().a(this);
        this.d.a(o4Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xq4
    public final void a() {
        if (this.f) {
            return;
        }
        this.c.clear();
        if (!this.f) {
            this.b.a.clear();
        }
        this.f = true;
        t4 t4Var = this.d;
        kx1.a.a((WebView) t4Var.b.get(), "finishSession", t4Var.a);
        s4 s4Var = s4.c;
        boolean z = s4Var.b.size() > 0;
        s4Var.a.remove(this);
        s4Var.b.remove(this);
        if (z && s4Var.b.size() <= 0) {
            ty1 ty1VarA = ty1.a();
            ty1VarA.getClass();
            l43 l43Var = l43.g;
            l43Var.getClass();
            Handler handler = l43.i;
            if (handler != null) {
                handler.removeCallbacks(l43.k);
                l43.i = null;
            }
            l43Var.a.clear();
            l43.h.post(new i43(l43Var));
            n4 n4Var = n4.d;
            n4Var.a = false;
            n4Var.c = null;
            ve0 ve0Var = ty1VarA.d;
            ve0Var.b.getContentResolver().unregisterContentObserver(ve0Var);
        }
        this.d.b();
        this.d = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xq4
    public final void b() {
        if (this.e || this.d == null) {
            return;
        }
        this.e = true;
        s4 s4Var = s4.c;
        boolean z = s4Var.b.size() > 0;
        s4Var.b.add(this);
        if (!z) {
            ty1 ty1VarA = ty1.a();
            ty1VarA.getClass();
            n4 n4Var = n4.d;
            n4Var.c = ty1VarA;
            n4Var.b();
            l43.g.getClass();
            if (l43.i == null) {
                Handler handler = new Handler(Looper.getMainLooper());
                l43.i = handler;
                handler.post(l43.j);
                l43.i.postDelayed(l43.k, 200L);
            }
            ve0 ve0Var = ty1VarA.d;
            ve0Var.h.submit(new ue0(ve0Var));
            ve0Var.b.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, ve0Var);
        }
        float f = ty1.a().a;
        t4 t4Var = this.d;
        kx1 kx1Var = kx1.a;
        kx1Var.a((WebView) t4Var.b.get(), "setDeviceVolume", Float.valueOf(f), t4Var.a);
        t4 t4Var2 = this.d;
        Date date = o.f.b;
        Date date2 = date != null ? (Date) date.clone() : null;
        t4Var2.getClass();
        if (date2 != null) {
            JSONObject jSONObject = new JSONObject();
            gy1.a(jSONObject, "timestamp", Long.valueOf(date2.getTime()));
            kx1Var.a((WebView) t4Var2.b.get(), "setLastActivity", jSONObject);
        }
        this.d.a(this, this.a);
    }

    public final void c() {
        this.c = new ov4(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xq4
    public final void a(View view) {
        if (this.f || ((View) this.c.get()) == view) {
            return;
        }
        this.c = new ov4(view);
        this.d.a();
        Collection<r4> collectionUnmodifiableCollection = Collections.unmodifiableCollection(s4.c.a);
        if (collectionUnmodifiableCollection == null || collectionUnmodifiableCollection.isEmpty()) {
            return;
        }
        for (r4 r4Var : collectionUnmodifiableCollection) {
            if (r4Var != this && ((View) r4Var.c.get()) == view) {
                r4Var.c.clear();
            }
        }
    }
}
