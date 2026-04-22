package com.tombayley.volumepanel.app.ui.modules.preferences;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.preference.Preference;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.tombayley.volumepanel.R;
import defpackage.bm;
import defpackage.l03;
import defpackage.ov2;
import defpackage.th0;
import defpackage.um1;
import defpackage.v42;
import defpackage.y50;
import java.util.ArrayList;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class ToggleButtonPreference extends Preference {
    public MaterialButtonToggleGroup M;
    public String[] N;
    public String[] O;
    public LinkedList P;
    public String Q;
    public boolean R;
    public String S;
    public boolean[] T;
    public th0 U;
    public final v42 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToggleButtonPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        context.getClass();
        this.P = new LinkedList();
        this.V = new y50(this, 1);
        L(context, attributeSet);
    }

    public final void L(Context context, AttributeSet attributeSet) {
        String[] strArr;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l03.i);
        typedArrayObtainStyledAttributes.getClass();
        this.Q = typedArrayObtainStyledAttributes.getString(0);
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(3);
        String[] strArr2 = null;
        if (textArray != null) {
            ArrayList arrayList = new ArrayList(textArray.length);
            for (CharSequence charSequence : textArray) {
                arrayList.add(charSequence.toString());
            }
            strArr = (String[]) arrayList.toArray(new String[0]);
        } else {
            strArr = null;
        }
        this.O = strArr;
        strArr.getClass();
        int length = strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            zArr[i] = true;
        }
        this.T = zArr;
        CharSequence[] textArray2 = typedArrayObtainStyledAttributes.getTextArray(1);
        if (textArray2 != null) {
            ArrayList arrayList2 = new ArrayList(textArray2.length);
            for (CharSequence charSequence2 : textArray2) {
                arrayList2.add(charSequence2.toString());
            }
            strArr2 = (String[]) arrayList2.toArray(new String[0]);
        }
        this.N = strArr2;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        if (resourceId != 0) {
            LinkedList linkedList = new LinkedList();
            TypedArray typedArrayObtainTypedArray = this.a.getResources().obtainTypedArray(resourceId);
            typedArrayObtainTypedArray.getClass();
            int length2 = typedArrayObtainTypedArray.length();
            for (int i2 = 0; i2 < length2; i2++) {
                linkedList.add(Integer.valueOf(typedArrayObtainTypedArray.getResourceId(i2, 0)));
            }
            typedArrayObtainTypedArray.recycle();
            this.P = linkedList;
        }
        this.R = typedArrayObtainStyledAttributes.getBoolean(4, this.R);
        typedArrayObtainStyledAttributes.recycle();
        this.D = this.R ? R.layout.preference_toggle_button_full_width : R.layout.preference_toggle_button;
    }

    public void M() {
        MaterialButtonToggleGroup materialButtonToggleGroup = this.M;
        materialButtonToggleGroup.getClass();
        if (materialButtonToggleGroup.getChildCount() == 0) {
            Context context = this.a;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            String[] strArr = this.O;
            strArr.getClass();
            int length = strArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                String str = strArr[i];
                int i3 = i2 + 1;
                View viewInflate = layoutInflaterFrom.inflate(R.layout.toggle_button, (ViewGroup) null);
                viewInflate.getClass();
                MaterialButton materialButton = (MaterialButton) viewInflate;
                materialButton.setId(i2);
                if (this.P.size() > 0) {
                    Object obj = this.P.get(i2);
                    obj.getClass();
                    materialButton.setIcon(context.getDrawable(((Number) obj).intValue()));
                }
                String[] strArr2 = this.N;
                if (strArr2 != null && strArr2.length > i2) {
                    strArr2.getClass();
                    materialButton.setText(strArr2[i2]);
                }
                MaterialButtonToggleGroup materialButtonToggleGroup2 = this.M;
                materialButtonToggleGroup2.getClass();
                materialButtonToggleGroup2.addView(materialButton);
                boolean[] zArr = this.T;
                if (zArr == null) {
                    um1.w("entryValuesVisibilities");
                    throw null;
                }
                if (!zArr[i2]) {
                    materialButton.setVisibility(8);
                }
                i++;
                i2 = i3;
            }
            MaterialButtonToggleGroup materialButtonToggleGroup3 = this.M;
            materialButtonToggleGroup3.getClass();
            materialButtonToggleGroup3.m.add(this.V);
        }
        String strM = this.S;
        if (strM == null) {
            strM = m(this.Q);
        }
        strM.getClass();
        N(strM);
    }

    public final void N(String str) {
        MaterialButtonToggleGroup materialButtonToggleGroup;
        this.S = str;
        String[] strArr = this.O;
        if (strArr == null || (materialButtonToggleGroup = this.M) == null) {
            return;
        }
        strArr.getClass();
        materialButtonToggleGroup.l(bm.i0(this.S, strArr), true);
    }

    @Override // androidx.preference.Preference
    public final void u(ov2 ov2Var) {
        super.u(ov2Var);
        this.M = (MaterialButtonToggleGroup) ov2Var.a.findViewById(R.id.toggle_group);
        M();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToggleButtonPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        context.getClass();
        this.P = new LinkedList();
        this.V = new y50(this, 1);
        L(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToggleButtonPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.P = new LinkedList();
        this.V = new y50(this, 1);
        L(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToggleButtonPreference(Context context) {
        super(context, null);
        context.getClass();
        this.P = new LinkedList();
        this.V = new y50(this, 1);
        L(context, null);
    }
}
