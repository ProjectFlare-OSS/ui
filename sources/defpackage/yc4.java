package defpackage;

import ads_mobile_sdk.do0;
import ads_mobile_sdk.e82;
import ads_mobile_sdk.q73;
import ads_mobile_sdk.q93;
import ads_mobile_sdk.tu1;
import ads_mobile_sdk.xn1;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperAndroid12;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperAndroid16;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperColorOs6;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperFire;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperIOS;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperMIUI;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperOneUi3;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperParanoid;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperWave;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yc4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yc4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((ad4) obj).onSuccess(new zc4());
                break;
            case 1:
                k24 k24Var = (k24) obj;
                ((qb3) k24Var.e).n(new qs3(9, k24Var));
                break;
            case 2:
                int i2 = WrapperAndroid12.h0;
                ((WrapperAndroid12) obj).m();
                break;
            case 3:
                int i3 = WrapperAndroid16.h0;
                ((WrapperAndroid16) obj).m();
                break;
            case 4:
                int i4 = WrapperColorOs6.i0;
                ((WrapperColorOs6) obj).m();
                break;
            case 5:
                int i5 = WrapperFire.k0;
                ((WrapperFire) obj).m();
                break;
            case 6:
                int i6 = WrapperIOS.i0;
                ((WrapperIOS) obj).m();
                break;
            case 7:
                int i7 = WrapperMIUI.h0;
                ((WrapperMIUI) obj).m();
                break;
            case 8:
                int i8 = WrapperOneUi3.m0;
                ((WrapperOneUi3) obj).n();
                break;
            case 9:
                int i9 = WrapperParanoid.k0;
                ((WrapperParanoid) obj).n();
                break;
            case 10:
                int i10 = WrapperWave.k0;
                ((WrapperWave) obj).m();
                break;
            case 11:
                ((do0) obj).b();
                break;
            case 12:
                ((e82) obj).c();
                break;
            case 13:
                ((HttpURLConnection) obj).disconnect();
                break;
            case 14:
                ((q73) obj).a();
                break;
            case 15:
                ((q93) obj).d();
                break;
            case 16:
                ((tu1) obj).c();
                break;
            default:
                xn1.a((xn1) obj);
                break;
        }
    }
}
