import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { catchError, interval, map, Observable, of, retry, shareReplay, throwError } from 'rxjs';
import { ProductDto } from '../models/product.dto';

@Injectable({
  providedIn: 'root'
})
export class ProductService {
  private readonly apiUrl='http://localhost:8080/api/product';

  constructor(private http:HttpClient) {}

  getProducts():Observable<ProductDto[]>
  {
    return this.http.get<any[]>(this.apiUrl);
    //this.http.get: This sends the request to the backend
    //<any[]>: This is a Generic. It tells Angular: "I expect the backend to send me back an Array of things." * Capturing the value: When your Spring Boot ResponseEntity<List<ProductDTO>> arrives at the browser, this method "captures" that JSON list and turns it into a TypeScript array.
  }

  getActiveFlashSales(): Observable<ProductDto[]>
  {
    return this.http.get<ProductDto[]>(`${this.apiUrl}/active`).pipe(
      retry({
        count: 2,
        delay: 1000
      }),// 1. Retry: If the network flickers, try 2 more times (Production resilience)
      map(p=>p.sort((a,b)=>a.price-b.price)),// 2. Map: We can sort the data by price before it reaches the UI (Syllabus: Logic)
      shareReplay({ bufferSize: 1, refCount: true }),// 3. ShareReplay: If multiple components need this data, only 1 API call is made (RU Optimization)
      catchError(error=>{
        console.error('flash sale api failed: ',error);
        return of([]);
      })
    );
  }

  placeOrder(productId: number): Observable<string> {
    // IT Production Standard: Using responseType 'text' because Java returns a String
    return this.http.post(`${this.apiUrl}/buy/${productId}`, {}, { responseType: 'text' as const }).pipe(
      catchError(error => {
        console.error('Order failed', error);
        return throwError(() => new Error('Failed to place order. Please try again.'));
      })
    );
  }

  getCountDown(targetDate:Date):Observable<string>
  {
    return interval(1000).pipe(
      map(()=>{
        const now=new Date().getTime();
        const distance=targetDate.getTime()-now;

        if(distance<0)
          return "Sale expired";

        const hours=Math.floor((distance%(1000*60*60*24))/(1000*60*60));
        const minutes=Math.floor((distance%(1000*60*60))/(1000*60));
        const seconds = Math.floor((distance % (1000 * 60)) / 1000);

        const pad = (n: number) => n.toString().padStart(2, '0');

        return `${pad(hours)}h ${pad(minutes)}m ${pad(seconds)}s`;

      }),
      shareReplay({bufferSize:1,refCount:true})// Optimization: All products share the same timer tick
    );
  }

  
  }
  
// import { Injectable } from '@angular/core';

// @Injectable({
//   providedIn: 'root'
// })
// export class ProductService {

//   constructor() { }
// }
