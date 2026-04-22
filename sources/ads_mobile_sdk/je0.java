package ads_mobile_sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import defpackage.aw3;
import defpackage.n52;
import defpackage.tu4;
import defpackage.y44;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class je0 extends lz0 {
    public final Context c;
    public final tu4 d;
    public final PackageManager e;
    public final defpackage.ku1 f;
    public final defpackage.ku1 g;
    public final defpackage.ku1 h;
    public final defpackage.ku1 i;
    public final defpackage.ku1 j;
    public final defpackage.ku1 k;
    public final defpackage.ku1 l;
    public final defpackage.ku1 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je0(Context context, tu4 tu4Var) {
        super(iq0.CUI_NAME_DEVICE_PROPERTIES_INIT_TASK, 2);
        context.getClass();
        tu4Var.getClass();
        this.c = context;
        this.d = tu4Var;
        this.e = context.getPackageManager();
        this.f = new aw3(new ce0(this));
        this.g = new aw3(new ge0(this));
        this.h = n52.w(ee0.a);
        this.i = new aw3(new ie0(this));
        this.j = new aw3(new he0(this));
        this.k = new aw3(new de0(this));
        this.l = new aw3(new be0(this));
        this.m = new aw3(new fe0(this));
    }

    public final boolean a(Intent intent) {
        PackageManager packageManager = this.c.getPackageManager();
        if (packageManager != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                List listQueryIntentActivities = packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(0L));
                listQueryIntentActivities.getClass();
                if (!listQueryIntentActivities.isEmpty()) {
                    return true;
                }
            } else {
                List<ResolveInfo> listQueryIntentActivities2 = packageManager.queryIntentActivities(intent, 0);
                listQueryIntentActivities2.getClass();
                if (!listQueryIntentActivities2.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    public final boolean c() {
        if (defpackage.um1.d(Environment.getExternalStorageState(), "mounted")) {
            return Build.VERSION.SDK_INT >= 30 || this.c.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
        }
        return false;
    }

    @Override // ads_mobile_sdk.lz0
    public final Object e(defpackage.ee0 ee0Var) {
        this.f.getValue();
        this.h.getValue();
        this.g.getValue();
        this.i.getValue();
        this.j.getValue();
        this.k.getValue();
        this.l.getValue();
        this.m.getValue();
        return new op0(y44.a);
    }

    public static final ResolveInfo a(je0 je0Var, PackageManager packageManager) {
        je0Var.getClass();
        return packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.google.android.gms.ads")), 65536);
    }
}
