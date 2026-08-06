http
    .csrf(csrf -> csrf.disable())

    .cors(cors -> cors.configurationSource(commonSecurityConfig.corsConfigurationSource()))

    .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

    .headers(headers -> headers
        .contentSecurityPolicy(csp -> csp.policyDirectives(
            "default-src 'self'; " +
            "object-src 'none'; " +
            "frame-ancestors 'none';"))
    )

    .authorizeHttpRequests(authz -> authz
        .requestMatchers("/actuator/**", "/auth/**", "/error").permitAll()
        .anyRequest().authenticated())

    .addFilterBefore(
        new ContextRbacFilter(redisTemplate, jwtUtil),
        UsernamePasswordAuthenticationFilter.class);

return http.build();
