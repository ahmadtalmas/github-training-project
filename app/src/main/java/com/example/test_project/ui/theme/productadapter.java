package com.example.test_project.ui.theme;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.test_project.R;
import com.example.test_project.ui.theme.product;

import java.util.List;

public class productadapter extends RecyclerView.Adapter<productadapter.ViewHolder> {

    private List<product> productList;

    public productadapter(List<product> productList) {
        this.productList = productList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView productImage;
        TextView productName, productPrice;

        public ViewHolder(View itemView) {
            super(itemView);
            productImage = itemView.findViewById(R.id.productImage);
            productName = itemView.findViewById(R.id.productName);
            productPrice = itemView.findViewById(R.id.productPrice);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product, parent, false);
        return new ViewHolder(view);

    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        product product1 = productList.get(position);
        holder.productImage.setImageResource(product1.getImageRes());
        holder.productName.setText(product1.getName());
        holder.productPrice.setText(product1.getPrice() + " $");
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }
}
