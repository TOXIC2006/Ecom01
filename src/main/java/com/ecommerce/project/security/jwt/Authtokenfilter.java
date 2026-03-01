package com.ecommerce.project.security.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;


@Component// act as the spring bean
public class Authtokenfilter extends OncePerRequestFilter {


    @Autowired
    private  JwtUtils jwtUtils;


    @Autowired
    private UserDetailsService userDetailsService;


    private static  final Logger logger= LoggerFactory.getLogger(Authtokenfilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        logger.debug("Starting authentication token filter for request: {}", request.getRequestURI());
        try{
             String  jwt= PasrseeJwt(request);
              if( jwt!=null && jwtUtils.validateToken(jwt)){
                   String username= jwtUtils.getUsernamefromtojen(jwt);
                   UserDetails userDetails =userDetailsService.loadUserByUsername(username);

                   UsernamePasswordAuthenticationToken authenticationToken=
                           new UsernamePasswordAuthenticationToken(userDetails,
                                   null,userDetails.getAuthorities());

                  authenticationToken.setDetails( new
                          WebAuthenticationDetailsSource().buildDetails(request));// problem can occure here
                  SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                   logger.debug("roles for the Jwt: {}", userDetails.getAuthorities());
            }

        }catch (Exception e){
            logger.error("Error during JWT authentication: {}", e.getMessage());

        }
        filterChain.doFilter(request, response);
    }

    private String PasrseeJwt(HttpServletRequest request) {
        String  jwt= jwtUtils.getJetfromtheheader(request);
        logger.debug("Extracted JWT: {}", jwt);
        return jwt;
    }
}
