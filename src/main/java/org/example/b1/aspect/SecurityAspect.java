package org.example.b1.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    @Before("""
        execution(* org.example.b1.service.ProductService.deleteProduct(..))
        && args(id, username, role)
    """)
    public void checkAdmin(
            Long id,
            String username,
            String role
    ) {

        if (!role.equalsIgnoreCase("ADMIN")) {
            throw new SecurityException(
                    "Bạn không có quyền xóa sản phẩm"
            );
        }
    }
}