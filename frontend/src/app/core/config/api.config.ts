export const ApiConfig = {
  // La URL base para comunicarse con el servidor Backend (Spring Boot)
  baseUrl: 'http://localhost:9090/api',
  
  // Endpoints específicos agrupados
  endpoints: {
    auth: {
      login: '/auth/login',
      register: '/auth/register'
    },
    users: '/users',
    programs: '/programs',
    students: '/students',
    products: '/products',
    orders: '/orders',
    enrollments: '/enrollments',
    parentInfo: '/parent-info',
    contacts: '/contacts',
    metrics: '/metrics'
  }
};
