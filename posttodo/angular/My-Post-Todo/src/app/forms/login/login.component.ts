import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';

@Component({
  selector: 'app-login',
  imports: [FormsModule],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {

  url="http://localhost:8080/";
  constructor(public router:Router, public http:HttpClient){}

    onSubmit(ref:any){
      let formdata = ref.value;

      this.http.post(this.url+"usersLogin", formdata).subscribe({
        next:(res:any)=>{
          alert("Login successfully.");
          this.router.navigate(["/dashboard"]);
        },
        error:(err:HttpErrorResponse)=>{
          alert("Login field.");
        }
      })
  }
  // onSubmit(ref:any){
  //   console.log("hello login.");
  //   console.log(ref.value);

  //   this.router.navigate(["/dashboard"])
    
    
  // }
}
