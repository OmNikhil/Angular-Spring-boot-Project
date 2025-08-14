import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';

@Component({
  selector: 'app-addpost',
  imports: [FormsModule],
  templateUrl: './addpost.component.html',
  styleUrl: './addpost.component.css'
})
export class AddpostComponent {

  url="http://localhost:8080/";
  constructor(public http:HttpClient){
    
  }
  
  imageFile:any;
  fileChange(event:any){
    // this.imageFile = URL.createObjectURL(event.target.files[0]);
    this.imageFile = event.target.files[0];
  }
  
  submit(ref:any){
    let form = ref.value;
    
    let formData = new FormData();
    formData.append("title",form.title);
    formData.append("description",form.description);
    formData.append("image",this.imageFile);
      
    this.http.post(this.url+"addPosts", formData).subscribe({
      next:(res:any)=>{
        alert("Add post successfull.")
      },
      error:(err:HttpErrorResponse)=>{
        alert("Not Post.")
        console.error(err);
      }
    });
  }
  // submit(ref:any){
  //   console.log("himpost.");
  //   console.log(ref.value);
  // }
}

