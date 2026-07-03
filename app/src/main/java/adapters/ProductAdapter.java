package adapters;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.mphuongapp.R;

import java.io.InputStream;
import java.net.URL;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;

import models.Product;

public class ProductAdapter extends ArrayAdapter<Product> {
    private final Context context;
    private final int resource;
    private final Handler handler = new Handler(Looper.getMainLooper());

    public ProductAdapter(Context context, int resource, ArrayList<Product> products) {
        super(context, resource, products);
        this.context = context;
        this.resource = resource;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(resource, parent, false);
        }

        Product product = getItem(position);
        ImageView imgProduct = convertView.findViewById(R.id.imgProduct);
        TextView txtProductName = convertView.findViewById(R.id.txtProductName);
        TextView txtProductPrice = convertView.findViewById(R.id.txtProductPrice);
        TextView txtProductID = convertView.findViewById(R.id.txtProductID);

        txtProductName.setText(product.getProductName());
        txtProductID.setText(product.getProductID());

        NumberFormat fmt = NumberFormat.getNumberInstance(new Locale("vi", "VN"));
        txtProductPrice.setText(fmt.format(product.getUnitPrice()) + " VND");

        // Reset ảnh trước khi load để tránh hiện ảnh cũ khi scroll
        imgProduct.setImageResource(android.R.drawable.ic_menu_gallery);

        // Multi-Threading: load ảnh từ URL trên background thread
        String imageUrl = product.getImageLink();
        new Thread(() -> {
            try {
                InputStream in = new URL(imageUrl).openStream();
                Bitmap bitmap = BitmapFactory.decodeStream(in);
                handler.post(() -> imgProduct.setImageBitmap(bitmap));
            } catch (Exception e) {
                // Giữ ảnh placeholder nếu lỗi
            }
        }).start();

        return convertView;
    }
}
