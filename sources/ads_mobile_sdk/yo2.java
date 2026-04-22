package ads_mobile_sdk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import android.os.SystemClock;
import defpackage.as4;
import defpackage.ay4;
import defpackage.mk5;
import defpackage.mr4;
import defpackage.uu4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yo2 extends uu4 {
    public final Context a;
    public final cm0 b;
    public final mr4 c;
    public final defpackage.kf0 d;
    public SensorManager e;
    public Sensor f;
    public long g;
    public int h;
    public ay4 i;
    public boolean j;

    public yo2(Context context, cm0 cm0Var, mr4 mr4Var, defpackage.kf0 kf0Var) {
        context.getClass();
        cm0Var.getClass();
        mr4Var.getClass();
        kf0Var.getClass();
        this.a = context;
        this.b = cm0Var;
        this.c = mr4Var;
        this.d = kf0Var;
        int i = defpackage.es0.d;
        this.g = as4.G(0, defpackage.gs0.MILLISECONDS);
    }

    @Override // defpackage.uu4
    public final void a(SensorEvent sensorEvent) {
        sensorEvent.getClass();
        cm0 cm0Var = this.b;
        cm0Var.getClass();
        if (((Boolean) cm0Var.a("gads:inspector:shake_enabled", Boolean.TRUE, vl.b)).booleanValue()) {
            float[] fArr = sensorEvent.values;
            float f = fArr[0] / 9.80665f;
            float f2 = fArr[1] / 9.80665f;
            float f3 = fArr[2] / 9.80665f;
            float f4 = f3 * f3;
            float fSqrt = (float) Math.sqrt(f4 + (f2 * f2) + (f * f));
            cm0 cm0Var2 = this.b;
            cm0Var2.getClass();
            if (fSqrt < ((Number) cm0Var2.a("gads:inspector:shake_strength", Float.valueOf(2.0f), vl.e)).floatValue()) {
                return;
            }
            int i = defpackage.es0.d;
            this.c.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            defpackage.gs0 gs0Var = defpackage.gs0.MILLISECONDS;
            long jH = as4.H(jElapsedRealtime, gs0Var);
            long j = this.g;
            cm0 cm0Var3 = this.b;
            cm0Var3.getClass();
            defpackage.es0 es0Var = new defpackage.es0(as4.G(500, gs0Var));
            pl plVar = vl.j;
            if (defpackage.es0.c(jH, defpackage.es0.h(j, ((defpackage.es0) cm0Var3.a("gads:inspector:shake_interval", es0Var, plVar)).a)) < 0) {
                return;
            }
            long j2 = this.g;
            cm0 cm0Var4 = this.b;
            cm0Var4.getClass();
            if (defpackage.es0.c(jH, defpackage.es0.h(j2, ((defpackage.es0) cm0Var4.a("gads:inspector:shake_reset_time_ms", new defpackage.es0(as4.G(3000, gs0Var)), plVar)).a)) > 0) {
                this.h = 0;
            }
            fp0.b("Shake detected.", null);
            this.g = jH;
            this.h++;
            defpackage.kf0 kf0Var = this.d;
            xo2 xo2Var = new xo2(this, null);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(xo2Var, null), 2);
        }
    }

    public final void b() {
        synchronized (this) {
            try {
                cm0 cm0Var = this.b;
                cm0Var.getClass();
                if (((Boolean) cm0Var.a("gads:inspector:shake_enabled", Boolean.TRUE, vl.b)).booleanValue()) {
                    SensorManager sensorManager = (SensorManager) this.a.getSystemService(SensorManager.class);
                    Sensor defaultSensor = sensorManager != null ? sensorManager.getDefaultSensor(1) : null;
                    if (!this.j && sensorManager != null && defaultSensor != null) {
                        this.e = sensorManager;
                        this.f = defaultSensor;
                        cm0 cm0Var2 = this.b;
                        cm0Var2.getClass();
                        int i = defpackage.es0.d;
                        defpackage.gs0 gs0Var = defpackage.gs0.MILLISECONDS;
                        defpackage.es0 es0Var = new defpackage.es0(as4.G(500, gs0Var));
                        pl plVar = vl.j;
                        sensorManager.registerListener(this, defaultSensor, 3, ((int) defpackage.es0.j(((defpackage.es0) cm0Var2.a("gads:inspector:shake_interval", es0Var, plVar)).a, defpackage.gs0.MICROSECONDS)) / 10);
                        this.c.getClass();
                        long jH = as4.H(SystemClock.elapsedRealtime(), gs0Var);
                        cm0 cm0Var3 = this.b;
                        cm0Var3.getClass();
                        this.g = defpackage.es0.g(jH, ((defpackage.es0) cm0Var3.a("gads:inspector:shake_interval", new defpackage.es0(as4.G(500, gs0Var)), plVar)).a);
                        this.j = true;
                        fp0.b("Listening for shake gestures.", null);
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
                if (this.j) {
                    SensorManager sensorManager = this.e;
                    if (sensorManager != null) {
                        Sensor sensor = this.f;
                        if (sensor != null) {
                            sensorManager.unregisterListener(this, sensor);
                            fp0.b("Stopped listening for shake gestures.", null);
                            this.j = false;
                        } else {
                            defpackage.um1.w("accelerometer");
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
