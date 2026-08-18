import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { ProductService } from '../../products/services/product.service';
import { Product } from '../../products/models/product.model';

@Component({
  selector: 'app-public-store',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './public-store.component.html',
  styleUrls: ['./public-store.component.css']
})
export class PublicStoreComponent implements OnInit {
  products: Product[] = [];
  isLoading = true;

  constructor(private productService: ProductService) {}

  ngOnInit(): void {
    this.productService.getProducts().subscribe({
      next: (data) => {
        // Solo mostrar productos activos y con stock
        this.products = data.filter(p => p.active && p.stock > 0);
        this.isLoading = false;
      },
      error: (err) => {
        console.error('Error loading products', err);
        this.isLoading = false;
      }
    });
  }
}
