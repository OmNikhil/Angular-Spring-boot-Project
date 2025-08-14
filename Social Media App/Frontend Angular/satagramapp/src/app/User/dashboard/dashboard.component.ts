import { Component } from '@angular/core';
import { Router, RouterLink, RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-dashboard',
  imports: [RouterLink, RouterOutlet],
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.css'
})
export class DashboardComponent {

  constructor(public router:Router){

  }
  onLogout() {
    // Optional: Confirmation prompt
    if (confirm('Are you sure you want to logout?')) {
      // Clear session storage (remove token or user info)
      sessionStorage.clear();

      // Navigate to login page
      this.router.navigateByUrl('/Guest/login');
      console.log("LogOut");
      
    }
  }
}
