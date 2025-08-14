import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';

@Component({
  selector: 'app-registration',
  imports: [FormsModule],
  templateUrl: './registration.component.html',
  styleUrl: './registration.component.css'
})
export class RegistrationComponent {

  url="http://localhost:8080/"
  constructor(public router:Router, public http:HttpClient){
    this.getUsers();
  }

  userlist=[];

  getUsers(){
    this.http.get(this.url+"getUsers").subscribe({
      next:(res:any)=>{
        this.userlist=res;
      }
    });
  }


    onSubmit(ref:any){

      let formdata = ref.value;
      
    this.http.post(this.url+"addUsers", formdata).subscribe({
      next:(res:any)=>{
        alert("Registration successfully.")
        this.router.navigate(["/login"]);
      },
      error:(err:HttpErrorResponse)=>{
        alert("Registration field." );
        console.log(err);
        
      }
    });


  }


  // onSubmit(ref:any){
  //   // console.log("hello angular.");
  //   // console.log(ref.value);

  //   // this.router.navigate(["/login"]);

  // }
}
