package defpackage;

import ads_mobile_sdk.ib;
import com.tombayley.volumepanel.service.ui.panels.PanelIOS;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperIOS;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.TimeoutException;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ig implements om3, rw2 {
    public final int a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ig(String str, SecretKeySpec secretKeySpec) throws GeneralSecurityException {
        tw2 tw2Var = new tw2(this);
        this.b = tw2Var;
        if (!s82.g(2)) {
            ki4.s("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        this.c = str;
        this.d = secretKeySpec;
        if (secretKeySpec.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        switch (str) {
            case "HMACSHA1":
                this.a = 20;
                break;
            case "HMACSHA224":
                this.a = 28;
                break;
            case "HMACSHA256":
                this.a = 32;
                break;
            case "HMACSHA384":
                this.a = 48;
                break;
            case "HMACSHA512":
                this.a = 64;
                break;
            default:
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
        }
        tw2Var.get();
    }

    @Override // defpackage.om3
    public void a() {
        zp zpVar;
        o44 o44Var = (o44) this.c;
        PanelIOS panelIOS = (PanelIOS) this.b;
        b44 sliderListener = panelIOS.getSliderListener();
        if (sliderListener != null) {
            ((bo2) sliderListener).b(o44Var);
        }
        if (this.a == 0) {
            PanelIOS.P(panelIOS);
        }
        int i = 1;
        panelIOS.a0 = true;
        if (!panelIOS.getDimBackgroundWhileSliding() || o44Var == o44.e || (zpVar = panelIOS.e0) == null) {
            return;
        }
        zpVar.d.post(new la(zpVar, panelIOS.f0, i, null));
    }

    @Override // defpackage.om3
    public void b(int i, boolean z) {
        o44 o44Var = (o44) this.c;
        PanelIOS panelIOS = (PanelIOS) this.b;
        b44 sliderListener = panelIOS.getSliderListener();
        if (sliderListener != null) {
            ((bo2) sliderListener).a(i, o44Var);
        }
        panelIOS.O((WrapperIOS) this.d, i, o44Var);
    }

    public void c(Throwable th) {
        boolean z = th instanceof TimeoutException;
        r85 r85Var = (r85) this.d;
        if (z) {
            r85Var.L(ib.U0, 28, r95.r);
            z65.i("BillingClientTesting", th, "Asynchronous call to Billing Override Service timed out.");
        } else {
            r85Var.L(95, 28, r95.r);
            z65.i("BillingClientTesting", th, "An error occurred while retrieving billing override.");
        }
        ((Runnable) this.c).run();
    }

    @Override // defpackage.om3
    public void e() {
        zp zpVar;
        PanelIOS panelIOS = (PanelIOS) this.b;
        b44 sliderListener = panelIOS.getSliderListener();
        if (sliderListener != null) {
            ((bo2) sliderListener).c((o44) this.c);
        }
        if (!panelIOS.getDimBackgroundWhileSliding() || (zpVar = panelIOS.e0) == null) {
            return;
        }
        zpVar.d.post(new xp(zpVar, 1));
    }

    public ig(cg cgVar, cg cgVar2, cg cgVar3, int i) {
        this.b = cgVar;
        this.c = cgVar2;
        this.d = cgVar3;
        this.a = i;
    }

    public ig(r85 r85Var, int i, ld0 ld0Var, Runnable runnable) {
        this.a = i;
        this.b = ld0Var;
        this.c = runnable;
        this.d = r85Var;
    }

    public ig(int i, gx gxVar, ye0 ye0Var, i31 i31Var) {
        this.b = i31Var;
        this.a = i;
        this.c = gxVar;
        this.d = ye0Var;
    }

    public ig(PanelIOS panelIOS, o44 o44Var, int i, WrapperIOS wrapperIOS) {
        this.b = panelIOS;
        this.c = o44Var;
        this.a = i;
        this.d = wrapperIOS;
    }
}
