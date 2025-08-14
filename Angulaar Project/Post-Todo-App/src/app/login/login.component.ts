import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';

@Component({
  selector: 'app-login',
  imports: [RouterLink,FormsModule],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {
  login ={
    email:'',
    password:''
  }

  url = "http://localhost:8080/";
  form:any;
  constructor(public router:Router, public http:HttpClient){
    this.getList();
  }

  getList(){
    this.http.get(this.url+"getList").subscribe({
      next:(res:any)=>{
        return res;
      }
    });
  }

  Login(form:any):void{
    if (form && (!this.login.email || !this.login.password)) {
      alert("All fields are required.");
      // this.router.navigate(['/dashboard']);
    } 

    let obj = {
      email:this.login.email,
      password:this.login.password,
    }
    
    this.http.post(this.url+"loginList", obj).subscribe({
      next:(res)=>{
        alert("Login successfull.")
        this.router.navigate(['/dashboard']);
        console.log(this.login);
        console.log(obj);
        
        
      },
      error:(err:HttpErrorResponse)=>{
        alert("Login faild. Try again.");
        console.error(err);
        
      }
    });
    
  }
}
