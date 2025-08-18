package org.example.ehealth.component;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSVerifier;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import lombok.RequiredArgsConstructor;
import lombok.experimental.NonFinal;

import org.example.ehealth.dto.request.IntrospectTokenRequest;
import org.example.ehealth.dto.request.RefreshRequest;
import org.example.ehealth.dto.response.IntrospectTokenResponse;
import org.example.ehealth.dto.response.TokenResponse;
import org.example.ehealth.entities.RefreshToken;
import org.example.ehealth.entities.Users;
import org.example.ehealth.exception.AppException;
import org.example.ehealth.exception.ErrorCode;
import org.example.ehealth.reponsitory.RefreshTokenRepository;
import org.example.ehealth.reponsitory.UserRepository;
import org.example.ehealth.service.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.text.ParseException;
import java.util.Date;

@Component
@RequiredArgsConstructor
public class JwtUtils {
    @NonFinal
    @Value(value = "${jwt.singerkey}")
    protected String secret;

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RefreshTokenRepository refreshTokenRepository;
    @Autowired
    private AuthenticationService authenticationService;

    public IntrospectTokenResponse IntrospecToken(IntrospectTokenRequest request){
        boolean valid = true;
        try {
            verifyToken(request.getToken(),false);
        }catch (Exception e){
            valid = false;
        }
        return IntrospectTokenResponse.builder().success(valid).build();
    }

    public TokenResponse refreshToken(RefreshRequest request) throws ParseException, JOSEException {
        String refreshToken = request.getRefreshToken();
        SignedJWT signedJWT = verifyToken(refreshToken,true);
        JWTClaimsSet claimsSet = signedJWT.getJWTClaimsSet();

        RefreshToken token = refreshTokenRepository.findByJti(claimsSet.getJWTID()).orElseThrow(
                ()-> new AppException(ErrorCode.UNAUTHENTICATED)
        );
        Object userIdObj = claimsSet.getClaim("userId");
        Long userId = null;
        if (userIdObj instanceof Integer) {
            userId = ((Integer) userIdObj).longValue();
        } else if (userIdObj instanceof Long) {
            userId = (Long) userIdObj;
        } else if (userIdObj instanceof String) {
            userId = Long.valueOf((String) userIdObj);
        } else {
            throw new AppException(ErrorCode.UNAUTHENTICATED);
        }

        Users user = userRepository.findById(userId).orElseThrow(
                () -> new AppException(ErrorCode.USER_NOT_FOUND)
        );
        String accessToken = authenticationService.generateToken(user);
        String newRefreshToken = authenticationService.generateRefreshToken(user);
        refreshTokenRepository.delete(token);
        return TokenResponse.builder()
                .refreshToken(newRefreshToken)
                .token(accessToken).build();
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
