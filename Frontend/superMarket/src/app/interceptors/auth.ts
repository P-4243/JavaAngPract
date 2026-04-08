import { HttpInterceptorFn } from "@angular/common/http";

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  // Production Tip: Base64 encode the credentials
  const authToken = btoa('hashedin_admin:deloitte2026');
  
  const authReq = req.clone({
    setHeaders: {
      Authorization: `Basic ${authToken}`
    }
  });

  return next(authReq);
};