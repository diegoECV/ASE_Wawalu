import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthService } from '../services/auth.service';

export const authGuard: CanActivateFn = (route, state) => {
  const authService = inject(AuthService);
  const router = inject(Router);

  if (authService.getToken()) {
    const requiredRoles = route.data['roles'] as Array<string>;
    if (requiredRoles && requiredRoles.length > 0) {
      const userRole = authService.getRole();
      if (!userRole || !requiredRoles.includes(userRole)) {
        // Redirigir al dashboard principal si no tiene permiso
        return router.parseUrl('/dashboard');
      }
    }
    return true;
  }

  return router.parseUrl('/login');
};
