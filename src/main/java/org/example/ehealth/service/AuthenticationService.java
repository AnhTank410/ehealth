package org.example.ehealth.service;

import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.JWSObject;
import com.nimbusds.jose.Payload;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.JWTClaimsSet;
import lombok.RequiredArgsConstructor;
import lombok.experimental.NonFinal;
import org.example.ehealth.entities.RefreshToken;
import org.example.ehealth.entities.Users;
import org.example.ehealth.reponsitory.RefreshTokenRepository;
import org.example.ehealth.reponsitory.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
    @NonFinal
    @Value("${jwt.singerkey}")
    private String singerKey;

    @Autowired
    private final UserRepository userRepository;
    @Autowired
    private final RefreshTokenRepository refreshTokenRepository;


    public String generateToken(Users user) {
        JWSHeader jwsHeader= new JWSHeader(JWSAlgorithm.HS512);
        JWTClaimsSet claimsSet=new JWTClaimsSet.Builder()
                .subject(user.getUsername())
                .claim("userId", user.getId())
                .claim("email", user.getEmail())
                .expirationTime(new Date(System.currentTimeMillis()+1000*60*30))
                //.jwtID(UUID.randomUUID().toString())
                .claim("scope",builderScope(user))
                .build();
        Payload payload=new Payload(claimsSet.toJSONObject());
        JWSObject jwsObject=new JWSObject(jwsHeader,payload);
        try{
            jwsObject.sign(new MACSigner(singerKey.getBytes()));
            return jwsObject.serialize();
        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }

    public String generateRefreshToken(Users user) {
        JWSHeader jwsHeader= new JWSHeader(JWSAlgorithm.HS512);
        JWTClaimsSet jwtClaimsSet= new JWTClaimsSet.Builder()
                .subject(user.getUsername())
                .claim("userId",user.getId())
                .claim("token_type","refresh")
                .jwtID(UUID.randomUUID().toString())
                .expirationTime(new Date(System.currentTimeMillis()+1000*60*60*24*7))
                .build();
        Payload payload=new Payload(jwtClaimsSet.toJSONObject());
        JWSObject jwsObject=new JWSObject(jwsHeader,payload);
        try {
            jwsObject.sign(new MACSigner(singerKey.getBytes()));
            RefreshToken refreshToken= new RefreshToken();
            refreshToken.setRefreshToken(jwsObject.serialize());
            refreshToken.setExpiresAt(jwtClaimsSet.getExpirationTime());
            refreshToken.setJti(jwtClaimsSet.getJWTID());
            refreshTokenRepository.save(refreshToken);
            return jwsObject.serialize();
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    private Object builderScope(Users user) {
        StringJoiner scopes=new StringJoiner(" ");
        String role = user.getRoles() != null ? user.getRoles().getName() : null;
        if (role != null && !role.isBlank()) {
            scopes.add("ROLE_" + role.toUpperCase());
        }
        return scopes.toString();
    }

}
