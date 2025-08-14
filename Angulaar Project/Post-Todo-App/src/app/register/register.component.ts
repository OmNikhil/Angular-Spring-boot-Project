import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';

@Component({
  selector: 'app-register',
  imports: [FormsModule],
  templateUrl: './register.component.html',
  styleUrl: './register.component.css'
})
export class RegisterComponent {

  imageUrl: string = '';
  register = {
    fname: '',
    lname: '',
    email: '',
    password: '',
    cpassword: '',
    imageUrl:''
  };

  url = "http://localhost:8080/";
  items: any[] = [];

  constructor(public http: HttpClient, public router: Router) {
    this.getList();
  }

  onFileSelected(event: any) {
    const file = event.target.files[0];
    if (file) {
      const reader = new FileReader();
      reader.onload = () => {
        this.imageUrl = reader.result as string;
      };
      reader.readAsDataURL(file);
    }
  }

  getList() {
    this.http.get(this.url + "getList").subscribe({
      next: (res: any) => {
        this.items = res;
      }
    });
  }

  form: any;

  Register(form: any): void {
    if (form && (!this.register.fname || !this.register.lname || !this.register.email ||
      !this.register.password || !this.register.cpassword )) {
      alert("All fields are required.");
      return;
    }

    if (this.register.password !== this.register.cpassword) {
      alert("Passwords do not match.");
      return;
    }

    let obj = {
      fname: this.register.fname,
      lname: this.register.lname,
      email: this.register.email,
      password: this.register.password,
      cpassword: this.register.cpassword,
      imageUrl:this.register.imageUrl
    };

    this.http.post(this.url + "addList", obj).subscribe({
      next: (res) => {
        alert("Registration successful.");
        this.router.navigate(['/login']);
        console.log(this.register);
        console.log(obj);
        
        
      },
      error: (err: HttpErrorResponse) => {
        alert("Registration failed. Try again.");
        console.error(err);
      }
    });
  }
}
  // id: any;

  //   isDone(id:any):void{
  //   let item = this.register;
  //   this.register.isComplete !==this.register.isComplete

  //    this.http.post(this.url + "addList", item).subscribe({
  //       next: () => {
  //         this.getList();
  //       }
  //     });
  // }


