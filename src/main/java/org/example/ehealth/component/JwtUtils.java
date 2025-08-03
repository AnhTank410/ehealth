package org.example.ehealth.component;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSVerifier;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import jakarta.persistence.Index;
import lombok.RequiredArgsConstructor;
import lombok.experimental.NonFinal;
import org.example.ehealth.dto.request.IntrospectTokenRequest;
import org.example.ehealth.dto.response.IntrospectTokenResponse;
import org.example.ehealth.exception.AppException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.util.Date;

@Component
@RequiredArgsConstructor
public class JwtUtils {
    @NonFinal
    @Value(value = "${jwt.singerkey}")
    protected String secret;

    public IntrospectTokenResponse IntrospecToken(IntrospectTokenRequest request){
        boolean valid = true;
        try {
            verifyToken(request.getToken(),false);
        }catch (Exception e){
            valid = false;
        }
        return IntrospectTokenResponse.builder().success(valid).build();
    }

    private SignedJWT verifyToken(String token, boolean isRefresh) throws JOSEException, ParseException {
        JWSVerifier jwsVerifier = new MACVerifier(secret.getBytes());
        SignedJWT signedJWT= SignedJWT.parse(token);
        if (!signedJWT.verify(jwsVerifier)) {
            throw new JOSEException("Invalid token signature");
        }
        JWTClaimsSet claims = signedJWT.getJWTClaimsSet();

        String tokenType = claims.getStringClaim("token_type");
        if (isRefresh && !"refresh".equals(tokenType)) {
            throw new JOSEException("Expecting refresh token but got access token");
        }

        Date expirationTime = claims.getExpirationTime();
        if (expirationTime.before(new Date())) {
            throw new JOSEException("Token is expired");
        }
        return signedJWT;
    };
    public Long getUserId(String token) throws ParseException {
        SignedJWT signedJWT= SignedJWT.parse(token);
        return signedJWT.getJWTClaimsSet().getLongClaim("userId");
    }
    public String getEmail(String token) throws ParseException {
        SignedJWT signedJWT= SignedJWT.parse(token);
        return signedJWT.getJWTClaimsSet().getStringClaim("email");
    }
}
