package ads_mobile_sdk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import android.os.SystemClock;
import defpackage.as4;
import defpackage.mk5;
import defpackage.mr4;
import defpackage.ul4;
import defpackage.uu4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gm0 extends uu4 {
    public final Context a;
    public final cm0 b;
    public final mr4 c;
    public final defpackage.kf0 d;
    public SensorManager e;
    public Sensor f;
    public float g;
    public float h;
    public long i;
    public int j;
    public boolean k;
    public boolean l;
    public ul4 m;
    public boolean n;

    public gm0(Context context, cm0 cm0Var, mr4 mr4Var, defpackage.kf0 kf0Var) {
        context.getClass();
        cm0Var.getClass();
        mr4Var.getClass();
        kf0Var.getClass();
        this.a = context;
        this.b = cm0Var;
        this.c = mr4Var;
        this.d = kf0Var;
        int i = defpackage.es0.d;
        this.i = as4.H(SystemClock.elapsedRealtime(), defpackage.gs0.MILLISECONDS);
    }

    @Override // defpackage.uu4
    public final void a(SensorEvent sensorEvent) {
        Float fValueOf = Float.valueOf(45.0f);
        sensorEvent.getClass();
        cm0 cm0Var = this.b;
        cm0Var.getClass();
        if (((Boolean) cm0Var.a("gads:inspector:flick_enabled", Boolean.TRUE, vl.b)).booleanValue()) {
            int i = defpackage.es0.d;
            this.c.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            defpackage.gs0 gs0Var = defpackage.gs0.MILLISECONDS;
            long jH = as4.H(jElapsedRealtime, gs0Var);
            long j = this.i;
            cm0 cm0Var2 = this.b;
            cm0Var2.getClass();
            if (defpackage.es0.c(jH, defpackage.es0.h(j, ((defpackage.es0) cm0Var2.a("gads:inspector:flick_reset_time_ms", new defpackage.es0(as4.G(3000, gs0Var)), vl.j)).a)) > 0) {
                this.j = 0;
                this.i = jH;
                this.k = false;
                this.l = false;
                this.g = this.h;
            }
            float f = this.h + (sensorEvent.values[1] * 4.0f);
            this.h = f;
            float f2 = this.g;
            cm0 cm0Var3 = this.b;
            cm0Var3.getClass();
            jl jlVar = vl.e;
            float fFloatValue = ((Number) cm0Var3.a("gads:inspector:flick_rotation_threshold", fValueOf, jlVar)).floatValue() + f2;
            float f3 = this.h;
            if (f > fFloatValue) {
                this.g = f3;
                this.l = true;
            } else {
                float f4 = this.g;
                cm0 cm0Var4 = this.b;
                cm0Var4.getClass();
                if (f3 < f4 - ((Number) cm0Var4.a("gads:inspector:flick_rotation_threshold", fValueOf, jlVar)).floatValue()) {
                    this.g = this.h;
                    this.k = true;
                }
            }
            if (Float.isInfinite(this.h)) {
                this.h = 0.0f;
                this.g = 0.0f;
            }
            if (this.k && this.l) {
                fp0.b("Flick detected.", null);
                this.i = jH;
                this.j++;
                this.k = false;
                this.l = false;
                defpackage.kf0 kf0Var = this.d;
                fm0 fm0Var = new fm0(this, null);
                kf0Var.getClass();
                mk5.T(kf0Var, defpackage.zv0.a, new q33(fm0Var, null), 2);
            }
        }
    }

    public final void b() {
        synchronized (this) {
            try {
                cm0 cm0Var = this.b;
                cm0Var.getClass();
                if (((Boolean) cm0Var.a("gads:inspector:flick_enabled", Boolean.TRUE, vl.b)).booleanValue()) {
                    SensorManager sensorManager = (SensorManager) this.a.getSystemService(SensorManager.class);
                    Sensor defaultSensor = sensorManager != null ? sensorManager.getDefaultSensor(4) : null;
                    if (!this.n && sensorManager != null && defaultSensor != null) {
                        this.e = sensorManager;
                        this.f = defaultSensor;
                        cm0 cm0Var2 = this.b;
                        cm0Var2.getClass();
                        int i = defpackage.es0.d;
                        sensorManager.registerListener(this, defaultSensor, 3, ((int) defpackage.es0.j(((defpackage.es0) cm0Var2.a("gads:inspector:flick_reset_time_ms", new defpackage.es0(as4.G(3000, defpackage.gs0.MILLISECONDS)), vl.j)).a, defpackage.gs0.MICROSECONDS)) / 100);
                        this.n = true;
                        fp0.b("Listening for flick gestures.", null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.uu4
    public final void a(Sensor sensor) {
        sensor.getClass();
    }

    public final void a() {
        synchronized (this) {
            try {
                if (this.n) {
                    SensorManager sensorManager = this.e;
                    if (sensorManager != null) {
                        Sensor sensor = this.f;
                        if (sensor != null) {
                            sensorManager.unregisterListener(this, sensor);
                            this.n = false;
                            fp0.b("Stopped listening for flick gestures.", null);
                        } else {
                            defpackage.um1.w("gyroscope");
                            throw null;
                        }
                    } else {
                        defpackage.um1.w("sensorManager");
                        throw null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
