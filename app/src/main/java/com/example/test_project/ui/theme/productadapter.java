package com.example.test_project.ui.theme;

import static androidx.core.content.ContextCompat.startActivity;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.recyclerview.widget.RecyclerView;

import com.example.test_project.R;

import java.util.List;

public class productadapter extends RecyclerView.Adapter<productadapter.ViewHolder> {

    private List<product> productList;
    private Context context;
    private ActivityResultLauncher<Intent>launcher;
    public productadapter(Context context,List<product> productList,ActivityResultLauncher<Intent>launcher) {
        this.productList = productList;
        this.context = context;
        this.launcher = launcher;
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
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_product, parent, false);
        return new ViewHolder(view);

    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        product product1 = productList.get(position);
        holder.productImage.setImageResource(product1.getImageRes());
        holder.productName.setText(product1.getName());
        holder.productPrice.setText(product1.getPrice() + " $");

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(context,productdetails.class);
                intent.putExtra("productName", product.getName());
                intent.putExtra("productPrice", product.getPrice());
                intent.putExtra("productImage", product.getImageRes());
                launcher.launch(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }
}
