package backend_sri.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisService {

    private final StringRedisTemplate redisTemplate;

    public RedisService(
            StringRedisTemplate redisTemplate) {

        this.redisTemplate = redisTemplate;
    }

    public void guardar(
            String clave,
            String valor) {

        redisTemplate.opsForValue()
                .set(clave, valor);
    }

    public String obtener(
            String clave) {

        return redisTemplate.opsForValue()
                .get(clave);
    }
    public boolean existe(String clave){

        return Boolean.TRUE.equals(
                redisTemplate.hasKey(clave)
        );
    }
}