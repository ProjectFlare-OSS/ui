package defpackage;

import android.media.MediaPlayer;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kh0 implements y60 {
    public final /* synthetic */ StyleCreatorActivity a;

    public void a(int i, boolean z) {
        this.a.w(new z50(i, 3), !z);
    }

    public void b(ys3 ys3Var) {
        ys3Var.getClass();
        StyleCreatorActivity styleCreatorActivity = this.a;
        Map map = styleCreatorActivity.A().u;
        if (map == null) {
            um1.w("defaultStyleMap");
            throw null;
        }
        xs3 xs3VarD = ys3Var.d(map, styleCreatorActivity, styleCreatorActivity.A().g());
        if (xs3VarD == xs3.a || styleCreatorActivity.A().h()) {
            cw cwVar = styleCreatorActivity.I;
            if (cwVar != null) {
                cwVar.h0();
            }
            ji0 ji0VarB = ys3Var.b();
            ji0VarB.getClass();
            styleCreatorActivity.v(ji0VarB);
            styleCreatorActivity.C();
            return;
        }
        if (xs3VarD != xs3.b) {
            if (xs3VarD == xs3.c) {
                styleCreatorActivity.F();
                return;
            }
            return;
        }
        String string = styleCreatorActivity.getString(R.string.apply_style_after_selecting_monetization_title);
        string.getClass();
        ya0 ya0Var = new ya0(styleCreatorActivity, this, ys3Var, 13);
        co0 co0Var = styleCreatorActivity.A().i;
        if (co0Var != null) {
            styleCreatorActivity.G(string, ya0Var, co0Var);
        } else {
            um1.w("styleFeedApplyRewardedAdController");
            throw null;
        }
    }

    @Override // defpackage.y60
    public boolean c() {
        StyleCreatorActivity styleCreatorActivity = this.a;
        return ei4.s(hi0.a, hi0.b, hi0.c).contains(styleCreatorActivity.x().j1(styleCreatorActivity));
    }

    public boolean d(ys3 ys3Var, boolean z) {
        ys3Var.getClass();
        StyleCreatorActivity styleCreatorActivity = this.a;
        if (styleCreatorActivity.A().f().d() == null) {
            String string = styleCreatorActivity.getString(R.string.style_creator_sign_in_reason_favorite);
            string.getClass();
            styleCreatorActivity.H(string);
            return false;
        }
        ws3 ws3VarA = styleCreatorActivity.A();
        ws3VarA.k();
        Object objD = ws3VarA.f().d();
        objD.getClass();
        String str = ((GoogleSignInAccount) objD).h;
        if (str != null) {
            s73 s73Var = ws3VarA.l;
            (z ? s73Var.e(ys3Var.e(), str) : s73Var.b(ys3Var.e(), str)).b(new z51(27));
        }
        if (!z) {
            return true;
        }
        MediaPlayer mediaPlayer = styleCreatorActivity.J;
        if (mediaPlayer != null) {
            mediaPlayer.start();
            return true;
        }
        um1.w("mediaPlayer");
        throw null;
    }

    public void e(int i, boolean z) {
        this.a.w(new z50(i, 2), !z);
    }

    @Override // defpackage.y60
    public boolean f() {
        StyleCreatorActivity styleCreatorActivity = this.a;
        return ei4.s(hi0.a, hi0.b).contains(styleCreatorActivity.x().j1(styleCreatorActivity));
    }

    @Override // defpackage.y60
    public z2 i() {
        StyleCreatorActivity styleCreatorActivity = this.a;
        return styleCreatorActivity.x().b(styleCreatorActivity);
    }
}
