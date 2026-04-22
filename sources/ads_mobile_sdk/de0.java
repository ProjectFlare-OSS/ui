package ads_mobile_sdk;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class de0 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ je0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de0(je0 je0Var) {
        super(0);
        this.a = je0Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        PackageManager packageManager = this.a.c.getPackageManager();
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://"));
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
        listQueryIntentActivities.getClass();
        if (resolveInfoResolveActivity != null) {
            Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                if (resolveInfoResolveActivity.activityInfo.name.equals(it.next().activityInfo.name)) {
                    return Boolean.valueOf(resolveInfoResolveActivity.activityInfo.packageName.equals(defpackage.si0.b(this.a.c)));
                }
            }
        }
        return Boolean.FALSE;
    }
}
