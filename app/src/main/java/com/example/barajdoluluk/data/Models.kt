package com.example.damtracker.data

data class City(
    val name: String,
    val percent: Int,
    val history: List<Float>,
    val dams: List<Dam>,
    val districts: List<District> = emptyList() // ilçeler opsiyonel
)

data class Dam(val name: String, val percent: Int)
data class District(val name: String, val percent: Int)
