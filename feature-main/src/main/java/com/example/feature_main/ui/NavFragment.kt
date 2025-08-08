package com.example.feature_main.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.feature.main.R
import com.example.feature.main.databinding.FragmentNavBinding
import com.example.feature_main.ui.favorite.FavoriteFragment
import com.example.feature_main.ui.main.MainFragment

class NavFragment : Fragment() {
    private var _binding: FragmentNavBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNavBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        childFragmentManager.beginTransaction()
            .replace(
                R.id.fragment,
                MainFragment(),
                "mainFragment"
            )
            .commit()

        binding.bottomNav.menu.findItem(R.id.accountFragment).isEnabled = false

        binding.bottomNav.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.mainFragment -> {
                    childFragmentManager.beginTransaction()
                        .replace(
                            R.id.fragment,
                            MainFragment(),
                            "mainFragment"
                        )
                        .commit()
                }

                R.id.favoriteFragment -> {
                    childFragmentManager.beginTransaction()
                        .replace(
                            R.id.fragment,
                            FavoriteFragment(),
                            "mainFragment"
                        )
                        .commit()
                }

                R.id.accountFragment -> {

                }
            }
            true
        }
    }
}