import { Component, OnInit,OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ProductService } from '../../service/product.service';
import { finalize, Observable, Subject, takeUntil,throttleTime } from 'rxjs';
import { ProductDto } from '../../models/product.dto';

@Component({
  selector: 'app-product-list',
  standalone:true,//added
  imports: [CommonModule],
  templateUrl: './product-list.component.html',
  styleUrl: './product-list.component.css'
})
export class ProductListComponent implements OnInit,OnDestroy{
  
//The $ tells any developer reading your code: "Warning! This variable is a Stream (Observable). You cannot use it directly; you must either subscribe to it or use an async pipe."
  //product:any[]=[];
  product$!: Observable<ProductDto[]>;
countdown$!: Observable<string>;//Use ! when you are sure Angular lifecycle will assign it.

  isUrgent:boolean=false;
  loadingProducts = new Set<number>();

  private buySubject = new Subject<ProductDto>();
  private destroy$=new Subject<void>();

  constructor(private productServices: ProductService)
  {
    this.buySubject.pipe(
      throttleTime(2000,undefined, { trailing: true }), // Ignore clicks for 2s after the first one
      takeUntil(this.destroy$) 
    )// Essential: Clean up this listener too!
    //).subscribe(product => this.executePurchase(product));
  }

  ngOnInit():void{

    this.product$=this.productServices.getActiveFlashSales();

    // 2. Start Countdown (Target: 1 hour from now)
    const target = new Date();
    target.setHours(target.getHours() + 1);
    this.countdown$ = this.productServices.getCountDown(target);
  }

  private executePurchase(product: ProductDto): void {
  if (!product.id) return;

  const id = product.id;

  if (this.loadingProducts.has(id)) return;

  this.loadingProducts.add(id);

  this.productServices.placeOrder(id).pipe(
    takeUntil(this.destroy$),
    finalize(() => this.loadingProducts.delete(id))
  ).subscribe({
    next: (res) => alert(res),
    error: (err) => console.error('Order failed:', err)
  });
}

 isProcessing = false;

onBuyNow(event: Event, product: ProductDto): void {
    event.stopPropagation();
    this.buySubject.next(product); // Feed the click into the protector
  }

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }
onCardClick(): void {
  console.log('Card clicked');
}
isLoading(product: ProductDto): boolean {
  return !!product.id && this.loadingProducts.has(product.id);
}
  //event bubbling
  // onAddToCart(product:ProductDto,event:Event):void
  // {
  //   event.stopPropagation();
  //   console.log(`adding ${product.name} to cart`);
  // }
    // this.productServices.getProducts().subscribe
    // (
    //   {

    //     next:(data)=>{//data is the variable that captures the JSON array coming from your Spring Boot List<ProductDTO
    //       this.product=data;
    //       console.log('pdt received: ',this.product);
    //     },
    //     error:(err)=>{
    //       console.error('cors or conn error',err)
    //     }
    //   }
    // );
  }

