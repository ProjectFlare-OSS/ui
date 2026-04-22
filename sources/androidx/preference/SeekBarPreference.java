package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.AbsSavedState;
import android.widget.SeekBar;
import android.widget.TextView;
import com.tombayley.volumepanel.R;
import defpackage.af3;
import defpackage.h60;
import defpackage.ov2;
import defpackage.s03;
import defpackage.ze3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class SeekBarPreference extends Preference {
    public int M;
    public int N;
    public int O;
    public int P;
    public boolean Q;
    public SeekBar R;
    public TextView S;
    public final boolean T;
    public final boolean U;
    public final boolean V;
    public final h60 W;
    public final ze3 X;

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarPreferenceStyle, 0);
        this.W = new h60(1, this);
        this.X = new ze3(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s03.k, R.attr.seekBarPreferenceStyle, 0);
        this.N = typedArrayObtainStyledAttributes.getInt(3, 0);
        int i = typedArrayObtainStyledAttributes.getInt(1, 100);
        int i2 = this.N;
        i = i < i2 ? i2 : i;
        if (i != this.O) {
            this.O = i;
            q();
        }
        int i3 = typedArrayObtainStyledAttributes.getInt(4, 0);
        if (i3 != this.P) {
            this.P = Math.min(this.O - this.N, Math.abs(i3));
            q();
        }
        this.T = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.U = typedArrayObtainStyledAttributes.getBoolean(5, false);
        this.V = typedArrayObtainStyledAttributes.getBoolean(6, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final void A(Object obj) {
        if (obj == null) {
            obj = 0;
        }
        L(l(((Integer) obj).intValue()), true);
    }

    public final void L(int i, boolean z) {
        int i2 = this.N;
        if (i < i2) {
            i = i2;
        }
        int i3 = this.O;
        if (i > i3) {
            i = i3;
        }
        if (i != this.M) {
            this.M = i;
            TextView textView = this.S;
            if (textView != null) {
                textView.setText(String.valueOf(i));
            }
            D(i);
            if (z) {
                q();
            }
        }
    }

    @Override // androidx.preference.Preference
    public final void u(ov2 ov2Var) {
        super.u(ov2Var);
        ov2Var.a.setOnKeyListener(this.X);
        this.R = (SeekBar) ov2Var.s(R.id.seekbar);
        TextView textView = (TextView) ov2Var.s(R.id.seekbar_value);
        this.S = textView;
        if (this.U) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
            this.S = null;
        }
        SeekBar seekBar = this.R;
        if (seekBar == null) {
            Log.e("SeekBarPreference", "SeekBar view is null in onBindViewHolder.");
            return;
        }
        seekBar.setOnSeekBarChangeListener(this.W);
        this.R.setMax(this.O - this.N);
        int i = this.P;
        SeekBar seekBar2 = this.R;
        if (i != 0) {
            seekBar2.setKeyProgressIncrement(i);
        } else {
            this.P = seekBar2.getKeyProgressIncrement();
        }
        this.R.setProgress(this.M - this.N);
        int i2 = this.M;
        TextView textView2 = this.S;
        if (textView2 != null) {
            textView2.setText(String.valueOf(i2));
        }
        this.R.setEnabled(p());
    }

    @Override // androidx.preference.Preference
    public final Object x(TypedArray typedArray, int i) {
        return Integer.valueOf(typedArray.getInt(i, 0));
    }

    @Override // androidx.preference.Preference
    public final void y(Parcelable parcelable) {
        if (!parcelable.getClass().equals(af3.class)) {
            super.y(parcelable);
            return;
        }
        af3 af3Var = (af3) parcelable;
        super.y(af3Var.getSuperState());
        this.M = af3Var.a;
        this.N = af3Var.b;
        this.O = af3Var.c;
        q();
    }

    @Override // androidx.preference.Preference
    public final Parcelable z() {
        super.z();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.q) {
            return absSavedState;
        }
        af3 af3Var = new af3();
        af3Var.a = this.M;
        af3Var.b = this.N;
        af3Var.c = this.O;
        return af3Var;
    }
}
