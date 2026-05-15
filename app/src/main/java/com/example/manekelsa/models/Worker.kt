package com.example.manekelsa.models

data class Worker(

    var id: String = "",

    var name: String = "",

    var phone: String = "",

    var area: String = "",

    var skill: String = "",

    var rate: String = "",

    var available: Boolean = false,

    var thumbsUp: Int = 0,

    var active: Boolean = true
)