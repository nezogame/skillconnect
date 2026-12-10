package org.denys.hudymov.skillconnect.api

import org.springframework.security.core.GrantedAuthority
import org.springframework.security.oauth2.core.oidc.StandardClaimNames
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController
import java.util.stream.Collectors


@RestController
class MeController {
    @GetMapping("/me")
    fun getGreeting(auth: JwtAuthenticationToken): UserInfoDto {
        return UserInfoDto(
            auth.token.id,
            auth.token.getClaimAsString(StandardClaimNames.PREFERRED_USERNAME),
            auth.authorities.stream()
                .map { authority: GrantedAuthority? ->
                    authority!!.authority
                }
                .collect(Collectors.toList())
        )
    }

    @JvmRecord
    data class UserInfoDto(val id: String?, val name: String?, val roles: MutableList<*>?)
}