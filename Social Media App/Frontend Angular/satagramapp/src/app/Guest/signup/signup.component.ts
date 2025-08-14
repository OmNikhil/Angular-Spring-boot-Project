import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';

@Component({
  selector: 'app-signup',
  imports: [FormsModule, RouterLink],
  templateUrl: './signup.component.html',
  styleUrl: './signup.component.css'
})
export class SignupComponent {
  url="http://localhost:8080/"
  constructor(public router:Router, public http:HttpClient){}


  onSubmit(signupForm:any) {
    
    this.http.post(this.url+"SignUp",signupForm.value).subscribe({
      next:(resp:any)=>{
        alert("Sign Up Succerssfull.");
        this.router.navigateByUrl("Guest/login");
      },
      error:(err:any)=>{
        alert("Sign Up is invalid.")
        console.log(err);
        
      }
    });
  }
}
