package defpackage;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hn3 extends GradientDrawable {
    public ec1 a;
    public ValueAnimator b;
    public Runnable c;
    public fn3 d = fn3.c;
    public boolean e;

    public hn3() {
        setDither(true);
    }

    public final ValueAnimator a(ec1 ec1Var) {
        final ArrayList arrayList;
        if (ec1Var != null && (arrayList = ec1Var.a) != null) {
            int iOrdinal = ec1Var.b.ordinal();
            if (iOrdinal == 1) {
                final ArgbEvaluator argbEvaluator = new ArgbEvaluator();
                final int size = arrayList.size();
                final int[] iArr = new int[size];
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.08f, 0.92f);
                valueAnimatorOfFloat.setDuration(ec1Var.c);
                valueAnimatorOfFloat.setRepeatCount(-1);
                valueAnimatorOfFloat.setRepeatMode(2);
                valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: en3
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        valueAnimator.getClass();
                        Object animatedValue = valueAnimator.getAnimatedValue();
                        animatedValue.getClass();
                        float fFloatValue = ((Float) animatedValue).floatValue();
                        ArrayList arrayList2 = arrayList;
                        int size2 = arrayList2.size();
                        int i = 0;
                        int i2 = 0;
                        while (true) {
                            int[] iArr2 = iArr;
                            if (i2 >= size2) {
                                hn3 hn3Var = this;
                                hn3Var.setColors(iArr2);
                                Runnable runnable = hn3Var.c;
                                if (runnable != null) {
                                    runnable.run();
                                    return;
                                }
                                return;
                            }
                            Object obj = arrayList2.get(i2);
                            i2++;
                            int i3 = i + 1;
                            if (i < 0) {
                                ei4.A();
                                throw null;
                            }
                            int iIntValue = ((Number) obj).intValue();
                            Integer num = (Integer) (i == 0 ? arrayList2.get(size - 1) : arrayList2.get(i - 1));
                            num.getClass();
                            Object objEvaluate = argbEvaluator.evaluate(fFloatValue, Integer.valueOf(iIntValue), Integer.valueOf(num.intValue()));
                            objEvaluate.getClass();
                            iArr2[i] = ((Integer) objEvaluate).intValue();
                            i = i3;
                        }
                    }
                });
                return valueAnimatorOfFloat;
            }
            if (iOrdinal == 2) {
                int iOrdinal2 = this.d.ordinal();
                if (iOrdinal2 == 0 || iOrdinal2 == 1) {
                    setGradientCenter(-0.5f, 0.5f);
                } else {
                    if (iOrdinal2 != 2 && iOrdinal2 != 3) {
                        ki4.a();
                        return null;
                    }
                    setGradientCenter(0.5f, 1.4f);
                }
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat2.setDuration(ec1Var.c);
                valueAnimatorOfFloat2.setRepeatCount(-1);
                valueAnimatorOfFloat2.setRepeatMode(2);
                valueAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                valueAnimatorOfFloat2.addUpdateListener(new tb(13, this));
                return valueAnimatorOfFloat2;
            }
        }
        return null;
    }

    public final void b(v50 v50Var) {
        v50Var.getClass();
        int iOrdinal = v50Var.a.ordinal();
        if (iOrdinal == 0) {
            c(new ec1(ei4.e(Integer.valueOf(v50Var.b), Integer.valueOf(v50Var.b)), z2.a, -1L));
        } else if (iOrdinal == 1) {
            c(v50Var.c);
        } else {
            ki4.a();
        }
    }

    public final void c(ec1 ec1Var) {
        ArrayList arrayList = ec1Var.a;
        if (arrayList.size() == 1) {
            arrayList.add(arrayList.get(0));
        } else if (arrayList.size() == 0) {
            arrayList.add(0);
            arrayList.add(0);
        }
        ec1Var.a = arrayList;
        this.a = ec1Var;
        e();
    }

    public final void d(boolean z) {
        ValueAnimator valueAnimator;
        if (!z || (valueAnimator = this.b) == null || valueAnimator.isRunning()) {
            if (z) {
                return;
            }
            ValueAnimator valueAnimator2 = this.b;
            if (valueAnimator2 != null) {
                valueAnimator2.removeAllUpdateListeners();
            }
            ValueAnimator valueAnimator3 = this.b;
            if (valueAnimator3 != null) {
                valueAnimator3.removeAllListeners();
            }
            ValueAnimator valueAnimator4 = this.b;
            if (valueAnimator4 != null) {
                valueAnimator4.cancel();
                return;
            }
            return;
        }
        ValueAnimator valueAnimator5 = this.b;
        if (valueAnimator5 != null) {
            valueAnimator5.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator6 = this.b;
        if (valueAnimator6 != null) {
            valueAnimator6.removeAllListeners();
        }
        ValueAnimator valueAnimator7 = this.b;
        if (valueAnimator7 != null) {
            valueAnimator7.cancel();
        }
        ValueAnimator valueAnimatorA = a(this.a);
        this.b = valueAnimatorA;
        if (valueAnimatorA != null) {
            valueAnimatorA.start();
        }
    }

    public final void e() {
        int length;
        ec1 ec1Var = this.a;
        if (ec1Var == null) {
            return;
        }
        int[] iArrD0 = l50.d0(ec1Var.a);
        int i = 0;
        if (this.e && (length = (iArrD0.length / 2) - 1) >= 0) {
            int length2 = iArrD0.length - 1;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    int i3 = iArrD0[i2];
                    iArrD0[i2] = iArrD0[length2];
                    iArrD0[length2] = i3;
                    length2--;
                    if (i2 == length) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        if (iArrD0.length < 2) {
            FirebaseCrashlytics.getInstance().recordException(nm4.h("gradient colors must be >= 2", "VolumeStyles", ""));
            return;
        }
        setColors(iArrD0);
        ec1 ec1Var2 = this.a;
        z2 z2Var = ec1Var2 != null ? ec1Var2.b : null;
        boolean z = z2Var == z2.b || z2Var == z2.c;
        int i4 = z2Var != null ? gn3.a[z2Var.ordinal()] : -1;
        if (i4 != 1 && i4 != 2) {
            i = 1;
        }
        setGradientType(i);
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.b;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.b;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        if (z) {
            ValueAnimator valueAnimatorA = a(this.a);
            this.b = valueAnimatorA;
            if (valueAnimatorA != null) {
                valueAnimatorA.start();
            }
        }
    }
}
