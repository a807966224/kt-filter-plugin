package com.crash.course.ktfilterplugin.plugins

import org.apache.apisix.plugin.runner.HttpRequest
import org.apache.apisix.plugin.runner.HttpResponse
import org.apache.apisix.plugin.runner.filter.PluginFilter
import org.apache.apisix.plugin.runner.filter.PluginFilterChain
import org.apache.logging.log4j.LogManager
import org.springframework.stereotype.Component

@Component
class SignFilter : PluginFilter{

    companion object {
        private val log = LogManager.getLogger(SignFilter::class.java)
    }

    override fun name() = "SignFilter"

    override fun requiredBody() = true

    override fun filter(request: HttpRequest?, response: HttpResponse?, chain: PluginFilterChain?) {

        log.info("执行过滤器: {}", SignFilter::class.simpleName)
        log.info("过滤器名称: {}", this.name())
        log.info("处理请求: {} - {}", request?.path, request?.method)

        chain?.filter(request, response)
    }
}