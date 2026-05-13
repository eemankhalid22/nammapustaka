package com.nammapustaka.app.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nammapustaka.app.data.entity.Book
import com.nammapustaka.app.databinding.ItemBookCardBinding

class BookAdapter(
    private val onBookClick: (Book) -> Unit
) : ListAdapter<Book, BookAdapter.BookViewHolder>(BookDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val binding = ItemBookCardBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return BookViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class BookViewHolder(
        private val binding: ItemBookCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(book: Book) {
            binding.tvBookTitle.text  = book.title
            binding.tvBookAuthor.text = book.author

            // Set a colour accent based on position for visual variety
            val colors = listOf(
                "#8B4513", "#A0522D", "#6B3A2A", "#7B4F3A",
                "#5C3317", "#9C6B4E", "#704214", "#8B6347"
            )
            val color = android.graphics.Color.parseColor(
                colors[absoluteAdapterPosition % colors.size]
            )
            binding.viewColorStrip.setBackgroundColor(color)

            binding.root.setOnClickListener { onBookClick(book) }
        }
    }

    class BookDiffCallback : DiffUtil.ItemCallback<Book>() {
        override fun areItemsTheSame(oldItem: Book, newItem: Book) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Book, newItem: Book) =
            oldItem == newItem
    }
}
