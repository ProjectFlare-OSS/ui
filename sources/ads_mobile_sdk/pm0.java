package ads_mobile_sdk;

import android.view.View;
import defpackage.xw;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pm0 {
    public static final Pattern b = Pattern.compile("^[a-zA-Z0-9 ]+$");
    public final ArrayList a = new ArrayList();

    public final void a(View view, om0 om0Var, String str) {
        nm0 nm0Var;
        if (view == null) {
            xw.l("FriendlyObstruction is null");
            return;
        }
        if (str != null) {
            if (str.length() > 50) {
                xw.l("FriendlyObstruction has detailed reason over 50 characters in length");
                return;
            } else if (!b.matcher(str).matches()) {
                xw.l("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
                return;
            }
        }
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                nm0Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            nm0Var = (nm0) obj;
            if (nm0Var.a.get() == view) {
                break;
            }
        }
        if (nm0Var == null) {
            this.a.add(new nm0(view, om0Var, str));
        }
    }
}
