package defpackage;

import ads_mobile_sdk.bj2;
import ads_mobile_sdk.vq2;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.text.SpannableString;
import android.text.method.TransformationMethod;
import android.util.TypedValue;
import android.webkit.WebSettings;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import com.tombayley.volumepanel.service.ui.panels.PanelCustom;
import com.tombayley.volumepanel.service.ui.panels.PanelIosOverlay;
import java.io.IOException;
import java.net.URI;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import org.chromium.net.CronetException;
import org.chromium.net.UrlResponseInfo;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ya0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ya0(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObjectOptJSONObject;
        int i = 0;
        switch (this.a) {
            case 0:
                b53 b53Var = (b53) this.b;
                String str = (String) this.c;
                ta0 ta0Var = (ta0) this.d;
                l92 l92Var = b53Var.a;
                mb mbVar = (mb) ((az2) l92Var.b).get();
                if (mbVar == null) {
                    return;
                }
                JSONObject jSONObject = ta0Var.e;
                if (jSONObject.length() < 1) {
                    return;
                }
                JSONObject jSONObject2 = ta0Var.b;
                if (jSONObject2.length() >= 1 && (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("choiceId");
                    if (strOptString.isEmpty()) {
                        return;
                    }
                    synchronized (((Map) l92Var.c)) {
                        try {
                            if (!strOptString.equals(((Map) l92Var.c).get(str))) {
                                ((Map) l92Var.c).put(str, strOptString);
                                Bundle bundle = new Bundle();
                                bundle.putString("arm_key", str);
                                bundle.putString("arm_value", jSONObject2.optString(str));
                                bundle.putString("personalization_id", jSONObjectOptJSONObject.optString("personalizationId"));
                                bundle.putInt("arm_index", jSONObjectOptJSONObject.optInt("armIndex", -1));
                                bundle.putString("group", jSONObjectOptJSONObject.optString("group"));
                                nb nbVar = (nb) mbVar;
                                nbVar.a("fp", "personalization_assignment", bundle);
                                Bundle bundle2 = new Bundle();
                                bundle2.putString("_fpid", strOptString);
                                nbVar.a("fp", "_fpc", bundle2);
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
            case 1:
                ((CrashlyticsCore) this.b).lambda$logException$1((Throwable) this.c, (Map) this.d);
                return;
            case 2:
                xg0 xg0Var = (xg0) this.b;
                bz bzVar = (bz) this.c;
                z63 z63Var = (z63) this.d;
                nl0 nl0Var = (nl0) xg0Var.c;
                if (nl0Var.b.d()) {
                    bzVar.p(nl0Var, new IOException("Canceled"));
                    return;
                } else {
                    bzVar.m(nl0Var, z63Var);
                    return;
                }
            case 3:
                ((bz) this.c).p((nl0) ((xg0) this.b).c, (Throwable) this.d);
                return;
            case 4:
                fv0 fv0Var = (fv0) this.b;
                mk5 mk5Var = (mk5) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    o51 o51VarK = jw.k(fv0Var.a);
                    if (o51VarK == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    n51 n51Var = (n51) ((bv0) o51VarK.b);
                    synchronized (n51Var.d) {
                        n51Var.f = threadPoolExecutor;
                        break;
                    }
                    ((bv0) o51VarK.b).a(new ev0(mk5Var, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    mk5Var.Y(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 5:
                lo1 lo1Var = (lo1) this.b;
                String str2 = (String) this.c;
                yo1 yo1Var = (yo1) this.d;
                ud3.b("Cronet JavaUploadDataSinkBase#executeOnUploadExecutor " + str2 + " running callback");
                try {
                    xo1 xo1Var = ((vo1) lo1Var).m;
                    try {
                        yo1Var.mo20run();
                        break;
                    } catch (Throwable th2) {
                        xo1Var.c(new jc("Exception received from UploadDataProvider", th2));
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th3) {
                    try {
                        Trace.endSection();
                        break;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            case 6:
                xo1 xo1Var2 = (xo1) this.b;
                String str3 = (String) this.c;
                x64 x64Var = (x64) this.d;
                String string = URI.create(xo1Var2.m).resolve(str3).toString();
                xo1Var2.p = string;
                xo1Var2.e.add(string);
                xo1Var2.g(2, 3, new ma(18, xo1Var2, x64Var));
                return;
            case 7:
                uo1 uo1Var = (uo1) this.b;
                UrlResponseInfo urlResponseInfo = (UrlResponseInfo) this.c;
                CronetException cronetException = (CronetException) this.d;
                xo1 xo1Var3 = uo1Var.d;
                try {
                    uo1Var.a.onFailed(xo1Var3, urlResponseInfo, cronetException);
                    break;
                } catch (Exception e) {
                    xo1.a(xo1Var3, "onFailed", e);
                }
                uo1Var.d();
                xo1Var3.s.e.decrementAndGet();
                return;
            case 8:
                PanelCustom panelCustom = (PanelCustom) this.b;
                vd3 vd3Var = (vd3) this.c;
                on2 on2Var = (on2) this.d;
                int i2 = PanelCustom.l0;
                panelCustom.getScreenAnimator().d(panelCustom, vd3Var, new tm2(on2Var, 0));
                return;
            case 9:
                zm2 zm2Var = (zm2) this.b;
                zm2Var.getScreenAnimator().d(zm2Var, (vd3) this.c, new tm2((on2) this.d, 1));
                return;
            case 10:
                PanelIosOverlay panelIosOverlay = (PanelIosOverlay) this.b;
                on2 on2Var2 = (on2) this.c;
                tn2 tn2Var = (tn2) this.d;
                int i3 = PanelIosOverlay.e0;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(300L);
                valueAnimatorOfFloat.addUpdateListener(new pm2(valueAnimatorOfFloat, panelIosOverlay, tn2Var));
                valueAnimatorOfFloat.addListener(new tw0(new kj2(on2Var2)));
                valueAnimatorOfFloat.start();
                panelIosOverlay.setPositionAnimator(valueAnimatorOfFloat);
                return;
            case 11:
                dp2 dp2Var = (dp2) this.b;
                dp2Var.getScreenAnimator().d(dp2Var, (vd3) this.c, new tm2((on2) this.d, 2));
                return;
            case 12:
                StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) this.b;
                Runnable runnable = (Runnable) this.c;
                co0 co0Var = (co0) this.d;
                rl5 rl5Var = styleCreatorActivity.M;
                if (co0Var.b) {
                    return;
                }
                hw hwVar = styleCreatorActivity.H;
                if (hwVar != null) {
                    o14 o14Var = hwVar.o0;
                    if (o14Var == null) {
                        um1.w("binding");
                        throw null;
                    }
                    MaterialButton materialButton = (MaterialButton) o14Var.e;
                    if (o14Var == null) {
                        um1.w("binding");
                        throw null;
                    }
                    int currentTextColor = materialButton.getCurrentTextColor();
                    Context context = materialButton.getContext();
                    context.getClass();
                    context.getResources();
                    Context context2 = materialButton.getContext();
                    context2.getClass();
                    q30 q30Var = new q30(context2);
                    p30 p30Var = q30Var.a;
                    q30Var.c(1);
                    p30Var.i = Arrays.copyOf(new int[]{currentTextColor}, 1);
                    p30Var.a(0);
                    p30Var.a(0);
                    q30Var.invalidateSelf();
                    int i4 = ((int) (p30Var.q + p30Var.h)) * 2;
                    q30Var.setBounds(0, 0, i4, i4);
                    Context context3 = materialButton.getContext();
                    context3.getClass();
                    context3.getResources();
                    String string2 = materialButton.getContext().getString(R.string.loading);
                    if (string2 == null) {
                        string2 = null;
                    }
                    WeakHashMap weakHashMap = ey2.c;
                    if (weakHashMap.containsKey(materialButton)) {
                        ey2.a(materialButton);
                    }
                    TransformationMethod transformationMethod = materialButton.getTransformationMethod();
                    if (um1.d(transformationMethod != null ? transformationMethod.getClass().getName() : null, "android.text.method.AllCapsTransformationMethod") || (materialButton.getTransformationMethod() instanceof hb)) {
                        Context context4 = materialButton.getContext();
                        context4.getClass();
                        materialButton.setTransformationMethod(new gb(context4));
                    }
                    Context context5 = materialButton.getContext();
                    context5.getClass();
                    Resources resources = context5.getResources();
                    resources.getClass();
                    int iApplyDimension = (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics());
                    boolean zContainsKey = ey2.a.containsKey(materialButton);
                    br0 br0Var = new br0(q30Var, zContainsKey);
                    br0Var.a = iApplyDimension;
                    if (string2 == null) {
                        string2 = "";
                    }
                    SpannableString spannableString = new SpannableString(string2.concat(" "));
                    spannableString.setSpan(br0Var, spannableString.length() - 1, spannableString.length(), 33);
                    if (zContainsKey) {
                        sg0.g(materialButton, spannableString);
                    } else {
                        materialButton.setText(spannableString);
                    }
                    materialButton.addOnAttachStateChangeListener(ey2.e);
                    og ogVar = new og(1, materialButton);
                    weakHashMap.put(materialButton, new hr0(q30Var, ogVar));
                    q30Var.setCallback(ogVar);
                    q30Var.start();
                    q30Var.start();
                }
                rl5Var.getClass();
                rl5Var.c = runnable;
                styleCreatorActivity.N = co0Var;
                b7 b7Var = new b7(15, styleCreatorActivity);
                bj2 bj2Var = (bj2) co0Var.f;
                if (bj2Var != null || co0Var.b) {
                    bj2Var.getClass();
                    bj2Var.show(styleCreatorActivity, rl5Var);
                    return;
                }
                if (!co0Var.a) {
                    co0Var.h();
                }
                co0Var.b = true;
                co0Var.h = rl5Var;
                ((Handler) co0Var.g).postDelayed(new z73(i, co0Var, b7Var), 5000L);
                return;
            case 13:
                StyleCreatorActivity styleCreatorActivity2 = (StyleCreatorActivity) this.b;
                kh0 kh0Var = (kh0) this.c;
                ys3 ys3Var = (ys3) this.d;
                q04.e(styleCreatorActivity2, styleCreatorActivity2.getString(R.string.style_applied_short)).show();
                StyleCreatorActivity styleCreatorActivity3 = kh0Var.a;
                cw cwVar = styleCreatorActivity3.I;
                if (cwVar != null) {
                    cwVar.h0();
                }
                ji0 ji0VarB = ys3Var.b();
                ji0VarB.getClass();
                styleCreatorActivity3.v(ji0VarB);
                styleCreatorActivity3.C();
                return;
            case 14:
                StyleCreatorActivity styleCreatorActivity4 = (StyleCreatorActivity) this.b;
                ts3 ts3Var = (ts3) this.c;
                li1 li1Var = (li1) this.d;
                q04.e(styleCreatorActivity4, ts3Var.v(R.string.setting_unlocked_temporarily)).show();
                sl2 sl2Var = (sl2) li1Var;
                jg jgVarB = li1Var.b();
                ki1 ki1Var = ki1.c;
                jgVarB.getClass();
                jgVarB.d = ki1Var;
                sl2Var.setIsLocked(false);
                jg jgVarB2 = li1Var.b();
                ma maVar = new ma(16, li1Var, sl2Var);
                jgVarB2.getClass();
                ((Handler) jgVarB2.f).postDelayed(maVar, 100000L);
                return;
            case 15:
                ((ia4) this.b).u.setOnItemSelectedListener(new ha4((io2) this.c, (ga4[]) this.d));
                return;
            case 16:
                rl5 rl5Var2 = (rl5) this.b;
                ad4 ad4Var = (ad4) this.c;
                Context context6 = (Context) this.d;
                d55.v();
                if (ed4.i.b()) {
                    gd4.a.l(rl5Var2, new qs3(8, ad4Var));
                    return;
                }
                if (rl5Var2.b) {
                    WebSettings.getDefaultUserAgent(context6.getApplicationContext());
                }
                new Handler(Looper.getMainLooper()).post(new yc4(i, ad4Var));
                return;
            default:
                ((vq2) this.b).a((HashMap) this.c, (Context) this.d);
                return;
        }
    }
}
