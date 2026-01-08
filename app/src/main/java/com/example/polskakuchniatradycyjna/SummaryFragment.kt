package com.example.polskakuchniatradycyjna

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.polskakuchniatradycyjna.R
import com.example.polskakuchniatradycyjna.databinding.FragmentSummaryBinding
import com.example.polskakuchniatradycyjna.vievmodel.OrderViewModel



class SummaryFragment : Fragment(R.layout.fragment_summary) {

    private var _binding: FragmentSummaryBinding? = null
    private val binding get() = _binding!!

    private val viewModel: OrderViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        _binding = FragmentSummaryBinding.bind(view)

        val summaryTextBuilder = StringBuilder()
        var totalPriceAllOrders = 0.0

        viewModel.order.personOrders.forEach { individualOrder ->
            if (!individualOrder.ReadyDishName.isNullOrEmpty()) {
                summaryTextBuilder.append("Danie: ${individualOrder.ReadyDishName} – ${individualOrder.ReadyDishPrice} zł\n")
            }

            if (!individualOrder.customDish.isNullOrEmpty()) {
                summaryTextBuilder.append("Komponowane danie: ${individualOrder.customDish} – ${individualOrder.customDishPrice} zł\n")
            }

            summaryTextBuilder.append("Cena zamówienia: ${individualOrder.totalPrice} zł\n\n")
            totalPriceAllOrders += individualOrder.totalPrice
        }

        summaryTextBuilder.append("Łączna kwota zamówień: ${totalPriceAllOrders} zł")
        binding.summaryText.text = summaryTextBuilder
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
