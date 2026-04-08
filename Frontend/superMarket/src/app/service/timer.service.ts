import { Injectable, NgZone } from '@angular/core';
import { BehaviorSubject } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class TimerService {
  // We use a BehaviorSubject to hold the latest time string
  private timeRemaining = new BehaviorSubject<string>('');
  countdown$ = this.timeRemaining.asObservable();
  constructor(private zone: NgZone) { }
startCountdown(targetDate: Date) {
    // Optimization: Run the 'setInterval' outside Angular's change detection zone
    this.zone.runOutsideAngular(() => {
      const intervalId = setInterval(() => {
        const now = new Date().getTime();
        const distance = targetDate.getTime() - now;

        if (distance < 0) {
          clearInterval(intervalId);
          // Bring execution back into Angular only to update the UI
          this.zone.run(() => this.timeRemaining.next("EXPIRED"));
          return;
        }
         const hours = Math.floor((distance % (1000 * 60 * 60 * 24)) / (1000 * 60 * 60));
        const minutes = Math.floor((distance % (1000 * 60 * 60)) / (1000 * 60));
        const seconds = Math.floor((distance % (1000 * 60)) / 1000);
        const timeStr = `${hours}h ${minutes}m ${seconds}s`;

        // Optimization: Manually trigger UI update only when data is ready
        this.zone.run(() => this.timeRemaining.next(timeStr));
      }, 1000);
    });
  }
} 
