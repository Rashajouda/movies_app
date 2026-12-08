package com.example.movies_app

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.movies_app.databinding.CategoryItemBinding

class CategoryAdapter(private val categories : List<Category>, private val onCategoryClick: (Category) -> Unit) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {
    class CategoryViewHolder(val biding: CategoryItemBinding) : RecyclerView.ViewHolder(biding.root){

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CategoryViewHolder {
       val binding = CategoryItemBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: CategoryViewHolder,
        position: Int
    ) {
        val category = categories[position]
        holder.biding.categoryName.setText(category.name)
        holder.biding.MoviesCount.text = "${category.mavieCount} movies"
        holder.biding.categoryImage.setImageResource(category.image)
        val color = ContextCompat.getColor(holder.itemView.context, category.backgroundColor)
        holder.biding.root.setCardBackgroundColor(color)

        holder.itemView.setOnClickListener {
            onCategoryClick(category)
        }
    }

    override fun getItemCount(): Int {
        return categories.size
    }


}