package org.example.correct.health_check

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController
import java.time.LocalDateTime

@RestController
class HealthCheckController {
    @GetMapping("/health")
    fun healthCheck() = mapOf(
        "status" to "OK",
        "timestamp" to LocalDateTime.now().toString()
    )
}