package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.format.DateUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.like.LikeButton;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.stylecreator.views.FavoriteButton;
import com.tombayley.volumepanel.app.ui.stylecreator.views.PremiumTypeBadge;
import com.tombayley.volumepanel.service.ui.panels.PanelCustom;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cw extends i93 {
    public final ys3 l0;
    public final kh0 m0;
    public final qi2 n0;
    public final String o0;
    public final jg p0;
    public x43 q0;
    public PanelCustom r0;

    public cw(ys3 ys3Var, kh0 kh0Var, gj2 gj2Var, String str, int i) {
        ys3Var = (i & 1) != 0 ? null : ys3Var;
        kh0Var = (i & 2) != 0 ? null : kh0Var;
        gj2Var = (i & 4) != 0 ? null : gj2Var;
        str = (i & 8) != 0 ? null : str;
        this.l0 = ys3Var;
        this.m0 = kh0Var;
        this.n0 = gj2Var;
        this.o0 = str;
        this.p0 = as4.l(this, x33.a(ws3.class), new bw(this, 0), new bw(this, 1));
    }

    @Override // defpackage.w61
    public final View G(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        if (bundle == null) {
            return (ConstraintLayout) x43.b(layoutInflater.inflate(R.layout.style_creator_sheet_style_selection, viewGroup, false)).a;
        }
        h0();
        return null;
    }

    @Override // defpackage.w61
    public final void H() {
        this.C = true;
        PanelCustom panelCustom = this.r0;
        if (panelCustom != null) {
            panelCustom.w(false);
        }
    }

    @Override // defpackage.w61
    public final void M() {
        this.C = true;
        PanelCustom panelCustom = this.r0;
        if (panelCustom != null) {
            panelCustom.w(false);
        }
    }

    @Override // defpackage.w61
    public final void O() {
        this.C = true;
        PanelCustom panelCustom = this.r0;
        if (panelCustom != null) {
            panelCustom.w(true);
        }
    }

    @Override // defpackage.w61
    public final void S(View view, Bundle bundle) {
        view.getClass();
        this.q0 = x43.b(view);
        ys3 ys3Var = this.l0;
        if (ys3Var != null) {
            j0(ys3Var);
            return;
        }
        String str = this.o0;
        if (str != null) {
            i0(str);
        }
    }

    @Override // defpackage.i93, defpackage.ov, defpackage.ti, defpackage.to0
    public final Dialog e0(Bundle bundle) {
        Dialog dialogE0 = super.e0(bundle);
        nv nvVar = (nv) dialogE0;
        if (nvVar.g == null) {
            nvVar.f();
        }
        nvVar.g.M(3);
        return dialogE0;
    }

    public final void i0(String str) {
        String str2;
        Context contextW = W();
        x43 x43Var = this.q0;
        if (x43Var == null) {
            um1.w("binding");
            throw null;
        }
        ((ShimmerFrameLayout) x43Var.i).setVisibility(0);
        ws3 ws3Var = (ws3) this.p0.getValue();
        ly2 ly2Var = new ly2(20, (Object) this, (Object) str, false);
        str.getClass();
        ws3Var.k();
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) ws3Var.f().d();
        if (googleSignInAccount == null || (str2 = googleSignInAccount.g) == null) {
            str2 = "";
        }
        ws3Var.l.d(str, str2).b(new jo2(ly2Var, contextW, ws3Var, 24));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0(final ys3 ys3Var) {
        x43 x43Var = this.q0;
        if (x43Var == null) {
            um1.w("binding");
            throw null;
        }
        final int i = 0;
        Object[] objArr = 0;
        ((AppCompatTextView) x43Var.c).setVisibility(0);
        x43 x43Var2 = this.q0;
        if (x43Var2 == null) {
            um1.w("binding");
            throw null;
        }
        ((AppCompatImageView) x43Var2.h).setVisibility(0);
        x43 x43Var3 = this.q0;
        if (x43Var3 == null) {
            um1.w("binding");
            throw null;
        }
        ((AppCompatTextView) x43Var3.b).setVisibility(0);
        x43 x43Var4 = this.q0;
        if (x43Var4 == null) {
            um1.w("binding");
            throw null;
        }
        ((FavoriteButton) x43Var4.e).setVisibility(0);
        String strF = ys3Var.f();
        if (strF != null && !bs3.U(strF)) {
            x43 x43Var5 = this.q0;
            if (x43Var5 == null) {
                um1.w("binding");
                throw null;
            }
            ((AppCompatTextView) x43Var5.j).getLayoutParams().height = -2;
            x43 x43Var6 = this.q0;
            if (x43Var6 == null) {
                um1.w("binding");
                throw null;
            }
            ((AppCompatTextView) x43Var6.j).setText(ys3Var.f());
        }
        x43 x43Var7 = this.q0;
        if (x43Var7 == null) {
            um1.w("binding");
            throw null;
        }
        ((AppCompatTextView) x43Var7.c).setVisibility(0);
        x43 x43Var8 = this.q0;
        if (x43Var8 == null) {
            um1.w("binding");
            throw null;
        }
        ((AppCompatTextView) x43Var8.c).setText(ys3Var.a());
        x43 x43Var9 = this.q0;
        if (x43Var9 == null) {
            um1.w("binding");
            throw null;
        }
        ((AppCompatTextView) x43Var9.k).setText(DateUtils.getRelativeTimeSpanString(ys3Var.g(), System.currentTimeMillis(), 1000L, 262144).toString());
        jg jgVar = this.p0;
        Map map = ((ws3) jgVar.getValue()).u;
        if (map == null) {
            um1.w("defaultStyleMap");
            throw null;
        }
        x43 x43Var10 = this.q0;
        if (x43Var10 == null) {
            um1.w("binding");
            throw null;
        }
        Context context = ((ConstraintLayout) x43Var10.a).getContext();
        context.getClass();
        xs3 xs3VarD = ys3Var.d(map, context, ((ws3) jgVar.getValue()).g());
        if (xs3VarD == xs3.a || ((ws3) jgVar.getValue()).h()) {
            x43 x43Var11 = this.q0;
            if (x43Var11 == null) {
                um1.w("binding");
                throw null;
            }
            ((PremiumTypeBadge) x43Var11.g).setVisibility(8);
        } else if (xs3VarD == xs3.b) {
            x43 x43Var12 = this.q0;
            if (x43Var12 == null) {
                um1.w("binding");
                throw null;
            }
            ((PremiumTypeBadge) x43Var12.g).setVisibility(0);
            x43 x43Var13 = this.q0;
            if (x43Var13 == null) {
                um1.w("binding");
                throw null;
            }
            PremiumTypeBadge premiumTypeBadge = (PremiumTypeBadge) x43Var13.g;
            premiumTypeBadge.setText(premiumTypeBadge.getContext().getString(R.string.style_video_ad_badge));
            premiumTypeBadge.setBadgeColor(premiumTypeBadge.getContext().getColor(R.color.premium_type_badge_rewarded_ad));
            premiumTypeBadge.setStartDrawable(R.drawable.ic_play);
        } else if (xs3VarD == xs3.c) {
            x43 x43Var14 = this.q0;
            if (x43Var14 == null) {
                um1.w("binding");
                throw null;
            }
            ((PremiumTypeBadge) x43Var14.g).setVisibility(0);
            x43 x43Var15 = this.q0;
            if (x43Var15 == null) {
                um1.w("binding");
                throw null;
            }
            PremiumTypeBadge premiumTypeBadge2 = (PremiumTypeBadge) x43Var15.g;
            premiumTypeBadge2.setText(premiumTypeBadge2.getContext().getString(R.string.premium));
            premiumTypeBadge2.setBadgeColor(premiumTypeBadge2.getContext().getColor(R.color.premium_type_badge_premium));
            premiumTypeBadge2.setStartDrawable(R.drawable.ic_premium);
        }
        x43 x43Var16 = this.q0;
        if (x43Var16 == null) {
            um1.w("binding");
            throw null;
        }
        ((AppCompatTextView) x43Var16.b).setOnClickListener(new View.OnClickListener(this) { // from class: aw
            public final /* synthetic */ cw b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = i;
                ys3 ys3Var2 = ys3Var;
                cw cwVar = this.b;
                switch (i2) {
                    case 0:
                        kh0 kh0Var = cwVar.m0;
                        kh0Var.getClass();
                        kh0Var.b(ys3Var2);
                        return;
                    case 1:
                        Intent intent = new Intent();
                        intent.setAction("android.intent.action.SEND");
                        intent.putExtra("android.intent.extra.TEXT", "https://share-vs.tombayley.dev/style/" + ys3Var2.e());
                        intent.setType("text/plain");
                        Intent intentCreateChooser = Intent.createChooser(intent, null);
                        y61 y61Var = cwVar.s;
                        if (y61Var != null) {
                            y61Var.g.startActivity(intentCreateChooser, null);
                            return;
                        } else {
                            zz0.h(cwVar, " not attached to Activity", "Fragment ");
                            return;
                        }
                    default:
                        kh0 kh0Var2 = cwVar.m0;
                        kh0Var2.getClass();
                        if (cwVar.q0 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        if (kh0Var2.d(ys3Var2, !((LikeButton) ((FavoriteButton) r2.e).a.b).h)) {
                            x43 x43Var17 = cwVar.q0;
                            if (x43Var17 == null) {
                                um1.w("binding");
                                throw null;
                            }
                            LikeButton likeButton = (LikeButton) ((FavoriteButton) x43Var17.e).a.b;
                            likeButton.onClick(likeButton);
                            return;
                        }
                        return;
                }
            }
        });
        x43 x43Var17 = this.q0;
        if (x43Var17 == null) {
            um1.w("binding");
            throw null;
        }
        final int i2 = 1;
        ((AppCompatImageView) x43Var17.h).setOnClickListener(new View.OnClickListener(this) { // from class: aw
            public final /* synthetic */ cw b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i22 = i2;
                ys3 ys3Var2 = ys3Var;
                cw cwVar = this.b;
                switch (i22) {
                    case 0:
                        kh0 kh0Var = cwVar.m0;
                        kh0Var.getClass();
                        kh0Var.b(ys3Var2);
                        return;
                    case 1:
                        Intent intent = new Intent();
                        intent.setAction("android.intent.action.SEND");
                        intent.putExtra("android.intent.extra.TEXT", "https://share-vs.tombayley.dev/style/" + ys3Var2.e());
                        intent.setType("text/plain");
                        Intent intentCreateChooser = Intent.createChooser(intent, null);
                        y61 y61Var = cwVar.s;
                        if (y61Var != null) {
                            y61Var.g.startActivity(intentCreateChooser, null);
                            return;
                        } else {
                            zz0.h(cwVar, " not attached to Activity", "Fragment ");
                            return;
                        }
                    default:
                        kh0 kh0Var2 = cwVar.m0;
                        kh0Var2.getClass();
                        if (cwVar.q0 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        if (kh0Var2.d(ys3Var2, !((LikeButton) ((FavoriteButton) r2.e).a.b).h)) {
                            x43 x43Var172 = cwVar.q0;
                            if (x43Var172 == null) {
                                um1.w("binding");
                                throw null;
                            }
                            LikeButton likeButton = (LikeButton) ((FavoriteButton) x43Var172.e).a.b;
                            likeButton.onClick(likeButton);
                            return;
                        }
                        return;
                }
            }
        });
        x43 x43Var18 = this.q0;
        if (x43Var18 == null) {
            um1.w("binding");
            throw null;
        }
        ((FavoriteButton) x43Var18.e).setFavorited(ys3Var.h());
        x43 x43Var19 = this.q0;
        if (x43Var19 == null) {
            um1.w("binding");
            throw null;
        }
        ((FavoriteButton) x43Var19.e).setNumberOfFavorites(ys3Var.c());
        x43 x43Var20 = this.q0;
        if (x43Var20 == null) {
            um1.w("binding");
            throw null;
        }
        final int i3 = 2;
        ((FavoriteButton) x43Var20.e).setOnClickListener(new View.OnClickListener(this) { // from class: aw
            public final /* synthetic */ cw b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i22 = i3;
                ys3 ys3Var2 = ys3Var;
                cw cwVar = this.b;
                switch (i22) {
                    case 0:
                        kh0 kh0Var = cwVar.m0;
                        kh0Var.getClass();
                        kh0Var.b(ys3Var2);
                        return;
                    case 1:
                        Intent intent = new Intent();
                        intent.setAction("android.intent.action.SEND");
                        intent.putExtra("android.intent.extra.TEXT", "https://share-vs.tombayley.dev/style/" + ys3Var2.e());
                        intent.setType("text/plain");
                        Intent intentCreateChooser = Intent.createChooser(intent, null);
                        y61 y61Var = cwVar.s;
                        if (y61Var != null) {
                            y61Var.g.startActivity(intentCreateChooser, null);
                            return;
                        } else {
                            zz0.h(cwVar, " not attached to Activity", "Fragment ");
                            return;
                        }
                    default:
                        kh0 kh0Var2 = cwVar.m0;
                        kh0Var2.getClass();
                        if (cwVar.q0 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        if (kh0Var2.d(ys3Var2, !((LikeButton) ((FavoriteButton) r2.e).a.b).h)) {
                            x43 x43Var172 = cwVar.q0;
                            if (x43Var172 == null) {
                                um1.w("binding");
                                throw null;
                            }
                            LikeButton likeButton = (LikeButton) ((FavoriteButton) x43Var172.e).a.b;
                            likeButton.onClick(likeButton);
                            return;
                        }
                        return;
                }
            }
        });
        x43 x43Var21 = this.q0;
        if (x43Var21 == null) {
            um1.w("binding");
            throw null;
        }
        ((FavoriteButton) x43Var21.e).setOnFavoriteListener(new ly2(21, (Object) this, (Object) ys3Var, (boolean) (objArr == true ? 1 : 0)));
        ji0 ji0VarB = ys3Var.b();
        ji0VarB.getClass();
        new s15(W(), 10).u(R.layout.volume_panel_custom, new h7(3, this, ji0VarB));
    }

    public cw() {
        this(null, null, null, null, 14);
        if (z()) {
            h0();
        }
    }
}
