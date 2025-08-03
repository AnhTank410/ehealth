package org.example.ehealth.config;

import org.example.ehealth.component.JwtUtils;
import org.example.ehealth.dto.request.IntrospectTokenRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtException;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.stereotype.Component;
import javax.crypto.spec.SecretKeySpec;

import java.util.Objects;

@Component
public class CustomerJwtDecoder implements JwtDecoder {
    @Value("${jwt.singerkey}")
    private String singerKey;

    private NimbusJwtDecoder jwtDecoder=null;
    @Autowired
    private JwtUtils jwtUtils;

    @Override
    public Jwt decode(String token) throws JwtException {
        var jwt = jwtUtils.IntrospecToken(
                IntrospectTokenRequest.builder().token(token).build());
        if (!jwt.isSuccess()) {
            throw new JwtException("Invalid token");
        }
        if(Objects.isNull(jwtDecoder)){
            SecretKeySpec secretKeySpec = new SecretKeySpec(singerKey.getBytes(), "HS512");
            jwtDecoder= NimbusJwtDecoder
                    .withSecretKey(secretKeySpec)
                    .macAlgorithm(MacAlgorithm.HS512).build();
        }
        return jwtDecoder.decode(token);
    }
}
