export interface Product {
  id?: number;
  name: string;
  description?: string;
  price: number;
  costPrice?: number;
  stock: number;
  sku?: string;
  imageUrl?: string;
  active?: boolean;
  featured?: boolean;
}
