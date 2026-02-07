package com.project.Student_Dashboard.config;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.firewall.HttpFirewall;
import org.springframework.security.web.firewall.StrictHttpFirewall;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.auth.repo.AuthUserRepository;
import com.project.Student_Dashboard.model.LoginHistory;
import com.project.Student_Dashboard.model.User;
import com.project.Student_Dashboard.repo.LoginHistoryRepo;
import com.project.Student_Dashboard.service.MyUserDetailsService;

@Configuration // tells this class contains security configuration
@EnableWebSecurity  // activate spring security
public class SecurityConfig {

    @Autowired
    private MyUserDetailsService uds;
    @Autowired
    private LoginHistoryRepo loginRepo;
    
    @Autowired
    private AuthUserRepository authRepo;
    
    @Autowired
    private com.project.Student_Dashboard.controller.LoginSuccessHandler loginSuccessHandler;


    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())            
            .requestCache(cache -> cache.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/login",
                    "/register",
                    "/forgot-password",
                    "/verify-otp",
                    "/resend-otp",
                    "/reset-password",
                    "/css/**",
                    "/js/**",
                    "/images/**"
                ).permitAll()
                
                .requestMatchers("/exams/submit").hasRole("STUDENT")
                
                
                .requestMatchers("/student/**").hasRole("STUDENT")
                .requestMatchers("/faculty/**").hasRole("FACULTY")
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .requestMatchers("/faculty/**").hasRole("FACULTY")
                .requestMatchers("/student/**").hasRole("STUDENT")

                .anyRequest().authenticated()
            )
            .headers(headers -> headers
                    .frameOptions(frame -> frame.sameOrigin())
                )
            
            .formLogin(form -> form
            	    .loginPage("/login")
            	    .loginProcessingUrl("/login")
            	    .usernameParameter("username")   // HTML input name
            	    .passwordParameter("password")
            	    .successHandler(loginSuccessHandler)
            	    .failureUrl("/login?error=true")
            	    .permitAll()
            	)


            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .clearAuthentication(true)
                )
                
                .sessionManagement(session -> session
                        .invalidSessionUrl("/login?expired=true")
                        .maximumSessions(1)
                        .expiredUrl("/login?expired=true")
                
            );

        return http.build();
    }

    //This connects:
    //Login page
    //Role-based dashboards
    //Logout

    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {

        AuthenticationManagerBuilder builder =
                http.getSharedObject(AuthenticationManagerBuilder.class);

        builder
            .userDetailsService(uds)
            .passwordEncoder(passwordEncoder());

        return builder.build();
    }



    @Bean
    public HttpFirewall httpFirewall() {
        StrictHttpFirewall firewall = new StrictHttpFirewall();
        firewall.setAllowSemicolon(true); 
        return firewall;
    }
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}


/*Login Form → MyUserDetailsService → users table
*/