package com.seniormove.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.widget.ImageView;

import com.seniormove.R;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
public final class FotoUtil {

    private FotoUtil() { }
    public static void reduzir(File arquivo) {
        try {
            int orientacao = new ExifInterface(arquivo.getAbsolutePath())
                    .getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL);
            int graus = 0;
            if (orientacao == ExifInterface.ORIENTATION_ROTATE_90) graus = 90;
            if (orientacao == ExifInterface.ORIENTATION_ROTATE_180) graus = 180;
            if (orientacao == ExifInterface.ORIENTATION_ROTATE_270) graus = 270;

            Bitmap bitmap = decodificar(arquivo.getAbsolutePath(), 800);
            if (bitmap == null) return;
            if (graus != 0) {
                Matrix matriz = new Matrix();
                matriz.postRotate(graus);
                bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matriz, true);
            }
            try (FileOutputStream saida = new FileOutputStream(arquivo)) {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 85, saida);
            }
        } catch (IOException e) {
        }
    }
    public static void carregar(ImageView imagem, String caminho) {
        if (caminho != null && new File(caminho).exists()) {
            Bitmap bitmap = decodificar(caminho, 300);
            if (bitmap != null) {
                imagem.setImageBitmap(bitmap);
                return;
            }
        }
        imagem.setImageResource(R.drawable.ic_foto_padrao);
    }
    private static Bitmap decodificar(String caminho, int ladoMaximo) {
        BitmapFactory.Options opcoes = new BitmapFactory.Options();
        opcoes.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(caminho, opcoes);

        int amostra = 1;
        while (Math.max(opcoes.outWidth, opcoes.outHeight) / (amostra * 2) >= ladoMaximo) {
            amostra *= 2;
        }
        opcoes.inJustDecodeBounds = false;
        opcoes.inSampleSize = amostra;
        return BitmapFactory.decodeFile(caminho, opcoes);
    }
}
