package com.serena.bookstore.jwt.util;

import cn.hutool.json.JSONUtil;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JOSEObjectType;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.JWSObject;
import com.nimbusds.jose.JWSSigner;
import com.nimbusds.jose.JWSVerifier;
import com.nimbusds.jose.Payload;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;

import com.serena.bookstore.jwt.dto.PayloadDto;

import java.text.ParseException;
import java.util.Date;

public class JwtUtil {
    public static final String DEFAULT_SECRET = "mySecret";

    public static String generateTokenByHMAC(String payloadStr, String secret) throws JOSEException {
        //create JWS header, set signature algo and type
        JWSHeader header = new JWSHeader.Builder(JWSAlgorithm.HS256).type(JOSEObjectType.JWT).build();

        Payload payload = new Payload(payloadStr);

        //create JWS object
        JWSObject jwsObject = new JWSObject(header, payload);

        //create HMAC signer
        JWSSigner signer = new MACSigner(secret);

        jwsObject.sign(signer);
        return jwsObject.serialize();
    }

    public static PayloadDto verifyTokenByHMAC(String token, String secret) throws ParseException,
            JOSEException {
        //parse JWS to get token
        JWSObject jwsObject = JWSObject.parse(token);

        //create HMAC verifier
        JWSVerifier verifier = new MACVerifier(secret);
        if(!jwsObject.verify(verifier)) {
            throw new JOSEException("Invalid token signature");
        }
        String payload = jwsObject.getPayload().toString();
        PayloadDto payloadDto = JSONUtil.toBean(payload, PayloadDto.class);
        if(payloadDto.getExp() < new Date().getTime()) {
            throw new JOSEException("Token expired");
        }
        return payloadDto;
    }
}
