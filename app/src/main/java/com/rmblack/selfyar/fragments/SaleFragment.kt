package com.rmblack.selfyar.fragments

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSnapHelper
import androidx.recyclerview.widget.RecyclerView.HORIZONTAL
import com.rmblack.selfyar.R
import com.rmblack.selfyar.adapters.SaleAdapter
import com.rmblack.selfyar.adapters.SaleBtnClickCallBack
import com.rmblack.selfyar.databinding.FragmentSaleBinding
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.models.FoodStatus
import com.rmblack.selfyar.models.Meal
import com.rmblack.selfyar.viewmodels.SaleViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.random.Random

class SaleFragment : Fragment(), SaleBtnClickCallBack {

    private val viewModel: SaleViewModel by viewModels()

    private var _binding: FragmentSaleBinding? = null

    private val binding: FragmentSaleBinding
        get() = checkNotNull(_binding) {
            "Binding is null, is view visible?"
        }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DataBindingUtil.inflate(
            layoutInflater,
            R.layout.fragment_sale,
            container,
            false
        )
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.vm = viewModel
        binding.lifecycleOwner = this
        setUpRefreshLayout()
        setUpSalableFoodRec()


        //  just for test
        viewLifecycleOwner.lifecycleScope.launch {
            delay(1000)
            viewModel.salableFoods.value = generateDummyFoodList(12)
        }
        //
    }

    private fun setUpSalableFoodRec() {
        binding.rvSalableFoods.layoutManager =
            LinearLayoutManager(requireContext(), HORIZONTAL, false)
        val saleAdapter = SaleAdapter(this)
        binding.rvSalableFoods.adapter = saleAdapter
        LinearSnapHelper().attachToRecyclerView(binding.rvSalableFoods)

        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.salableFoods.collect { foods ->
                    if (foods != null) {
                        saleAdapter.submitList(foods)
                    } else {
                        // TODO show shimmer
                        Log.e("show shimmer", "shimmer")
                    }
                }
            }
        }
    }

    private fun setUpRefreshLayout() {
        binding.refreshLayout.setColorSchemeResources(R.color.winter_wizard)
        binding.refreshLayout.setProgressBackgroundColorSchemeResource(R.color.green)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onClick(food: Food) {
        Log.e("sale call back", food.name)
    }


    // Just for tests
    private fun generateDummyFoodList(size: Int): List<Food> {
        val dummyFoodList = mutableListOf<Food>()

        for (i in 0 until size) {
            val name = "Food ${i + 1}"
            val selfName = "Self Name ${i + 1}"
            val meal = if (Random.nextBoolean()) Meal.LAUNCH else Meal.DINNER
            val status = generateRandomFoodStatus()
            val food = Food(name, selfName, meal, status)
            dummyFoodList.add(food)
        }

        return dummyFoodList
    }

    private fun generateRandomFoodStatus(): FoodStatus {
        return when (Random.nextInt(4)) {
            0 -> FoodStatus.READY_TO_SALE
            1 -> FoodStatus.LOADING
            2 -> FoodStatus.SOLED
            else -> FoodStatus.FINDING_BUYER
        }
    }
    //

}