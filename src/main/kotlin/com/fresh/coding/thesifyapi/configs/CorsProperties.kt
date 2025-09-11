package com.fresh.coding.thesifyapi.configs

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "cors")
class CorsProperties {
    var allowedOrigins: List<String> = mutableListOf()
    var allowedMethods: List<String> = mutableListOf()
}
