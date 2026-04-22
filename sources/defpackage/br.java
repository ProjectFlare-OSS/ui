package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class br extends dr {
    public br(String str, String str2) {
        this(new zq(str, str2.toCharArray()), (Character) '=');
    }

    @Override // defpackage.dr
    public final int b(byte[] bArr, CharSequence charSequence) throws cr {
        CharSequence charSequenceH = h(charSequence);
        int length = charSequenceH.length();
        zq zqVar = this.a;
        if (!zqVar.h[length % zqVar.e]) {
            throw new cr("Invalid input length " + charSequenceH.length());
        }
        int i = 0;
        int i2 = 0;
        while (i < charSequenceH.length()) {
            int i3 = i + 2;
            int iA = (zqVar.a(charSequenceH.charAt(i + 1)) << 12) | (zqVar.a(charSequenceH.charAt(i)) << 18);
            int i4 = i2 + 1;
            bArr[i2] = (byte) (iA >>> 16);
            if (i3 < charSequenceH.length()) {
                int i5 = i + 3;
                int iA2 = iA | (zqVar.a(charSequenceH.charAt(i3)) << 6);
                int i6 = i2 + 2;
                bArr[i4] = (byte) ((iA2 >>> 8) & 255);
                if (i5 < charSequenceH.length()) {
                    i += 4;
                    i2 += 3;
                    bArr[i6] = (byte) ((iA2 | zqVar.a(charSequenceH.charAt(i5))) & 255);
                } else {
                    i2 = i6;
                    i = i5;
                }
            } else {
                i2 = i4;
                i = i3;
            }
        }
        return i2;
    }

    @Override // defpackage.dr
    public final void e(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        mk5.s(0, i, bArr.length);
        for (int i3 = i; i3 >= 3; i3 -= 3) {
            int i4 = i2 + 2;
            int i5 = ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2] & 255) << 16);
            i2 += 3;
            int i6 = i5 | (bArr[i4] & 255);
            zq zqVar = this.a;
            char[] cArr = zqVar.b;
            char[] cArr2 = zqVar.b;
            sb.append(cArr[i6 >>> 18]);
            sb.append(cArr2[(i6 >>> 12) & 63]);
            sb.append(cArr2[(i6 >>> 6) & 63]);
            sb.append(cArr2[i6 & 63]);
        }
        if (i2 < i) {
            d(sb, bArr, i2, i - i2);
        }
    }

    @Override // defpackage.dr
    public final dr g(zq zqVar, Character ch) {
        return new br(zqVar, ch);
    }

    public br(zq zqVar, Character ch) {
        super(zqVar, ch);
        mk5.o(zqVar.b.length == 64);
    }
}
