import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';

@Component({
  selector: 'app-login',
  imports: [FormsModule, RouterLink],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {
   
  url="http://localhost:8080/"
  constructor(public http:HttpClient, public router:Router){}

  onSubmit(loginForm:any) {
    this.http.post(this.url+"Login", loginForm.value).subscribe({
      next:(resp:any)=>{
        console.log(resp.id);
        sessionStorage.setItem("myid",resp.id)
        console.log("giojdrioh0", sessionStorage.getItem("myid"));

        
        
        
        


        this.router.navigateByUrl("/User/dashboard");
      },
      error:(err:any)=>{
        console.log(err);
        
      }
    })
  }
}
