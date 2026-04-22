package defpackage;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.webkit.WebView;
import java.lang.reflect.InvocationTargetException;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dd4 extends mh {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dd4(int i, String str, String str2) {
        super(2, str, str2);
        this.e = i;
    }

    @Override // defpackage.nh
    public final boolean b() {
        PackageInfo packageInfoA;
        switch (this.e) {
            case 0:
                if (!super.b()) {
                    return false;
                }
                WeakHashMap weakHashMap = bd4.a;
                if (Build.VERSION.SDK_INT < 26) {
                    try {
                        packageInfoA = bd4.a();
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                        packageInfoA = null;
                    }
                    break;
                } else {
                    packageInfoA = WebView.getCurrentWebViewPackage();
                }
                if (packageInfoA == null) {
                    return false;
                }
                return (Build.VERSION.SDK_INT >= 28 ? be0.f(packageInfoA) : (long) packageInfoA.versionCode) >= 636700000;
            case 1:
                if (!super.b() || !y25.u("MULTI_PROCESS")) {
                    return false;
                }
                WeakHashMap weakHashMap2 = bd4.a;
                if (ed4.b.b()) {
                    return gd4.a.getStatics().isMultiProcessEnabled();
                }
                throw ed4.a();
            default:
                if (y25.u("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
