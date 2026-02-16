package com.dev.Security;

import com.dev.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@AllArgsConstructor
@Configuration
public class JwtFilter extends OncePerRequestFilter
{
    private final JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws ServletException , IOException
    {
        String token = null;

        if(request.getCookies()!=null)
        {
            for(Cookie cookie:request.getCookies())
            {
                if("jwt".equals(cookie.getName()))
                {
                    token = cookie.getValue();
                }
            }
            if(token!=null && jwtUtil.validateToken(token))
            {
                String uuid = jwtUtil.extractUserId(token);
                String role = jwtUtil.extractRole(token);

                List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority(role));

                UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                        uuid,
                        null,
                        authorities
                );
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
            chain.doFilter(request,response);
        }
    }

}
