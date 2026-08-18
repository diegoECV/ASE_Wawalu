export interface Role {
  id: number;
  name: string;
}

export interface User {
  id?: number;
  name: string;
  email: string;
  password?: string;
  role: Role;
  isAdmin?: boolean;
  phone?: string;
  address?: string;
  profileImage?: string;
  isActive?: boolean;
  emailVerified?: boolean;
  createdAt?: string;
  updatedAt?: string;
}
