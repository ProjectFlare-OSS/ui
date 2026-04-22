package defpackage;

import ads_mobile_sdk.ai2;
import ads_mobile_sdk.c7;
import ads_mobile_sdk.eh2;
import ads_mobile_sdk.i92;
import ads_mobile_sdk.j93;
import ads_mobile_sdk.js1;
import ads_mobile_sdk.ke2;
import ads_mobile_sdk.kt;
import ads_mobile_sdk.ni;
import ads_mobile_sdk.o53;
import ads_mobile_sdk.ow2;
import ads_mobile_sdk.ph1;
import ads_mobile_sdk.qa3;
import ads_mobile_sdk.r53;
import ads_mobile_sdk.rd0;
import ads_mobile_sdk.y2;
import ads_mobile_sdk.zn2;
import com.google.android.libraries.ads.mobile.sdk.internal.util.AndroidBundleTypeAdapterFactory;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ii4 implements hw4 {
    public final /* synthetic */ int a;

    public /* synthetic */ ii4(int i) {
        this.a = i;
    }

    @Override // defpackage.nv4
    public final Object get() {
        switch (this.a) {
            case 0:
                return new y2();
            case 1:
                return new mz4();
            case 2:
                return new zn2();
            case 3:
                return new ai2();
            case 4:
                return new lj4();
            case 5:
                return new kk4();
            case 6:
                return new eh2();
            case 7:
                return new wl4();
            case 8:
                return new ni();
            case 9:
                return new c7();
            case 10:
                bd1 bd1Var = new bd1();
                bd1Var.e.add(new AndroidBundleTypeAdapterFactory());
                return bd1Var.a();
            case 11:
                return o53.a;
            case 12:
                return new pn4();
            case 13:
                return new qn4();
            case 14:
                return new i92();
            case 15:
                return r53.a;
            case 16:
                return new js1();
            case 17:
                return new cp4();
            case 18:
                return nl1.a(0, 7, null);
            case 19:
                return new ke2();
            case 20:
                String string = UUID.randomUUID().toString();
                string.getClass();
                return string;
            case 21:
                return new kt();
            case 22:
                return new j93();
            case 23:
                return new cs4();
            case 24:
                return new ow2();
            case 25:
                return new fq1();
            case 26:
                return new ph1();
            case 27:
                return new rt4();
            case 28:
                return new qa3();
            default:
                return new rd0();
        }
    }
}
