package com.calebragaven.developertoolkit3.model

import java.util.UUID

data class DeviceInfo(
    val id: UUID = UUID.randomUUID(),
    val name: String,
    val brand: String,
    val category: String,
    val price: Double
)