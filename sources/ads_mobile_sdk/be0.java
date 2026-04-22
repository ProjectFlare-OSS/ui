package ads_mobile_sdk;

import android.os.Build;
import android.os.ext.SdkExtensions;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class be0 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ je0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be0(je0 je0Var) {
        super(0);
        this.a = je0Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        int i;
        try {
            i = Build.VERSION.SDK_INT;
        } catch (Exception e) {
            ((w23) this.a.d).a("DeviceProperties.adServicesExtensionVersion", e);
        }
        if (i >= 33 && SdkExtensions.getExtensionVersion(33) >= 5) {
            return Integer.valueOf(SdkExtensions.getExtensionVersion(1000000));
        }
        if (i >= 31 && SdkExtensions.getExtensionVersion(31) >= 9) {
            return Integer.valueOf(SdkExtensions.getExtensionVersion(31));
        }
        return 0;
    }
}
