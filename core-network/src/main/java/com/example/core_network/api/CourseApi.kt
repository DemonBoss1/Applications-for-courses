package com.example.core_network.api

import com.example.core_network.models.CourseDto
import com.example.core_network.models.CourseResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface CourseApi {
    @GET("uc?id=15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q&export=download")
    suspend fun getCourses(): CourseResponse
}