package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ug5 extends ik5 {
    public static final Pair A = new Pair("", 0L);
    public SharedPreferences d;
    public SharedPreferences e;
    public pg5 f;
    public final mg5 g;
    public final xt h;
    public String i;
    public boolean j;
    public long k;
    public final mg5 l;
    public final gg5 m;
    public final xt n;
    public final k24 o;
    public final gg5 p;
    public final mg5 q;
    public final mg5 r;
    public boolean s;
    public final gg5 t;
    public final gg5 u;
    public final mg5 v;
    public final xt w;
    public final xt x;
    public final mg5 y;
    public final k24 z;

    public ug5(ji5 ji5Var) {
        super(ji5Var);
        this.l = new mg5(this, "session_timeout", 1800000L);
        this.m = new gg5(this, "start_new_session", true);
        this.q = new mg5(this, "last_pause_time", 0L);
        this.r = new mg5(this, "session_id", 0L);
        this.n = new xt(this, "non_personalized_ads");
        this.o = new k24(this, "last_received_uri_timestamps_by_source");
        this.p = new gg5(this, "allow_remote_dynamite", false);
        this.g = new mg5(this, "first_open_time", 0L);
        n95.g("app_install_time");
        this.h = new xt(this, "app_instance_id");
        this.t = new gg5(this, "app_backgrounded", false);
        this.u = new gg5(this, "deep_link_retrieval_complete", false);
        this.v = new mg5(this, "deep_link_retrieval_attempts", 0L);
        this.w = new xt(this, "firebase_feature_rollouts");
        this.x = new xt(this, "deferred_attribution_cache");
        this.y = new mg5(this, "deferred_attribution_cache_timestamp", 0L);
        this.z = new k24(this, "default_event_parameters");
    }

    @Override // defpackage.ik5
    public final boolean q() {
        return true;
    }

    public final SharedPreferences t() {
        p();
        r();
        n95.j(this.d);
        return this.d;
    }

    public final SharedPreferences u() {
        p();
        r();
        if (this.e == null) {
            ji5 ji5Var = (ji5) this.b;
            String strValueOf = String.valueOf(ji5Var.a.getPackageName());
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            sb0 sb0Var = if5Var.o;
            String strConcat = strValueOf.concat("_preferences");
            sb0Var.c(strConcat, "Default prefs file");
            this.e = ji5Var.a.getSharedPreferences(strConcat, 0);
        }
        return this.e;
    }

    public final SparseArray v() {
        Bundle bundleE = this.o.e();
        int[] intArray = bundleE.getIntArray("uriSources");
        long[] longArray = bundleE.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray();
        }
        if (intArray.length != longArray.length) {
            if5 if5Var = ((ji5) this.b).f;
            ji5.l(if5Var);
            if5Var.g.b("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray();
        }
        SparseArray sparseArray = new SparseArray();
        for (int i = 0; i < intArray.length; i++) {
            sparseArray.put(intArray[i], Long.valueOf(longArray[i]));
        }
        return sparseArray;
    }

    public final tk5 w() {
        p();
        return tk5.c(t().getInt("consent_source", 100), t().getString("consent_settings", "G1"));
    }

    public final boolean x(ds5 ds5Var) {
        p();
        String string = t().getString("stored_tcf_param", "");
        String strA = ds5Var.a();
        if (strA.equals(string)) {
            return false;
        }
        SharedPreferences.Editor editorEdit = t().edit();
        editorEdit.putString("stored_tcf_param", strA);
        editorEdit.apply();
        return true;
    }

    public final void y(boolean z) {
        p();
        if5 if5Var = ((ji5) this.b).f;
        ji5.l(if5Var);
        if5Var.o.c(Boolean.valueOf(z), "App measurement setting deferred collection");
        SharedPreferences.Editor editorEdit = t().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z);
        editorEdit.apply();
    }

    public final boolean z(long j) {
        return j - this.l.a() > this.q.a();
    }
}
