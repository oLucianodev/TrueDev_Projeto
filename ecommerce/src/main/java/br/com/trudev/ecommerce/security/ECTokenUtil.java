package br.com.trudev.ecommerce.security;



import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Collections;
import java.util.Date;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import br.com.trudev.ecommerce.model.Usuario;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

public class ECTokenUtil {

    public static final long UM_SEGUNDO = 1000;
    public static final long UM_MINUTO  = 60 * UM_SEGUNDO;
    public static final long UMA_HORA   = 60 * UM_MINUTO;
    public static final long UM_DIA     = 24 * UMA_HORA;
    public static final long UMA_SEMANA = 7 * UM_DIA;

    public static final String EMISSOR = "TrueDEV";
    public static final String TOKEN_KEY = "01234567890123456789012345678901"; // 32 chars ok
    public static final String TOKEN_HEADER = "Bearer ";

    private static Key secretKey() {
        return Keys.hmacShaKeyFor(TOKEN_KEY.getBytes(StandardCharsets.UTF_8));
    }
  
    public static ECToken generateToken(Usuario usuario) {
        String jwt = Jwts.builder()
                .subject(usuario.getLogin())
                .issuer(EMISSOR)
                .expiration(new Date(System.currentTimeMillis() + UMA_SEMANA))
                .signWith(secretKey())
                .compact();

        ECToken token = new ECToken();
        token.setToken(TOKEN_HEADER + jwt);
        return token;
    }

    public static Authentication decodeToken(HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        if (token == null || !token.startsWith(TOKEN_HEADER)) return null;

        token = token.substring(TOKEN_HEADER.length());

        try {
            Jws<Claims> jws = Jwts.parser()
                    .verifyWith((javax.crypto.SecretKey) secretKey())
                    .build()
                    .parseSignedClaims(token);

            String login = jws.getPayload().getSubject();
            String emissor = jws.getPayload().getIssuer();
            Date validade = jws.getPayload().getExpiration();

            boolean valido = login != null && !login.isBlank()
                    && EMISSOR.equals(emissor)
                    && validade != null
                    && validade.after(new Date());

            if (valido) {
                return new UsernamePasswordAuthenticationToken(login, null, Collections.emptyList());
            }

            return null;

        } catch (Exception e) {
            return null;
        }
    }
}