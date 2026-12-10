package org.denys.hudymov.skillconnect

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity

@SpringBootApplication
@EnableWebSecurity
class SkillconnectApplication

fun main(args: Array<String>) {
	runApplication<SkillconnectApplication>(*args)
}
