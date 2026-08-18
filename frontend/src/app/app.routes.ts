import { Routes } from '@angular/router';
import { LoginComponent } from './features/auth/login/login.component';
import { DashboardComponent } from './features/dashboard/dashboard.component';
import { authGuard } from './core/guards/auth.guard';
import { DashboardMetricsComponent } from './features/dashboard/components/dashboard-metrics/dashboard-metrics.component';
import { StudentListComponent } from './features/students/components/student-list/student-list.component';
import { StudentFormComponent } from './features/students/components/student-form/student-form.component';

import { ProgramListComponent } from './features/programs/components/program-list/program-list.component';
import { ProgramFormComponent } from './features/programs/components/program-form/program-form.component';
import { ProductListComponent } from './features/products/components/product-list/product-list.component';
import { ProductFormComponent } from './features/products/components/product-form/product-form.component';
import { EnrollmentListComponent } from './features/enrollments/components/enrollment-list/enrollment-list.component';
import { EnrollmentFormComponent } from './features/enrollments/components/enrollment-form/enrollment-form.component';
import { OrderListComponent } from './features/orders/components/order-list/order-list.component';
import { OrderFormComponent } from './features/orders/components/order-form/order-form.component';
import { ParentListComponent } from './features/parents/components/parent-list/parent-list.component';
import { ParentFormComponent } from './features/parents/components/parent-form/parent-form.component';
import { ContactListComponent } from './features/contacts/components/contact-list/contact-list.component';
import { ContactFormComponent } from './features/contacts/components/contact-form/contact-form.component';
import { UserListComponent } from './features/users/components/user-list/user-list.component';
import { UserFormComponent } from './features/users/components/user-form/user-form.component';
import { PublicLayoutComponent } from './layouts/public-layout/public-layout.component';
import { HomeComponent } from './features/public/home/home.component';
import { PublicProgramsComponent } from './features/public/programs/public-programs.component';
import { PublicStoreComponent } from './features/public/store/public-store.component';
import { ContactUsComponent } from './features/public/contact/contact-us.component';

export const routes: Routes = [
  {
    path: '',
    component: PublicLayoutComponent,
    children: [
      { path: '', component: HomeComponent },
      { path: 'programs', component: PublicProgramsComponent },
      { path: 'store', component: PublicStoreComponent },
      { path: 'contact', component: ContactUsComponent }
    ]
  },
  { path: 'login', component: LoginComponent },
  { 
    path: 'dashboard', 
    component: DashboardComponent, 
    canActivate: [authGuard],
    children: [
      { path: '', component: DashboardMetricsComponent },
      
      // Alumnos y Programas (Admin, Profesor, Ventas)
      { path: 'students', component: StudentListComponent, data: { roles: ['Admin', 'Profesor', 'Ventas'] } },
      { path: 'students/new', component: StudentFormComponent, data: { roles: ['Admin', 'Profesor', 'Ventas'] } },
      { path: 'students/edit/:id', component: StudentFormComponent, data: { roles: ['Admin', 'Profesor', 'Ventas'] } },
      { path: 'programs', component: ProgramListComponent, data: { roles: ['Admin', 'Profesor', 'Ventas'] } },
      { path: 'programs/new', component: ProgramFormComponent, data: { roles: ['Admin', 'Profesor', 'Ventas'] } },
      { path: 'programs/edit/:id', component: ProgramFormComponent, data: { roles: ['Admin', 'Profesor', 'Ventas'] } },
      { path: 'parents', component: ParentListComponent, data: { roles: ['Admin', 'Profesor', 'Ventas'] } },
      { path: 'parents/new', component: ParentFormComponent, data: { roles: ['Admin', 'Profesor', 'Ventas'] } },
      { path: 'parents/edit/:id', component: ParentFormComponent, data: { roles: ['Admin', 'Profesor', 'Ventas'] } },
      
      // Ventas y Matrículas (Admin, Ventas)
      { path: 'products', component: ProductListComponent, data: { roles: ['Admin', 'Ventas'] } },
      { path: 'products/new', component: ProductFormComponent, data: { roles: ['Admin', 'Ventas'] } },
      { path: 'products/edit/:id', component: ProductFormComponent, data: { roles: ['Admin', 'Ventas'] } },
      { path: 'enrollments', component: EnrollmentListComponent, data: { roles: ['Admin', 'Ventas'] } },
      { path: 'enrollments/new', component: EnrollmentFormComponent, data: { roles: ['Admin', 'Ventas'] } },
      { path: 'enrollments/edit/:id', component: EnrollmentFormComponent, data: { roles: ['Admin', 'Ventas'] } },
      { path: 'orders', component: OrderListComponent, data: { roles: ['Admin', 'Ventas'] } },
      { path: 'orders/new', component: OrderFormComponent, data: { roles: ['Admin', 'Ventas'] } },
      { path: 'orders/edit/:id', component: OrderFormComponent, data: { roles: ['Admin', 'Ventas'] } },
      
      // Soporte (Admin, Soporte)
      { path: 'contacts', component: ContactListComponent, data: { roles: ['Admin', 'Soporte'] } },
      { path: 'contacts/new', component: ContactFormComponent, data: { roles: ['Admin', 'Soporte'] } },
      { path: 'contacts/edit/:id', component: ContactFormComponent, data: { roles: ['Admin', 'Soporte'] } },
      
      // Usuarios y Configuración (Admin)
      { path: 'users', component: UserListComponent, data: { roles: ['Admin'] } },
      { path: 'users/new', component: UserFormComponent, data: { roles: ['Admin'] } },
      { path: 'users/edit/:id', component: UserFormComponent, data: { roles: ['Admin'] } },
      { path: 'settings', loadComponent: () => import('./features/settings/components/settings/settings.component').then(m => m.SettingsComponent), data: { roles: ['Admin'] } }
    ]
  },
  { path: '**', redirectTo: '' }
];
