package com.fresh.coding.thesifyapi.configs

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.cors.CorsConfigurationSource
import org.springframework.web.cors.UrlBasedCorsConfigurationSource

typealias SecurityCorsConfiguration = org.springframework.web.cors.CorsConfiguration

@Configuration
class CorsConfiguration(private val corsProperties: CorsProperties) {
    @Bean
    fun corsConfigurationSource(): CorsConfigurationSource {
        val config = SecurityCorsConfiguration()
        config.allowedOrigins = corsProperties.allowedOrigins
        config.allowedMethods = corsProperties.allowedMethods
        config.allowCredentials = false
        val source = UrlBasedCorsConfigurationSource()
        source.registerCorsConfiguration("/**", config)
        return source
    }
}
