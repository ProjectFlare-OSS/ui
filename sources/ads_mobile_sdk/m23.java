package ads_mobile_sdk;

import android.util.DisplayMetrics;
import android.view.MotionEvent;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.bn4;
import defpackage.dk4;
import defpackage.ei4;
import defpackage.nl4;
import defpackage.sr4;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m23 extends ru2 {
    public final Map f;
    public final bn4 g;
    public final DisplayMetrics h;

    public m23(dk4 dk4Var, bn4 bn4Var, Map map, DisplayMetrics displayMetrics, n33 n33Var) {
        super("n7eaVttKzrxb8KSPGibIc4dtjRO2jjsQAS545anatppv3KMuI++LxV+GGTwUtYmb", "F/02/fCAuWeLsDnngZPYmNEG6B0Bv+/bRbFlbZCmZBI=", dk4Var, bn4Var, n33Var.a(zg0.EVENT_ID_TOUCH_SIGNALS_TASK));
        this.g = bn4Var;
        this.f = map;
        this.h = displayMetrics;
    }

    @Override // ads_mobile_sdk.ru2
    public final void a(Method method, dk4 dk4Var) {
        Object[] objArr = (Object[]) method.invoke("", (MotionEvent) this.f.get("nv"), this.h);
        objArr.getClass();
        nl4 nl4VarO = fb.o();
        Object obj = objArr[0];
        if (obj != null && objArr[1] != null) {
            long jLongValue = ((Long) obj).longValue();
            nl4VarO.b();
            fb fbVar = (fb) nl4VarO.b;
            fbVar.bitField0_ |= 1;
            fbVar.tcxSignal_ = jLongValue;
            long jLongValue2 = ((Long) objArr[1]).longValue();
            nl4VarO.b();
            fb fbVar2 = (fb) nl4VarO.b;
            fbVar2.bitField0_ |= 2;
            fbVar2.tcySignal_ = jLongValue2;
        }
        Object obj2 = objArr[2];
        if (obj2 != null) {
            long jLongValue3 = ((Long) obj2).longValue();
            nl4VarO.b();
            fb fbVar3 = (fb) nl4VarO.b;
            fbVar3.bitField0_ |= UserMetadata.MAX_ROLLOUT_ASSIGNMENTS;
            fbVar3.tctMs_ = jLongValue3;
        }
        Object obj3 = objArr[3];
        if (obj3 != null) {
            long jLongValue4 = ((Long) obj3).longValue();
            nl4VarO.b();
            fb fbVar4 = (fb) nl4VarO.b;
            fbVar4.bitField0_ |= 16;
            fbVar4.tcp_ = jLongValue4;
        }
        Object obj4 = objArr[4];
        if (obj4 != null) {
            long jLongValue5 = ((Long) obj4).longValue();
            nl4VarO.b();
            fb fbVar5 = (fb) nl4VarO.b;
            fbVar5.bitField0_ |= 4;
            fbVar5.tcd_ = jLongValue5;
        }
        Object obj5 = objArr[5];
        if (obj5 != null) {
            ub ubVar = ((Long) obj5).longValue() != 0 ? ub.ENUM_TRUE : ub.ENUM_FALSE;
            nl4VarO.b();
            fb fbVar6 = (fb) nl4VarO.b;
            fbVar6.getClass();
            fbVar6.obscured_ = ubVar.a;
            fbVar6.bitField0_ |= 64;
        }
        Object obj6 = objArr[6];
        if (obj6 != null) {
            long jLongValue6 = ((Long) obj6).longValue();
            nl4VarO.b();
            fb fbVar7 = (fb) nl4VarO.b;
            fbVar7.bitField0_ |= 512;
            fbVar7.source_ = jLongValue6;
        }
        Object obj7 = objArr[7];
        if (obj7 != null) {
            long jLongValue7 = ((Long) obj7).longValue();
            nl4VarO.b();
            fb fbVar8 = (fb) nl4VarO.b;
            fbVar8.bitField0_ |= 256;
            fbVar8.toolType_ = jLongValue7;
        }
        Object obj8 = objArr[8];
        if (obj8 != null) {
            ub ubVar2 = ((Long) obj8).longValue() != 0 ? ub.ENUM_TRUE : ub.ENUM_FALSE;
            nl4VarO.b();
            fb fbVar9 = (fb) nl4VarO.b;
            fbVar9.getClass();
            fbVar9.isPhysicalTouch_ = ubVar2.a;
            fbVar9.bitField0_ |= UserMetadata.MAX_ATTRIBUTE_SIZE;
        }
        synchronized (dk4Var) {
            a(dk4Var);
            nh1 nh1Var = (nh1) this.f.get("oe");
            if (nh1Var != null) {
                long j = nh1Var.a;
                if (j > 0) {
                    dk4Var.b();
                    ib ibVar = (ib) dk4Var.b;
                    ibVar.bitField1_ = 8 | ibVar.bitField1_;
                    ibVar.tcdnSignal_ = j;
                }
                long j2 = nh1Var.b;
                if (j2 > 0) {
                    dk4Var.b();
                    ib ibVar2 = (ib) dk4Var.b;
                    ibVar2.bitField1_ = 4 | ibVar2.bitField1_;
                    ibVar2.tcmSignal_ = j2;
                }
                long j3 = nh1Var.c;
                if (j3 > 0) {
                    dk4Var.b();
                    ib ibVar3 = (ib) dk4Var.b;
                    ibVar3.bitField1_ = 2 | ibVar3.bitField1_;
                    ibVar3.tcuSignal_ = j3;
                }
                long j4 = nh1Var.d;
                if (j4 > 0) {
                    dk4Var.b();
                    ib ibVar4 = (ib) dk4Var.b;
                    ibVar4.bitField1_ |= 16;
                    ibVar4.tccSignal_ = j4;
                }
            }
            a(nl4VarO);
            dk4Var.b();
            ib ibVar5 = (ib) dk4Var.b;
            fb fbVar10 = (fb) nl4VarO.a();
            ibVar5.getClass();
            ibVar5.touch_ = fbVar10;
            ibVar5.bitField1_ |= 262144;
            b(dk4Var);
        }
    }

    public final void b(dk4 dk4Var) {
        DisplayMetrics displayMetrics;
        oh1[] oh1VarArr = (oh1[]) this.f.get("ro");
        if (oh1VarArr == null || (displayMetrics = this.h) == null || displayMetrics.density == 0.0f) {
            return;
        }
        for (int i = 0; i <= oh1VarArr.length - 2; i++) {
            oh1 oh1Var = oh1VarArr[i];
            nl4 nl4VarO = fb.o();
            double d = oh1Var.a;
            DisplayMetrics displayMetrics2 = this.h;
            displayMetrics2.getClass();
            long jRound = Math.round(d / ((double) displayMetrics2.density));
            nl4VarO.b();
            fb fbVar = (fb) nl4VarO.b;
            fbVar.bitField0_ |= 1;
            fbVar.tcxSignal_ = jRound;
            double d2 = oh1Var.b;
            DisplayMetrics displayMetrics3 = this.h;
            displayMetrics3.getClass();
            long jRound2 = Math.round(d2 / ((double) displayMetrics3.density));
            nl4VarO.b();
            fb fbVar2 = (fb) nl4VarO.b;
            fbVar2.bitField0_ |= 2;
            fbVar2.tcySignal_ = jRound2;
            fb fbVar3 = (fb) nl4VarO.a();
            dk4Var.b();
            ib ibVar = (ib) dk4Var.b;
            ibVar.getClass();
            sr4 sr4Var = ibVar.previousTouches_;
            if (!((j) sr4Var).a) {
                ibVar.previousTouches_ = ei4.c(sr4Var);
            }
            ibVar.previousTouches_.add(fbVar3);
        }
    }

    public final void a(dk4 dk4Var) {
        Method methodA = ((hh1) this.g).a("6FcpKbUk6fqxJmM9PH1Qu/YB93WqZ+Aj/c5wijPbfH/s/GoOLQvtGkyUdB8zCdxT", "ZBWM25ecw10/U8nBsm+pqBWT+96eQzhh4liWb65nWZ4=");
        methodA.getClass();
        Object[] objArr = (Object[]) methodA.invoke("", (MotionEvent) this.f.get("nv"), this.h);
        objArr.getClass();
        Object obj = objArr[0];
        if (obj != null) {
            long jLongValue = ((Long) obj).longValue();
            dk4Var.b();
            ib ibVar = (ib) dk4Var.b;
            ibVar.bitField0_ |= UserMetadata.MAX_INTERNAL_KEY_SIZE;
            ibVar.tcxSignal_ = jLongValue;
        }
        Object obj2 = objArr[1];
        if (obj2 != null) {
            long jLongValue2 = ((Long) obj2).longValue();
            dk4Var.b();
            ib ibVar2 = (ib) dk4Var.b;
            ibVar2.bitField0_ |= 16384;
            ibVar2.tcySignal_ = jLongValue2;
        }
        Object obj3 = objArr[2];
        if (obj3 != null) {
            long jLongValue3 = ((Long) obj3).longValue();
            dk4Var.b();
            ib ibVar3 = (ib) dk4Var.b;
            ibVar3.bitField0_ |= 32768;
            ibVar3.tctSignal_ = jLongValue3;
        }
        Object obj4 = objArr[3];
        if (obj4 != null) {
            long jLongValue4 = ((Long) obj4).longValue();
            dk4Var.b();
            ib ibVar4 = (ib) dk4Var.b;
            ibVar4.bitField0_ |= 1073741824;
            ibVar4.tcpSignal_ = jLongValue4;
        }
        Object obj5 = objArr[4];
        if (obj5 != null) {
            long jLongValue5 = ((Long) obj5).longValue();
            dk4Var.b();
            ib ibVar5 = (ib) dk4Var.b;
            ibVar5.bitField0_ |= Integer.MIN_VALUE;
            ibVar5.tcdSignal_ = jLongValue5;
        }
    }

    public final void a(nl4 nl4Var) {
        DisplayMetrics displayMetrics;
        nh1 nh1Var = (nh1) this.f.get("oe");
        if (nh1Var == null || nh1Var.a == 0 || (displayMetrics = this.h) == null) {
            return;
        }
        float f = displayMetrics.density;
        if (f != 0.0f) {
            long jRound = Math.round(nh1Var.g / ((double) f));
            nl4Var.b();
            fb fbVar = (fb) nl4Var.b;
            fbVar.bitField0_ |= 4096;
            fbVar.pathDistanceSignal_ = jRound;
            long jRound2 = Math.round(((double) (nh1Var.j - nh1Var.h)) / ((double) this.h.density));
            nl4Var.b();
            fb fbVar2 = (fb) nl4Var.b;
            fbVar2.bitField0_ |= UserMetadata.MAX_INTERNAL_KEY_SIZE;
            fbVar2.viewXSignal_ = jRound2;
            long jRound3 = Math.round(((double) (nh1Var.k - nh1Var.i)) / ((double) this.h.density));
            nl4Var.b();
            fb fbVar3 = (fb) nl4Var.b;
            fbVar3.bitField0_ |= 16384;
            fbVar3.viewYSignal_ = jRound3;
            long jRound4 = Math.round(((double) nh1Var.h) / ((double) this.h.density));
            nl4Var.b();
            fb fbVar4 = (fb) nl4Var.b;
            fbVar4.bitField0_ |= 131072;
            fbVar4.tcxDownSignal_ = jRound4;
            long jRound5 = Math.round(((double) nh1Var.i) / ((double) this.h.density));
            nl4Var.b();
            fb fbVar5 = (fb) nl4Var.b;
            fbVar5.bitField0_ |= 262144;
            fbVar5.tcyDownSignal_ = jRound5;
            MotionEvent motionEvent = (MotionEvent) this.f.get("nv");
            if (motionEvent == null) {
                return;
            }
            long jRound6 = Math.round(((double) ((motionEvent.getRawX() + (nh1Var.h - nh1Var.j)) - motionEvent.getX())) / ((double) this.h.density));
            if (jRound6 != 0) {
                nl4Var.b();
                fb fbVar6 = (fb) nl4Var.b;
                fbVar6.bitField0_ |= 32768;
                fbVar6.viewDxSignal_ = jRound6;
            }
            long jRound7 = Math.round(((double) ((motionEvent.getRawY() + (nh1Var.i - nh1Var.k)) - motionEvent.getY())) / ((double) this.h.density));
            if (jRound7 != 0) {
                nl4Var.b();
                fb fbVar7 = (fb) nl4Var.b;
                fbVar7.bitField0_ |= 65536;
                fbVar7.viewDySignal_ = jRound7;
            }
        }
    }
}
