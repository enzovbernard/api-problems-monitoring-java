package br.com.fiap.problems_monitoring.config;

import br.com.fiap.problems_monitoring.model.Funcionario;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Service;
import java.util.Date;

@Service
public class TokenService {
    
    private String secret = "pm-apikey-2026";
    
    public String getSubject(String tokenJWT) {
        return Jwts.parser().setSigningKey(secret).parseClaimsJws(tokenJWT).getBody().getSubject();
    }

    public String gerarToken(Funcionario funcionario) {
        return Jwts.builder()
                .setIssuer("API-Problems-Monitoring")
                .setSubject(funcionario.getContato().getEmail()) 
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 86400000)) 
                .signWith(SignatureAlgorithm.HS256, secret)
                .compact();
    }
}