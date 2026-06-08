package com.jj.maymay.data.repository

import com.jj.maymay.data.dao.AppDao
import com.jj.maymay.model.BusinessBudget

class BudgetRepository(private val dao: AppDao) {

    /*************************
     * Budget
     *************************/

    suspend fun addBudget(budget: BusinessBudget):Long{
        return dao.insertBudget(budget)
    }
}