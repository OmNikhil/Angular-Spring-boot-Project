import { Component } from '@angular/core';
import { Router, RouterLink, RouterOutlet } from '@angular/router';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';

@Component({
  selector: 'app-layout',
  imports: [RouterOutlet,RouterLink],
  templateUrl: './layout.component.html',
  styleUrl: './layout.component.css'
})
export class LayoutComponent {
  url = "http://localhost:8080/";
index: any;

  constructor(public router: Router, public http: HttpClient) {
    this.getList();
  }

  getList() {
    this.http.get(this.url + "getList").subscribe({
      next: (res: any) => {
        console.log('User list fetched:', res);
        return res;
      }
    });
  }

  Logout() {
      this.http.post(this.url + "logoutList", {}).subscribe({
        next: (res: any) => {
          if (res) {
            alert("Logged out successfully.");
            this.router.navigate(['/login']);
          } else {
            alert("Logout failed.");
          }
        },
        error: (err:HttpErrorResponse) => {
          console.error('Logout failed:', err);
          alert("Logout failed.");
        }
      });
  }
}
