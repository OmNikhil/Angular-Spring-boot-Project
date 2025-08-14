import { Component } from '@angular/core';
import { Router, RouterLink, RouterOutlet } from '@angular/router';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-navbar',
  imports: [RouterOutlet,RouterLink],
  templateUrl: './navbar.component.html',
  styleUrl: './navbar.component.css'
})
export class NavbarComponent {

  url="http://localhost:8080/";
  constructor(public http:HttpClient, public router:Router){}

  submit(){
    sessionStorage.clear();
    this.router.navigate(["/login"]);
  }
}
