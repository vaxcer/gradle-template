package com.example

import io.vaxcer.web.annotation.Controller
import io.vaxcer.web.annotation.GetMapping

@Controller
class HelloController {
    @GetMapping("/hello")
    fun hello(): Map<String, String> = mapOf("message" to "Hello, Vaxcer!")
}
