package com.ibrahimutkusarican.cent.core.network.interceptor

import com.ibrahimutkusarican.cent.core.network.BuildConfig
import com.ibrahimutkusarican.cent.core.network.NetworkConstants
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class ApiKeyInterceptor @Inject constructor() : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request().newBuilder()
            .header(NetworkConstants.HEADER_API_KEY, BuildConfig.COINGECKO_API_KEY)
            .build()
        return chain.proceed(request)
    }
}
