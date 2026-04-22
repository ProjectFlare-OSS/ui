package ads_mobile_sdk;

import android.webkit.WebView;
import defpackage.dt4;
import defpackage.py4;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o implements dt4 {
    public static final o f = new o(new qh());
    public final py4 a = new py4();
    public Date b;
    public boolean c;
    public final qh d;
    public boolean e;

    public o(qh qhVar) {
        this.d = qhVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dt4
    public final void a(boolean z) {
        if (!this.e && z) {
            this.a.getClass();
            Date date = new Date();
            Date date2 = this.b;
            if (date2 == null || date.after(date2)) {
                this.b = date;
                if (this.c) {
                    Iterator it = Collections.unmodifiableCollection(s4.c.b).iterator();
                    while (it.hasNext()) {
                        t4 t4Var = ((r4) it.next()).d;
                        Date date3 = this.b;
                        Date date4 = date3 != null ? (Date) date3.clone() : null;
                        t4Var.getClass();
                        if (date4 != null) {
                            JSONObject jSONObject = new JSONObject();
                            gy1.a(jSONObject, "timestamp", Long.valueOf(date4.getTime()));
                            kx1.a.a((WebView) t4Var.b.get(), "setLastActivity", jSONObject);
                        }
                    }
                }
            }
        }
        this.e = z;
    }
}
