package com.google.android.libraries.ads.mobile.sdk.internal.nativead;

import ads_mobile_sdk.bo1;
import ads_mobile_sdk.c71;
import ads_mobile_sdk.cl1;
import ads_mobile_sdk.e2;
import ads_mobile_sdk.e33;
import ads_mobile_sdk.h1;
import ads_mobile_sdk.jo1;
import ads_mobile_sdk.pd0;
import ads_mobile_sdk.q32;
import ads_mobile_sdk.qs;
import ads_mobile_sdk.s41;
import ads_mobile_sdk.t32;
import ads_mobile_sdk.tl1;
import ads_mobile_sdk.zl2;
import com.google.android.libraries.ads.mobile.sdk.internal.webview.PerAdNativeJavscriptEngineJsContext;
import com.google.gson.a;
import defpackage.ee0;
import defpackage.kf0;
import defpackage.lf0;
import defpackage.ow;
import defpackage.tu4;
import defpackage.y44;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class InternalNativeAd extends s41 {
    private final Optional<PerAdNativeJavscriptEngineJsContext> jsEngineContext;
    private PerAdNativeJavscriptEngineJsContext localJsEngineContext;
    public final cl1 p;
    public final tl1 q;
    public final bo1 r;
    public final jo1 s;
    public final c71 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalNativeAd(kf0 kf0Var, String str, h1 h1Var, qs qsVar, e33 e33Var, Optional optional, e2 e2Var, pd0 pd0Var, cl1 cl1Var, tl1 tl1Var, bo1 bo1Var, jo1 jo1Var, c71 c71Var, Optional optional2, q32 q32Var, zl2 zl2Var, a aVar, tu4 tu4Var, t32 t32Var) {
        super(str, h1Var, qsVar, e33Var, optional, e2Var, pd0Var, q32Var, zl2Var, t32Var);
        kf0Var.getClass();
        str.getClass();
        h1Var.getClass();
        qsVar.getClass();
        e33Var.getClass();
        optional.getClass();
        e2Var.getClass();
        pd0Var.getClass();
        cl1Var.getClass();
        tl1Var.getClass();
        bo1Var.getClass();
        jo1Var.getClass();
        c71Var.getClass();
        optional2.getClass();
        q32Var.getClass();
        zl2Var.getClass();
        aVar.getClass();
        tu4Var.getClass();
        t32Var.getClass();
        this.p = cl1Var;
        this.q = tl1Var;
        this.r = bo1Var;
        this.s = jo1Var;
        this.t = c71Var;
        this.jsEngineContext = optional2;
        this.localJsEngineContext = (PerAdNativeJavscriptEngineJsContext) optional2.orElse(null);
    }

    @Override // ads_mobile_sdk.s41, defpackage.ts4
    public final Object a(ee0 ee0Var) {
        this.localJsEngineContext = (PerAdNativeJavscriptEngineJsContext) ow.w(this.jsEngineContext);
        Object objA = super.a(ee0Var);
        return objA == lf0.a ? objA : y44.a;
    }

    @Override // ads_mobile_sdk.s41, defpackage.ts4
    public final void destroy() {
        super.destroy();
        this.q.a();
    }
}
