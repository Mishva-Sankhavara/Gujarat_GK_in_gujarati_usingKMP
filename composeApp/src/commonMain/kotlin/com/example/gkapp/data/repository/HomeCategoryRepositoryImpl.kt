package com.example.gkapp.data.repository

import com.example.gkapp.data.model.HomeCategory
import gkapp.composeapp.generated.resources.Res
import gkapp.composeapp.generated.resources.dharma
import gkapp.composeapp.generated.resources.earthsastra
import gkapp.composeapp.generated.resources.famous_people
import gkapp.composeapp.generated.resources.geography
import gkapp.composeapp.generated.resources.history
import gkapp.composeapp.generated.resources.ic_gujarat
import gkapp.composeapp.generated.resources.india
import gkapp.composeapp.generated.resources.peoples
import gkapp.composeapp.generated.resources.politics
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class HomeCategoryRepositoryImpl : HomeCategoryRepository {
    override fun getCategories(): Flow<List<HomeCategory>> = flow {
        // Simulating API response
        val categories = listOf(
            HomeCategory(1, "ગુજરાત", Res.drawable.ic_gujarat),
            HomeCategory(2, "ભારત", Res.drawable.india),
            HomeCategory(3, "ધર્મ", Res.drawable.dharma),
            HomeCategory(4, "રાજનીતિ", Res.drawable.politics),
            HomeCategory(5, "ઇતિહાસ", Res.drawable.history),
            HomeCategory(6, "અર્થશાસ્ત્ર", Res.drawable.earthsastra),
            HomeCategory(7, "ભૂગોળ", Res.drawable.geography),
            HomeCategory(8, "સૌ પ્રથમ", Res.drawable.peoples),
            HomeCategory(9, "મહાન વ્યક્તિઓ", Res.drawable.famous_people)
        )
        emit(categories)
    }
}
