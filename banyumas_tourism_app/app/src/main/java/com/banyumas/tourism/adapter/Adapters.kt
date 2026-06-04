package com.banyumas.tourism.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.banyumas.tourism.databinding.ItemWisataBinding
import com.banyumas.tourism.databinding.ItemCategoryBinding
import com.banyumas.tourism.databinding.ItemPromoBinding
import com.banyumas.tourism.databinding.ItemFavoriteBinding
import com.banyumas.tourism.model.Category
import com.banyumas.tourism.model.Promo
import com.banyumas.tourism.model.Wisata
import com.bumptech.glide.Glide

// Wisata Adapter for main list
class WisataAdapter(
    private val onItemClick: (Wisata) -> Unit,
    private val onFavoriteClick: (Wisata) -> Unit
) : ListAdapter<Wisata, WisataAdapter.WisataViewHolder>(WisataDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WisataViewHolder {
        val binding = ItemWisataBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return WisataViewHolder(binding, onItemClick, onFavoriteClick)
    }

    override fun onBindViewHolder(holder: WisataViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class WisataViewHolder(
        private val binding: ItemWisataBinding,
        private val onItemClick: (Wisata) -> Unit,
        private val onFavoriteClick: (Wisata) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(wisata: Wisata) {
            binding.apply {
                textWisataName.text = wisata.name
                textWisataCategory.text = wisata.category
                textWisataDescription.text = wisata.description
                ratingBar.rating = wisata.rating
                textRating.text = "${wisata.rating}"
                textPrice.text = "Rp ${wisata.ticketPrice / 1000}K"

                Glide.with(imageWisata.context)
                    .load(wisata.imageUrl)
                    .centerCrop()
                    .into(imageWisata)

                root.setOnClickListener { onItemClick(wisata) }
                btnFavorite.setOnClickListener { onFavoriteClick(wisata) }
            }
        }
    }

    private class WisataDiffCallback : DiffUtil.ItemCallback<Wisata>() {
        override fun areItemsTheSame(oldItem: Wisata, newItem: Wisata) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Wisata, newItem: Wisata) = oldItem == newItem
    }
}

// Category Adapter
class CategoryAdapter(
    private val onCategoryClick: (String) -> Unit
) : ListAdapter<Category, CategoryAdapter.CategoryViewHolder>(CategoryDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CategoryViewHolder(binding, onCategoryClick)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class CategoryViewHolder(
        private val binding: ItemCategoryBinding,
        private val onCategoryClick: (String) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(category: Category) {
            binding.apply {
                tvCategoryName.text = category.name

                ivCategoryIcon.text = category.icon

                root.setOnClickListener { onCategoryClick(category.name) }
            }
        }
    }

    private class CategoryDiffCallback : DiffUtil.ItemCallback<Category>() {
        override fun areItemsTheSame(oldItem: Category, newItem: Category) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Category, newItem: Category) = oldItem == newItem
    }
}

// Promo Adapter
class PromoAdapter(
    private val onPromoClick: (Promo) -> Unit
) : ListAdapter<Promo, PromoAdapter.PromoViewHolder>(PromoDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PromoViewHolder {
        val binding = ItemPromoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PromoViewHolder(binding, onPromoClick)
    }

    override fun onBindViewHolder(holder: PromoViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class PromoViewHolder(
        private val binding: ItemPromoBinding,
        private val onPromoClick: (Promo) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(promo: Promo) {
            binding.apply {
                textPromoTitle.text = promo.title
                textPromoSubtitle.text = promo.subtitle
                textDiscount.text = promo.discount

                Glide.with(imagePromo.context)
                    .load(promo.imageUrl)
                    .centerCrop()
                    .into(imagePromo)

                root.setOnClickListener { onPromoClick(promo) }
            }
        }
    }

    private class PromoDiffCallback : DiffUtil.ItemCallback<Promo>() {
        override fun areItemsTheSame(oldItem: Promo, newItem: Promo) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Promo, newItem: Promo) = oldItem == newItem
    }
}

// Favorite Adapter
class FavoriteAdapter(
    private val onItemClick: (Wisata) -> Unit,
    private val onRemoveClick: (Wisata) -> Unit
) : ListAdapter<Wisata, FavoriteAdapter.FavoriteViewHolder>(FavoriteDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavoriteViewHolder {
        val binding = ItemFavoriteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FavoriteViewHolder(binding, onItemClick, onRemoveClick)
    }

    override fun onBindViewHolder(holder: FavoriteViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class FavoriteViewHolder(
        private val binding: ItemFavoriteBinding,
        private val onItemClick: (Wisata) -> Unit,
        private val onRemoveClick: (Wisata) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(wisata: Wisata) {
            binding.apply {
                textWisataName.text = wisata.name
                textWisataCategory.text = wisata.category
                textWisataDescription.text = wisata.description
                ratingBar.rating = wisata.rating
                textRating.text = "${wisata.rating}"
                android.util.Log.d("FAVORITE_DEBUG", "Rating: ${wisata.rating}") // ✅ tambah ini

                Glide.with(imageWisata.context)
                    .load(wisata.imageUrl)
                    .centerCrop()
                    .into(imageWisata)

                root.setOnClickListener { onItemClick(wisata) }
                btnRemove.setOnClickListener { onRemoveClick(wisata) }
            }
        }
    }

    private class FavoriteDiffCallback : DiffUtil.ItemCallback<Wisata>() {
        override fun areItemsTheSame(oldItem: Wisata, newItem: Wisata) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Wisata, newItem: Wisata) = oldItem == newItem
    }
}

// Gallery Adapter for detail screen
class GalleryAdapter(
    private val onImageClick: (String) -> Unit
) : ListAdapter<String, GalleryAdapter.GalleryViewHolder>(GalleryDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GalleryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(android.R.layout.simple_list_item_1, parent, false)
        return GalleryViewHolder(view, onImageClick)
    }

    override fun onBindViewHolder(holder: GalleryViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class GalleryViewHolder(
        itemView: android.view.View,
        private val onImageClick: (String) -> Unit
    ) : RecyclerView.ViewHolder(itemView) {

        fun bind(imageUrl: String) {
            itemView.setOnClickListener { onImageClick(imageUrl) }
        }
    }

    private class GalleryDiffCallback : DiffUtil.ItemCallback<String>() {
        override fun areItemsTheSame(oldItem: String, newItem: String) = oldItem == newItem
        override fun areContentsTheSame(oldItem: String, newItem: String) = oldItem == newItem
    }
}
