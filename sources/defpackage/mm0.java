package defpackage;

import android.animation.ValueAnimator;
import android.util.Log;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BaseInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.material.chip.Chip;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import com.tombayley.volumepanel.service.ui.panels.PanelOneUi3Expanded;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mm0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mm0(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        int i = this.a;
        xd3 xd3Var = xd3.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (i) {
            case 0:
                om0 om0Var = (om0) obj4;
                cp cpVar = (cp) obj3;
                String str2 = cpVar.a;
                y24 y24Var = (y24) obj2;
                fo foVar = (fo) obj;
                om0Var.getClass();
                Logger logger = om0.f;
                try {
                    s24 s24VarA = om0Var.c.a(str2);
                    if (s24VarA == null) {
                        String str3 = "Transport backend '" + str2 + "' is not registered";
                        logger.warning(str3);
                        y24Var.c(new IllegalArgumentException(str3));
                    } else {
                        om0Var.e.n(new j(om0Var, cpVar, ((o00) s24VarA).a(foVar), 8));
                        y24Var.c(null);
                    }
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    y24Var.c(e);
                    return;
                }
                break;
            case 1:
                ((xo0) obj4).b.d((AppCompatImageView) obj3, new vd3(r7.getMeasuredWidth() * 0.65f, 0.0f, xd3Var, wd3.a), new yo0((o14) obj2, (v33) obj, 1));
                break;
            case 2:
                ((xo0) obj4).b.d((AppCompatImageView) obj3, new vd3(0.0f, r7.getMeasuredWidth() * 0.65f, xd3Var, wd3.b), new yo0((o14) obj2, (mm0) obj, 0));
                break;
            case 3:
                ((wa1) obj3).r((o62) obj4, (l62) obj2, (ArrayList) obj);
                break;
            case 4:
                ((wa1) obj3).r((o62) obj4, (l62) obj2, (Collection) obj);
                break;
            case 5:
                int i2 = PanelOneUi3Expanded.o0;
                ViewPropertyAnimator listener = ((PanelOneUi3Expanded) obj4).animate().alpha(((s33) obj3).a).setDuration(250L).setListener(new tw0(new kj2((on2) obj2)));
                listener.getClass();
                if (((r33) obj).a) {
                    listener.setInterpolator(new AccelerateInterpolator()).scaleX(0.9f).scaleY(0.9f);
                }
                listener.start();
                break;
            case 6:
                vo2 vo2Var = (vo2) obj4;
                ro2 ro2Var = (ro2) obj3;
                tw0 tw0Var = (tw0) obj2;
                tn2 tn2Var = (tn2) obj;
                if (!vo2Var.A) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(300L);
                    BaseInterpolator baseInterpolator = ro2Var.c;
                    if (baseInterpolator != null) {
                        valueAnimatorOfFloat.setInterpolator(baseInterpolator);
                    }
                    valueAnimatorOfFloat.addUpdateListener(new ph(valueAnimatorOfFloat, vo2Var, ro2Var, tn2Var, 1));
                    valueAnimatorOfFloat.addListener(tw0Var);
                    valueAnimatorOfFloat.start();
                    vo2Var.O = valueAnimatorOfFloat;
                    break;
                }
                break;
            case 7:
                StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) obj3;
                String str4 = (String) obj2;
                String str5 = (String) obj;
                try {
                    ((fw) obj4).h0();
                } catch (IllegalStateException e2) {
                    Log.e("VolumeStyles", "", e2);
                    FirebaseCrashlytics.getInstance().recordException(e2);
                }
                String strG = styleCreatorActivity.A().g();
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) styleCreatorActivity.A().f().d();
                cw cwVar = new cw(new ys3(str4, strG, (googleSignInAccount == null || (str = googleSignInAccount.j) == null) ? "" : str, System.currentTimeMillis(), str5, styleCreatorActivity.z().getCustomStyleData()), styleCreatorActivity.L, null, null, 12);
                styleCreatorActivity.I = cwVar;
                n71 n71VarM = styleCreatorActivity.m();
                cw cwVar2 = styleCreatorActivity.I;
                cwVar2.getClass();
                cwVar.g0(n71VarM, cwVar2.x);
                break;
            case 8:
                ((UserMetadata) obj4).lambda$setNewSession$0((String) obj3, (Map) obj2, (List) obj);
                break;
            default:
                io2 io2Var = (io2) obj2;
                ((ia4) obj4).w.removeView((Chip) obj3);
                io2Var.getClass();
                ft3 ft3Var = (ft3) io2Var.b;
                ft3Var.c0().o.a().remove((String) obj);
                ft3Var.d0();
                ft3Var.c0().m(ft3Var.W());
                break;
        }
    }
}
