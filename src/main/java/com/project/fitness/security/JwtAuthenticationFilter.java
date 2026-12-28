package com.project.fitness.security;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	@Autowired
	private JwtUtils jwtUtils;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		System.out.println("AuthFilter called ");

		try {
			String jwt = parseJwt(request);
			if (jwt != null && jwtUtils.validateJwtToken(jwt)) {
				System.out.println("Token THERE : " + jwt);
				String userId = jwtUtils.getUserIdFromToken(jwt);

				Claims claims = jwtUtils.getAllClaims(jwt);
				List<String> roles = claims.get("roles", List.class);
				System.out.println(roles);

				List<GrantedAuthority> authorities = List.of();
				if (roles != null) {
					authorities = roles.stream().map(role -> (GrantedAuthority) new SimpleGrantedAuthority(userId))
							.toList();
				}

				UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userId,
						null, authorities);
				authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				SecurityContextHolder.getContext().setAuthentication(authentication);

			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		filterChain.doFilter(request, response);

	}

	private String parseJwt(HttpServletRequest request) {
		// TODO Auto-generated method stub
		String jwt = jwtUtils.getJwtFromHeader(request);
		return jwt;
	}

}
