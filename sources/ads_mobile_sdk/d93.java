package ads_mobile_sdk;

import android.util.DisplayMetrics;
import android.view.View;
import defpackage.bn4;
import defpackage.dk4;
import defpackage.um4;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d93 extends ru2 {
    public final DisplayMetrics f;
    public final View g;

    public d93(dk4 dk4Var, bn4 bn4Var, DisplayMetrics displayMetrics, View view, n33 n33Var) {
        super("2c+/wt3PUs9PW6McTKdozUYslGJbv1KbO2RTpgBiG3zg+psdnceufS1cxptAUtT7", "pt0yybXhpJucOxTy55ZEdASXAO5i4hrYb6g0M/cK4xI=", dk4Var, bn4Var, n33Var.a(zg0.EVENT_ID_VIEW_SIGNALS_TASK));
        this.f = displayMetrics;
        this.g = view;
    }

    @Override // ads_mobile_sdk.ru2
    public final void a(Method method, dk4 dk4Var) throws IllegalAccessException, InvocationTargetException {
        View view = this.g;
        if (view == null) {
            return;
        }
        Object objInvoke = method.invoke("", this.f, view);
        objInvoke.getClass();
        Long[] lArr = (Long[]) objInvoke;
        um4 um4VarO = hb.o();
        long jLongValue = lArr[2].longValue();
        um4VarO.b();
        hb hbVar = (hb) um4VarO.b;
        hbVar.bitField0_ |= 4;
        hbVar.minAlphaSignal_ = jLongValue;
        long jLongValue2 = lArr[1].longValue();
        um4VarO.b();
        hb hbVar2 = (hb) um4VarO.b;
        hbVar2.bitField0_ |= 8;
        hbVar2.viewHeight_ = jLongValue2;
        long jLongValue3 = lArr[0].longValue();
        um4VarO.b();
        hb hbVar3 = (hb) um4VarO.b;
        hbVar3.bitField0_ |= 16;
        hbVar3.viewWidth_ = jLongValue3;
        long jLongValue4 = lArr[3].longValue();
        um4VarO.b();
        hb hbVar4 = (hb) um4VarO.b;
        hbVar4.bitField0_ = 1 | hbVar4.bitField0_;
        hbVar4.percentAdOnScreen_ = jLongValue4;
        long jLongValue5 = lArr[4].longValue();
        um4VarO.b();
        hb hbVar5 = (hb) um4VarO.b;
        hbVar5.bitField0_ |= 32;
        hbVar5.displayDensity_ = jLongValue5;
        hb hbVar6 = (hb) um4VarO.a();
        dk4Var.b();
        ib ibVar = (ib) dk4Var.b;
        ibVar.getClass();
        ibVar.visibilitySignal_ = hbVar6;
        ibVar.bitField1_ |= 524288;
    }
}
