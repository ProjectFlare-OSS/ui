package com.google.android.libraries.ads.mobile.sdk.common;

import ads_mobile_sdk.a0;
import ads_mobile_sdk.b80;
import ads_mobile_sdk.c0;
import ads_mobile_sdk.fp0;
import ads_mobile_sdk.q33;
import ads_mobile_sdk.w23;
import ads_mobile_sdk.zo0;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import defpackage.ee0;
import defpackage.ep1;
import defpackage.kf0;
import defpackage.ku1;
import defpackage.mk5;
import defpackage.n80;
import defpackage.nz4;
import defpackage.sq;
import defpackage.tu4;
import defpackage.vi4;
import defpackage.zv0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class AdActivity extends n80 {
    public nz4 u;

    @Override // defpackage.n80, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        nz4 nz4Var = this.u;
        if (nz4Var != null) {
            nz4Var.onConfigurationChanged(configuration);
        }
    }

    @Override // defpackage.n80, defpackage.m80, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ep1 ep1Var;
        Bundle bundle2;
        super.onCreate(bundle);
        vi4.a.getClass();
        if (!zo0.b.b()) {
            finish();
            return;
        }
        Bundle extras = getIntent().getExtras();
        ee0 ee0Var = null;
        Integer numValueOf = (extras == null || (bundle2 = extras.getBundle("ad_activity_delegate_bundle")) == null) ? null : Integer.valueOf(bundle2.getInt("ad_activity_delegate"));
        if (numValueOf == null) {
            ((w23) ((tu4) ((b80) ((vi4) zo0.c.getValue())).A.get())).a("AdActivityMissingDelegateKey", new Exception("AdActivityMissingDelegateKey"));
            fp0.a("Could not retrieve AdActivityDelegate key", (Throwable) null);
            finish();
            return;
        }
        ku1 ku1Var = zo0.c;
        a0 a0Var = (a0) ((c0) ((b80) ((vi4) ku1Var.getValue())).L.get()).d.remove(numValueOf);
        if (a0Var != null && (ep1Var = a0Var.b) != null) {
            ep1Var.c(null);
        }
        nz4 nz4Var = a0Var != null ? a0Var.a : null;
        if (nz4Var == null) {
            ((w23) ((tu4) ((b80) ((vi4) ku1Var.getValue())).A.get())).a("AdActivityMissingDelegate", new Exception("AdActivityMissingDelegate"));
            fp0.a("No AdActivityDelegate associated with key", (Throwable) null);
            finish();
            return;
        }
        this.u = nz4Var;
        requestWindowFeature(1);
        try {
            getWindow().getDecorView().getClass();
            nz4Var.a(this);
        } catch (Exception e) {
            vi4.a.getClass();
            ku1 ku1Var2 = zo0.c;
            ((w23) ((tu4) ((b80) ((vi4) ku1Var2.getValue())).A.get())).a("AdActivityDecorViewWorkaround", e);
            fp0.a("Failed to get DecorView", e);
            kf0 kf0Var = (kf0) ((b80) ((vi4) ku1Var2.getValue())).q.get();
            sq sqVar = new sq(nz4Var, ee0Var, 9);
            kf0Var.getClass();
            mk5.T(kf0Var, zv0.a, new q33(sqVar, null), 2);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        nz4 nz4Var = this.u;
        if (nz4Var != null) {
            nz4Var.onDestroy();
        }
        this.u = null;
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        nz4 nz4Var = this.u;
        if (nz4Var != null) {
            nz4Var.onPause();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        nz4 nz4Var = this.u;
        if (nz4Var != null) {
            nz4Var.d();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        nz4 nz4Var = this.u;
        if (nz4Var != null) {
            nz4Var.onResume();
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        nz4 nz4Var = this.u;
        if (nz4Var != null) {
            nz4Var.b();
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        nz4 nz4Var = this.u;
        if (nz4Var != null) {
            nz4Var.a();
        }
        super.onStop();
    }

    @Override // defpackage.n80, android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        nz4 nz4Var = this.u;
        if (nz4Var != null) {
            nz4Var.c();
        }
    }

    @Override // defpackage.n80, android.app.Activity
    public final void setContentView(int i) {
        super.setContentView(i);
        nz4 nz4Var = this.u;
        if (nz4Var != null) {
            nz4Var.e();
        }
    }

    @Override // defpackage.n80, android.app.Activity
    public final void setContentView(View view) {
        super.setContentView(view);
        nz4 nz4Var = this.u;
        if (nz4Var != null) {
            nz4Var.e();
        }
    }

    @Override // defpackage.n80, android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
        nz4 nz4Var = this.u;
        if (nz4Var != null) {
            nz4Var.e();
        }
    }
}
