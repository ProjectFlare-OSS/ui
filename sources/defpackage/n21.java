package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n21 extends ViewGroup.MarginLayoutParams implements j21 {
    public static final Parcelable.Creator<n21> CREATOR = new m5(7);
    public int a;
    public float b;
    public float c;
    public int d;
    public float e;
    public int f;
    public int g;
    public int h;
    public int i;
    public boolean j;

    @Override // defpackage.j21
    public final boolean A() {
        return this.j;
    }

    @Override // defpackage.j21
    public final int D() {
        return this.i;
    }

    @Override // defpackage.j21
    public final int E() {
        return this.h;
    }

    @Override // defpackage.j21
    public final int c() {
        return ((ViewGroup.MarginLayoutParams) this).height;
    }

    @Override // defpackage.j21
    public final int d() {
        return this.d;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.j21
    public final int getOrder() {
        return this.a;
    }

    @Override // defpackage.j21
    public final float k() {
        return this.c;
    }

    @Override // defpackage.j21
    public final int o() {
        return this.f;
    }

    @Override // defpackage.j21
    public final int p() {
        return ((ViewGroup.MarginLayoutParams) this).width;
    }

    @Override // defpackage.j21
    public final void q(int i) {
        this.f = i;
    }

    @Override // defpackage.j21
    public final int r() {
        return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
    }

    @Override // defpackage.j21
    public final int s() {
        return ((ViewGroup.MarginLayoutParams) this).leftMargin;
    }

    @Override // defpackage.j21
    public final int t() {
        return ((ViewGroup.MarginLayoutParams) this).topMargin;
    }

    @Override // defpackage.j21
    public final void u(int i) {
        this.g = i;
    }

    @Override // defpackage.j21
    public final float v() {
        return this.b;
    }

    @Override // defpackage.j21
    public final float w() {
        return this.e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeFloat(this.b);
        parcel.writeFloat(this.c);
        parcel.writeInt(this.d);
        parcel.writeFloat(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
        parcel.writeInt(this.i);
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
    }

    @Override // defpackage.j21
    public final int y() {
        return ((ViewGroup.MarginLayoutParams) this).rightMargin;
    }

    @Override // defpackage.j21
    public final int z() {
        return this.g;
    }
}
