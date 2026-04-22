package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.airbnb.lottie.LottieAnimationView;
import com.github.ybq.android.spinkit.SpinKitView;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.hanks.htextview.evaporate.EvaporateTextView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fw extends i93 {
    public v5 l0;
    public ps3 m0;

    @Override // defpackage.w61
    public final View G(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        return (LinearLayout) v5.a(layoutInflater.inflate(R.layout.style_creator_sheet_submitting_style, viewGroup, false)).d;
    }

    @Override // defpackage.w61
    public final void S(View view, Bundle bundle) {
        view.getClass();
        v5 v5VarA = v5.a(view);
        this.l0 = v5VarA;
        ((TextInputLayout) v5VarA.i).setHint("(" + v(R.string.optional) + ") " + v(R.string.enter_name));
        v5 v5Var = this.l0;
        if (v5Var == null) {
            um1.w("binding");
            throw null;
        }
        ((TextInputLayout) v5Var.i).setCounterMaxLength(25);
        v5 v5Var2 = this.l0;
        if (v5Var2 == null) {
            um1.w("binding");
            throw null;
        }
        final int i = 0;
        v5Var2.c.setOnClickListener(new View.OnClickListener(this) { // from class: ew
            public final /* synthetic */ fw b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String string;
                int i2 = i;
                fw fwVar = this.b;
                switch (i2) {
                    case 0:
                        ps3 ps3Var = fwVar.m0;
                        if (ps3Var == null) {
                            um1.w("btnListener");
                            throw null;
                        }
                        v5 v5Var3 = fwVar.l0;
                        if (v5Var3 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        Editable text = ((TextInputEditText) v5Var3.h).getText();
                        if (text == null || (string = text.toString()) == null) {
                            string = "";
                        }
                        StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) ps3Var.b;
                        fw fwVar2 = (fw) ps3Var.c;
                        v5 v5Var4 = fwVar2.l0;
                        if (v5Var4 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((TextInputLayout) v5Var4.i).setVisibility(8);
                        v5 v5Var5 = fwVar2.l0;
                        if (v5Var5 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((AppCompatTextView) v5Var5.l).setVisibility(8);
                        v5 v5Var6 = fwVar2.l0;
                        if (v5Var6 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((LinearLayout) v5Var6.g).setVisibility(8);
                        v5 v5Var7 = fwVar2.l0;
                        if (v5Var7 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((FrameLayout) v5Var7.e).setVisibility(0);
                        v5 v5Var8 = fwVar2.l0;
                        if (v5Var8 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        EvaporateTextView evaporateTextView = (EvaporateTextView) v5Var8.k;
                        String strV = fwVar2.v(R.string.style_creator_style_submitting);
                        hx0 hx0Var = evaporateTextView.a;
                        hx0Var.e.post(new q85(7, hx0Var, strV, false));
                        fwVar2.b0 = false;
                        Dialog dialog = fwVar2.g0;
                        if (dialog != null) {
                            dialog.setCancelable(false);
                        }
                        ws3 ws3VarA = styleCreatorActivity.A();
                        ji0 customStyleData = styleCreatorActivity.z().getCustomStyleData();
                        jo2 jo2Var = new jo2(fwVar2, styleCreatorActivity, string, 20);
                        customStyleData.getClass();
                        SharedPreferences sharedPreferences = styleCreatorActivity.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
                        sharedPreferences.getClass();
                        if (System.currentTimeMillis() - sharedPreferences.getLong("last_submission_time", 0L) < 200000) {
                            fwVar2.h0();
                            String string2 = styleCreatorActivity.getString(R.string.submitted_too_many_styles_message);
                            string2.getClass();
                            dw dwVar = new dw(String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf((int) Math.ceil(((200000 - r12) / 1000.0f) / 60.0f))}, 1)));
                            dwVar.g0(styleCreatorActivity.m(), dwVar.x);
                            return;
                        }
                        s42 s42Var = ws3VarA.k;
                        if (s42Var == null) {
                            um1.w("submissionsPerDayHelper");
                            throw null;
                        }
                        SharedPreferences sharedPreferences2 = (SharedPreferences) s42Var.b;
                        String str = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
                        str.getClass();
                        String string3 = sharedPreferences2.getString("style_feed_last_submission_date", "");
                        string3.getClass();
                        if ((str.equals(string3) ? sharedPreferences2.getInt("style_feed_submissions_today", 0) : 0) >= 6) {
                            fwVar2.h0();
                            String string4 = styleCreatorActivity.getString(R.string.submitted_too_many_styles_today_message);
                            string4.getClass();
                            dw dwVar2 = new dw(string4);
                            dwVar2.g0(styleCreatorActivity.m(), dwVar2.x);
                            return;
                        }
                        ws3VarA.k();
                        Object objD = ws3VarA.f().d();
                        objD.getClass();
                        Object objD2 = ws3VarA.f().d();
                        objD2.getClass();
                        String str2 = ((GoogleSignInAccount) objD2).h;
                        if (str2 == null) {
                            FirebaseCrashlytics.getInstance().recordException(nm4.h("signInIdToken when trying to submit style", "VolumeStyles", ""));
                            jo2Var.w();
                            return;
                        }
                        Map map = ws3VarA.u;
                        if (map == null) {
                            um1.w("defaultStyleMap");
                            throw null;
                        }
                        int size = customStyleData.j(map).size();
                        if (size >= 4) {
                            customStyleData.d(styleCreatorActivity, ws3VarA.d());
                            ws3VarA.l.f(new r73(str2, string, customStyleData)).b(new jo2(jo2Var, sharedPreferences, ws3VarA, 25));
                            return;
                        }
                        v5 v5Var9 = fwVar2.l0;
                        if (v5Var9 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((EvaporateTextView) v5Var9.k).setVisibility(8);
                        v5 v5Var10 = fwVar2.l0;
                        if (v5Var10 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((AppCompatTextView) v5Var10.l).setVisibility(0);
                        v5 v5Var11 = fwVar2.l0;
                        if (v5Var11 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((AppCompatTextView) v5Var11.m).setVisibility(0);
                        v5 v5Var12 = fwVar2.l0;
                        if (v5Var12 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        AppCompatTextView appCompatTextView = (AppCompatTextView) v5Var12.m;
                        String strV2 = fwVar2.v(R.string.submit_style_not_unique_reqs);
                        strV2.getClass();
                        appCompatTextView.setText(String.format(strV2, Arrays.copyOf(new Object[]{4, Integer.valueOf(size)}, 2)));
                        v5 v5Var13 = fwVar2.l0;
                        if (v5Var13 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) v5Var13.f;
                        ViewGroup.LayoutParams layoutParams = lottieAnimationView.getLayoutParams();
                        Context context = lottieAnimationView.getContext();
                        context.getClass();
                        layoutParams.width = d55.o(context, 50);
                        ViewGroup.LayoutParams layoutParams2 = lottieAnimationView.getLayoutParams();
                        Context context2 = lottieAnimationView.getContext();
                        context2.getClass();
                        layoutParams2.height = d55.o(context2, 50);
                        lottieAnimationView.setVisibility(0);
                        lottieAnimationView.setAnimation(R.raw.lottie_failed);
                        lottieAnimationView.e();
                        v5 v5Var14 = fwVar2.l0;
                        if (v5Var14 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((SpinKitView) v5Var14.j).setVisibility(8);
                        v5 v5Var15 = fwVar2.l0;
                        if (v5Var15 != null) {
                            v5Var15.b.setVisibility(0);
                            return;
                        } else {
                            um1.w("binding");
                            throw null;
                        }
                    case 1:
                        ps3 ps3Var2 = fwVar.m0;
                        if (ps3Var2 != null) {
                            ((fw) ps3Var2.c).h0();
                            return;
                        } else {
                            um1.w("btnListener");
                            throw null;
                        }
                    default:
                        fwVar.h0();
                        return;
                }
            }
        });
        v5 v5Var3 = this.l0;
        if (v5Var3 == null) {
            um1.w("binding");
            throw null;
        }
        final int i2 = 1;
        v5Var3.a.setOnClickListener(new View.OnClickListener(this) { // from class: ew
            public final /* synthetic */ fw b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String string;
                int i22 = i2;
                fw fwVar = this.b;
                switch (i22) {
                    case 0:
                        ps3 ps3Var = fwVar.m0;
                        if (ps3Var == null) {
                            um1.w("btnListener");
                            throw null;
                        }
                        v5 v5Var32 = fwVar.l0;
                        if (v5Var32 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        Editable text = ((TextInputEditText) v5Var32.h).getText();
                        if (text == null || (string = text.toString()) == null) {
                            string = "";
                        }
                        StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) ps3Var.b;
                        fw fwVar2 = (fw) ps3Var.c;
                        v5 v5Var4 = fwVar2.l0;
                        if (v5Var4 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((TextInputLayout) v5Var4.i).setVisibility(8);
                        v5 v5Var5 = fwVar2.l0;
                        if (v5Var5 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((AppCompatTextView) v5Var5.l).setVisibility(8);
                        v5 v5Var6 = fwVar2.l0;
                        if (v5Var6 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((LinearLayout) v5Var6.g).setVisibility(8);
                        v5 v5Var7 = fwVar2.l0;
                        if (v5Var7 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((FrameLayout) v5Var7.e).setVisibility(0);
                        v5 v5Var8 = fwVar2.l0;
                        if (v5Var8 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        EvaporateTextView evaporateTextView = (EvaporateTextView) v5Var8.k;
                        String strV = fwVar2.v(R.string.style_creator_style_submitting);
                        hx0 hx0Var = evaporateTextView.a;
                        hx0Var.e.post(new q85(7, hx0Var, strV, false));
                        fwVar2.b0 = false;
                        Dialog dialog = fwVar2.g0;
                        if (dialog != null) {
                            dialog.setCancelable(false);
                        }
                        ws3 ws3VarA = styleCreatorActivity.A();
                        ji0 customStyleData = styleCreatorActivity.z().getCustomStyleData();
                        jo2 jo2Var = new jo2(fwVar2, styleCreatorActivity, string, 20);
                        customStyleData.getClass();
                        SharedPreferences sharedPreferences = styleCreatorActivity.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
                        sharedPreferences.getClass();
                        if (System.currentTimeMillis() - sharedPreferences.getLong("last_submission_time", 0L) < 200000) {
                            fwVar2.h0();
                            String string2 = styleCreatorActivity.getString(R.string.submitted_too_many_styles_message);
                            string2.getClass();
                            dw dwVar = new dw(String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf((int) Math.ceil(((200000 - r12) / 1000.0f) / 60.0f))}, 1)));
                            dwVar.g0(styleCreatorActivity.m(), dwVar.x);
                            return;
                        }
                        s42 s42Var = ws3VarA.k;
                        if (s42Var == null) {
                            um1.w("submissionsPerDayHelper");
                            throw null;
                        }
                        SharedPreferences sharedPreferences2 = (SharedPreferences) s42Var.b;
                        String str = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
                        str.getClass();
                        String string3 = sharedPreferences2.getString("style_feed_last_submission_date", "");
                        string3.getClass();
                        if ((str.equals(string3) ? sharedPreferences2.getInt("style_feed_submissions_today", 0) : 0) >= 6) {
                            fwVar2.h0();
                            String string4 = styleCreatorActivity.getString(R.string.submitted_too_many_styles_today_message);
                            string4.getClass();
                            dw dwVar2 = new dw(string4);
                            dwVar2.g0(styleCreatorActivity.m(), dwVar2.x);
                            return;
                        }
                        ws3VarA.k();
                        Object objD = ws3VarA.f().d();
                        objD.getClass();
                        Object objD2 = ws3VarA.f().d();
                        objD2.getClass();
                        String str2 = ((GoogleSignInAccount) objD2).h;
                        if (str2 == null) {
                            FirebaseCrashlytics.getInstance().recordException(nm4.h("signInIdToken when trying to submit style", "VolumeStyles", ""));
                            jo2Var.w();
                            return;
                        }
                        Map map = ws3VarA.u;
                        if (map == null) {
                            um1.w("defaultStyleMap");
                            throw null;
                        }
                        int size = customStyleData.j(map).size();
                        if (size >= 4) {
                            customStyleData.d(styleCreatorActivity, ws3VarA.d());
                            ws3VarA.l.f(new r73(str2, string, customStyleData)).b(new jo2(jo2Var, sharedPreferences, ws3VarA, 25));
                            return;
                        }
                        v5 v5Var9 = fwVar2.l0;
                        if (v5Var9 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((EvaporateTextView) v5Var9.k).setVisibility(8);
                        v5 v5Var10 = fwVar2.l0;
                        if (v5Var10 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((AppCompatTextView) v5Var10.l).setVisibility(0);
                        v5 v5Var11 = fwVar2.l0;
                        if (v5Var11 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((AppCompatTextView) v5Var11.m).setVisibility(0);
                        v5 v5Var12 = fwVar2.l0;
                        if (v5Var12 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        AppCompatTextView appCompatTextView = (AppCompatTextView) v5Var12.m;
                        String strV2 = fwVar2.v(R.string.submit_style_not_unique_reqs);
                        strV2.getClass();
                        appCompatTextView.setText(String.format(strV2, Arrays.copyOf(new Object[]{4, Integer.valueOf(size)}, 2)));
                        v5 v5Var13 = fwVar2.l0;
                        if (v5Var13 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) v5Var13.f;
                        ViewGroup.LayoutParams layoutParams = lottieAnimationView.getLayoutParams();
                        Context context = lottieAnimationView.getContext();
                        context.getClass();
                        layoutParams.width = d55.o(context, 50);
                        ViewGroup.LayoutParams layoutParams2 = lottieAnimationView.getLayoutParams();
                        Context context2 = lottieAnimationView.getContext();
                        context2.getClass();
                        layoutParams2.height = d55.o(context2, 50);
                        lottieAnimationView.setVisibility(0);
                        lottieAnimationView.setAnimation(R.raw.lottie_failed);
                        lottieAnimationView.e();
                        v5 v5Var14 = fwVar2.l0;
                        if (v5Var14 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((SpinKitView) v5Var14.j).setVisibility(8);
                        v5 v5Var15 = fwVar2.l0;
                        if (v5Var15 != null) {
                            v5Var15.b.setVisibility(0);
                            return;
                        } else {
                            um1.w("binding");
                            throw null;
                        }
                    case 1:
                        ps3 ps3Var2 = fwVar.m0;
                        if (ps3Var2 != null) {
                            ((fw) ps3Var2.c).h0();
                            return;
                        } else {
                            um1.w("btnListener");
                            throw null;
                        }
                    default:
                        fwVar.h0();
                        return;
                }
            }
        });
        v5 v5Var4 = this.l0;
        if (v5Var4 == null) {
            um1.w("binding");
            throw null;
        }
        final int i3 = 2;
        v5Var4.b.setOnClickListener(new View.OnClickListener(this) { // from class: ew
            public final /* synthetic */ fw b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String string;
                int i22 = i3;
                fw fwVar = this.b;
                switch (i22) {
                    case 0:
                        ps3 ps3Var = fwVar.m0;
                        if (ps3Var == null) {
                            um1.w("btnListener");
                            throw null;
                        }
                        v5 v5Var32 = fwVar.l0;
                        if (v5Var32 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        Editable text = ((TextInputEditText) v5Var32.h).getText();
                        if (text == null || (string = text.toString()) == null) {
                            string = "";
                        }
                        StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) ps3Var.b;
                        fw fwVar2 = (fw) ps3Var.c;
                        v5 v5Var42 = fwVar2.l0;
                        if (v5Var42 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((TextInputLayout) v5Var42.i).setVisibility(8);
                        v5 v5Var5 = fwVar2.l0;
                        if (v5Var5 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((AppCompatTextView) v5Var5.l).setVisibility(8);
                        v5 v5Var6 = fwVar2.l0;
                        if (v5Var6 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((LinearLayout) v5Var6.g).setVisibility(8);
                        v5 v5Var7 = fwVar2.l0;
                        if (v5Var7 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((FrameLayout) v5Var7.e).setVisibility(0);
                        v5 v5Var8 = fwVar2.l0;
                        if (v5Var8 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        EvaporateTextView evaporateTextView = (EvaporateTextView) v5Var8.k;
                        String strV = fwVar2.v(R.string.style_creator_style_submitting);
                        hx0 hx0Var = evaporateTextView.a;
                        hx0Var.e.post(new q85(7, hx0Var, strV, false));
                        fwVar2.b0 = false;
                        Dialog dialog = fwVar2.g0;
                        if (dialog != null) {
                            dialog.setCancelable(false);
                        }
                        ws3 ws3VarA = styleCreatorActivity.A();
                        ji0 customStyleData = styleCreatorActivity.z().getCustomStyleData();
                        jo2 jo2Var = new jo2(fwVar2, styleCreatorActivity, string, 20);
                        customStyleData.getClass();
                        SharedPreferences sharedPreferences = styleCreatorActivity.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
                        sharedPreferences.getClass();
                        if (System.currentTimeMillis() - sharedPreferences.getLong("last_submission_time", 0L) < 200000) {
                            fwVar2.h0();
                            String string2 = styleCreatorActivity.getString(R.string.submitted_too_many_styles_message);
                            string2.getClass();
                            dw dwVar = new dw(String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf((int) Math.ceil(((200000 - r12) / 1000.0f) / 60.0f))}, 1)));
                            dwVar.g0(styleCreatorActivity.m(), dwVar.x);
                            return;
                        }
                        s42 s42Var = ws3VarA.k;
                        if (s42Var == null) {
                            um1.w("submissionsPerDayHelper");
                            throw null;
                        }
                        SharedPreferences sharedPreferences2 = (SharedPreferences) s42Var.b;
                        String str = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
                        str.getClass();
                        String string3 = sharedPreferences2.getString("style_feed_last_submission_date", "");
                        string3.getClass();
                        if ((str.equals(string3) ? sharedPreferences2.getInt("style_feed_submissions_today", 0) : 0) >= 6) {
                            fwVar2.h0();
                            String string4 = styleCreatorActivity.getString(R.string.submitted_too_many_styles_today_message);
                            string4.getClass();
                            dw dwVar2 = new dw(string4);
                            dwVar2.g0(styleCreatorActivity.m(), dwVar2.x);
                            return;
                        }
                        ws3VarA.k();
                        Object objD = ws3VarA.f().d();
                        objD.getClass();
                        Object objD2 = ws3VarA.f().d();
                        objD2.getClass();
                        String str2 = ((GoogleSignInAccount) objD2).h;
                        if (str2 == null) {
                            FirebaseCrashlytics.getInstance().recordException(nm4.h("signInIdToken when trying to submit style", "VolumeStyles", ""));
                            jo2Var.w();
                            return;
                        }
                        Map map = ws3VarA.u;
                        if (map == null) {
                            um1.w("defaultStyleMap");
                            throw null;
                        }
                        int size = customStyleData.j(map).size();
                        if (size >= 4) {
                            customStyleData.d(styleCreatorActivity, ws3VarA.d());
                            ws3VarA.l.f(new r73(str2, string, customStyleData)).b(new jo2(jo2Var, sharedPreferences, ws3VarA, 25));
                            return;
                        }
                        v5 v5Var9 = fwVar2.l0;
                        if (v5Var9 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((EvaporateTextView) v5Var9.k).setVisibility(8);
                        v5 v5Var10 = fwVar2.l0;
                        if (v5Var10 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((AppCompatTextView) v5Var10.l).setVisibility(0);
                        v5 v5Var11 = fwVar2.l0;
                        if (v5Var11 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((AppCompatTextView) v5Var11.m).setVisibility(0);
                        v5 v5Var12 = fwVar2.l0;
                        if (v5Var12 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        AppCompatTextView appCompatTextView = (AppCompatTextView) v5Var12.m;
                        String strV2 = fwVar2.v(R.string.submit_style_not_unique_reqs);
                        strV2.getClass();
                        appCompatTextView.setText(String.format(strV2, Arrays.copyOf(new Object[]{4, Integer.valueOf(size)}, 2)));
                        v5 v5Var13 = fwVar2.l0;
                        if (v5Var13 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) v5Var13.f;
                        ViewGroup.LayoutParams layoutParams = lottieAnimationView.getLayoutParams();
                        Context context = lottieAnimationView.getContext();
                        context.getClass();
                        layoutParams.width = d55.o(context, 50);
                        ViewGroup.LayoutParams layoutParams2 = lottieAnimationView.getLayoutParams();
                        Context context2 = lottieAnimationView.getContext();
                        context2.getClass();
                        layoutParams2.height = d55.o(context2, 50);
                        lottieAnimationView.setVisibility(0);
                        lottieAnimationView.setAnimation(R.raw.lottie_failed);
                        lottieAnimationView.e();
                        v5 v5Var14 = fwVar2.l0;
                        if (v5Var14 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((SpinKitView) v5Var14.j).setVisibility(8);
                        v5 v5Var15 = fwVar2.l0;
                        if (v5Var15 != null) {
                            v5Var15.b.setVisibility(0);
                            return;
                        } else {
                            um1.w("binding");
                            throw null;
                        }
                    case 1:
                        ps3 ps3Var2 = fwVar.m0;
                        if (ps3Var2 != null) {
                            ((fw) ps3Var2.c).h0();
                            return;
                        } else {
                            um1.w("btnListener");
                            throw null;
                        }
                    default:
                        fwVar.h0();
                        return;
                }
            }
        });
    }
}
