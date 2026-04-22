package ads_mobile_sdk;

import android.net.Uri;
import android.view.InputEvent;
import defpackage.dv3;
import defpackage.ev4;
import defpackage.is3;
import defpackage.q81;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ei extends dv3 implements q81 {
    public Uri.Builder a;
    public int b;
    public final /* synthetic */ hi c;
    public final /* synthetic */ Uri d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ei(hi hiVar, Uri uri, defpackage.ee0 ee0Var) {
        super(1, ee0Var);
        this.c = hiVar;
        this.d = uri;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        return new ei(this.c, this.d, (defpackage.ee0) obj).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        Uri.Builder builder;
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        int i = this.b;
        if (i == 0) {
            wx4.L(obj);
            hi hiVar = this.c;
            Uri uri = this.d;
            hiVar.getClass();
            boolean zG = is3.G(uri.getQueryParameter("ase"), "3", false);
            Uri uri2 = this.d;
            if (!zG) {
                return uri2;
            }
            Uri.Builder builderBuildUpon = uri2.buildUpon();
            this.c.d.getClass();
            String strValueOf = String.valueOf(new Random().nextInt(Integer.MAX_VALUE));
            cm0 cm0Var = this.c.e;
            cm0Var.getClass();
            tl tlVar = vl.o;
            builderBuildUpon.appendQueryParameter((String) cm0Var.a("gads:debug_key_param_for_ara", "uk", tlVar), strValueOf);
            InputEvent inputEvent = this.c.b.a;
            hi hiVar2 = this.c;
            if (inputEvent == null) {
                cm0 cm0Var2 = hiVar2.e;
                cm0Var2.getClass();
                return builderBuildUpon.appendQueryParameter((String) cm0Var2.a("gads:nis_param_for_ara", "nis", tlVar), "11").build();
            }
            Uri uri3 = this.d;
            hiVar2.getClass();
            Uri.Builder builderBuildUpon2 = builderBuildUpon.build().buildUpon();
            builderBuildUpon2.appendQueryParameter("asr", "1");
            cm0 cm0Var3 = hiVar2.e;
            cm0Var3.getClass();
            builderBuildUpon2.appendQueryParameter((String) cm0Var3.a("gads:nis_param_for_ara", "nis", tlVar), "12");
            if (is3.G(uri3.getQueryParameter("asrd"), "1", false)) {
                cm0 cm0Var4 = hiVar2.e;
                cm0Var4.getClass();
                builderBuildUpon2.authority((String) cm0Var4.a("gads:source_registration_domain_for_ara", "www.googleadservices.com", tlVar));
            }
            Uri uriBuild = builderBuildUpon2.build();
            uriBuild.getClass();
            fw fwVar = this.c.c;
            this.a = builderBuildUpon;
            this.b = 1;
            fwVar.getClass();
            Object objA = fw.a(fwVar, uriBuild, inputEvent, this);
            if (objA == lf0Var) {
                return lf0Var;
            }
            builder = builderBuildUpon;
            obj = objA;
        } else {
            if (i != 1) {
                xw.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            builder = this.a;
            wx4.L(obj);
        }
        ev4 ev4Var = (ev4) obj;
        if (ev4Var == null) {
            return this.d;
        }
        boolean z = ev4Var instanceof op0;
        hi hiVar3 = this.c;
        if (z) {
            builder.getClass();
            cm0 cm0Var5 = hiVar3.e;
            cm0Var5.getClass();
            return builder.appendQueryParameter((String) cm0Var5.a("gads:nis_param_for_ara", "nis", vl.o), "12").build();
        }
        if (!(ev4Var instanceof jp0)) {
            builder.getClass();
            cm0 cm0Var6 = hiVar3.e;
            cm0Var6.getClass();
            return builder.appendQueryParameter((String) cm0Var6.a("gads:nis_param_for_ara", "nis", vl.o), "9").build();
        }
        jp0 jp0Var = (jp0) ev4Var;
        ((w23) hiVar3.f).a("AttributionReportingManager.handleRegisterSource", jp0Var.c);
        boolean z2 = jp0Var.c instanceof IllegalStateException;
        hi hiVar4 = this.c;
        if (z2) {
            builder.getClass();
            cm0 cm0Var7 = hiVar4.e;
            cm0Var7.getClass();
            return builder.appendQueryParameter((String) cm0Var7.a("gads:nis_param_for_ara", "nis", vl.o), "10").build();
        }
        builder.getClass();
        cm0 cm0Var8 = hiVar4.e;
        cm0Var8.getClass();
        return builder.appendQueryParameter((String) cm0Var8.a("gads:nis_param_for_ara", "nis", vl.o), "9").build();
    }
}
