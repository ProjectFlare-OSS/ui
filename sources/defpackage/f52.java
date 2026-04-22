package defpackage;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.button.MaterialButton;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f52 {
    public final Activity a;
    public n9 b;
    public n9 c;
    public boolean d;
    public ve e;
    public ve f;
    public int g = -111;

    public f52(Activity activity) {
        this.a = activity;
    }

    public final q7 a() {
        int i;
        n9 n9Var = this.b;
        n9 n9Var2 = this.c;
        boolean z = this.d;
        ve veVar = this.e;
        ve veVar2 = this.f;
        int i2 = this.g;
        final q7 q7Var = new q7();
        q7Var.b = veVar;
        q7Var.c = veVar2;
        Activity activity = this.a;
        final int i3 = 0;
        y75 y75Var = new y75(activity, 1, (byte) 0);
        View viewInflate = activity.getLayoutInflater().inflate(R.layout.layout_alert_dialog, (ViewGroup) null, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.textView_title);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.textView_message);
        MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(R.id.button_positive);
        MaterialButton materialButton2 = (MaterialButton) viewInflate.findViewById(R.id.button_negative);
        q7Var.d = (LottieAnimationView) viewInflate.findViewById(R.id.animation_view);
        if (n9Var != null) {
            textView.setVisibility(0);
            textView.setText(n9Var.b);
            i = 4;
            textView.setTextAlignment(4);
        } else {
            i = 4;
            textView.setVisibility(8);
        }
        if (n9Var2 != null) {
            textView2.setVisibility(0);
            textView2.setText(n9Var2.b);
            textView2.setTextAlignment(i);
        } else {
            textView2.setVisibility(8);
        }
        if (veVar != null) {
            materialButton.setVisibility(0);
            materialButton.setText((String) veVar.c);
            int i4 = veVar.b;
            if (i4 != -111) {
                materialButton.setIcon(activity.getDrawable(i4));
            }
            materialButton.setOnClickListener(new View.OnClickListener() { // from class: l0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i5 = i3;
                    q7 q7Var2 = q7Var;
                    switch (i5) {
                        case 0:
                            ((o0) ((ve) q7Var2.b).d).c(q7Var2);
                            break;
                        default:
                            ((o0) ((ve) q7Var2.c).d).c(q7Var2);
                            break;
                    }
                }
            });
        } else {
            materialButton.setVisibility(4);
        }
        if (veVar2 != null) {
            materialButton2.setVisibility(0);
            materialButton2.setText((String) veVar2.c);
            int i5 = veVar2.b;
            if (i5 != -111) {
                materialButton2.setIcon(activity.getDrawable(i5));
            }
            final int i6 = 1;
            materialButton2.setOnClickListener(new View.OnClickListener() { // from class: l0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i52 = i6;
                    q7 q7Var2 = q7Var;
                    switch (i52) {
                        case 0:
                            ((o0) ((ve) q7Var2.b).d).c(q7Var2);
                            break;
                        default:
                            ((o0) ((ve) q7Var2.c).d).c(q7Var2);
                            break;
                    }
                }
            });
        } else {
            materialButton2.setVisibility(4);
        }
        int i7 = activity.getResources().getConfiguration().orientation;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) q7Var.d;
        if (i7 == 2 || i2 == -111) {
            lottieAnimationView.setVisibility(8);
        } else {
            lottieAnimationView.setVisibility(0);
            ((LottieAnimationView) q7Var.d).setAnimation(i2);
            ((LottieAnimationView) q7Var.d).e();
        }
        TypedArray typedArrayObtainStyledAttributes = activity.getTheme().obtainStyledAttributes(n03.a);
        try {
            try {
                viewInflate.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(0, activity.getResources().getColor(R.color.material_dialog_background)));
                textView.setTextColor(typedArrayObtainStyledAttributes.getColor(5, activity.getResources().getColor(R.color.material_dialog_title_text_color)));
                textView2.setTextColor(typedArrayObtainStyledAttributes.getColor(1, activity.getResources().getColor(R.color.material_dialog_message_text_color)));
                ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(4);
                if (colorStateList == null) {
                    colorStateList = yi1.o(activity.getApplicationContext(), R.color.material_dialog_positive_button_text_color);
                }
                materialButton.setTextColor(colorStateList);
                materialButton.setIconTint(colorStateList);
                ColorStateList colorStateList2 = typedArrayObtainStyledAttributes.getColorStateList(2);
                if (colorStateList2 == null) {
                    colorStateList2 = yi1.o(activity.getApplicationContext(), R.color.material_dialog_negative_button_text_color);
                }
                materialButton2.setIconTint(colorStateList2);
                materialButton2.setTextColor(colorStateList2);
                ColorStateList colorStateList3 = typedArrayObtainStyledAttributes.getColorStateList(3);
                if (colorStateList3 == null) {
                    colorStateList3 = yi1.o(activity.getApplicationContext(), R.color.material_dialog_positive_button_color);
                }
                materialButton.setBackgroundTintList(colorStateList3);
                if (colorStateList3 != null) {
                    materialButton2.setRippleColor(colorStateList3.withAlpha(75));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            typedArrayObtainStyledAttributes.recycle();
            wa waVar = (wa) y75Var.c;
            waVar.t = viewInflate;
            waVar.m = z;
            q7Var.a = y75Var.d();
            return q7Var;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void b(String str) {
        this.c = new n9(str, 4);
    }

    public final void c(String str, int i, o0 o0Var) {
        this.f = new ve(str, i, 4, o0Var);
    }

    public final void d(String str, int i, o0 o0Var) {
        this.e = new ve(str, i, 4, o0Var);
    }

    public final void e(String str) {
        this.b = new n9(str, 5);
    }
}
