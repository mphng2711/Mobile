package adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.example.mphuongapp.R;

import java.util.ArrayList;

import models.RealEstateItem;

public class RealEstateAdapter extends BaseAdapter {

    private final Context context;
    private final ArrayList<RealEstateItem> items;

    public RealEstateAdapter(Context context, ArrayList<RealEstateItem> items) {
        this.context = context;
        this.items = items;
    }

    @Override
    public int getCount() { return items.size(); }

    @Override
    public Object getItem(int i) { return items.get(i); }

    @Override
    public long getItemId(int i) { return i; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_real_estate, parent, false);
            holder = new ViewHolder();
            holder.imgThumb = convertView.findViewById(R.id.imgThumb);
            holder.txtTitle = convertView.findViewById(R.id.txtTitle);
            holder.txtPrice = convertView.findViewById(R.id.txtPrice);
            holder.txtLocation = convertView.findViewById(R.id.txtLocation);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        RealEstateItem item = items.get(position);

        holder.txtTitle.setText(item.getTitle());
        holder.txtPrice.setText(item.getPrice());
        holder.txtLocation.setText(item.getLocation());

        Glide.with(context)
                .load(item.getThumb())
                .placeholder(android.R.color.darker_gray)
                .error(android.R.color.darker_gray)
                .centerCrop()
                .into(holder.imgThumb);

        return convertView;
    }

    static class ViewHolder {
        ImageView imgThumb;
        TextView txtTitle;
        TextView txtPrice;
        TextView txtLocation;
    }
}
