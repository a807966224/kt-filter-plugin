package com.crash.course.ktfilterplugin

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@SpringBootApplication(scanBasePackages = ["com.crash.course.ktfilterplugin","org.apache.apisix.plugin.runner"])
class KtFilterPluginApplication

fun main(args: Array<String>) {
    runApplication<KtFilterPluginApplication>(*args)
}

@RestController
class KtTest {

    @GetMapping("/")
    fun index(): String {
        println("index~")
        return "index~"
    }

}
