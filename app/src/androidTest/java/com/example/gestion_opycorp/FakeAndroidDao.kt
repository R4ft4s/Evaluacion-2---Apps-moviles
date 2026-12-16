package com.example.gestion_opycorp

import com.example.gestion_opycorp.datos.local.GestionSeguimientoEntity
import com.example.gestion_opycorp.datos.local.OportunidadDao
import com.example.gestion_opycorp.datos.local.OportunidadEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class FakeAndroidDao : OportunidadDao {
    private val list = mutableListOf<OportunidadEntity>()

    override fun getOportunidades(): Flow<List<OportunidadEntity>> = flowOf(list)
    override fun getOportunidadById(id: Int): Flow<OportunidadEntity?> = flowOf(list.find { it.id == id })
    override suspend fun getOportunidadByIdDirect(id: Int): OportunidadEntity? = list.find { it.id == id }
    override suspend fun insertOportunidad(oportunidad: OportunidadEntity): Long {
        val newObj = oportunidad.copy(id = list.size + 1)
        list.add(newObj)
        return newObj.id.toLong()
    }
    override suspend fun updateOportunidad(oportunidad: OportunidadEntity) {
        val idx = list.indexOfFirst { it.id == oportunidad.id }
        if (idx != -1) list[idx] = oportunidad
    }
    override suspend fun deleteOportunidad(oportunidad: OportunidadEntity) {
        list.removeIf { it.id == oportunidad.id }
    }
    override suspend fun deleteOportunidadById(id: Int) {
        list.removeIf { it.id == id }
    }
}
