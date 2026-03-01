package com.ecommerce.project.security.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;


@Component
public class JwtUtils  {
    // getting Jwt from the header
    private static  final Logger logger=LoggerFactory.getLogger(JwtUtils.class);
    @Value("${spring.app.jwtexpirationms}")
    private int jwtExpirationMs;
    //
    @Value("${spring.app.jwtsecret}")// 1 hour
    private   String jwtSecret;

    public String getJetfromtheheader(HttpServletRequest request){
         String header=request.getHeader("Authorization");
         logger.debug("Authorization Header: {}", header);
         if(header!=null && header.startsWith("Bearer ")){ //. chekck the  head is null or not
             return header.substring(7);//  remove the perfix
    }
         return  null;

    }
    //genrating the token from the user

    public String generatetoken(UserDetails userDetails){
          String username= userDetails.getUsername();
           return Jwts.builder()
                   .setSubject(username)
                   .setIssuedAt(new Date())
                   .setExpiration(new Date(new Date().getTime()+jwtExpirationMs))
                   .signWith(key())
                   .compact();
    }
//    get the username from the token/
     public String getUsernamefromtojen(String token){
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key())
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claims.getSubject();
     }
//    .. genratinf the key/

    public Key key(){
         return Keys.hmacShaKeyFor(
                 Decoders.BASE64.decode(jwtSecret)
         );
    }
    // valideate
    public boolean validateToken(String Token) {
        try {
            System.out.println( "validation started");
            Jwts.parserBuilder().setSigningKey(key()).build().parseClaimsJws(Token);
            return true;
        } catch(Exception e) {
            System.out.println(" the eroor is"+ e.getMessage());
        }
        return false;
        }

}
